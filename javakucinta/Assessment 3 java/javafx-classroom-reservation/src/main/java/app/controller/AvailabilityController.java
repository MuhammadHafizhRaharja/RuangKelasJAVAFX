package app.controller;

import app.model.RuangKelas;
import app.util.DatabaseUtil;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.sql.*;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class AvailabilityController {
    @FXML private DatePicker datePicker;
    @FXML private TableView<RuangKelas> roomTable;
    @FXML private TableColumn<RuangKelas, String> colRoomName;
    @FXML private TableColumn<RuangKelas, String> colRoomStatus;
    @FXML private TableColumn<RuangKelas, String> colUser;
    @FXML private TableColumn<RuangKelas, String> colDuration;
    @FXML private TableColumn<RuangKelas, String> colRole;

    private final ObservableList<RuangKelas> roomList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colRoomName.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNama()));
        colRoomStatus.setCellValueFactory(data -> new SimpleStringProperty("Pilih tanggal"));
        roomTable.setItems(roomList);
    }

    @FXML
    private void handleShow(ActionEvent event) {
        LocalDate tanggal = datePicker.getValue();
        if (tanggal == null) return;

        roomList.clear();
        Map<Integer, String> statusMap = new HashMap<>();
        Map<Integer, String> userMap = new HashMap<>();
        Map<Integer, String> durationMap = new HashMap<>();
        Map<Integer, String> roleMap = new HashMap<>();

        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM ruang_kelas")) {
            while (rs.next()) {
                roomList.add(new RuangKelas(rs.getInt("id"), rs.getString("nama"), rs.getBoolean("tersedia")));
            }
        } catch (SQLException e) {
            // Handle error
        }

        for (RuangKelas ruang : roomList) {
            StringBuilder users = new StringBuilder();
            StringBuilder roles = new StringBuilder();
            StringBuilder durations = new StringBuilder();
            boolean adaReservasi = false;

            try (Connection conn = DatabaseUtil.getConnection();
                 PreparedStatement ps = conn.prepareStatement(
                     "SELECT r.jam_mulai, r.jam_selesai, r.nama AS peminjam, p.role " +
                     "FROM reservasi r JOIN pengguna p ON r.pengguna_id=p.id " +
                     "WHERE r.ruang_kelas_id=? AND r.tanggal=? ORDER BY r.jam_mulai")) {
                ps.setInt(1, ruang.getId());
                ps.setDate(2, java.sql.Date.valueOf(tanggal));
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    adaReservasi = true;
                    String nama = rs.getString("peminjam"); // ambil dari reservasi.nama
                    String role = rs.getString("role");
                    Time start = rs.getTime("jam_mulai");
                    Time end = rs.getTime("jam_selesai");
                    long durasi = (end.toLocalTime().toSecondOfDay() - start.toLocalTime().toSecondOfDay()) / 3600;
                    if (users.length() > 0) {
                        users.append("\n");
                        roles.append("\n");
                        durations.append("\n");
                    }
                    users.append(nama);
                    roles.append(role);
                    durations.append(start.toString()).append(" - ").append(end.toString()).append(" (").append(durasi).append(" jam)");
                }
            } catch (SQLException e) {
                // Handle error
            }

            if (adaReservasi) {
                statusMap.put(ruang.getId(), "Dipakai");
                userMap.put(ruang.getId(), users.toString());
                roleMap.put(ruang.getId(), roles.toString());
                durationMap.put(ruang.getId(), durations.toString());
            } else {
                statusMap.put(ruang.getId(), "Tersedia");
                userMap.put(ruang.getId(), "-");
                roleMap.put(ruang.getId(), "-");
                durationMap.put(ruang.getId(), "-");
            }
        }

        colRoomStatus.setCellValueFactory(data -> new SimpleStringProperty(statusMap.getOrDefault(data.getValue().getId(), "Tersedia")));
        colUser.setCellValueFactory(data -> new SimpleStringProperty(userMap.getOrDefault(data.getValue().getId(), "-")));
        colDuration.setCellValueFactory(data -> new SimpleStringProperty(durationMap.getOrDefault(data.getValue().getId(), "-")));
        colRole.setCellValueFactory(data -> new SimpleStringProperty(roleMap.getOrDefault(data.getValue().getId(), "-")));
        roomTable.setItems(roomList);
        roomTable.refresh();
    }

    @FXML
    private void handleClose() {
        Stage stage = (Stage) roomTable.getScene().getWindow();
        stage.close();
    }
}

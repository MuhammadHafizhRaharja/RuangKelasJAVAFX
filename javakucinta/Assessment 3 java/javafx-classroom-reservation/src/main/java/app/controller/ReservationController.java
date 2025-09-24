package app.controller;

import app.model.*;
import app.util.DatabaseUtil;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.*;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.util.StringConverter;

import java.sql.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class ReservationController {

    @FXML
    private TextField nameField;
    @FXML
    private ComboBox<Pengguna> userComboBox;
    @FXML
    private TextArea descriptionField;
    @FXML
    private ComboBox<RuangKelas> classComboBox;
    @FXML
    private ComboBox<RuangKelas> filterRoomComboBox;
    @FXML
    private DatePicker datePicker;
    @FXML
    private DatePicker filterDatePicker;
    @FXML
    private ComboBox<String> startTimeComboBox;
    @FXML
    private ComboBox<String> endTimeComboBox;
    @FXML
    private TextField approvalField;
    @FXML
    private Label notificationLabel;
    @FXML
    private TableView<Reservasi> scheduleTable;
    @FXML
    private TableColumn<Reservasi, String> colClass, colDate, colStart, colEnd, colUser, colRole, colDesc, colStatus;
    @FXML
    private Label labelNamaReservasi;
    @FXML
    private TableView<RuangKelas> roomTable;
    @FXML
    private TableColumn<RuangKelas, String> colRoomName;
    @FXML
    private TableColumn<RuangKelas, String> colRoomStatus;

    private final ObservableList<Reservasi> scheduleList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        loadRooms(); // Memuat data ruangan, mungkin dari database atau file, untuk ditampilkan di tampilan.
        loadUsers(); // Memuat data pengguna (users), misalnya dosen, mahasiswa.
        loadTimeComboBoxes(); // Mengisi combobox dengan pilihan waktu, biasanya digunakan untuk input jadwal.
        setupTable(); // Mengatur tampilan dan kolom-kolom dari tabel (TableView) agar siap menampilkan data.
        loadSchedule(); // Memuat data jadwal yang sudah ada, lalu menampilkannya di tabel.
    }

    @FXML
    private void loadRooms() {
        ObservableList<RuangKelas> rooms = FXCollections.observableArrayList();
        try (Connection conn = DatabaseUtil.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM ruang_kelas WHERE tersedia = true")) {
            while (rs.next()) {
                rooms.add(new RuangKelas(rs.getInt("id"), rs.getString("nama"), rs.getBoolean("tersedia")));
            }
        } catch (SQLException e) {
            notificationLabel.setText("Gagal load ruang: " + e.getMessage());
        }
        classComboBox.setItems(rooms);
        classComboBox.setConverter(new StringConverter<RuangKelas>() {
            @Override
            public String toString(RuangKelas object) {
                return object == null ? "" : object.getNama();
            }

            @Override
            public RuangKelas fromString(String string) {
                return rooms.stream().filter(r -> r.getNama().equals(string)).findFirst().orElse(null);
            }
        });
        filterRoomComboBox.setItems(classComboBox.getItems());
        filterRoomComboBox.setConverter(classComboBox.getConverter());
    }

    private void loadTimeComboBoxes() {
        List<String> times = new ArrayList<>();
        LocalTime time = LocalTime.of(6, 30);
        while (!time.isAfter(LocalTime.of(18, 30))) {
            times.add(time.format(DateTimeFormatter.ofPattern("HH:mm")));
            time = time.plusMinutes(30);
        }
        startTimeComboBox.setItems(FXCollections.observableArrayList(times));
        endTimeComboBox.setItems(FXCollections.observableArrayList(times));
    }

    private void setupTable() {
        colClass.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getRuangKelas().getNama()));
        colDate.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTanggal().toString()));
        colStart.setCellValueFactory(
                data -> new SimpleStringProperty(data.getValue().getStartTime().toLocalTime().toString()));
        colEnd.setCellValueFactory(
                data -> new SimpleStringProperty(data.getValue().getEndTime().toLocalTime().toString()));
        colUser.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNama()));
        colRole.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getPengguna().getRole()));
        colDesc.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getDeskripsi()));
        colStatus.setCellValueFactory(data -> {
            LocalDateTime now = LocalDateTime.now();
            if (now.isAfter(data.getValue().getStartTime()) && now.isBefore(data.getValue().getEndTime())) {
                return new SimpleStringProperty("Tersedia");
            } else {
                return new SimpleStringProperty("Dipakai");
            }
        });
        //colApproval.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getApproval()));
        scheduleTable.setItems(scheduleList);
    }

    private void loadSchedule() {
        ObservableList<Reservasi> data = FXCollections.observableArrayList();
        try (Connection conn = DatabaseUtil.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(
                        "SELECT rv.*, k.nama AS kelas_nama, p.nama AS pengguna_nama, p.role AS pengguna_role, rv.approval AS approval " +
                                "FROM reservasi rv " +
                                "JOIN ruang_kelas k ON rv.ruang_kelas_id = k.id " +
                                "JOIN pengguna p ON rv.pengguna_id = p.id")) {
            while (rs.next()) {
                RuangKelas ruang = new RuangKelas(0, rs.getString("kelas_nama"), true);
                Pengguna pengguna = new Pengguna(rs.getString("pengguna_nama"), rs.getString("pengguna_role"));
                Reservasi reservasi = new Reservasi(
                        rs.getInt("id"),
                        rs.getString("nama"),
                        rs.getString("deskripsi"),
                        ruang,
                        rs.getDate("tanggal").toLocalDate(),
                        rs.getTimestamp("jam_mulai").toLocalDateTime(),
                        rs.getTimestamp("jam_selesai").toLocalDateTime(),
                        pengguna, rs.getString("approval"));
                data.add(reservasi);
            }
        } catch (SQLException e) {
            notificationLabel.setText("Gagal load jadwal: " + e.getMessage());
        }
        scheduleTable.setItems(data);
    }

    private void showPopup(String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(type == Alert.AlertType.INFORMATION ? "Informasi" : "Peringatan");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void handleReservation(ActionEvent event) {
        String nama = nameField.getText();
        Pengguna role = userComboBox.getValue();
        String deskripsi = descriptionField.getText();
        RuangKelas ruang = classComboBox.getValue();
        LocalDate tanggal = datePicker.getValue();
        String startStr = startTimeComboBox.getValue();
        String endStr = endTimeComboBox.getValue();
        String approval = approvalField.getText();

        // Validasi
        if (nama == null || nama.isEmpty() || role == null || deskripsi == null || deskripsi.isEmpty() ||
                ruang == null || tanggal == null || startStr == null || endStr == null) {
            showPopup("Semua field wajib diisi!", Alert.AlertType.WARNING);
            return;
        }

        if (tanggal.isBefore(LocalDate.now())) {
            showPopup("Tanggal tidak boleh kemarin atau sebelumnya!", Alert.AlertType.WARNING);
            return;
        }

        LocalTime start = LocalTime.parse(startStr);
        LocalTime end = LocalTime.parse(endStr);

        long durasi = Duration.between(start, end).toHours();
        if (durasi < 1 || durasi > 4 || end.isBefore(start)) {
            showPopup("Durasi reservasi hanya boleh 1-4 jam dan jam selesai harus lebih dari jam mulai!",
                    Alert.AlertType.WARNING);
            return;
        }

        // Cek bentrok
        try (Connection conn = DatabaseUtil.getConnection();
                PreparedStatement ps = conn.prepareStatement(
                        "SELECT * FROM reservasi WHERE ruang_kelas_id=? AND tanggal=? AND ((jam_mulai < ? AND jam_selesai > ?) OR (jam_mulai < ? AND jam_selesai > ?))")) {
            ps.setInt(1, ruang.getId());
            ps.setDate(2, java.sql.Date.valueOf(tanggal));
            ps.setTime(3, java.sql.Time.valueOf(end));
            ps.setTime(4, java.sql.Time.valueOf(start));
            ps.setTime(5, java.sql.Time.valueOf(end));
            ps.setTime(6, java.sql.Time.valueOf(start));
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                showPopup("Jadwal bentrok dengan reservasi lain!", Alert.AlertType.WARNING);
                return;
            }
        } catch (SQLException e) {
            showPopup("Error cek bentrok: " + e.getMessage(), Alert.AlertType.ERROR);
            return;
        }

        // Simpan ke DB
        try (Connection conn = DatabaseUtil.getConnection();
                PreparedStatement ps = conn.prepareStatement(
                        "INSERT INTO reservasi (nama, deskripsi, ruang_kelas_id, tanggal, jam_mulai, jam_selesai, pengguna_id, approval) VALUES (?, ?, ?, ?, ?, ?, ?, ?)")) {
            ps.setString(1, nama);
            ps.setString(2, deskripsi);
            ps.setInt(3, ruang.getId());
            ps.setDate(4, java.sql.Date.valueOf(tanggal));
            ps.setTime(5, java.sql.Time.valueOf(start));
            ps.setTime(6, java.sql.Time.valueOf(end));
            
            ps.setInt(7, role.getId());
            ps.setString(8, approval);
            ps.executeUpdate();
            showPopup("Reservasi berhasil ditambahkan!", Alert.AlertType.INFORMATION);
            loadSchedule();
        } catch (SQLException e) {
            showPopup("Gagal reservasi: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void loadUsers() {
        ObservableList<Pengguna> users = FXCollections.observableArrayList();
        try (Connection conn = DatabaseUtil.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT id, nama, role FROM pengguna")) {
            while (rs.next()) {
                users.add(new Pengguna(rs.getInt("id"), rs.getString("nama"), rs.getString("role")));
            }
        } catch (SQLException e) {
            showPopup("Gagal load pengguna: " + e.getMessage(), Alert.AlertType.ERROR);
        }
        userComboBox.setItems(users);
        userComboBox.setConverter(new StringConverter<Pengguna>() {
            @Override
            public String toString(Pengguna object) {
                return object == null ? "" : object.getNama() + " (" + object.getRole() + ")";
            }

            @Override
            public Pengguna fromString(String string) {
                return users.stream().filter(u -> (u.getNama() + " (" + u.getRole() + ")").equals(string)).findFirst()
                        .orElse(null);
            }
        });
    }

    @FXML
    private void handleCancel(ActionEvent event) {
        Reservasi selected = scheduleTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showPopup("Pilih reservasi yang ingin dibatalkan!", Alert.AlertType.WARNING);
            return;
        }
        try (Connection conn = DatabaseUtil.getConnection();
                PreparedStatement ps = conn.prepareStatement("DELETE FROM reservasi WHERE id=?")) {
            ps.setInt(1, selected.getId());
            int affected = ps.executeUpdate();
            if (affected > 0) {
                showPopup("Reservasi dibatalkan.", Alert.AlertType.INFORMATION);
                loadSchedule();
            } else {
                showPopup("Reservasi gagal dibatalkan (data tidak ditemukan).", Alert.AlertType.WARNING);
            }
        } catch (SQLException e) {
            showPopup("Gagal membatalkan: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void handleFilter(ActionEvent event) {
        RuangKelas selectedRoom = filterRoomComboBox.getValue();
        LocalDate selectedDate = filterDatePicker.getValue();

        ObservableList<Reservasi> filtered = scheduleList.filtered(res -> {
            boolean matchRoom = selectedRoom == null || res.getRuangKelas().getNama().equals(selectedRoom.getNama());
            boolean matchDate = selectedDate == null || res.getTanggal().equals(selectedDate);
            return matchRoom && matchDate;
        });
        scheduleTable.setItems(filtered);
    }

    @FXML
    private void handleResetFilter(ActionEvent event) {
        filterRoomComboBox.setValue(null);
        filterDatePicker.setValue(null);
        scheduleTable.setItems(scheduleList);
    }

    @FXML
    private void openAvailabilityPage(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/availability.fxml"));
            Stage stage = new Stage();
            stage.setTitle("Ketersediaan Ruang Kelas");
            stage.setScene(new Scene(loader.load()));
            stage.show();
        } catch (Exception e) {
            showPopup("Gagal membuka halaman ketersediaan: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }
}
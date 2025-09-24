package app.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Reservasi {
    private int id;
    private String nama;
    private String deskripsi;
    private RuangKelas ruangKelas;
    private LocalDate tanggal;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Pengguna pengguna;
    private String approval;

    public Reservasi(int id, String nama, String deskripsi, RuangKelas ruangKelas, LocalDate tanggal, LocalDateTime startTime, LocalDateTime endTime, Pengguna pengguna, String approval) {
        this.id = id;
        this.nama = nama;
        this.deskripsi = deskripsi;
        this.ruangKelas = ruangKelas;
        this.tanggal = tanggal;
        this.startTime = startTime;
        this.endTime = endTime;
        this.pengguna = pengguna;
        this.approval = approval;
    }

    public int getId() { return id; }
    public String getNama() { return nama; }
    public String getDeskripsi() { return deskripsi; }
    public RuangKelas getRuangKelas() { return ruangKelas; }
    public LocalDate getTanggal() { return tanggal; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public Pengguna getPengguna() { return pengguna; }
    public String getApproval() { return approval; }
}
package app.model;

public class RuangKelas {
    private int id;
    private String nama;
    private boolean tersedia;

    public RuangKelas(int id, String nama, boolean tersedia) {
        this.id = id;
        this.nama = nama;
        this.tersedia = tersedia;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    @Override
    public String toString() {
        return "RuangKelas{" +
                "id=" + id +
                ", nama='" + nama + '\'' +
                ", tersedia=" + tersedia +
                '}';
    }
}
public class NhanVien {
    private String maNV;
    private String hoTen;
    private int tuoi;
    private int kyHoc;
    private float luong;
    private String chuyenhNganh;

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public int getKyHoc() {
        return kyHoc;
    }

    public void setKyHoc(int kyHoc) {
        this.kyHoc = kyHoc;
    }

    public float getLuong() {
        return luong;
    }

    public void setLuong(float luong) {
        this.luong = luong;
    }

    public String getChuyenhNganh() {
        return chuyenhNganh;
    }

    public void setChuyenhNganh(String chuyenhNganh) {
        this.chuyenhNganh = chuyenhNganh;
    }

    public NhanVien(String maNV, String hoTen, int tuoi, int kyHoc, float luong, String chuyenhNganh) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        this.kyHoc = kyHoc;
        this.luong = luong;
        this.chuyenhNganh = chuyenhNganh;
    }
}

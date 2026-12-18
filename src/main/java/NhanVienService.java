import java.util.ArrayList;
import java.util.List;

public class NhanVienService {
    private final List<NhanVien> nv = new ArrayList<>();

    public List<NhanVien> getNv() {
        return nv;
    }
    public void them(NhanVien n){
        validate(n);
        nv.add(n);
    }


    public void validate(NhanVien n){
        if (n == null)
            throw new IllegalArgumentException("Nhan vien 0 hop le");
        if(n.getMaNV() == null|| n.getMaNV().trim().isEmpty())
            throw new IllegalArgumentException("ma nv 0 hop le");
        if(n.getHoTen() == null|| n.getHoTen().trim().isEmpty())
            throw new IllegalArgumentException(" ten nv 0 hop le");
        if(n.getChuyenhNganh() == null|| n.getChuyenhNganh().trim().isEmpty())
            throw new IllegalArgumentException(" nv 0 hop le");
        if(n.getTuoi() <= 18 || n.getTuoi() > 60)
            throw new IllegalArgumentException("tuoi nv 0 hop le");
        if(n.getKyHoc() < 0)
            throw new IllegalArgumentException("ky hoc nv 0 hop le");
        if(n.getLuong() < 0f)
            throw new IllegalArgumentException("tuoi nv 0 hop le");
    }
}

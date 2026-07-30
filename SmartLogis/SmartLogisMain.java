package SmartLogis;
import java.util.ArrayList; 
import java.util.List; 
 
interface IDonViVanChuyen{
    void diChuyenHang();
}
class NhanVien implements IDonViVanChuyen{
    String hoTen;
    String maSoBHXH; 
    public NhanVien(String hoTen, String maSoBHXH){
        this.hoTen = hoTen ;
        this.maSoBHXH = maSoBHXH; 
    }
@Override
public void diChuyenHang() {
    System.out.println(" Nhan vien " + hoTen + " dang be hang bang tay");
 }
}
class RobotXepDo implements IDonViVanChuyen {
    int dungLuongPin; 

    public RobotXepDo ( int dungLuongPin){
        this.dungLuongPin = dungLuongPin ;
    }
    @Override 
    public void diChuyenHang(){
        System.out.print( "Robot dang nang hang bang hang cua tu dong(Pin: " + dungLuongPin + "%)..."); 
    }
}
class DonHang {
    String maDon; 
    public DonHang(String maDon){
        this.maDon = maDon;
    }
    public void hienThiThongTin(){
         System.out.print("Don hang ma " + maDon); 
    }
}
class KhoHang{
    String tenKho; 
    private List<DonHang> danhSachDonHang;

    public KhoHang(String tenKho){
        this.tenKho = tenKho;
        this.danhSachDonHang = new ArrayList<>();
    }
    public void themDonHang(DonHang donHang ){
        this.danhSachDonHang.add(donHang);
    }
    public List<DonHang> getDanhSachDonHang(){
        return danhSachDonHang; 
    }
}
public class SmartLogisMain{
    public static void main(String[] args){
        IDonViVanChuyen nv = new NhanVien("Nguyen Van  A", "BH12345");
        IDonViVanChuyen robot = new RobotXepDo(95);
        nv.diChuyenHang();
        robot.diChuyenHang();
        System.out.println("-----------------------------------");
        DonHang dh1 = new DonHang("DH_999");
        KhoHang kho = new KhoHang("Kho Tong Mien Nam ");
        kho.themDonHang(dh1);
        System.out.println("So luong don hang trong kho : " + kho.getDanhSachDonHang().size());
        kho = null;
        System.out.println("Kho hang da bi huy (kho = null).");
        System.out.println("Kiem tra don hang dh1 sau khi bi huy :");
        dh1.hienThiThongTin();
    }
}
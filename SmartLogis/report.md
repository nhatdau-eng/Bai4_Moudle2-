
## PHẦN 1: BÁO CÁO GIẢI THÍCH LỖI CỦA SƠ ĐỒ CŨ (LEGACY CODE AUDIT)
Qua quá trình thẩm định thiết kế sơ đồ lớp (UML Class Diagram) và mã nguồn do lập trình viên Junior bàn giao, hệ thống đang mắc phải **hai lỗi thiết kế nghiêm trọng** vi phạm các nguyên tắc Lập trình hướng đối tượng (OOP):
### 1. Lỗi lạm dụng kế thừa (Inheritance Abuse)
* **Biểu hiện trong code cũ:** Lớp `RobotXepDo` được thiết lập kế thừa trực tiếp từ lớp `NhanVien` (`class RobotXepDo extends NhanVien`).
* **Sai lệch nghiệp vụ & Nguyên nhân:** Quan hệ `extends` trong OOP biểu thị quan hệ **"Is-a" (Là một)**. Việc ép Robot kế thừa Nhân viên ngầm hiểu "Robot là một loại Nhân viên", dẫn đến việc Robot bị gán các thuộc tính vô lý của con người như `maSoBHXH` (Mã số Bảo hiểm xã hội). Điều này vi phạm nghiêm trọng **Nguyên tắc thay thế Liskov (LSP)** trong các nguyên tắc SOLID, làm ô nhiễm cấu trúc dữ liệu của hệ thống.

### 2. Lỗi sai lệch vòng đời đối tượng (Composition sai nghiệp vụ)

* **Biểu hiện trong code cũ:** Lớp `KhoHang` tự động khởi tạo cứng danh sách đơn hàng ngay bên trong constructor thông qua câu lệnh:
`this.danhSachDonHang.add(new DonHang("DH_001"));`
* **Sai lệch nghiệp vụ & Nguyên nhân:** Thiết kế này vô tình biến quan hệ giữa Kho hàng (`KhoHang`) và Đơn hàng (`DonHang`) thành **Composition (Cấu thành - hình thoi đặc ♦)**. Hậu quả là khi một kho hàng đóng cửa hoặc bị xóa khỏi bộ nhớ (`kho = null`), toàn bộ các đơn hàng bên trong cũng bị tiêu hủy theo, gây mất mát dữ liệu kinh doanh quan trọng của khách hàng. Trên thực tế, đơn hàng phải có vòng đời độc lập với kho hàng.
## PHẦN 2: THIẾT KẾ SƠ ĐỒ UML MỚI (PLANTUML CODE)
Để khắc phục triệt để hai lỗi trên, thiết kế mới được tái cấu trúc như sau:

1. **Tách hành vi bằng Interface:** Xóa bỏ quan hệ `extends` sai lầm. Định nghĩa một Interface chung `IDonViVanChuyen` chứa phương thức `diChuyenHang()`. Cả `NhanVien` và `RobotXepDo` sẽ `implements` interface này (Quan hệ Realization).
2. **Chuyển đổi quan hệ sang Aggregation (Tụ hợp):** Đơn hàng sẽ được khởi tạo độc lập ở bên ngoài và được truyền (inject) vào kho thông qua phương thức `themDonHang(...)` (Áp dụng Dependency Injection nhẹ), giúp tách rời vòng đời của Đơn hàng khỏi Kho hàng.

Dưới đây là đoạn mã **PlantUML** thể hiện thiết kế mới:

```plantuml
@startuml
skinparam classAttributeIconSize 0

' 1. Interface định nghĩa hành vi chung
interface IDonViVanChuyen {
    + diChuyenHang()
}

' 2. Các lớp thực thi Interface (Realization)
class NhanVien {
    + hoTen: String
    + maSoBHXH: String
    + diChuyenHang()
}

class RobotXepDo {
    + dungLuongPin: int
    + diChuyenHang()
}

IDonViVanChuyen <|.. NhanVien : implements
IDonViVanChuyen <|.. RobotXepDo : implements

' 3. Lớp Đơn hàng độc lập
class DonHang {
    + maDon: String
    + hienThiThongTin()
}

' 4. Quan hệ Aggregation (Tụ hợp - Hình thoi rỗng) giữa KhoHang và DonHang
class KhoHang {
    + tenKho: String
    - danhSachDonHang: List<DonHang>
    + themDonHang(donHang: DonHang)
    + getDanhSachDonHang(): List<DonHang>
}
KhoHang o--> "0..*" DonHang : chua >
@enduml

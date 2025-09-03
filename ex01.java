package ra.ex;

import java.util.Scanner;

public class ex01 {
    public static void main(String[] args) {
        //T*
        // Input:customerName : Tên khách hàng
        // productName: Tên sản phẩm
        // price : Giá
        // quantity : Số lượng
        // isMember : Có phải thành viên hay không ?
        // totalAmount : Tổng số tiền
        // discount : giảm giá
        // Process: quá trình
        // paymentAmount : Số tiền thanh toán
        // - totalAmount = quantity * price
        // - discount = totalAmount * 0.1
        // - vat = totalAmount * 0.08
        // - paymentAmount = totalAmount - discount + vat
        // Output:customerName, productName, quantity, price, totalAmount, discount, vat,paymentAmount

        //
        //T* Các bước giải quyết vấn đề:
        // B1: Hiểu yêu cầu
        // B2: Phân tích yêu cầu
        // B3: Đưa ra các giải pháp --> lựa chọn giải pháp phù hợp
        // B4: Thiết kế các bước thực hiện
        // B5: Code
        // B6: Kiểm thử
        // B7: Triển khai


        // B1: Nhập các thông tin
        //--> sử dụng các câu lệnh nhập / xuất
        //--B1.1 Khai báo khởi tạo đối tượng Scanner
        Scanner input = new Scanner(System.in);
        //--B1.2. Thông báo nhập
        System.out.println("==========NHẬP THÔNG TIN==========");
        System.out.print("Nhập vào tên khách hàng : ");
        // -- B1.3 Sử dụng các phương thức của scanner lấy dữ liệu nhập lưu vào biến
        String customerName = input.nextLine();
        System.out.print("Nhập vào tên sản phẩm : ");
        String productName = input.nextLine();
        System.out.print("Nhập vào giá sản phẩm : ");
        float price = Float.parseFloat(input.nextLine());
        System.out.print("Nhập vào số lượng sản phẩm: ");
        int quantity = Integer.parseInt(input.nextLine());

        System.out.print("Bạn có phải thành viên hay không (true/false) ");
        boolean isMember = Boolean.parseBoolean(input.nextLine());
        System.out.print("Nhập vào địa chỉ của bạn: ");
        String address = input.nextLine();
        System.out.println("==============================");
        System.out.println("=====THÔNG TIN KHÁCH HÀNG=====");
        // B2: Thực hiện tính toán các dữ liệu cần thiệt
        float totalAmount = price * quantity;
        float vat = totalAmount * 0.08f;
        float discount = isMember ? totalAmount * 0.1f : 0;
        float paymentAmount = totalAmount - discount + vat;
        // --> sử dụng toán tử toán học + toán tử 3 ngôi (disscount)
        // B3: In thông tin theo yêu cầu
        // --> Sử dụng các câu lệnh xuất để in thông tin
        System.out.println("Tên khách hàng: " + customerName);
        System.out.println("Sản phẩm: " + productName);
        System.out.printf("Giá : %,.0f VND\n", price);
        System.out.println("Số lượng :" + quantity);
        System.out.printf("Thành tiền : %,.0f VND\n", totalAmount);
        System.out.printf("Giảm giá : %,.0f VND\n", discount);
        System.out.printf("Tiền Vat: %,.0f VND\n", vat);
        System.out.printf("Tổng thanh toán : %,.0f VND\n", paymentAmount);
    }
}

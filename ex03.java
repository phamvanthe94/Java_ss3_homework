//T*B3: Quản lý lương nhân viên
// Phân tích : Hiển thị Menu nhập lương , chỉ dừng khi nhấn 4
// ==> lặp đi lặp lai với số lần chưa biết + hiển thị ít nhất 1 lần -> do while
// dùng switch- case để làm menu
// choice 1: cho nhập đi nhập lại với số lần chưa biết trước , trừ khi nhấn -1
// ==> do while , tổng nhân viên : totalStaff, Tổng lương : totalSalary, lương cao nhất : maxSalary ,
// lương thấp nhất: minSalary
// Số nhân viên đã nhập : employeeCount , lương trung bình : averageSalary , tiền thưởng: bonus

package ra.ex;

import java.util.Scanner;

public class ex03 {
    public static void main(String[] args) {
        // B1: Hiển thị Menu cho người dùng nhập vào
        Scanner input = new Scanner(System.in);
        int employeeCount = 0;
        int totalStaff = 0;
        int totalSalary = 0;
        int minSalary = 500000000;
        int maxSalary = 0;
        double totalBonus = 0;

        do {
            System.out.println("=========== MENU ===========");
            System.out.println("1. Nhập lương nhân viên");
            System.out.println("2. Hiển thị thống kê");
            System.out.println("3. Tính tổng tiền thưởng của nhân viên");
            System.out.println("4. Thoát");
            System.out.println("Lựa chọn của bạn : ");
            int choice = input.nextInt();
            switch (choice) {
                // B2: case 1 : dùng if else để thực hiện phân loại lương nhân viên, thực hiện tính
                case 1:
                    do {
                        System.out.println("--- Nhập lương nhân viên (nhập -1 để kết thúc) ---");
                        int salary = input.nextInt();
                        double bonus;
                        if (salary == -1) {
                            break;
                        } else {
                            if (salary < 0 || salary > 500000000) {
                                System.out.println("Lương nhập không hợp lệ (0-500000000");
                            } else {
                                if (salary < 5000000) {
                                    System.out.println("Thu nhập thấp");
                                    bonus = salary * 0.05;
                                } else if (salary < 15000000) {
                                    System.out.println("Thu nhập trung bình");
                                    bonus = salary * 0.1;
                                } else if (salary < 50000000) {
                                    System.out.println("Thu nhập khá");
                                    bonus = salary * 0.15;
                                } else if (salary < 100000000) {
                                    System.out.println("Thu nhập cao");
                                    bonus = salary * 0.2;
                                } else {
                                    System.out.println("Thu nhập cao");
                                    bonus = salary * 0.25;
                                }
                                employeeCount++;
                                totalSalary += salary;
                                totalBonus += bonus;
                                if (minSalary > salary) {
                                    minSalary = salary;
                                }
                                if (maxSalary < salary) {
                                    maxSalary = salary;
                                }
                            }
                        }
                    } while (true);
                    break;
                case 2:
                    if (employeeCount == 0) {
                        System.err.println("Chưa có dữ liệu!!");
                    } else {
                        int avgSalary = totalSalary / employeeCount;
                        System.out.println("--- Thống kê ---");
                        System.out.println("Số nhân viên : " + employeeCount);
                        System.out.printf("Lương trung bình :  %,d VND\n", avgSalary);
                        System.out.printf("Lương cao nhất : %,d VND\n", maxSalary);
                        System.out.printf("Lương thấp nhất : %,d VND\n", minSalary);
                        System.out.printf("Tổng tiền lương : %,d VND\n", totalSalary);
                    }
                    break;
                case 3:
                    System.out.println("--- Tính tổng số tiền thưởng nhân viên ---");
                    System.out.printf("Tổng số tiền thưởng nhân viên : %,.0f VND\n", totalBonus);
                    break;
                case 4:
                    System.out.println(" Kết thúc chương trình !");
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn bạn nhập không hợp lệ! Hãy nhập lại");
            }

        } while (true);


        // B3: case 2 : dùng if else xét hai điều kiện , hiển thị thống kê
        // B4: case 3 : dùng if else xét thưởng cho nhân viên , hiển thị tổng số tiền thưởng cho nhân viên
        // B5 : case 4 : Thoát chương trình bằng System.exit(0)

    }
}

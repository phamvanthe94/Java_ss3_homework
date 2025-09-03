package ra.ex;

import java.util.Scanner;

public class ex02 {
    public static void main(String[] args) {
        //T* Phân tích 
        // 1.In menu
        // - Lặp đi lặp lại nhiều lần đến khi thoát:
        //      + Sử dụng vòng lặp với số lần chưa biết (while hoặc do...while)
        //      + Phải hiển thị Menu ít nhất 1 lần --> do.. while
        // - Lựa chọn của bạn choice
        // - Duyệt choice để thực hiện chức năng --> switch -case
        // Student grade , Menu choice,
        //2.Chức năng 1 : Nhập các điểm sinh viên cho đến khi nhập -1
        // -Vòng lặp chưa biết trước số lần lặp --> do .. while
        // - Kiểm tra điểm 0-10 --> nhận 0-10 và -1 -->Câu lệnh điều kiện
        Scanner input = new Scanner(System.in);
        int cntStudent = 0;
        float sumMark = 0;
        float minMark = 10; // Gán giá trị lớn nhất có thể đạt
        float maxMark = 0; // Gán giá trị nhỏ nhất có thể đạt
        do {
            System.out.println("=============MENU NHẬP ĐIỂM===============");
            System.out.println("1.Nhập điểm học viên");
            System.out.println("2.Hiển thị thống kê");
            System.out.println("3.Thoát");
            System.out.print("Lựa chọn của bạn");
            int choice = input.nextInt();
            switch (choice) {
                case 1:
                    do {
                        System.out.println("Nhập điểm sinh viên");
                        float mark = Float.parseFloat(input.next());
                        if (mark == -1) {
                            break;

                        } else if (mark >= 0 && mark <= 10) {
                            if (mark < 5) {
                                System.out.println("Xếp loại yếu");
                            } else if (mark < 7) {
                                System.out.println("Xếp loại trung bình");

                            } else if (mark < 8) {
                                System.out.println("Xếp loại Khá");

                            } else if (mark < 9) {
                                System.out.println("Xếp loại giỏi");
                            } else {
                                System.out.println("Xếp loại xuất sắc");
                            }
                            cntStudent++;
                            sumMark += mark;

                            if (minMark > mark) {
                                  minMark = mark;
                            }
                            if (maxMark < mark) {
                                maxMark = mark;
                            }
                        } else {
                            System.out.println("Điểm sinh viên có giá trị từ 0-10 , hãy nhập lại");
                        }
                    } while (true);
                    break;
                case 2:
                    if (cntStudent == 0) {
                        System.out.println("Chưa có dữ liệu");
                    } else {
                        System.out.printf("Tổng sinh viên : %d - Tổng điểm: %.1f - Điểm cao nhất: %.1f - Điểm thấp nhất:%.1f -Điểm trung bình :%.1f\n",
                                cntStudent, sumMark, maxMark,
                                minMark, sumMark / cntStudent);
                    }
                    break;
                case 3:
                    System.exit(0); // Thoát khỏi chương trình
                default:
                    System.out.println("Vui lòng chọn 1-3");
            }
        } while (true);
    }
}

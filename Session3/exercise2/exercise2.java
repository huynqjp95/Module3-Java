package Session3.exercise2;

import java.util.Scanner;

public class exercise2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int select = 0;
        boolean isDatatype = true;
        double score;
        int count = 0;
        double avgScore = 0;
        double sumScore = 0;
        double maxScore = 0;
        double minScore = 10;
        do {
            System.out.println("===== MENU =====");
            System.out.println("1. Nhập điểm học viên");
            System.out.println("2. Hiển thị thống kê");
            System.out.println("3. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            if (!isDatatype) {
                System.err.print("Bạn nhập chưa đúng. Nhập lại ");
                isDatatype = true;
            }
            if (sc.hasNextInt()){
                select = sc.nextInt();
                switch (select) {
                    case 1 :
                        boolean isScore = true;
                        System.out.println("--- Nhập điểm học viên ( nhập -1 để dừng) ---");
                        do {
                            System.out.print("Nhập điểm: ");
                            if (!isScore){
                                System.err.print("Điểm không hợp lệ nhập lại");
                                isScore = true;
                            }
                            score = sc.nextDouble();
                            if (score < 0 || score > 10) {
                                isScore = false;
                                continue;
                            } else {
                                count++;
                                maxScore = Math.max(maxScore, score);
                                minScore = Math.min(minScore,score);
                                sumScore += score;
                                avgScore = sumScore/count;
                                System.out.print("Học lực: ");
                                if (score < 5) {
                                    System.out.println("Yếu");
                                } else if (score < 7) {
                                    System.out.println("Trung bình");
                                } else if (score < 8) {
                                    System.out.println("Khá");
                                } else if (score < 9) {
                                    System.out.println("Gỏi");
                                } else {
                                    System.out.println("Xuất sắc");
                                }
                            }
                        } while (score != -1);
                        break;
                    case 2 :
                        System.out.println("--- KẾT QUẢ ---");
                        System.out.printf("Số học viên đã nhập: %d%n", count);
                        System.out.printf("Điểm trung bình: %.2f%n", avgScore);
                        System.out.printf("Điểm cao nhất: %.2f%n", maxScore);
                        System.out.printf("Điểm thấp nhất: %.2f%n", minScore);
                        break;
                    case 3 :
                        System.out.printf("Kết thuc chương trình.");
                }

            } else {
                isDatatype = false;
                continue;
            }

        } while (select != 3);
    }
}

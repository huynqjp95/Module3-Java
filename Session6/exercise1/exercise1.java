package Session6.exercise1;

import java.sql.Array;
import java.util.Arrays;
import java.util.Scanner;

public class exercise1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int select = 0;
        double[] arrScore = new double[100];
        int count = 0;

        // vong do while điều khiển lựa chọn
        do {
            // Hiển thị Menu
            System.out.println("=== Quản lý điểm sinh viên ===");
            System.out.println("1. Nhập danh sách điểm sinh viên");
            System.out.println("2. In danh sách điểm");
            System.out.println("3. Tính điểm trung bình của các sinh viên");
            System.out.println("4. Tìm điểm cao nhất và thấp nhất");
            System.out.println("5. Đếm số lượng sinh viên đạt và trượt");
            System.out.println("6. Sắp xếp điểm tăng dần");
            System.out.println("7. Thống kê số lượng sinh viên giỏi và xuất sắc");
            System.out.println("8. Thoát");
            System.out.print("Lựa chọn: ");

            // hướng người dùng nhập vào một số nguyên
            while (!sc.hasNextInt()) {
                System.out.println("Lựa chọn không phù hợp!!");
                System.out.print("Lựa chọn: ");
                sc.nextLine();
            }
            select = sc.nextInt();

            // các tính năng của chương trình
            switch (select) {
                case 1 :
                    System.out.println("--- Nhập danh sách điểm sinh viên ---");
                    System.out.println(" Nhập điểm (-1 để thoát)");
                    while (true) {
                        double score = sc.nextDouble();
                        // Nếu nhập -1 thì thoát
                        if (score == -1) {
                            System.out.println("Thoát nhập điểm");
                            break;
                        }
                        if (score < 0 || score > 10) {
                            System.err.println("Nhập điểm không đúng!");
                            continue;
                        }

                        // gán điểm vào arrScore
                        arrScore[count++] = score;
                    }
                    break;

                case 2 :
                    System.out.println("--- Danh sách điểm ---");
                    double[] newArr = Arrays.copyOf(arrScore,count);
                    System.out.println(Arrays.toString(newArr));
                    break;

                case 3 :
                    System.out.println("--- Diểm trung bình của các sinh viên ---");
                    System.out.printf("Điểm trung bình: %.2f%n",avgScore(arrScore,count));
                    break;

                case 4 :
                    System.out.println("--- Điểm cao nhất và thấp nhất ---");
                    System.out.println("Điểm cao nhất: "+maxScore(arrScore,count));
                    System.out.println("Điểm thấp nhất: "+minScore(arrScore,count));
                    break;

                case 5 :
                    System.out.println("--- Số lượng sinh viên đạt và trượt ---");
                    System.out.println("Pass: "+passScore(arrScore,count));
                    System.out.println("Fail: "+failScore(arrScore,count));
                    break;

                case 6 :
                    System.out.println("--- Sắp xếp theo điểm tăng dần ---");
                    System.out.println("Điểm tăng dần: "+Arrays.toString(bubbleSort(arrScore,count)));
                    break;

                case 7 :
                    System.out.println("--- Thống kê số lượng sinh viên giỏi và xuất sắc ---");
                    System.out.println("Sinh viên giỏi và xuất sắc: "+greatStudents(arrScore,count));
                    break;

                case 8 :
                    System.out.println("Thoát chương trình !");
                    break;

                default:
                    System.err.println("Lựa chọn không phù hợp!");
            }

        } while (select != 8);
    }

    public static double avgScore (double[] arr,int count) {
        double sum = 0;
        for (int i = 0; i < count ; i++) {
            sum += arr[i];
        }
        return sum/count;
    }

    public static double maxScore(double[] arr,int count){
        double max = arr[0];
        for (int i = 1; i <count ; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }
        }
        return max;
    }

    public static double minScore(double[] arr,int count){
        double min = arr[0];
        for (int i = 1; i <count ; i++) {
            if (min > arr[i]) {
                min = arr[i];
            }
        }
        return min;
    }

    public static int passScore (double[] arr,int count) {
        int pass = 0;
        for (int i = 0; i <count ; i++) {
            if (arr[i] >= 5) {
                pass++;
            }
        }
        return pass;
    }

    public static int failScore (double[] arr,int count) {
        int failNum = 0;
        for (int i = 0; i <count ; i++) {
            if (arr[i] < 5) {
                failNum++;
            }
        }
        return failNum;
    }

    public static int greatStudents (double[] arr,int count) {
        int greatNum = 0;
        for (int i = 0; i <count ; i++) {
            if (arr[i] >= 8) {
                greatNum++;
            }
        }
        return greatNum;
    }

    public static double[] bubbleSort (double[] arr, int count) {
        double[] newArr = Arrays.copyOf(arr,count);

        boolean needChange = true;
        for (int i = 0; i < count-1 && needChange; i++) {
            needChange = false;
            for (int j = 0; j < count-1-i; j++) {
                if (newArr[j]>newArr[j+1]) {
                    double temp = newArr[j];
                    newArr[j] = newArr[j+1];
                    newArr[j+1] = temp;
                    needChange = true;
                }
            }
        }
        return newArr;
    }

}

package StopWatch;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int size = 100000;
        int[] arr = new int[size];
        Random random = new Random();

        // Sinh mảng ngẫu nhiên gồm 100,000 số
        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(1000000);
        }

        // Tạo đối tượng StopWatch để bắt đầu đo
        StopWatch stopwatch = new StopWatch();
        stopwatch.start(); // Bấm giờ bắt đầu chạy thuật toán

        // Thuật toán sắp xếp chọn (Selection Sort)
        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            // Hoán đổi phần tử nhỏ nhất tìm được về đầu đoạn chưa sắp xếp
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }

        stopwatch.stop(); // Bấm giờ dừng lại

        // In kết quả thời gian thực thi ra màn hình
        System.out.println("Thoi gian thuc thi thuat toan Selection Sort cho 100,000 so la: " 
                            + stopwatch.getElapsedTime() + " miliseconds");
    }
}
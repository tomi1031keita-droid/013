import java.util.Scanner;

public class cvs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. 入力の読み込み
        int n = sc.nextInt(); // 商品の種類
        int m = sc.nextInt(); // お客さん

        int[] prices = new int[n]; // 商品価格の配列
        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }

        int total = 0; 

        for (int i = 0; i < m; i++) {
            int budget = sc.nextInt(); // お客さんの予算
            int maxBuy = 0; // 買える中で一番高いもの

            for (int j = 0; j < n; j++) {
                if (prices[j] <= budget && prices[j] > maxBuy) {
                    maxBuy = prices[j];
                } //予算以下かつ暫定1位より高いもの
            }
            total += maxBuy; //売り上げ
        }

        System.out.println(total);
        sc.close();
    }
}
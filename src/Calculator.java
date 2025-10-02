import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("電卓アプリへようこそ！");
        System.out.print("1つ目の数値を入力してください: ");
        double num1 = scanner.nextDouble();
        System.out.print("演算子を入力してください (+, -, *, / または たす, ひく, かける, わる): ");
        String operator = scanner.next(); // charからStringに変更
        System.out.print("2つ目の数値を入力してください: ");
        double num2 = scanner.nextDouble();
        double result = 0;
        boolean valid = true;
        switch (operator) {
            case "+":
            case "＋":
            case "たす":
                result = num1 + num2;
                break;
            case "-":
            case "－":
            case "ひく":
                result = num1 - num2;
                break;
            case "*":
            case "＊":
            case "かける":
                result = num1 * num2;
                break;
            case "/":
            case "／":
            case "わる":
                if (num2 != 0) {
                    result = num1 / num2;
                } else {
                    System.out.println("0で割ることはできません。");
                    valid = false;
                }
                break;
            default:
                System.out.println("無効な演算子です。");
                valid = false;
        }
        if (valid) {
            System.out.println("計算結果: " + result);
        }
        scanner.close();
        // プログラム終了
    }
}
package buianhquoccuong;

import java.util.Scanner;

public class Bai3 {
	public static void main(String[] args) {
		System.out.println("nhập vào cạnh của hình lập phương: ");
		Scanner scanner = new Scanner(System.in);
		int canh = scanner.nextInt();
		double theTich = Math.pow(canh, 3);
		System.out.println("Thể tích của khối lập phương là: " + theTich);
		scanner.close();
	}

}

package buianhquoccuong;

import java.util.Scanner;

public class Bai2 {
	public static void main(String[] args) {
		System.out.println("Nhập vào chiều dài hình chữ nhật: ");
		Scanner scanner = new Scanner(System.in);
		int chieuDai = scanner.nextInt();

		System.out.println("Nhập vào chiều rộng hình chữ nhật: ");
		int chieuRong = scanner.nextInt();

		int chuVi = (chieuDai + chieuRong) * 2;
		int dienTich = (chieuDai * chieuRong);
		int canhMin = Math.min(chieuDai, chieuRong);

		System.out.println("Chu vi = " + chuVi);
		System.out.println("Diện tích = " + dienTich);
		System.out.println("Cạnh nhỏ nhất = " + canhMin);
		scanner.close();

	}
}

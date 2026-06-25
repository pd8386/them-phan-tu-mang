import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int n;
		System.out.print("Nhap kich thuoc mang: ");
		n = sc.nextInt();
		int[] a = new int[n + 1];
		System.out.println("Nhap vao mang: ");
		for (int i = 0; i < n; i++) {
			System.out.print("a[" + i + "] = ");
			a[i] = sc.nextInt();
		}

		System.out.print("Nhap vi tri muon them bat dau tu 0: ");
		int vitri = sc.nextInt();

		System.out.print("Nhap phan tu muon them: ");
		int them = sc.nextInt();

		System.out.println("\nMang vua nhap: ");
		for (int i = 0; i < n; i++) {
			System.out.println("a[" + i + "] = " + a[i] + " ");
		}

		if (vitri < 0 || vitri > n) {
			System.out.print("Vi tri khong phu hop!");
			return;
		} else {
			for (int i = n; i > vitri; i--) {
				a[i] = a[i - 1];
			}
			a[vitri] = them;
			n++;

			System.out.println("\nMang sau khi them: ");
			for (int i = 0; i < n; i++) {
				System.out.println("a[" + i + "] = " + a[i] + " ");
			}
		}
	}
}

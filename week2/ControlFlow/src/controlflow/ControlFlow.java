/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package controlflow;

/**
 *
 * @author VIP
 */
public class ControlFlow {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        double gpa = 4.0;
        if (gpa < 0.0 || gpa > 10.0){
            System.out.println("Diem khong hop le");
        }
        // gpa >= 9.0 xuat sac
        else if (gpa >= 9.0){
            System.out.println("Xuat sac");
        }
        // gpa 8 -> 9.0 gioi
        else if (gpa >= 8.0){
            System.out.println("Gioi");
        }
        // gpa 6.5 -> 8 kha
        else if (gpa >= 6.5){
            System.out.print("Kha");
        }
        // gpa 5.0 -> 6.5 trung binh
        else if (gpa >= 5.0){
            System.out.println("Trung binh");
        }
        // con lai la yeu
        else {
            System.out.println("Yeu");
        //---------------menu---------------
        // bai xep loai hoc luc
        // in bang cuu chuong
        // tinh tong so nguyen duong
        int choice = 1;
        switch (choice){
            case 1:
                System.out.println("ban da chon chuong trinh xep hoc luc");
                break;
            case 2:
                System.out.println("ban da chon bang cuu chuong");
                break;
            case 3:
                System.out.println("ban da chon tinh so nguyen duong");
                break;
            case 0:
                System.out.println("chuong trinh den day la het");
            default:
                System.out.println("nhap sai roi");
        }
        }
        int dgpa = 6;
        switch (dgpa){
            case 10, 9 -> System.out.println("Xuat sac");
            case 8 -> System.out.println("Gioi");
            case 7 -> System.out.println("Kha");
            case 6, 5 -> System.out.println("Trung binh");
            case 4, 3, 2, 1, 0 -> System.out.println("Yeu");
            default -> System.out.println("Diem khong hop le");
        }
        // viet bang cuu chuong
        for (int i = 1; i < 10; i++){
            System.out.printf("bang cuu chuong %d", i);
            for (int j = 1; j<10; j++){
                System.out.printf("%d x %d = %d \n", i, j, i*j);
            }
        }
        // tinh tong so nguyen duong 100
        int i = 0;
        int tong = 0;
        while (i<100){
            tong = tong + i;
            i++;
        }
        System.out.printf("%d", tong);
        // tinh tong so chan cua 100 so dau
        int j = 0;
        int tongj = 0;
        while (true){
            if(j%2==0){
                tongj = tongj + j;
            }
            j++;
            if(j > 100){
                break;
            }
        }
        System.out.printf("%d", tongj);
        // tinh tong so le cua 100 so dau va dung continue
        int k = 0;
        int tongk = 0;
        while (true){
            k++;
            if (k >= 100){
                break;
                }
            if (k % 2 == 0){
                continue;
            }
            tongk = tongk + k;
        }
        System.out.printf("%d \n", tongk);
    }
}

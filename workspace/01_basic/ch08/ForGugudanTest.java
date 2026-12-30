package ch08;

import java.util.Scanner;

//입력받은 숫자로 구구단을 출력
public class ForGugudanTest {
    public static void main(String[] args) {
        /*
        Scanner sc = new Scanner(System.in);
        System.out.print("정수를 입력해 주세요: ");
        int num = sc.nextInt();
         */

        int dan = Integer.parseInt(args[0]);
        for(int i=1; i<=9; i++){
            System.out.printf("%d * %d = %d\n",dan, i, dan*i);
        }
    }
}

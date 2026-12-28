package ch05;

public class TypeCastingTest {
    public static void main(String[] args) {
        int a = 2100000000;
//        double b = (double)a; //a를 double로 변환 하기 때문에 명시적 형변환을 할 필요가 없다.
        double b = a; // 자동 형변환(a가  double로 변환)
        System.out.println(a + " -> " + b);

        double pi = 3.14;
//        int p = pi; 명시적 형변환이 필요하다. (double -> int)
        int p = (int)pi;

        System.out.println(pi + " -> " + p);


    }
}

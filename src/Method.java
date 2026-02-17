 class Method {
    void f1(int a , int b) {
        System.out.println("num1" +a+ "num2" +b);

    }
    void f1(int c , String d) {
        System.out.println("num3" +c+ "name" +d);
    }
    void f1(int f) {
        System.out.println("num4" +f);
    }
    public static void main(String[]args) {
        Method m1 = new Method();
        m1.f1(2,3);
        m1.f1(4, "Saniya");
        m1.f1(89);
    }
}

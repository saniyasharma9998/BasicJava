 class NoArgument {
    int i;
    int j ;
    NoArgument() {
        i = 20;
        j = 30;
    }
    void f1() {
        System.out.println(i+" "+j);

    }
    public static void main(String[]args) {
        NoArgument n1 = new NoArgument() ;
        n1.f1();
    }

}


public class Main {
    public static void main(String[] args) {
        int zbroj = 0;
        for (int i = 99; i <= 201; i++) {
            if (i % 2 == 0) {
                zbroj = zbroj + i;
            }
        }
        System.out.println("zbroj; " + zbroj);
        
       long umnozak =1;
       for (int c = 45; c <55 ; c++){
           umnozak=umnozak *c;
       }
       System.out.println("umnozak: " + umnozak);
    }
}
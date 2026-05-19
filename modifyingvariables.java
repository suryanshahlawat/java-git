public class modifyingvariables {
    public static void main(String[] args) {
        int x = 20;
        System.out.println(x);
        System.out.println(x*5);
        x += 5;//x = x+5;
        System.out.println(x);
        int a = 8; 
        
        int b = 6;
        a = b;// value of b overwrite value of a which is 5
        System.out.println(a);
        System.out.println(b);
        System.out.println(a*-5);//cam print both negative and positive value 
        }
    
}

public class characterdatatype {
    public static void main(String[] args) {
        char ch = 'a';
        System.out.println(ch);
        int x = ch;//implicit type casting
        System.out.println(x);//give ascii value 
        char d = 'A';
        int py = (int)d;//explicit type casting
        System.out.println(py);//give ascii value 
        char e = 'X';
        System.out.println(e);//gives character
        System.out.println(e+0);//give ascii value 
        System.out.println(e*1);//give ascii value 
    }
    
}

public class type {
    public static void main(String[] args) {
        int b = 256;   
        byte k =(byte) b;
        System.out.println(k);

        float a = 7.6f;
        int e = (int) a; //casting
        System.out.println(e);

        byte x = 10;
        byte y = 30;
        int z = (byte) x * y; //type casting
        System.out.println(z);

        byte q = 20;
        byte w = 30;
        int r =  q * w; //type promotion
        System.out.println(r);
        
    }

}

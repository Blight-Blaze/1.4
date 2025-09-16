public class Count {
    public static void main (String [] args) {
        int y=0;
        int z=0;
        for (int x=0; x<=100; x++){
            y = x + y;
            System.out.print(x);
            z = x%2;
            if (z==0){
                System.out.println("   Even");
            }else{
                System.out.println("   Odd");
            }     
        }
        System.out.print(y);
    }
}
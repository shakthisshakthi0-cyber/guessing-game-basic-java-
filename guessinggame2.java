public class guessinggame2 {
    public static void main (String[] args)
    throws java.io.IOException {
        char ch,answer = 'c';
        System.out.println("guess the alphabets from a to z:");
        System.out.println("can u guess it");
        ch = (char) System.in.read();
        if (ch==answer)
            System.out.println("right");
               else System.out.println("wrong");
        
    }
    
}

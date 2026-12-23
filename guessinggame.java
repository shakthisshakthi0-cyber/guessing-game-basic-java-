public class guessinggame {
    public static  void main (String[] args)
    throws java.io.IOException{

        char ch,answer='k';
        System.out.println("guess any alphabet from a to z:");
        System.out.println("can u guess it:");
        ch = (char) System.in.read();
        if (ch==answer)
            System.out.println("right");

    }
    

    
}

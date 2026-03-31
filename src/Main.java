public class LoopsProject {
    public static void main(String[] args) {

        // table of 5 using for loop
        System.out.println("Multiplication table of 5 using a for loop");
        for(int i = 1; i <= 10;){
            System.out.println("5 x " + i + " = " + 5*i);
        }

        System.out.println();

        // table of 6 using while loop
        System.out.println("Multiplication table of 6 using a while loop");
        int j = 1;
        while(j <= 10){
            System.out.println("6 x " + j + " = " + (6 * j));
            j = j + 1; // increment
        }

        System.out.println();

        // table of 7 using do while loop
        System.out.println("Multiplication table of 7 using a do while loop");
        int k = 1;
        do{
            System.out.println("7 x " + k + " = " + (7*k));
            k++;
        }while(k <= 10);

        // done :)
    }
}

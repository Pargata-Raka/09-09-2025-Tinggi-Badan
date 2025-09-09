import java.util.Scanner;

public class tinggi {
    public static void main(String[] args) {
        Scanner hotdog = new Scanner(System.in);
        System.out.println("Input Tinggi: ");
        int height = hotdog.nextInt();

        System.out.println("Tinggi : " + height + "cm");
        if(height >= 170) {
            System.out.println("Tinggi");
        }
        else if (height >= 150){
            System.out.println("Sedang");
        }
        else {
            System.out.println("Pendek");
        }
                hotdog.close();

    }
}


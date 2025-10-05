import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        System.out.printf("inserire la lunghezza della chiave");

        int num= sc.nextInt();

        int[] chiave= new int[num];

        for(int i=0;i<num;i++){
            System.out.println("inseire la cifra numero:"+(i+1)+" della chiave");
            int numChiave=sc.nextInt();
            chiave[i]=numChiave;


        }
        sc.nextLine();
        System.out.println("iserisci la striga da criptare");
        String msg=sc.nextLine();
        char[] lettere= msg.toCharArray();
        char[] lettereDecriptate=new char[lettere.length];
        for(int i=0;i<lettere.length;i++){
            lettera lettera = new lettera(lettere[i],chiave[i%chiave.length]);
            System.out.print(lettera.criptazione());
            lettereDecriptate[i]=lettera.criptazione();

        }
        System.out.println("\nil messagio originale decriptato");

        for(int i=0;i<lettere.length;i++){
            lettera lettera = new lettera(lettereDecriptate[i],chiave[i%chiave.length]);
            System.out.print(lettera.decriptazione());

        }

    }
}
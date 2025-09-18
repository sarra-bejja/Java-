import java.util.Scanner;

public class zooManagement {


    public  static void main(String args[]) {
        int nbrCages=20;
        String zooName="my zoo";
        System.out.println(zooName+" comporte "+nbrCages+" cages");



        Scanner sc = new Scanner(System.in);
        do{
        System.out.println("Enter your zoo's name:");
        zooName=sc.nextLine();}while(zooName.isEmpty());

        do{
        System.out.println("Enter your zoo's cage:");
        nbrCages=sc.nextInt();}while(nbrCages<0);




        System.out.println(zooName+" comporte "+nbrCages+" cages");


       sc.close();

    }
}

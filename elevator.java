import java.util.*;
public class elevator {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
       int weight=0;
       int floor=1;
       int isrunning=0;
       int choicenum=0;
        do{
             isrunning=1;
            System.out.println("running status"+isrunning);
            System.out.println("please enter your new weight");
            System.out.println("initial weight is 0");
            weight= sc.nextInt();
            if(weight>450){
                System.out.println("overweight");
                break;
            }
            else{
                System.out.println("valid weight");

            }
            System.out.println("current floor is 1");
            System.out.println("please enter floor");
            floor= sc.nextInt();
            if(floor>10){
                System.out.println("error");
                break;
            }
            else if( floor<1){
                System.out.println("error");
                break;
            }
            else{
                System.out.println("valid floor");

            }
            for(int i=0; i<=floor; i++){
                System.out.println(i);
            }
            System.out.println("hope you had a good ride choose 1 to continue ride and 2 to exit");
            int choice= sc.nextInt();
            choicenum=1;
            switch(choice){
                case 1:
                    System.out.println("lets continue please enter values again");
                    break;
                case 2:
                    System.out.println("exit");
                    choicenum=0;
                    break;
                default:
                    System.out.println("error, please try again");
            }


        }while( choicenum==1 && floor>=1 && floor<=10 && weight<=450);
        isrunning=0;
        System.out.println("your ride has ended");


    }
}

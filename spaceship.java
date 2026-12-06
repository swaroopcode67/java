import java.util.*;
public class spaceship{
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        int fuel= 100;
        int oxygen= 50;
        int engine= 20;
        boolean shields= false;
        boolean launch= false;
        boolean blast= false;
        do{
            System.out.println("what do you want to change; 1 for fuel, 2 oxygen, 3 engine, 4 shields, 5 launch control");
            int choice= sc.nextInt();
            switch(choice){
                case 1:
                    fuel+= 25;
                    oxygen-=10;
                    System.out.println("oxygen:"+oxygen);
                    System.out.println("fuel:"+fuel);
                    if(engine>100){
                        System.out.println("boom!");
                        blast= true;
                    }
                    if(oxygen>100 || fuel>100){
                        System.out.println("error");
                    }
                    break;
                case 2:
                    oxygen+=25;
                    engine+= 15;
                    System.out.println("oxygen:"+oxygen);
                    System.out.println("engine:"+engine);
                    if(engine>100){
                        System.out.println("boom");
                        blast= true;
                    }
                    if(oxygen>100 || fuel>100){
                        System.out.println("error");
                    }
                    break;
                case 3:
                    engine-= 30;
                    fuel-=15;
                    System.out.println("engine:"+engine);
                    System.out.println("fuel:"+fuel);
                    if(engine<20){
                        System.out.println("engine too cold, error");
                    }
                    if(engine>100){
                        System.out.println("boom");
                        blast= true;
                    }
                    if(oxygen>100 || fuel>100){
                        System.out.println("error");
                    }
                    break;
                case 4:
                    shields= true;
                    System.out.println("shield status"+shields);
                    if(engine>100){
                        System.out.println("boom");
                        blast= true;
                    }
                    if(oxygen>100 || fuel>100){
                        System.out.println("error");
                    }
                    break;
                case 5:
                   if(fuel >= 80 && oxygen >= 80 && engine <= 50 &&  shields == true ){
                       launch=true;
                       System.out.println("liftoff");
                   }
                   else{
                       System.out.println("check status");
                   }

                    if(engine>100){
                        System.out.println("boom");
                        blast= true;
                    }
                    if(oxygen>100 || fuel>100){
                        System.out.println("error");
                    }
                    break;
                default:
                    System.out.println("function unknown, please try again");


            }

        }while(launch!= true && blast != true);
    }
}
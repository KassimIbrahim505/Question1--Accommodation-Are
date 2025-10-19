import java.sql.SQLOutput;
import java.util.Scanner;

//====== Parent Class =====//
class AccomodationArea{
    protected String areaName;
    protected int occupants;
    protected boolean[] lights = new boolean[3]; //three lights

    public AccomodationArea(String name){
        this.areaName = name;
        this.occupants = 0;
        for(int i = 0; i < 3; i++){
            lights[i] = false;
        }
    }

    public void addOccupants(int n){
       if(n > 0){
           occupants += n;
           System.out.println(n +"occupants added to "+ areaName+ ".");
       }
       else{
           System.out.println("INVALID NUMBER OF OCCUPANTS!");
       }
    }

    public void removeOccupants(int n){
       if(n > 0 && n <= occupants){
           occupants -= n;
           System.out.println(n +"occupants removed from "+ areaName+ ".");
       }
       else{
           System.out.println("INVALID INPUT! Occupants cannot go below zero.");
       }
    }

    public void switchOnLight(int num){
       if(num >= 1 && num <= 3){
           lights[num - 1] = true;
           System.out.println("Light "+num+"switched ON in "+ areaName+".");
       }
       else{
           System.out.println("INVALID LIGHT NUMBER! Choose between 1 and 3.");

       }
    }

    public void switchOffLight(int num){
        if(num >= 1 && num <= 3){
            lights[num - 1] = false;
            System.out.println("Light "+num+"switched OFF in "+ areaName+".");
        }
        else{
            System.out.println("INVALID LIGHT NUMBER! Choose between 1 and 3.");

        }
    }

    public void reportStatus(){
        System.out.println("\n--- STATUS REPORT----");
        System.out.println("Area Name: "+ areaName);
        System.out.println("Occupants: "+ occupants);
        for(int i = 0; i < lights.length; i++ ){
            System.out.println("light" + (i+1)+": "+(lights[i] ? "ON" : "OFF"));
        }
        System.out.println("************************\n");
    }
}

//=======Child Classes===============//
class GymArea extends AccomodationArea{
    public GymArea(){
        super("Gym Area");
    }
}

class SwimmingArea extends AccomodationArea{
    public SwimmingArea(){
        super("Swimming Area");
    }
}

// ========= Main Class =============//
public class accomodationAreas {
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        GymArea gym  = new GymArea();
        SwimmingArea pool = new SwimmingArea();
        AccomodationArea activeArea = gym; //default active Area

        char choice;
        do{
            System.out.println("\n========MAIN MENU=========");
            System.out.println("S - Select active area (G = Gym, P = Swimming)");
            System.out.println("W - Add occupants");
            System.out.println("x - Remove occupants");
            System.out.println("Y - Switch ON light");
            System.out.println("z - Switch OFF light");
            System.out.println("R - Report Status");
            System.out.println("Q - Quit program");
            System.out.println("Enter option: ");
            choice = input.next().toUpperCase().charAt(0);

            switch(choice){
                case 'S':
                    System.out.print("Enter area (G = Gym, P = Swimming): ");
                    char areaChoice = input.next().toUpperCase().charAt(0);
                    if(areaChoice == 'G'){
                        activeArea = gym;
                        System.out.println("Active area set to Gym.");
                    }
                    else{
                        System.out.println("INVALID AREA CHOICE!");
                    }
                    break;

                case 'W':
                    System.out.print("Enter number of occupants to add: ");
                    if(input.hasNextInt()){
                        int n = input.nextInt();
                        activeArea.addOccupants(n);
                    }
                    else{
                        System.out.println("INVALID INPUT! Please enter an interger.");
                        input.next(); //clear Invalid input
                    }
                    break;

                case 'X':
                    System.out.print("Enter number of occupants to remove: ");
                    if(input.hasNextInt()){
                        int n = input.nextInt();
                        activeArea.removeOccupants(n);
                    }
                    else{
                        System.out.println("INVALID INPUT! Please enter an interger.");
                        input.next(); //clear Invalid input
                    }
                    break;
                case 'Y':
                    System.out.print("Enter light number (1-3) to switch ON: ");
                    if(input.hasNextInt()){
                        int num = input.nextInt();
                        activeArea.switchOnLight(num);
                    }
                    else{
                        System.out.println("INVALID INPUT! Must be an integer between 1 and 3.");
                        input.next(); //clear Invalid input
                    }
                    break;
                case 'Z':
                    System.out.print("Enter light number (1-3) to switch OFF: ");
                    if(input.hasNextInt()){
                        int num = input.nextInt();
                        activeArea.switchOffLight(num);
                    }
                    else{
                        System.out.println("INVALID INPUT! Must be an integer between 1 and 3.");
                        input.next(); //clear Invalid input
                    }
                    break;
                case 'R':
                    activeArea.reportStatus();
                    break;
                case 'Q':
                    System.out.println("Program terminated successfully. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option! please choose again.");
            }
        }
        while (choice != 'q');

        input.close();

    }
}

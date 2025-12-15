import java.util.*;
public class ORS {
    public static void main(String args[])
    {
        String lgid,p_name="",t_name="",from="",to="",t_class="",pw="",p_gen="",date="";
        int t_no=0,p_age=0,pnr=0,pnrr=0,taskno,flag=0;
        Scanner sc=new Scanner (System.in);
        System.out.println("!! WELCOME TO THE ONLINE RAILWAY RESERVATION SYSTEM !!");
        System.out.println("       !! LOGIN PAGE !!    ");
        System.out.print("Please Enter Your Login ID : ");
        lgid=sc.next();
        System.out.print("Please Enter Your Login Password : ");
        pw=sc.next();
        for(int i=0;i<=flag+1;i++)
        {
            System.out.println("Please Enter The Task No. Which You Like To Perform : ");
            System.out.println("Press 1 For Booking Ticket ");
            System.out.println("Press 2 For cancellation of Ticket ");
            System.out.println("Press 3 For Closing The Window ");
            System.out.print("Press The Task no : ");
            taskno=sc.nextInt();
            switch(taskno) {
                case 1:
                    System.out.println("You Have Chosen Request For Booking Ticket : ");
                    sc.nextLine();
                    System.out.print("Please Enter The Passenger name : ");
                    p_name = sc.nextLine();
                    System.out.print("Please Enter The Passenger age : ");
                    p_age = sc.nextInt();
                    System.out.print("Please Enter Gender Of The Passenger (Male,Female,Other) : ");
                    p_gen = sc.next();
                    System.out.print("Please Enter The Date of Journey (DD/MM/YYYY) : ");
                    date = sc.next();
                    System.out.print("Please Enter The Boarding Station : ");
                    from = sc.next();
                    System.out.print("Please Enter The Arrival Station : ");
                    to = sc.next();
                    sc.nextLine();
                    System.out.print("Please Enter The Train name : ");
                    t_name = sc.nextLine();
                    System.out.print("Please Enter The Train number : ");
                    t_no = sc.nextInt();
                    System.out.print("Please Enter The Type of Coach (Class : AC,SLEEPER,GENERAL) : ");
                    t_class = sc.next();
                    System.out.println(" !! CONGRATULATIONS YOUR TICKET HAS BEEN BOOKED ENJOY YOUR JOURNEY !!");
                    pnrr=11110+i;
                    System.out.println("Your PNR Number is  : "+pnrr);
                    flag++;
                    continue;
                case 2:
                    System.out.println("You Have Chosen Request For cancellation of Ticket  ");
                    System.out.print("Please Enter The PNR number : ");
                    pnr = sc.nextInt();
                    if (flag==0)
                    {
                        System.out.println("please book the ticket first  ");
                    }
                    else{
                        if(pnr==pnrr){
                            System.out.println("your information according to Pnr : ");
                            System.out.println("passenger name : "+p_name);
                            System.out.println("passenger age : "+p_age);
                            System.out.println("passenger gender : "+p_gen);
                            System.out.println("Date of Journey : "+date);
                            System.out.println("Train name : "+t_name);
                            System.out.println("Train number : "+t_no);
                            System.out.println("class : "+t_class);
                            System.out.println("Boarding Station: "+from+" Arrival Station = "+to);
                            System.out.println("!! YOUR TICKET HAS BEEN CANCELLED !! ");
                        }
                        else{
                            System.out.println("!! PLEASE ENTER CURRENT PNR !!");
                        }
                    }
                    continue;
                case 3:
                    System.out.print("You Have Chosen Request For Closing The Window  ");
                    System.exit(0);
                    break;
                default:
                    System.out.print("You Have Chosen None Of The Above Option  ");
                    System.exit(0);
                    break;
            }
        }
        System.out.print("                !! THANKYOU !!  ");
    }
}

import java.util.Scanner;
class Main{
    public static void main(String[] args) {
        Scanner doc = new Scanner(System.in);
        System.out.println("========================================================");
        System.out.println("                    CAMPUSTRACK");
        System.out.println("========================================================");
        System.out.println("       Student Academic Management System");
        System.out.println("--------------------------------------------------------");

        System.out.println("Enter Student ID: ");
        String studentId = doc.next();

        System.out.println("Enter Student Name: ");
        String studentName = doc.nextLine();
        doc.nextLine();

        int studentage=0;
        while(studentage<15||studentage>35) {
        System.out.println("Enter Student Age: ");
        studentage = doc.nextInt(); 

        if(studentage<15||studentage>35) {
            System.err.println("Invalid age. Enter a value between 15 and 35.");
            System.out.println();
        }else{
            System.out.println("Age Accepted.");
        }
        }
        System.out.println("Enter email: ");
        String studentemail = doc.next();

        System.out.println("Select course:");
        System.out.println("1. BCA");
        System.out.println("2. B.Sc Computer Science");
        System.out.println("3. B.E/B.Tech");
        System.out.println("4. MCA");
        System.out.println("5. Other");

        int choice=-1;
        while(choice<1||choice>5) {
            System.out.println("Enter course choice: ");
            choice=doc.nextInt();
            if(choice<1||choice>5){
                System.out.println("Invalid course choice. Select a value from 1 to 5.");
                System.out.println();
            }
        }
        String courseselected="";
        int coursefees=0;
        switch(choice){ 
            case 1: 
               courseselected="BCA";
               coursefees=35000;
                break;
            case 2: 
                courseselected="B.Sc Computer Science";
                coursefees=30000;
                break;
            case 3: 
                courseselected="B.E/B.Tech";
                coursefees=50000;
                break;
            case 4: 
                courseselected="MCA";
                coursefees=45000;
                break;
            case 5: 
                courseselected="Other";
                coursefees=25000;
                break;
        }
        doc.nextLine();

        int semester=0;
        while(semester<1||semester>8){
        System.out.println("Enter Semester (1-8): ");
        semester=doc.nextInt();
        if(semester<1||semester>8) {
            System.out.println("Invalid semester. Enter a value between 1 and 8.");
            System.out.println();
        }
        }

        System.out.println("Enter career goal: ");
        String careergoal=doc.nextLine();


        
        
        

        

        




    }
}
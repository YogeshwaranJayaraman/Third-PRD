import java.util.Scanner;
class Main{
    public static void main(String[] args) {
        Scanner doc = new Scanner(System.in);
        System.out.println("========================================================");
        System.out.println("                    CAMPUSTRACK");
        System.out.println("========================================================");
        System.out.println("       Student Academic Management System");
        System.out.println("--------------------------------------------------------");
    int doAnother=0;
    do{ 
        System.out.println("Enter Student ID: ");
        String studentId = doc.next();
        doc.nextLine();

        System.out.println("Enter Student Name: ");
        String studentName = doc.nextLine();
        
        boolean invalidAge=false;
        int studentage=0;
        while(studentage<15||studentage>35) {
        System.out.println("Enter Student Age: ");
        studentage = doc.nextInt(); 
        if(studentage<15||studentage>35) {
            System.err.println("Invalid age. Enter a value between 15 and 35.");
            System.out.println();
            invalidAge=true;
        }
        }
        if(invalidAge) {
        System.out.println("Age Accepted.");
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
               System.out.println("Coures selected: BCA"); 
               courseselected="BCA";
               coursefees=35000;
                break;
            case 2: 
                System.out.println("B.Sc Computer Science");
                courseselected="B.Sc Computer Science";
                coursefees=30000;
                break;
            case 3: 
                System.out.println("B.E/B.Tech");
                courseselected="B.E/B.Tech";
                coursefees=50000;
                break;
            case 4: 
                System.out.println("MCA");
                courseselected="MCA";
                coursefees=45000;
                break;
            case 5: 
                System.out.println("Other");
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
        doc.nextLine();
        System.out.println("Enter career goal: ");
        String careergoal=doc.nextLine();
       
        boolean invalidJavaMark=false;
        int javaMark=-1;
        while(javaMark<0||javaMark>100){
            System.out.println("Enter Java marks: ");
            javaMark=doc.nextInt();
            if(javaMark<0||javaMark>100){
                System.out.println("Invalid mark. Enter a value between 0 and 100.");
                System.out.println();
                invalidJavaMark=true;
            }
        }
        if(invalidJavaMark=true) {
        System.out.println("Java marks accepted.");
        }

        boolean invalidSQLMark=false;
        int sqlMark=-1;
        while(sqlMark<0||sqlMark>100){
            System.out.println("Enter SQL marks: ");
            sqlMark=doc.nextInt();
            if(sqlMark<0||sqlMark>100){
                System.out.println("Invalid mark. Enter a value between 0 and 100.");
                System.out.println();
                invalidSQLMark=true;
            }
        }
        if(invalidSQLMark=true) {
        System.out.println("SQL marks accepted.");
        }

        boolean invalidWebTechnologyMark=false;
        int webtechnologyMark=-1;
        while(webtechnologyMark<0||webtechnologyMark>100){
            System.out.println("Enter Web Technology marks: ");
            webtechnologyMark=doc.nextInt();
            if(webtechnologyMark<0||webtechnologyMark>100){
                System.out.println("Invalid mark. Enter a value between 0 and 100.");
                System.out.println();
                invalidWebTechnologyMark=true;
            }
        }
        if(invalidWebTechnologyMark=true) {
        System.out.println("Webtechnology marks accepted.");
        }

        boolean invalidApitudeMark=false;
        int aptitudeMark=-1;
        while(aptitudeMark<0||aptitudeMark>100){
            System.out.println("Enter Aptitude marks: ");
            aptitudeMark=doc.nextInt();
            if(aptitudeMark<0||aptitudeMark>100){
                System.out.println("Invalid mark. Enter a value between 0 and 100.");
                System.out.println();
                invalidApitudeMark=true;
            }
        }
        if(invalidApitudeMark=true) {
        System.out.println("Apitude marks accepted.");
        }

        boolean invalidCommunicationMark=false;
        int communicationMark=-1;
        while(communicationMark<0||communicationMark>100){
            System.out.println("Enter communication marks: ");
            communicationMark=doc.nextInt();
            if(communicationMark<0||communicationMark>100){
                System.out.println("Invalid mark. Enter a value between 0 and 100.");
                System.out.println();
                invalidCommunicationMark=true;
            }
        }
        if(invalidCommunicationMark=true) {
        System.out.println("Communication marks accepted.");
        }

        int totalMark = javaMark + sqlMark + webtechnologyMark + aptitudeMark + communicationMark;
        
        double percentage=(double)totalMark/5;

        String academicResult="";
        if(javaMark>=35&&sqlMark>=35&&webtechnologyMark>=35&&aptitudeMark>=35&&communicationMark>=35){
            academicResult="PASSED";
        }else{
            academicResult="FAILED";
        }

        String grade="";
        if(academicResult.equals("FAILED")) {
            grade="F";
        } else if(percentage>=85) {
            grade="A+";
        } else if(percentage>=75&&percentage<=84.99) {
            grade="A";
        } else if(percentage>=65&&percentage<=74.99) {
            grade="B+";
        } else if(percentage>=50&&percentage<=64.99) {
            grade="C";
        } else if(percentage>=40&&percentage<=49.99) {
            grade="D";
        } 

        int classConducted=0;
        while(classConducted<1||classConducted>300){
            System.out.println("Enter total classes conducted: ");
            classConducted=doc.nextInt();
            if(classConducted<1||classConducted>300){
                System.out.println("Invalid class conducted. Enter a value between 1 and 300.");
                System.out.println();
            }
        }
        boolean invalid=false;
        int classattended=-1;
        while(classattended<0||classattended>classConducted){
            System.out.println("Enter classes attended: ");
            classattended=doc.nextInt();
            if(classattended<0||classattended>classConducted){
                System.out.println("Invalid attendance. Attended classes cannot execeed " + classConducted + ".");
                System.out.println(); 
                invalid=true;
            } 
        }
        if(invalid) {
        System.out.println("Attendance accepted.");
        }

        double attendancePercentage= (double)classattended/classConducted*100;
        
        String attendanceResult= (attendancePercentage>=75)? "REGULAR":"SHORTAGE";  
        
        int validAssignment=-1;
        while(validAssignment<0||validAssignment>10){
            System.out.println("How many assignment scores do you want to enter? ");
            validAssignment=doc.nextInt();
            if(validAssignment<0||validAssignment>10){
                System.out.println("Invalid assignment count. Enter a value between 0 and 10.");
                System.out.println();
            }
        }

        int assignmentTotalMark=0;
        int validAssignmentCount=0;
        for(int i=1;i<=validAssignment;i++) {
            System.out.println("Enter score for assignment " + (i) + " (0-10,-1 to finish): ");
            int assignmentMark=doc.nextInt();
            if(assignmentMark==-1) {
                System.out.println("Assignment entry completed early");
                break;
            } else if(assignmentMark<0||assignmentMark>10){
                System.out.println("Assignment "+i+" skipped: Score must be from 0 to 10.");
                continue;
            } else if (assignmentMark>=0 && assignmentMark<=10){
                System.out.println("Assignment score accepted.");
                assignmentTotalMark = assignmentTotalMark + assignmentMark;
                validAssignmentCount++;
            }
        }  
        double assignmentAverage;

        if (validAssignmentCount == 0) {
            assignmentAverage = 0;
        } else {
            assignmentAverage = (double) assignmentTotalMark / validAssignmentCount;
        }
        String assignmentResult=(validAssignmentCount>0&&assignmentAverage>=5)? "SATISFACTORY":"NEED IMPROVEMENT";
        
        //Scholarship Calculation
         int scholarshipPercentage=0;
         int scholarshipAmount=0;
         int finalPayableFee=0;
        if(academicResult.equals("PASSED")&&percentage>=85) {
            scholarshipPercentage=10;
            scholarshipAmount=(int)(coursefees*(scholarshipPercentage/100.0));
            finalPayableFee=coursefees-scholarshipAmount;
        } else if(academicResult.equals("PASSED")&&percentage>=75) {
            scholarshipPercentage=5;
            scholarshipAmount=(int)(coursefees*(scholarshipPercentage/100.0));
            finalPayableFee=coursefees-scholarshipAmount; 
        } else {
            scholarshipPercentage=0;
            scholarshipAmount=0;
            finalPayableFee=coursefees-scholarshipAmount;
        }
        System.out.println("Semester Amount: ₹"+finalPayableFee);
        //Fee Payment
        int amountpaid=-1;
        while(amountpaid<0||amountpaid>finalPayableFee){
            System.out.println("Enter Amount Paid: ");
            amountpaid=doc.nextInt();
            if(amountpaid<0||amountpaid>finalPayableFee){
                System.out.println("Invalid Amount. Enter a value between 0 and " + finalPayableFee + ".");
                System.out.println();
            }
        }
        int feeBalance=finalPayableFee-amountpaid;

        String feeresult=feeBalance==0?"PAID":"PENDING";

        //Final Semester Clearance
        boolean SemClearence=(academicResult.equals("PASSED"))&&attendancePercentage>=75&&(assignmentResult.equals("SATISFACTORY"))&&feeBalance==0;
        String finalResult=SemClearence?"CLEARED FOR NEXT SEMESTER":"ACTION REQUIRED";
        
        
        System.out.println("========================================================");
        System.out.println("                 STUDENT SEMESTER REPORT");
        System.out.println("========================================================");
        System.out.println("Student ID                 :"+studentId);
        System.out.println("Student Name               :"+studentName);
        System.out.println("Age                        :"+studentage);
        System.out.println("Email                      :"+studentemail);
        System.out.println("Course                     :"+courseselected);
        System.out.println("Semester                   :"+semester);
        System.out.println("Career Goal                :"+careergoal);
        System.out.println();
        System.out.println("---------------- ACADEMIC SUMMARY --------------------");
        System.out.println("Java Marks                 :"+javaMark);
        System.out.println("SQL Marks                  :"+sqlMark);
        System.out.println("Web Technology Marks       :"+webtechnologyMark);
        System.out.println("Aptitude Marks             :"+aptitudeMark);
        System.out.println("Communication Marks        :"+communicationMark);
        System.out.println("Total Marks                :"+totalMark+"/500");
        System.out.println("Percentage                 :"+String.format("%.2f",percentage)+"%");
        System.out.println("Academic Result            :"+academicResult);
        System.out.println("Grade                      :"+grade);
        System.out.println();
        System.out.println("---------------- ATTENDANCE SUMMARY ------------------");
        System.out.println("Classes Conducted          :"+classConducted);
        System.out.println("Classes Attended           :"+classattended);
        System.out.println("Attendance Percentage      :"+String.format("%.2f",attendancePercentage)+"%");
        System.out.println("Attendance Status          :"+attendanceResult);
        System.out.println();
        System.out.println("---------------- ASSIGNMENT SUMMARY ------------------");
        System.out.println("Valid Assignments          :"+validAssignmentCount);
        System.out.println("Assignment Total           :"+assignmentTotalMark);
        System.out.println("Assignment Average         :"+String.format("%.2f",assignmentAverage));
        System.out.println("Assignment Status          :"+assignmentResult);
        System.out.println();
        System.out.println("---------------- FEE SUMMARY -------------------------");
        System.out.println("Base Semester Fee          :₹"+String.format("%.2f",(double)coursefees));
        System.out.println("Scholarship Percentage     :"+scholarshipPercentage+"%");
        System.out.println("Scholarship Amount         :₹"+String.format("%.2f",(double)scholarshipAmount));
        System.out.println("Final Payable Fee          :₹"+String.format("%.2f",(double)finalPayableFee));
        System.out.println("Amount Paid                :₹"+String.format("%.2f",(double)amountpaid));
        System.out.println("Fee Balance                :₹"+String.format("%.2f",(double)feeBalance));
        System.out.println("Fee Status                 :"+feeresult);
        System.out.println();
        System.out.println("---------------- FINAL STATUS ------------------------");
        System.out.println("Semester Clearance         :"+finalResult);
        System.out.println();
        System.out.println("---------------- FAILED CONDITIONS -------------------");
        if(SemClearence==false) {
            System.out.println("Possible reasons include: ");
            if(javaMark<35) {
                System.out.println("- Java marks are below 35.");
            }
            if(sqlMark<35) {
                System.out.println("- SQL marks are below 35.");
            }
            if(webtechnologyMark<35) {
                System.out.println("- Web Technology marks are below 35.");
            }
            if(aptitudeMark<35) {
                System.out.println("- Aptitude marks are below 35.");
            }
            if(communicationMark<35) {
                System.out.println("- Communication marks are below 35.");
            }
            if(percentage<40) {
                System.out.println("- Overall Percentage is below 40%.");
            }
            if(attendancePercentage<75) {
                System.out.println("- Attendance is below 75%.");
            }
            if(assignmentAverage<5) {
                System.out.println("- Assignment Average is below 5.00.");
            }
            if(validAssignmentCount==0) {
                System.out.println("- No valid assignment score was entered");
            }
            if(feeBalance!=0) {
                System.out.println("- Semester fee is pending.");
            }
        }
        else {
            System.out.println("None");
        }
        System.out.println();

        System.out.println("---------------- RECOMMENDATIONS ---------------------");
        if(SemClearence==false) {
            if(javaMark<35||sqlMark<35||webtechnologyMark<35||aptitudeMark<35||communicationMark<35) {
                System.out.println("Revisit the failed subject and complete additional practice.");
            }
            if(percentage<40) {
                System.out.println("Improve overall academic performance.");
            }
            if(attendancePercentage<75) {
                System.out.println("Attend classes regularly and clear the attendance shortage.");
            }
            if(assignmentAverage<5) {
                System.out.println("Complete assignments consistently and maintain an average of at least 5.00.");
            } 
            if(feeBalance!=0) {
                System.out.println("Pay the pending semester fee before clearance.");
            }
        }
        else {
            System.out.println("Maintain the current performance in the next semester.");
        }
        System.out.println();
       
        System.out.println("========================================================");
      
        System.out.println("Do you want to process another student?");
        System.out.println("1. Yes");
        System.out.println("0. No");
        System.out.println("Enter choice: ");
        doAnother = doc.nextInt();
        while(doAnother != 0 && doAnother != 1) {
            System.out.println("Invalid choice. Please enter 1 or 0.");
            System.out.println("Enter choice: ");
            doAnother = doc.nextInt();
        }
        if(doAnother == 0){
            System.out.println("Thank you for using CampusTrack.");
        }
        else {
            System.out.println();
        }
    
    }while(doAnother==1);
    doc.close();

    }
}
package harbarm;
/*
This program will allow a single or joint tax filer to calculate their effective tax rate
 and see the amount of taxes they have to pay.

 Steps
 1) Ask user if they are filing as a single or joint
 2) Ask user their income
 3) Calculate tax on their income
 4) Calculate effective tax rate using income tax
 5) end program
 */

 //Step 1
import java.util.Scanner;
public class calculateTaxes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Please indicate whether you are filing your taxes as a single (s) or a joint (j)");
        String sOrj = input.next();
        char filer = sOrj.charAt(0);
        System.out.println("You have indicated that you are filing as a " + filer);

                /*  If I want to practice later, come back to this code and create a loop to make sure program user typed s or j
                + "." + " Is this correct?"
                String yOrn = input.next();
                if (yOrn = yes){
                    System.out.println(confirm)
                }
                System.out.println(
                */

        //Step 2
        System.out.println("Please input your estimated income.");
        String moneyMade = input.next();
        double income = Double.parseDouble(moneyMade);

        System.out.println(income);
        //Step 3 calculate tax

         /*
        Single
        if income is less than or equal to 11600 then tax% is 10
        if income is less than or equal to 47150 then txa% is 12
        if income is less than or equal to 100525 then tax% is 22
        Joint
         if income is less than or equal to 23200 then tax% is 10
        if income is less than or equal to 94300 then txa% is 12
        if income is less than or equal to 201050 then tax% is 22
        take income
        math idea
        make giant inequality to for values less than the #s in the chart and build up their mathematical equations like
        first 11.6k * 0.1 + second 20k - 11.6k * 0.12 + .... + (#k - income) * 0.37
       Single
      10% = income * .1
      12% = first 11600 * .1 + remainder * .12
      22% = first 11600 * .1 + second 35550 * .12 + remainder * .22
      Joint
       10% = income * .1
      12% = first 11600 * .1 + remainder * .12
      22% = first 11600 * .1 + second 35550 * .12 + remainder * .22
         */

        double tax = 0;
        //single calculating tax
        if (filer == 's') {
            if (income <= 11600) { //10%
                tax = income * 0.1;
            } //12%
            else if (income <= 47150) {
                tax = 11600 * 0.1 + (income - 11600) * 0.12;
            } //22%
            else if (income <= 100525) {
                tax = 11600 * 0.1 + (47150 - 11600) * 0.12 + (income - 47150) * 0.22;
            } //24%
            else if (income <= 191950) {
                tax = 11600 * 0.1 + (47150 - 11600) * 0.12 + (100525 - 47150) * 0.22 + (income - 100525) * 0.24;
            } //32%
            else if (income <= 243725) {
                tax = 11600 * 0.1 + (47150 - 11600) * 0.12 + (100525 - 47150) * 0.22 + (191950 - 100525) * 0.24 + (income - 191950) * 0.32;
            } //35%
            else if (income <= 609350) {
                tax = 11600 * 0.1 + (47150 - 11600) * 0.12 + (100525 - 47150) * 0.22 + (191950 - 100525) * 0.24 + (243725 - 191950) * 0.32 + (income - 243725) * 0.35;
            } //37%
            else if (income > 609350) {
                tax = 11600 * 0.1 + (47150 - 11600) * 0.12 + (100525 - 47150) * 0.22 + (191950 - 100525) * 0.24 + (243725 - 191950) * 0.32 + (609350 - 243725) * 0.35 + (income - 609350) * 0.37;
            }
        }
            //joint calculating tax
            else if (filer == 'j') {
                if (income <= 23200) { //10%
                    tax = income * 0.1;
                } //12%
                else if (income <= 94300) {
                    tax = 23200 * 0.1 + (income - 23200) * 0.12;
                } //22%
                else if (income <= 201050) {
                    tax = 23200 * 0.1 + (94300 - 23200) * 0.12 + (income - 94300) * 0.22;
                } //24%
                else if (income <= 383900) {
                    tax = 23200 * 0.1 + (94300 - 23200) * 0.12 + (201050 - 94300) * 0.22 + (income - 201050) * 0.24;
                } //32%
                else if (income <= 487450) {
                    tax = 11600 * 0.1 + (94300 - 23200) * 0.12 + (201050 - 94300) * 0.22 + (383900 - 201050) * 0.24 + (income - 383900) * 0.32;
                } //35%
                else if (income <= 731200) {
                    tax = 11600 * 0.1 + (94300 - 23200) * 0.12 + (201050 - 94300) * 0.22 + (383900 - 201050) * 0.24 + (487450 - 383900) * 0.32 + (income - 487200) * 0.35;
                } //37%
                else if (income > 731200) {
                    tax = 11600 * 0.1 + (94300 - 23200) * 0.12 + (201050 - 94300) * 0.22 + (383900 - 201050) * 0.24 + (487450 - 383900) * 0.32 + (731200 - 487200) * 0.35 + (income - 731200) * 0.37;
                }
            }
            //calculating effective tax rate
            double effectiveRate = tax / income * 100;

            //Stating effective tax rate and estimated taxes
            System.out.println("Your estimated taxes for 2025 is " + tax);
            System.out.println("Your effective tax rate is " + effectiveRate);


        }
    }
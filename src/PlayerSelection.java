import java.util.Scanner;

public class PlayerSelection {
    //Creating a program that helps to track the players eligibility, position, and lineup



        public static void main(String[] args) {
            String name;
            int age;
            double height;
            double weight;
            int JerseyNumber;
            String AttackerJersey = "";
            String PlayerStatus = "";
            String Position = "";
            String Eligibility = "";
            String LineupDecision = " ";
            Scanner input = new Scanner(System.in);

            System.out.println("Name: ");
            name = input.nextLine();
            System.out.println("Age: ");
            age = input.nextInt();
            System.out.println("Height: ");
            height = input.nextDouble();
            System.out.println("Weight: ");
            weight = input.nextDouble();
            System.out.println("Jersey Number: ");
            JerseyNumber = input.nextInt();

            input.close();


            final double pound = 0.45359237;
            final int meter = 100;

            int weightInKilograms = (int) (weight * pound);
            int heightInCentimeters = (int) (height * meter);

            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
            System.out.println("Height: " + heightInCentimeters + " cm");
            System.out.println("Weight: " + weightInKilograms + " kg");
            System.out.println("Jersey Number: " + JerseyNumber);


            System.out.println("Age: " + age );

            int NewAge =  ++age;

            System.out.println("New Age: " + NewAge);


            int NewJerseyNumber = JerseyNumber - 1;

            System.out.println("NewAge: " + NewAge);
            System.out.println("Jersey Number: " + NewJerseyNumber);


//Task 4 : Eligibility
            if (age >= 18 && age <=35){


                if (weightInKilograms >= 90){
                    System.out.println("Eligible");}
            } else {
                Eligibility = "Not Eligible";
                System.out.println("Not Eligible");

            }



            if (age < 20){
                PlayerStatus = "= rising star";
                System.out.println("He is a rising star");

            }

            else if(age > 20 && age <= 30){
                PlayerStatus = "= Prime player";
                System.out.println("He is a Prime player");
            }

            else if(age >= 30 ){
                PlayerStatus = "= Veteran player";
                System.out.println("He is a Veteran player");
            }



            switch (JerseyNumber){

                case 1:
                     Position = "Goalkeeper";
                     AttackerJersey = "No";
                    System.out.println("He is a goalkeeper");
                    break;
                case 2, 3 , 4, 5:
                    AttackerJersey = "No";
                     Position = "Defender";
                    System.out.println("He is a defender");
                    break;
                case 6, 8:
                    AttackerJersey = "No";
                    Position = "CM";
                    System.out.println("He is a midfielder");
                    break;
                case 7,11:
                    AttackerJersey = "Yes";
                    Position = "LW/RW";
                    System.out.println("He is a winger");
                    break;
                case 9:
                    AttackerJersey = "Yes";
                    Position = "Striker";
                    System.out.println("He is a striker");
                    break;
                case 10:
                    AttackerJersey = "Yes";
                    Position = "CAM";
                    System.out.println("He is a playmaker");
                    break;
                default:
                    System.out.println("Player position is not known");
            }

            if (age > 20 && age <= 30){
                if (weightInKilograms < 80){
                    LineupDecision = "Starter";
                    System.out.println("He is in the starting lineup");
                }
                else {
                    LineupDecision = "Bench";
                    System.out.println("He is on the bench");
                }
            }


            System.out.println("Lineup decision: " + LineupDecision);

            String finalDecision = (age >= 18 && age <= 35 && weightInKilograms <= 90) ? "Play" : "Rest";
            System.out.println("Final decision: " + finalDecision);


            System.out.println("Name: " + name);
            System.out.println("Age: " + age + PlayerStatus);
            System.out.println("Height: " + heightInCentimeters + " cm");
            System.out.println("Weight: " + weightInKilograms + " kg");
            System.out.println("Jersey Number: " + JerseyNumber);
            System.out.println("Position: " + Position);
            System.out.println("Attacker Jersey: " + AttackerJersey);
            System.out.println("Eligibility: " + Eligibility);
            System.out.println("Lineup Decision: " + LineupDecision);
            System.out.println("Final Decision: " + finalDecision);
        }





    }




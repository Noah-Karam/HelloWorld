import java.util.Random;
        import java.util.Scanner;
        import java.util.ArrayList;
        //imports relevant utilities
        public class FlashCards {
        public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        //creates scanner to read user input
        int i = 1;
        //creates integer 1 for assignment in the loop
        System.out.println("Welcome to Flash Card Bot!");
        System.out.println("Would you like to make flashcards (answer yes or no)?");
        //checks if the user does in fact want to use the program they purposely opened
        String proceed = scan.nextLine();
        //reads input
        if (proceed.equals("yes") || proceed.equals("y") || proceed.equals("Yes") || proceed.equals("Y")) {
        System.out.println("Please enter each question on one line and its answer on the next line.");
        System.out.println("Then, type 'quit' on a new line when you are done.");
        //if the user wants to use the program they purposely opened then this tells them how to format input
        //ideally the following loop will assign every input into question or answer in an arraylist
        ArrayList<String> question = new ArrayList<>();
    ArrayList<String> answer = new ArrayList<>();
        //creates array lists to house questions and answers
        while(scan.hasNextLine()) {
        String line = scan.nextLine();
        if (line.equals("quit")) {
        break;
        }
        if (i % 2 == 1) {
        question.add(line);
        i++;
        } //closes if
        else {
        answer.add(line.toLowerCase());
        i++;
        } //closes else

        } //closes loop
        System.out.println("Thank you for submitting questions!");
        System.out.println("Please enter 'quit' when you are done practicing.");
        //loops next line to check if there is a next line
        //assigns odd lines to questions and even lines to answers and store them in arraylists
        boolean procede = true;
        boolean yes = false;
        boolean newQuestion = false;
        String userAnswer = "";
        //generates a random number from the list of questions (ideally)

        while(procede == true) {
        int random =  new Random().nextInt(question.size());
        do {
        System.out.println(question.get(random));
        userAnswer = scan.nextLine().toLowerCase();
        yes = (userAnswer.contains(answer.get(random)));
        if (userAnswer.contains("quit")) {
        return;
        }
        if (yes) {
        System.out.println("Correct!");
        newQuestion = true;
        } else {
        System.out.println("Incorrect! Please try again!");
        newQuestion = false;
        }
        } while (newQuestion == false);
        } //closes loop
        } //closes the big if
        else {
        return;
        }
        //closes else
        }
        //closes main
        }
        //closes flashcards
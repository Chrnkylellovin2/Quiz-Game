import java.util.Scanner;

public class QuizGame {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("----=Welcome to Quiz game with Live!=----");
        System.out.println("---------=Enter Yes to continue=---------");
        System.out.println("-----------=Enter any to exit=-----------");

        String yesno = scan.nextLine();
        int score = 3; 

        if (yesno.equalsIgnoreCase("yes")) {
            try {
                String answer;

                // Question 1
                do {
                    System.out.println("Question number 1");
                    System.out.println("In a website browser address bar, what does “www” stand for?");
                    System.out.println("[a] World Wide Web");
                    System.out.println("[b] World Wrestling Web");
                    System.out.println("[c] World War Web");
                    System.out.println("Lives remaining: " + score);
                    System.out.print("Enter your answer (A, B, or C): ");

                    answer = scan.nextLine().toLowerCase();

                    if (!answer.equals("a") && !answer.equals("b") && !answer.equals("c")) {
                        System.out.println("Invalid input! Please enter only A, B, or C.\n");
                        continue;
                    }

                    if (answer.equals("a")) {
                        System.out.println("Your Answer is Correct!\n");
                        break;
                    } else {
                        score--;
                        if (score > 0) {
                            System.out.println("Too Bad! Try Again.");
                            System.out.println("Lives remaining: " + score + "\n");
                        } else {
                            System.out.println("Sorry, no lives left. The correct answer is 'a' (World Wide Web).");
                        }
                    }

                } while (score > 0);

                if (score == 0) {
                    System.out.println("Game Over!");
                    return; 
                }

                // Question 2
                do {
                    System.out.println("Question number 2");
                    System.out.println("Who painted the Mona Lisa?");
                    System.out.println("[a] Kawhi Leonard");
                    System.out.println("[b] Leonardo DiCaprio");
                    System.out.println("[c] Leonardo da Vinci");
                    System.out.println("Lives remaining: " + score);
                    System.out.print("Enter your answer (A, B, or C): ");

                    answer = scan.nextLine().toLowerCase();

                    if (!answer.equals("a") && !answer.equals("b") && !answer.equals("c")) {
                        System.out.println("Invalid input! Please enter only A, B, or C.\n");
                        continue;
                    }

                    if (answer.equals("c")) {
                        System.out.println("Your Answer is Correct!\n");
                        break;
                    } else {
                        score--;
                        if (score > 0) {
                            System.out.println("Too Bad! Try Again.");
                            System.out.println("Lives remaining: " + score + "\n");
                        } else {
                            System.out.println("Sorry, no lives left. The correct answer is 'c' (Leonardo da Vinci).");
                        }
                    }

                } while (score > 0);

                if (score == 0) {
                    System.out.println("Game Over!");
                    return;
                }

                // Question 3
                do {
                    System.out.println("Question number 3");
                    System.out.println("In what year was the internet opened to the public?");
                    System.out.println("[a] 1992");
                    System.out.println("[b] 1993");
                    System.out.println("[c] 1994");
                    System.out.println("Lives remaining: " + score);
                    System.out.print("Enter your answer (A, B, or C): ");

                    answer = scan.nextLine().toLowerCase();

                    if (!answer.equals("a") && !answer.equals("b") && !answer.equals("c")) {
                        System.out.println("Invalid input! Please enter only A, B, or C.\n");
                        continue;
                    }

                    if (answer.equals("b")) {
                        System.out.println("Your Answer is Correct!\n");
                        break;
                    } else {
                        score--;
                        if (score > 0) {
                            System.out.println("Too Bad! Try Again.");
                            System.out.println("Lives remaining: " + score + "\n");
                        } else {
                            System.out.println("Sorry, no lives left. The correct answer is 'b' (1993).");
                        }
                    }

                } while (score > 0);

                if (score == 0) {
                    System.out.println("Game Over!");
                    return;
                }

                System.out.println("Congratulations! You completed the quiz. " + score + " lives remaining!");
                

            } catch (Exception e) {
                System.out.println("Error: Invalid input! Please enter valid characters.");
            } finally {
                scan.close();
            }

        } else {
            System.out.println("---Thank you for Visiting---");
        }

    }
}




        
    


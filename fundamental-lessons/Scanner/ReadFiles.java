import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class ReadFiles {

    public static void printFirstRecord(String filename) throws IOException {

        // Scanner s = new Scanner(System.in);
        // System.out.print("Enter a name and a score");

        try (Scanner s = new Scanner(new File(filename))) {
            String name = s.next();
            int score = s.nextInt();

            System.out.println(name + " scored a " + score);
        }
    }

    public static void printAllLines(String filename) throws IOException {
        try (Scanner s = new Scanner(new File(filename))) {
            while (s.hasNext()) {
                System.out.println(s.nextLine());
            }
        }
    }

    /* ===== CHECKPOINT 1: Searching a File =====
     * CHALLENGE:
     * Write fileContains(String filename, String target) that returns true if target
     * appears as a word anywhere in the file.
     * Example: lorem.txt, "dolor"  ->  true      lorem.txt, "cat"  ->  false
     * Tools:   hasNext(), next(), .equals(), boolean flag, close()
     * (Where can you put close() if you return as soon as you find it?)
     */

   
     public static boolean fileContains(String filename, String target) throws IOException {
        Scanner s = new Scanner(new File(filename));
        boolean found = false;

        while (s.hasNext()) {
            if (s.next().equals(target)) {
                found = true;
            } 
        }
        s.close();
        System.out.println(found);
        return found;
    }

    // count all the lines. we'll use an accumulator. nextLine() will be needed inside the loop

        public static int countLines(String filename) throws IOException {
            Scanner s = new Scanner(new File(filename));
            int count = 0; 

            while (s.hasNext()) {
                s.nextLine(); // reads the line and moves the cursor
                count++;
            }
            s.close();
            return count;

        }

        public static int countTokes(String filename) throws IOException {
            Scanner s = new Scanner(new File(filename));
            int count = 0; 

            while (s.hasNext()) {
                s.next(); // reads the line and moves the cursor
                count++;
            }
            s.close();
            return count;

        }

        public static int countTokensLongerThan(String filename, int minlength) throws IOException {
            Scanner s = new Scanner(new File(filename));
            int count = 0; 

            while (s.hasNext()) {
                String word = s.next(); // reads the line and moves the cursor
                if (word.length() >= minlength) 
                    count++;
            }
            s.close();
            return count;

        }

        /* ===== CHECKPOINT 3: Max Tracking =====
     * CHALLENGE:
     * Write topStudent(String filename) that returns the NAME of the highest score.
     * Example: [Ada 92, Grace 88, Alan 75, Katherine 97]  ->  "Katherine"
     * Tools:   next(), nextInt(), max tracking, a variable to remember the best name
     */

        public static String topStudent(String filename) throws IOException {
            Scanner s = new Scanner(new File(filename));

            String topStudent = "";
            int maxScore = 0;
            String student = s.next();

            while (s.hasNext()) {
                
                int score = s.nextInt();
                if (score > maxScore) {
                    topStudent = student;
                    maxScore = score;
                }
            }
            s.close();
            return student;
        }

        public static void printRecords(String filename) throws IOException {
            Scanner s = new Scanner(new File(filename));
            while (s.hasNext()) {
                String line = s.nextLine(); // store whole line as 1 string "Ada 91"
                String[] parts = line.split(" "); // split at each space .split(" ");
            
                String name = parts[0]; 
                int score = Integer.parseInt(parts[1]);
            }
            s.close();
        }

        public static ArrayList<Integer> readScores(String filename) throws IOException {

            Scanner s = new Scanner(new File(filename));
            
            ArrayList<Integer> scores = new ArrayList<>();// create empty arraylist
            
            while (s.hasNext()) {
                s.next();// skip names
                scores.add(s.nextInt()); // add scores to ArrayList
            }
            s.close();
            System.out.println(scores);
            return scores;

        }
        public static double averageScore(ArrayList<Integer> scores) {
            int sum = 0;
            for (int score : scores) {
                sum += score;
            }

            return (double) sum/scores.size();
        }

        /* ===== CHECKPOINT 3: File to Filtered List =====
     * CHALLENGE:
     * Write passing(String filename, int cutoff) that RETURNS A NEW ArrayList containing every
     * name with a score >= cutoff.
     * Example: grades.txt, 90  ->  [Ada, Katherine]
     * Tools:   hasNext(), next(), nextInt(), building a new list with add(obj)
     */
        public static ArrayList<String> passing(String filename, int cutoff) throws IOException {
            ArrayList<String> names = new ArrayList<>();
            Scanner s = new Scanner(new File(filename));
            while (s.hasNext()) {
                String name = s.next();
                int score = s.nextInt();
                if (score >= cutoff) {
                    names.add(name);
                }
            }
            s.close();
            System.out.println(names);
            return names;
        }


        // Challenge with John and Nate 
        public static double receiptTotal(String filename) throws IOException {
            Scanner s = new Scanner(new File(filename));
            double total = 0.0;
            while (s.hasNext()) {
                String item = s.next();  
                double cost = s.nextDouble();
                int quantity = s.nextInt();

                total += (quantity*cost);
                
            }

            s.close();
            System.out.println(total);
            return total;

        }

        public static ArrayList<String> deadParts(String filename, String category) throws IOException {
            Scanner s = new Scanner(new File(filename));
            ArrayList<String> dead = new ArrayList<>();
            while (s.hasNext()) {
                String item = s.next();
                String type = s.next();
                boolean alive = s.nextBoolean();
                if (type.equals(category) && alive == false)
                    dead.add(item);
                if (alive)
                    System.out.println(item+" ["+type+"] OK");
                else 
                    System.out.println(item+" ["+type+"] DEAD");
            }
            s.close();
            System.out.println(dead);
            return dead;
        }

}
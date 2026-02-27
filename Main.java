

import java.time.LocalTime;
import java.util.Timer;
import java.util.TimerTask;
import java.util.Scanner;


    public class Main {
         static void main() {
             System.out.println("time is being checked!");

             // List of prayers
             Prayer[] prayers = {
                     new Prayer("Fajr", 4, 56),
                     new Prayer("Duhur", 12, 6),
                     new Prayer("Asr", 15, 23),
                     new Prayer("Maghreb", 17, 50),
                     new Prayer("Eshaa", 20, 47)

             };

             //List of answers
             Quiz[] questions = {
                     new Quiz("Ruling for breaking a fast without excuse?", 'B', "Fast another day only", "Make up fast + pay kaffarah", "Only make up fast", "Nothing"),
                     new Quiz("Fasting of the heart” means?", 'B', "Food & drink only", "Avoid gossip & lying", "Prayer only", "Charity only"),
                     new Quiz("Best deeds on Laylat al-Qadr?", 'A', "Quran, prayer, dua", "Only dhikr", "Only fasting", "Sleeping"),
                     new Quiz("Wisdom behind fasting?", 'C', "Gain weight", "Pass exams", "Patience & taqwa", "Compete with friends"),
                     new Quiz("Zakat in Ramadan?", 'A', "Must give before Eid if you have Nisab", "Not required", "Only on gold & silver", "Optional"),
                     new Quiz("Which pillar is fasting?", 'C', "Salah", "zakat", "Sawm", "Hajj")
             };


             Timer timer = new Timer();

             for (int i = 0; i < prayers.length; i++) {
                 final int index = i;
                 Prayer prayer = prayers[i];
                 long delay = Delay(prayer.getHour(), prayer.getMinute());

                 TimerTask task = new TimerTask() {
                     @Override
                     public void run() {
                         Scanner scanner = new Scanner(System.in);
                         System.out.println("this is " + prayer.getName() + " prayer time!");
                         System.out.println("--------------------------------------------------------------------------");
                         if (index < questions.length) {
                             Quiz currentQuiz = questions[index];
                             System.out.println("Answer the following religion question:");
                             System.out.println(currentQuiz.que);
                             System.out.println("A: " + currentQuiz.A + " | B: " + currentQuiz.B);
                             System.out.println("C: " + currentQuiz.C + " | D: " + currentQuiz.D);

                             System.out.print("Your answer: ");
                             char answer = scanner.nextLine().toUpperCase().charAt(0);

                             if (answer == currentQuiz.answer) {
                                 System.out.println("Correct! Well done.");
                             } else {
                                 System.out.println("Incorrect. The right answer was " + currentQuiz.answer);
                             }
                             System.out.println("-------------------------------------------------------");
                         }
                     }

                 };

                 timer.schedule(task, delay);
             }
         }

        private static long Delay(int hour, int minute) {
            LocalTime now = LocalTime.now();
            int nowHour = now.getHour();
            int nowMin = now.getMinute();

            int hourDiff = hour - nowHour;
            int minuteDiff = minute - nowMin;

            if (minuteDiff < 0) {
                minuteDiff += 60;
                hourDiff--;
            }
            if (hourDiff < 0) {
                hourDiff += 24;
            }

            return ((hourDiff * 60L * 60L) + (minuteDiff * 60L)) * 1000L;
            }
    }




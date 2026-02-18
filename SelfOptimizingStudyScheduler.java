import java.util.Scanner;

class SelfOptimizingStudyScheduler {

    static double calculateConsistency(int[] hours) {
        int stableDays = 0;
        for (int i = 1; i < hours.length; i++) {
            if (Math.abs(hours[i] - hours[i - 1]) <= 1) {
                stableDays++;
            }
        }
        return (stableDays / 6.0) * 100;
    }

    static double focusScore(int[] hours) {
        int sum = 0;
        for (int h : hours) sum += h;
        return (sum / 7.0) * 10;
    }

    static String burnoutCheck(int[] hours) {
        int overload = 0;
        for (int h : hours) {
            if (h >= 8) overload++;
        }
        return overload >= 4 ? "HIGH BURNOUT RISK" : "NORMAL";
    }

    static int recommendHours(double focus, double consistency) {
        if (focus < 40 || consistency < 50) return 3;
        if (focus < 60) return 4;
        if (focus < 80) return 5;
        return 6;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] studyHours = new int[7];

        System.out.println("📅 Enter your study hours for last 7 days:");
        for (int i = 0; i < 7; i++) {
            studyHours[i] = sc.nextInt();
        }

        double consistency = calculateConsistency(studyHours);
        double focus = focusScore(studyHours);
        String burnout = burnoutCheck(studyHours);
        int tomorrowPlan = recommendHours(focus, consistency);

        System.out.println("\n📊 STUDY ANALYSIS REPORT");
        System.out.println("Consistency Index : " + consistency + "%");
        System.out.println("Focus Score       : " + focus);
        System.out.println("Burnout Status    : " + burnout);
        System.out.println("📌 Recommended Study Time for Tomorrow: " + tomorrowPlan + " hours");

        sc.close();
    }
}
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Buoi2_1 {
    static final List<Double> scores = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        for(int i = 0 ; i < 5; i++){
            System.out.print("Nhap diem lan " + i + ": ");
            double score = sc.nextDouble();
            if(score < 0 || score > 10){
                System.out.print("Nhap diem kh hop le!");
                continue;
            }
            addScore(score);
        }
        printScores();
        System.out.println("Diem TB: " + calculateAverage());
        System.out.println("So diem tren 5: " + countPassed());
    }

    static void addScore(double score){
        scores.add(score);
    }
    static void printScores(){
        for(int i = 0; i < scores.size(); i++){
            System.out.println(i+1 +   ". " + scores.get(i));
        }
    }

    static double calculateAverage(){
        if(scores.isEmpty()) return 0;

        double sum = 0;
        for(double s : scores){
            sum += s;
        }
        return sum /scores.size();
    }

    static int countPassed(){
        int count  = 0;
        for(double s : scores){
            if(s >= 5) count++;
        }
        return count;
    }
}

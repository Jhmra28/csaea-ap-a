
import java.io.IOException;
import java.util.ArrayList;

public class ReadFilesTester {
    public static void main(String[] args) throws IOException {

        ReadFiles.printFirstRecord("grades.txt");
        ReadFiles.printAllLines("grades.txt");
        ReadFiles.fileContains("lorem.txt", "cat");

        ReadFiles.countLines("grades.txt");
        ReadFiles.countTokes("lorem.txt");
        ReadFiles.countTokensLongerThan("lorem.txt", 3);

        ReadFiles.printRecords("grades.txt");

        ArrayList<Integer> scores = ReadFiles.readScores("grades.txt");

        ReadFiles.averageScore(scores);
        ReadFiles.receiptTotal("microcenter.txt");

        ReadFiles.deadParts("bench_test.txt", "motor");


    }
}

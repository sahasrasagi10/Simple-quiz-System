package Simple_Quiz_System;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileManager {

    public static void saveResultToCsv(String fileName, Result<Integer> result) {
        File file = new File(fileName);
        boolean isNewFile = !file.exists() || file.length() == 0;

        try (FileWriter fw = new FileWriter(file, true)) {

            if (isNewFile) {
                fw.write("Name,RollNo,Category,Score\n");
            }

            fw.write(result.getParticipant().getName() + ","
                    + result.getParticipant().getRollNo() + ","
                    + result.getCategoryName() + ","
                    + result.getScore() + "\n");

            System.out.println("\nResult saved to " + fileName);

        } catch (IOException e) {
            System.out.println("Error saving result: " + e.getMessage());
        }
    }
}

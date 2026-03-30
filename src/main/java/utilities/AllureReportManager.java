package utilities;
import java.io.IOException;

public class AllureReportManager {

    public static void openReport() {

        try {

            ProcessBuilder builder = new ProcessBuilder(
                    "cmd.exe", "/c",
                    "allure serve allure-results"
            );

            builder.inheritIO();
            builder.start();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class ParsingJsonFile {

    private String folderPath;

    public ParsingJsonFile(String folderPath) {
        this.folderPath = folderPath;
    }

    /**
     * Обробляє всі JSON-файли в папці і накопичує статистику
     */
    public Statistics readAllJsonFiles(List<String> attributeNames) throws IOException {
        Statistics statistics = new Statistics(); // 1. Створюємо об'єкт Statistics

        File folder = new File(folderPath);
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".json")); // 2. Отримуємо всі JSON-файли

        if (files == null || files.length == 0) {
            throw new IOException("Folder not found or empty: " + folderPath);
        }

        // 3. Для кожного файлу викликаємо readJsonFile
        for (File file : files) {
            readJsonFile(file, attributeNames, statistics);
        }

        // 4. Після обробки всіх файлів statistics містить всю статистику
        return statistics;
    }

    /**
     * Читає один JSON-файл і оновлює статистику
     */
    private void readJsonFile(File file,  List<String> attributeNames, Statistics statistics) throws IOException {
        JsonFactory factory = new JsonFactory();

        try (JsonParser parser = factory.createParser(file)) {

            if (parser.nextToken() != JsonToken.START_ARRAY) {
                throw new IOException("Expected JSON array");
            }

            while (parser.nextToken() != JsonToken.END_ARRAY) { // для кожного об'єкта в масиві
                while (parser.nextToken() != JsonToken.END_OBJECT) {
                    String currentName = parser.getCurrentName();
                    parser.nextToken(); // перейти до значення

                    // Якщо це атрибут, який обрав користувач — додаємо в статистику
                    processAttribute(currentName, parser, attributeNames, statistics);
                }
            }
        }
    }

    private void processAttribute(String currentName, JsonParser parser,
                                  List<String> attributeNames, Statistics statistics) throws IOException {
        if (attributeNames.contains(currentName)) {
            String value;
            if ("year_published".equals(currentName)) {
                value = String.valueOf(parser.getIntValue());
            } else {
                value = parser.getText();
            }
            statistics.addValue(currentName, value);
        }
    }

}

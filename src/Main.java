import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {

        ParsingJsonFile parsing = new ParsingJsonFile("C:\\Users\\Admin\\Desktop\\json");

        List<String> attributes = List.of("genre", "author", "year_published");

        Statistics statistics = parsing.readAllJsonFiles(attributes);

        XmlWriter xml = new XmlWriter();

        xml.generateAllXmlFiles(statistics,"C:\\Users\\Admin\\Desktop\\Task-1-JavaCore\\xml" );

        try {
            statistics.printStats();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
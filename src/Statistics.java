import java.util.HashMap;
import java.util.Map;

public class Statistics {

    // Зовнішній Map: ключ - назва атрибута, значення - Map значень і лічильників
    private final Map<String, Map<String, Integer>> stats;

    public Statistics() {
        this.stats = new HashMap<>();
    }

    public Statistics(Map<String, Map<String, Integer>> attributesCount) {
        this.stats = attributesCount;
    }

    /**
     * Оновлює статистику для конкретного атрибута та його значення.
     * @param attributeName назва атрибута (наприклад "genre" або "author")
     * @param value значення атрибута (наприклад "Romance", "George Orwell")
     */
    public void addValue(String attributeName, String value) {
        if (attributeName == null || attributeName.isEmpty() || value == null || value.isEmpty()) {
            return; // ігноруємо порожні назви атрибутів та значення
        }

        // Створюємо внутрішню карту для атрибута, якщо її ще немає
        stats.computeIfAbsent(attributeName, k -> new HashMap<>());

        // Якщо значення містить кілька категорій через кому, розділяємо їх
        String[] parts = value.split(",\\s*");
        Map<String, Integer> attributeMap = stats.get(attributeName);

        for (String part : parts) {
            attributeMap.merge(part, 1, Integer::sum); // збільшуємо лічильник на 1
        }
    }

    /**
     * Повертає статистику для конкретного атрибута.
     */
    public Map<String, Integer> getStats(String attributeName) {
        return stats.getOrDefault(attributeName, new HashMap<>());
    }

    public Map<String, Map<String, Integer>> getAllStats() {
        return stats;
    }

    /**
     * Друк статистики в консоль (для перевірки)
     */
    public void printStats() {
        stats.forEach((attribute, map) -> {
            System.out.println("Статистика для атрибута: " + attribute);
            map.forEach((value, count) -> System.out.println("  " + value + " : " + count));
        });
    }
}

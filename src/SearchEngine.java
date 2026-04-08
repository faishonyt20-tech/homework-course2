import java.util.ArrayList;
import java.util.List;

public class SearchEngine {
    private List<Searchable> items;

    public SearchEngine() {
        this.items = new ArrayList<>();
    }

    public void add(Searchable item) {
        items.add(item);
    }

    // Метод поиска - возвращает ВСЕ подходящие результаты
    public List<Searchable> search(String query) {
        List<Searchable> results = new ArrayList<>();

        if (query == null || query.isEmpty()) {
            return results;
        }

        String queryLower = query.toLowerCase();

        for (Searchable item : items) {
            if (item != null && item.getSearchTerm().toLowerCase().contains(queryLower)) {
                results.add(item);
            }
        }

        return results;
    }

    // Метод поиска наиболее подходящего элемента
    public Searchable findBestMatch(String search) throws BestResultNotFound {
        if (search == null || search.isEmpty()) {
            throw new BestResultNotFound(search);
        }

        String searchLower = search.toLowerCase();
        Searchable bestMatch = null;
        int maxCount = 0;

        for (Searchable item : items) {
            if (item != null) {
                String searchTerm = item.getSearchTerm().toLowerCase();
                int count = countOccurrences(searchTerm, searchLower);

                if (count > maxCount) {
                    maxCount = count;
                    bestMatch = item;
                }
            }
        }

        if (bestMatch == null || maxCount == 0) {
            throw new BestResultNotFound(search);
        }

        return bestMatch;
    }

    // Подсчет количества вхождений подстроки в строку
    private int countOccurrences(String text, String substring) {
        int count = 0;
        int index = 0;
        int foundIndex = text.indexOf(substring, index);

        while (foundIndex != -1) {
            count++;
            index = foundIndex + substring.length();
            foundIndex = text.indexOf(substring, index);
        }

        return count;
    }

    // Дополнительный метод для получения всех элементов
    public List<Searchable> getAllItems() {
        return new ArrayList<>(items);
    }
}
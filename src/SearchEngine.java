import java.util.*;

public class SearchEngine {
    private List<Searchable> items;

    public SearchEngine() {
        this.items = new ArrayList<>();
    }

    public void add(Searchable item) {
        items.add(item);
    }

    // НОВЫЙ МЕТОД: возвращает TreeMap (отсортированную по ключам)
    public Map<String, Searchable> search(String query) {
        // TreeMap автоматически сортирует по ключам (именам)
        Map<String, Searchable> results = new TreeMap<>();

        if (query == null || query.isEmpty()) {
            return results;
        }

        String queryLower = query.toLowerCase();

        for (Searchable item : items) {
            if (item != null) {
                String searchTerm = item.getSearchTerm();
                if (searchTerm != null && searchTerm.toLowerCase().contains(queryLower)) {
                    // Ключ - имя объекта, значение - сам объект
                    results.put(item.getSearchableName(), item);
                }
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
                String searchTerm = item.getSearchTerm();
                if (searchTerm != null) {
                    int count = countOccurrences(searchTerm.toLowerCase(), searchLower);

                    if (count > maxCount) {
                        maxCount = count;
                        bestMatch = item;
                    }
                }
            }
        }

        if (bestMatch == null || maxCount == 0) {
            throw new BestResultNotFound(search);
        }

        return bestMatch;
    }

    // Подсчет количества вхождений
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

    // Получение всех элементов
    public List<Searchable> getAllItems() {
        return new ArrayList<>(items);
    }
}
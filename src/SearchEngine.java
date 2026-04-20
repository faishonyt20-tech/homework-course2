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

    public List<Searchable> search(String query) {
        List<Searchable> results = new ArrayList<>();

        if (query == null || query.isEmpty()) {
            return results;
        }

        String queryLower = query.toLowerCase();

        for (int i = 0; i < items.size(); i++) {
            Searchable item = items.get(i);

            // Проверка на null
            if (item != null) {
                String searchTerm = item.getSearchTerm();
                if (searchTerm != null && searchTerm.toLowerCase().contains(queryLower)) {
                    results.add(item);
                }
            }
        }

        return results;
    }

    public Searchable findBestMatch(String search) throws BestResultNotFound {
        if (search == null || search.isEmpty()) {
            throw new BestResultNotFound(search);
        }

        String searchLower = search.toLowerCase();
        Searchable bestMatch = null;
        int maxCount = 0;

        for (int i = 0; i < items.size(); i++) {
            Searchable item = items.get(i);

            // Проверка на null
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
}
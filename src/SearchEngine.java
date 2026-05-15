import java.util.*;
import java.util.stream.Collectors;

public class SearchEngine {
    private Set<Searchable> items;

    public SearchEngine() {
        this.items = new HashSet<>();
    }

    public void add(Searchable item) {
        items.add(item);
    }

    // МЕТОД SEARCH ПЕРЕПИСАН НА STREAM API
    public Set<Searchable> search(String query) {
        if (query == null || query.isEmpty()) {
            return new TreeSet<>(new SearchableComparator());
        }

        String queryLower = query.toLowerCase();

        return items.stream()
                .filter(item -> item != null)
                .filter(item -> {
                    String searchTerm = item.getSearchTerm();
                    return searchTerm != null && searchTerm.toLowerCase().contains(queryLower);
                })
                .collect(Collectors.toCollection(() -> new TreeSet<>(new SearchableComparator())));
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

    public Set<Searchable> getAllItems() {
        return new HashSet<>(items);
    }
}
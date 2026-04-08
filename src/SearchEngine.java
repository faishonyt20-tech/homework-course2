public class SearchEngine {
    private Searchable[] items;
    private int size;

    public SearchEngine(int maxSize) {
        this.items = new Searchable[maxSize];
        this.size = 0;
    }

    public void add(Searchable item) {
        if (size < items.length) {
            items[size] = item;
            size++;
        }
    }

    public Searchable[] search(String query) {
        Searchable[] results = new Searchable[5];
        int count = 0;

        for (int i = 0; i < size; i++) {
            if (items[i] != null && items[i].getSearchTerm().toLowerCase().contains(query.toLowerCase())) {
                results[count] = items[i];
                count++;
                if (count == 5) {
                    break;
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

        for (int i = 0; i < size; i++) {
            if (items[i] != null) {
                String searchTerm = items[i].getSearchTerm().toLowerCase();
                int count = countOccurrences(searchTerm, searchLower);

                if (count > maxCount) {
                    maxCount = count;
                    bestMatch = items[i];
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
}
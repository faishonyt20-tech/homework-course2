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
}
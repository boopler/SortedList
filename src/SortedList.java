import java.util.ArrayList;

public class SortedList {
    private ArrayList<String> items;

    public SortedList() {
        items = new ArrayList<>();
    }

    public int size() {
        return items.size();
    }

    public String get(int index) {
        return items.get(index);
    }

    public void add(String value) {
        if (value == null || value.isEmpty()) {
            return;
        }

        if (items.isEmpty()) {
            items.add(value);
            return;
        }

        int result = binarySearch(value);

        int insertIndex;
        if (result >= 0) {
            insertIndex = result;
        } else {
            insertIndex = -result - 1;
        }

        items.add(insertIndex, value);
    }
    public int binarySearch(String value) {
        int low = 0;
        int high = items.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            String midValue = items.get(mid);

            int cmp = midValue.compareToIgnoreCase(value);

            if (cmp < 0) {
                low = mid + 1;
            } else if (cmp > 0) {
                high = mid - 1;
            } else {
                return mid;
            }
        }
        return -low - 1;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < items.size(); i++) {
            sb.append(i)
                    .append(": ")
                    .append(items.get(i))
                    .append("\n");
        }

        return sb.toString();
    }
}

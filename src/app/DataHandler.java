package app;

public class DataHandler {

    public <T> String handleData(T[] items) {

        if (items == null || items.length == 0) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        sb.append(String.format("(1) %s", items[0]));
        for (int i = 1; i < items.length; i++) {
            sb.append(" ");
            sb.append(String.format("(%d) %s", i + 1, items[i]));
        }
        return sb.toString();
    }
}

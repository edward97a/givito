package view;

import java.util.List;

public class ViewHelper {
    public static <T> void printPage(List<T> list, int page, int pageSize) {
        int startIndex = (page - 1) * pageSize ;
        int endIndex = startIndex + (pageSize - 1);
        if (endIndex >= list.size()) {
            endIndex = list.size() - 1;
        }
        for (int i = startIndex; i <= endIndex ; i++) {
            System.out.println(list.get(i));
        }
    }


}

package vjezbe9;

import java.util.*;

public class SSD {

    private final Map<Integer, Page> storage;

    public SSD(int totalPages) {
        this.storage = new HashMap<>();
        for (int i = 0; i < totalPages; i++) {
            storage.put(i, new Page(i, "Process" + i));
        }
    }

    public Page getPage(int pageNumber){
        return storage.get(pageNumber);
    }

    public boolean containsPage(int pageNumber){
        return storage.containsKey(pageNumber);
    }


}


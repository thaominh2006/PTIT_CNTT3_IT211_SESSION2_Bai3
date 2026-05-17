package ra.edu.bai3_session2.service;

import org.springframework.stereotype.Service;
import ra.edu.bai3_session2.model.Item;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ItemService {
    private final ConcurrentHashMap<Long, Item> itemDatabase = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public Item createItem(Item item) {
        Long newId = idGenerator.getAndIncrement();
        item.setId(newId);
        itemDatabase.put(newId, item);
        return item;
    }

    public Item getItemById(Long id) {
        return itemDatabase.get(id);
    }

    public Item updateItem(Long id, Item item) {
        if (!itemDatabase.containsKey(id)) {
            return null;
        }
        item.setId(id);
        itemDatabase.put(id, item);
        return item;
    }

    public boolean deleteItem(Long id) {
        return itemDatabase.remove(id) != null;
    }

    public ConcurrentHashMap<Long, Item> getAllItems() {
        return itemDatabase;
    }
}

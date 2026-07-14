package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class RecipeService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Recipe> items = new ArrayList<>();
    private long seq = 0;

    public List<Recipe> findAll() {
        return items;
    }

    public Recipe create(String name) {
        Recipe item = new Recipe(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Recipe item) {
        System.out.println("created recipe " + item.getId());
    }
}

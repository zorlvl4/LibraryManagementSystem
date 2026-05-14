package org.example.util;

import org.example.domain.Item;
import org.example.domain.User;

import java.util.Comparator;

public class SortingStrategies {

    /**
     * Sort items by Title, then by ID for copies
     */
    public static final Comparator<Item> ITEM_BY_TITLE = Comparator
            .comparing(Item::getTitle)
            .thenComparing(Item::getId);

    /**
     * Sort users by Name
     */
    public static final Comparator<User> USER_BY_NAME = Comparator
            .comparing(User::getName);
}

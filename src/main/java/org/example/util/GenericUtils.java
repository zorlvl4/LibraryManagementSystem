package org.example.util;

import java.util.List;

public class GenericUtils {
    /**
     * print any list of domain objects
     * @param list list of generics
     * @param <T> generics
     */
    public static <T> void displayList(List<T> list) {
        for (T element : list) {
            System.out.println(element);
        }
    }
}

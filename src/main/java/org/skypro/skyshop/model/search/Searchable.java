package org.skypro.skyshop.model.search;

public interface Searchable {
    public String searchText();
    public String searchContent();
    public String searchName();
    default String getStringRepresentation() {
        return searchName() + " - " + searchContent();
    }
}
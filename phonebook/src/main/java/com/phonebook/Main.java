package com.phonebook;
import com.phonebook.service.T9PhoneBook;
public class Main {
    public static void main(String[] args) {
        T9PhoneBook pb = new T9PhoneBook();
        pb.addContact("Ankit","999");
        pb.addContact("Anand","888");
        pb.searchByName("an").forEach(c -> System.out.println(c.name));
        
        pb.addContact("Ankit", "999");
        pb.addContact("Anand", "888");

        pb.searchByNumber("26").forEach(c -> System.out.println(c.name));
    }
}
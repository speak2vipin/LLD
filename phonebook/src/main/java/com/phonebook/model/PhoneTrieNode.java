package com.phonebook.model;

import java.util.*;

public class PhoneTrieNode {
    public PhoneTrieNode[] children = new PhoneTrieNode[10];
    public List<Contact> contacts = new ArrayList<>();
}

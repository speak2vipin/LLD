package com.phonebook.model;

import java.util.*;

public class NameTrieNode {
    public NameTrieNode[] children = new NameTrieNode[26];
    public List<Contact> contacts = new ArrayList<>();
}

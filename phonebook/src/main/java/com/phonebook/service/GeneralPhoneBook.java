package com.phonebook.service;

import com.phonebook.model.*;
import java.util.*;
import java.util.concurrent.locks.*;

public class GeneralPhoneBook {

    private final NameTrieNode nameRoot = new NameTrieNode();
    private final PhoneTrieNode phoneRoot = new PhoneTrieNode();
    private final ReadWriteLock lock = new ReentrantReadWriteLock();

    /* ================= ADD CONTACT ================= */

    public void addContact(String name, String phoneNumber) {
        lock.writeLock().lock();
        try {
            Contact contact = new Contact(name, phoneNumber);
            addToNameTrie(contact);
            addToPhoneTrie(contact);
        } finally {
            lock.writeLock().unlock();
        }
    }

    private void addToNameTrie(Contact c) {
        NameTrieNode node = nameRoot;
        String name = c.name.toLowerCase();

        for (char ch : name.toCharArray()) {
            int idx = ch - 'a';
            if (node.children[idx] == null)
                node.children[idx] = new NameTrieNode();
            node = node.children[idx];
        }
        node.contacts.add(c);
    }

    private void addToPhoneTrie(Contact c) {
        PhoneTrieNode node = phoneRoot;

        for (char ch : c.phoneNumber.toCharArray()) {
            int idx = ch - '0';
            if (node.children[idx] == null)
                node.children[idx] = new PhoneTrieNode();
            node = node.children[idx];
            node.contacts.add(c); // prefix indexing
        }
    }

    /* ================= SEARCH BY NAME ================= */

    public List<Contact> searchByName(String prefix) {
        lock.readLock().lock();
        try {
            NameTrieNode node = nameRoot;
            for (char ch : prefix.toLowerCase().toCharArray()) {
                int idx = ch - 'a';
                if (node.children[idx] == null)
                    return List.of();
                node = node.children[idx];
            }

            List<Contact> result = new ArrayList<>();
            collect(node, result);
            rank(result);
            return result;
        } finally {
            lock.readLock().unlock();
        }
    }

    private void collect(NameTrieNode node, List<Contact> res) {
        res.addAll(node.contacts);
        for (NameTrieNode child : node.children)
            if (child != null)
                collect(child, res);
    }

    /* ================= SEARCH BY NUMBER (CORRECT) ================= */

    public List<Contact> searchByNumber(String prefix) {
        lock.readLock().lock();
        try {
            PhoneTrieNode node = phoneRoot;
            for (char ch : prefix.toCharArray()) {
                int idx = ch - '0';
                if (node.children[idx] == null)
                    return List.of();
                node = node.children[idx];
            }

            List<Contact> result = new ArrayList<>(new HashSet<>(node.contacts));
            rank(result);
            return result;
        } finally {
            lock.readLock().unlock();
        }
    }

    /* ================= UTIL ================= */

    private void rank(List<Contact> contacts) {
        contacts.sort((a, b) ->
            Integer.compare(b.callCount.get(), a.callCount.get())
        );
    }

    public void makeCall(Contact c) {
        c.incrementCallCount();
    }
}

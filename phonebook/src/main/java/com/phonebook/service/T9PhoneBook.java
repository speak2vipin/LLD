package com.phonebook.service;

import com.phonebook.model.*;
import java.util.*;
import java.util.concurrent.locks.*;

public class T9PhoneBook {
	private final TrieNode root = new TrieNode();
	private final ReadWriteLock lock = new ReentrantReadWriteLock();
	private static final Map<Character, String> DIGIT_MAP = Map.of(
			'2', "abc", 
			'3', "def", 
			'4', "ghi", 
			'5', "jkl", 
			'6', "mno", 
			'7', "pqrs", 
			'8', "tuv", 
			'9', "wxyz");

	public void addContact(String name, String phoneNumber) {
		lock.writeLock().lock();
		try {
			TrieNode node = root;
			name = name.toLowerCase();
			for (char c : name.toCharArray()) {
				int i = c - 'a';
				if (node.children[i] == null)
					node.children[i] = new TrieNode();
				node = node.children[i];
			}
			node.contacts.add(new Contact(name, phoneNumber));
		} finally {
			lock.writeLock().unlock();
		}
	}

	public List<Contact> searchByName(String prefix) {
		lock.readLock().lock();
		try {
			TrieNode node = root;
			for (char c : prefix.toLowerCase().toCharArray()) {
				int i = c - 'a';
				if (node.children[i] == null)
					return List.of();
				node = node.children[i];
			}
			List<Contact> res = new ArrayList<>();
			collect(node, res);
			res.sort((a, b) -> Integer.compare(b.callCount.get(), a.callCount.get()));
			return res;
		} finally {
			lock.readLock().unlock();
		}
	}

	public List<Contact> searchByNumber(String digits) {
		List<String> combos = new ArrayList<>();
		generateCombos(digits, 0, new StringBuilder(), combos);

		Set<Contact> result = new HashSet<>();
		for (String combo : combos) {
			result.addAll(searchByName(combo));
		}

		List<Contact> ranked = new ArrayList<>(result);
		ranked.sort((a, b) -> Integer.compare(b.callCount.get(), a.callCount.get()));

		return ranked;
	}

	private void generateCombos(String digits, int index, StringBuilder sb, List<String> result) {
		if (index == digits.length()) {
			result.add(sb.toString());
			return;
		}

		String letters = DIGIT_MAP.get(digits.charAt(index));
		if (letters == null)
			return;

		for (char c : letters.toCharArray()) {
			sb.append(c);
			generateCombos(digits, index + 1, sb, result);
			sb.deleteCharAt(sb.length() - 1);
		}
	}

	public void makeCall(Contact c) {
		c.incrementCallCount();
	}

	private void collect(TrieNode n, List<Contact> r) {
		r.addAll(n.contacts);
		for (TrieNode c : n.children)
			if (c != null)
				collect(c, r);
	}
	
	
/*	
	Trie node[] = new Trie[26];
	class Trie {
		int val;
		Trie nodes[]
		List<Contact>contacts;
	}
	if(node==null) {
		node = new Trie();
		Trie newTrie = new Trie();
		Contact c = new Contact();
		c.phoneNumber = "ahjijdkd";
		newtrie.contacts.add(c);
		node.nodes[pre.charAt(i)-'a'] = newTrie;
		node = node.
		
				
				
				node  = new Trie();
		if(node.trie[index]!=null) {
			node = node.trie[index];
		}
		node.trie = 
	}*/
}
package com.phonebook.model.practice;

import java.util.ArrayList;
import java.util.List;

public class TrieNode {
	
	public TrieNode trieNode[];
	public List<Contact> contacts;
	
	public TrieNode() {
		trieNode = new TrieNode[26];
		contacts = new ArrayList<Contact>();
	}

}

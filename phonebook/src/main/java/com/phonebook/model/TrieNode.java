package com.phonebook.model;

import java.util.*;

public class TrieNode {
	public TrieNode[] children = new TrieNode[26];
	public List<Contact> contacts = new ArrayList<>();
}
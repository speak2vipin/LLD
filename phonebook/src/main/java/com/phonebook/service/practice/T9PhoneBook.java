package com.phonebook.service.practice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

import com.phonebook.model.practice.Contact;
import com.phonebook.model.practice.TrieNode;

public class T9PhoneBook {

	private final TrieNode trie = new TrieNode();
	private final ReadWriteLock lock = new ReentrantReadWriteLock();
	private Map<Character, String> DIGIT_MAP = Map.of(
			'2', "abc",
			'3', "def",
			'4', "ghi",
			'5', "jkl",
			'6', "mno",
			'7', "pqrs",
			'8', "tuv",
			'9', "wxyz");

	private void addContact(String name, String number) {
		try {
			lock.writeLock().lock();
			TrieNode temp = trie;
			for (int i = 0; i < name.length(); i++) {

				int index = name.charAt(i) - 'a';
				if (temp.trieNode[index] == null) {
					temp.trieNode[index] = new TrieNode();
				}
				temp = temp.trieNode[index];
			}
			temp.contacts.add(new Contact(name, number));
		} finally {
			lock.writeLock().unlock();
		}
	}
	
	private List<Contact> getByName(String name) {
		try {
			lock.readLock().lock();
			TrieNode temp = trie;
			for(char c : name.toCharArray()) {
				int index = c-'a';
				if(temp.trieNode[index]==null) {
					return List.of();
				}
				temp = temp.trieNode[index];
			}
			List<Contact> res = new ArrayList<Contact>();
			collect(res, temp);
			return res;
		} finally {
			lock.readLock().unlock();
		}
	}
	
	private void collect(List<Contact> res, TrieNode  node) {
		if(!node.contacts.isEmpty()) {
			res.addAll(node.contacts);
		}
		for(TrieNode t : node.trieNode) {
			if(t!=null) {
				collect(res, t);
			}
		}
	}
	
	private List<Contact> getByNumber(String digit) {
		List<String> combos = new ArrayList<>();
		generate(digit, 0, new StringBuilder(), combos);
		List<Contact> results = new ArrayList<Contact>();
		for(String combo : combos) {
			results.addAll(getByName(combo));
		}
		return results;
		
	}
	
	void generate(String digit, int index, StringBuilder sb, List<String> combos) {
		if(index==digit.length()) {
			combos.add(sb.toString());
			return;
		}
		String letters = DIGIT_MAP.get(digit.charAt(index));
		if(letters==null) {
			return;
		}
		for(char c : letters.toCharArray()) {
			sb.append(c);
			generate(digit, index+1, sb, combos);
			sb.deleteCharAt(sb.length()-1);
		}
	}
	
	public long minimumCost(String source, String target, char[] original, char[] changed, int[] cost) {
        int n = cost.length;
        Map<Character, List<Object[]>> value = new HashMap<>();
        for(int i=0; i<n; i++) {
            if(value.get(original[i])==null) {
                List<Object[]> t1 = new ArrayList<>();
                t1.add(new Object[]{changed[i], cost[i]});
                value.put(original[i], t1);
            } else {
                value.get(original[i]).add(new Object[]{changed[i], cost[i]});
            }
        }

        int m = source.length();
        long ans = 0;
        for(int i=0; i<m; i++) {
            if(source.charAt(i)!=target.charAt(i)) {
                long tValue = minimum(value, source.charAt(i), target.charAt(i));
                if(tValue==-1) {
                    return -1;
                }
                ans += tValue;
            }
        }
        return ans;

    }

    long minimum(Map<Character, List<Object[]>> value, char s, char t) {
        PriorityQueue<Object[]> pq = new PriorityQueue<>(
            (x,y)->Long.compare((Long)x[1], (Long)y[1]));
            Map<Character, Long> dist = new HashMap<>();
            pq.offer(new Object[]{s, 0l});
            dist.put(s, 0l);
        while(!pq.isEmpty()) {
            Object[] cur = pq.poll();
            char curr = (char)cur[0];
            long currCost = (long)cur[1];

            if(curr==t) {
                return currCost;
            }
            if(currCost>dist.get(curr)) {
                continue;
            }
            for(Object[] next : value.getOrDefault(curr, new ArrayList<>())) {
                char nextChar = (char)next[0];
                long nextCost = currCost + (Long)next[1];
                if(dist.getOrDefault(nextChar, Long.MAX_VALUE)> nextCost) {
                    dist.put(nextChar, nextCost);
                    pq.offer(new Object[]{nextChar, nextCost});
                }
                
            }
        }
        return -1;
    }
	
	

}

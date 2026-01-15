package linkedlist;

import java.util.*;

class Node {
	int data;
	Node next;

	Node(int data, Node next) {
		this.data = data;
		this.next = next;
	}

	Node(int data) {
		this.data = data;
		this.next = null;
	}
}

public class BruteForceLengthOfCircularLL {
	private static Node arraytoLL(int[] a) {
		Node head = new Node(a[0]);
		Node prev = head;
		for (int i = 1; i < a.length; i++) {
			Node temp = new Node(a[i]);
			prev.next = temp;
			prev = temp;
			temp = temp.next;
		}
		return head;
	}

	private static int len(Node head) {
		HashMap<Node, Integer> h = new HashMap<>();
		Node temp = head;
		int count = 0;
		while (temp != null) {
			if (h.containsKey(temp)) {
				int value = h.get(temp);
				return count - value;
			}
			h.put(temp, count);
			count++;
			temp = temp.next;
		}
		return 0;
	}

	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4,5,3 };
		Node head = arraytoLL(a);
		int c = len(head);
		System.out.println(c);

	}

}

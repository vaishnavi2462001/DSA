package linkedlist;

import java.util.*;

class Node {
	int data;
	Node next;
	Node back;

	Node(int data, Node next, Node back) {
		this.data = data;
		this.next = next;
		this.back = back;
	}

	Node(int data) {
		this.data = data;
		this.next = null;
		this.back = null;
	}
}

public class BruteForceSumOfNodesEqualToKInDLL {

	private static Node arraytoLL(int[] a) {
		Node head = new Node(a[0]);
		Node prev = head;
		for (int i = 1; i < a.length; i++) {
			Node temp = new Node(a[i]);
			prev.next = temp;
			temp.back = prev;
			prev = temp;
		}
		return head;
	}

	private static Node printAll(Node head) {
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.data + " ");
			temp = temp.next;
		}
		return head;
	}

	private static List addsum(Node head, int k) {
		if (head == null)
			return null;
		Node temp = head;
		List<Integer> l = new ArrayList<>();
		while (temp != null) {
			Node temp2 = temp.next;
			while (temp2 != null) {
				if (temp.data + temp2.data == k) {
					l.add(temp.data);
					l.add(temp2.data);
				}
				temp2 = temp2.next;
			}
			temp = temp.next;
		}
		return l;
	}

	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 99, 0, 102, 8 };
		Node head = arraytoLL(a);
		List<Integer> list = new ArrayList<>();
		list = addsum(head, 10);
		System.out.print(list);
	}
}

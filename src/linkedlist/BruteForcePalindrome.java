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

public class BruteForcePalindrome {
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

	private static void printAll(Node head) {
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.data + " ");
			temp = temp.next;
		}
	}

	private static boolean palin(Node head) {
		Stack<Integer> s = new Stack<>();
		Node temp = head;
		while (temp != null) {
			s.push(temp.data);
			temp = temp.next;
		}
		temp = head;
		while (temp != null) {
			if (s.peek() != temp.data) {
				return false;
			}
			s.pop();
			temp = temp.next;
		}
		return true;
	}

	public static void main(String[] args) {
		int[] a = { 1, 2, 1, 2, 1, 2 };
		Node head = arraytoLL(a);
		printAll(head);
		System.out.println();
		boolean res = palin(head);
		System.out.println(res);

	}

}

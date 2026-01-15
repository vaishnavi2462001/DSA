package linkedlist;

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

public class KRotationsLL {
	private static Node arrayDLL(int[] a) {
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

	private static void printAll(Node head) {
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.data + " ");
			temp = temp.next;
		}
	}

	private static Node kthnode(Node head, int k) {
		int count = 1;
		Node temp = head;
		while (temp != null) {
			if (count == k)
				return temp;
			count++;
			temp = temp.next;
		}
		return temp;
	}

	private static Node krotations(Node head, int k) {
		if (head == null)
			return null;
		Node temp = head;
		int len = 1;
		while (temp.next != null) {
			len++;
			temp = temp.next;
		}
		if (k % len == 0)
			return head;
		k = k % len;
		temp.next = head;
		Node newnode = kthnode(head, len - k);
		head = newnode.next;
		newnode.next = null;
		return head;
	}

	public static void main(String[] args) {
		int[] a = { 1, 1, 1, 3, 4 };
		Node head = arrayDLL(a);
		head = krotations(head, 13);
		printAll(head);

	}

}

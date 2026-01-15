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

public class DLLinsertions {

	private static Node array2DLL(int[] a) {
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

	private static Node insertStart(Node head, int value) {
		if (head == null) {
			Node node = new Node(value, null, null);
			return node;
		}
		Node node = new Node(value, head, null);
		head.back = node;
		return node;
	}

	private static Node insertEnd(Node head, int value) {
		if (head == null) {
			Node node = new Node(value, null, null);
			return node;
		}
		Node temp = head;
		while (temp.next != null) {
			temp = temp.next;
		}
		Node node = new Node(value, null, temp);
		temp.next = node;
		return head;
	}

	private static Node insertKth(Node head, int k, int value) {
		if (head == null) {
			return head;
		}
		if (k == 1) {
			Node node = new Node(value, head, null);
			head.back = node;
			return node;
		}
		int count = 0;
		Node temp = head;
		while (temp != null) {
			count++;
			if (count == (k - 1)) {
				Node left = temp.back;
				Node right = temp.next;
				if (right == null) {
					Node node = new Node(value, null, temp);
					temp.next = node;
					return head;
				}
				Node node = new Node(value, right, temp);
				temp.next = node;
				right.back = node;
				return head;
			}
			temp = temp.next;
		}
		return head;
	}

	private static Node insertByVal(Node head, int i, int value) {
		if (head == null) {
			return head;
		}
		if (head.data == i) {
			Node node = new Node(value, head, null);
			head.back = node;
			return node;
		}
		Node temp = head;
		while (temp != null) {

			if (temp.data == i) {
				Node left = temp.back;
				Node right = temp.next;
				if (right == null) {
					Node node = new Node(value, temp, left);
					left.next = node;
					temp.back = node;
					return head;
				}
				Node node = new Node(value, temp, left);
				left.next = node;
				temp.back = node;
			}
			temp = temp.next;
		}
		return head;
	}

	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, 5 };

	}

}

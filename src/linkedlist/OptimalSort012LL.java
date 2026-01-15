package linkedlist;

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

public class OptimalSort012LL {

	private static Node array2LL(int[] a) {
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

	private static Node sortLL(Node head) {
		if (head == null || head.next == null)
			return head;
		Node zerohead = new Node(-1);
		Node onehead = new Node(-1);
		Node twohead = new Node(-1);

		Node zero = zerohead;
		Node one = onehead;
		Node two = twohead;

		Node temp = head;

		while (temp != null) {
			if (temp.data == 0) {
				zero.next = temp;
				zero = temp;
			} else if (temp.data == 1) {
				one.next = temp;
				one = temp;
			} else {
				two.next = temp;
				two = temp;
			}
			temp = temp.next;
		}
		zero.next = (onehead.next != null) ? onehead.next : twohead.next;
		one.next = twohead.next;
		two.next = null;

		Node result = zerohead.next;

		zerohead.next = null;
		onehead.next = null;
		twohead.next = null;

		return result;
	}

	public static void main(String[] args) {
		int[] a = { 1, 0, 0, 1, 1, 2, 2, 1, 1, 0, 1, 1, 1 };
		Node head = array2LL(a);
		printAll(head);
		System.out.println();
		head = sortLL(head);
		printAll(head);
	}

}

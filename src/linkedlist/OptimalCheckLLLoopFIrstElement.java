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

public class OptimalCheckLLLoopFIrstElement {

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

	private static Node start(Node head) {
		Node slow = head;
		Node fast = head;
		while (fast != null && fast.next != null) {
			slow = slow.next;
			fast = fast.next.next;
			if (slow == fast) {
				slow = head;
				while (slow != fast) {
					slow = slow.next;
					fast = fast.next;
				}
				return slow;
			}
		}
		return null;
	}

	private static Node loopckek(Node head) {
		Node slow = head;
		Node fast = null;
		while (fast != null && fast.next != null) {
			slow = slow.next;
			fast = fast.next.next;
			if (slow == fast) {
				slow = head;
				while (slow != fast) {
					slow = slow.next;
					fast = fast.next;

				}
				return slow;

			}
		}

		return null;
	}

	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 1 };
		Node head = arraytoLL(a);
		head = loopckek(head);
		printAll(head);

	}

}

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

public class TraveseLL {

	public static Node array2LL(int[] a) {
		Node head = new Node(a[0]);
		Node node = head;
		for (int i = 1; i < a.length; i++) {
			Node temp = new Node(a[i]);
			node.next = temp;
			node = temp;
		}
		return head;
	}

	public static void main(String[] args) {
		int a[] = { 1, 11, 0, 8, 0 };
		Node head = array2LL(a);
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.data + " ");
			temp = temp.next;
		}

	}

}

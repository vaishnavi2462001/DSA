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

public class DeleteNthNodeFromLast {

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

	private static Node deleteKth(Node head, int k) {
		if(head==null) return null;
		Node temp=head;
		for(int i=0;i<k;i++) {
			temp=temp.next;
			if(temp==null) {
				return head.next;
			}
		}
		Node temp2=head;
		while(temp.next!=null) {
			temp=temp.next;
			temp2=temp2.next;
		}
		temp2.next=temp2.next.next;
		return head;
	}

	public static void main(String[] args) {
		int[] a= {1, 2, 3, 11, 10, 8};
		Node head=array2LL(a);
		printAll(head);
		System.out.println();
		head=deleteKth(head, 5);
		printAll(head);

	}

}

package linkedlist;
class Node{
	int data;
	Node next;
	Node(int data, Node next){
		this.data=data;
		this.next=next;
	}
	Node(int data){
		this.data=data;
		this.next=null;
	}
}

public class OptimalMiddleElementLL {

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

	private static Node middle(Node head) {
		Node slow=head;
		Node fast=head;
		while(fast!=null && fast.next!=null) {      //for odd length it goes till last element
			slow=slow.next;                         //for even length it goes till null element
			fast=fast.next.next;
		}
		return slow;
	}
	
	public static void main(String[] args) {
		int[] a= {1, 2, 33, 4};
		Node head=arraytoLL(a);
		head=middle(head);
		printAll(head);

	}

}

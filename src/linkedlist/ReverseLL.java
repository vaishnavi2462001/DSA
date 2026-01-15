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

public class ReverseLL {
	
	private static Node arraytoLL(int[] a) {
		Node head=new Node(a[0]);
		Node prev=head;
		for(int i=1;i<a.length;i++) {
			Node temp=new Node(a[i]);
			prev.next=temp;
			prev=temp;
			temp=temp.next;
		}
		return head;
	}
	
	private static void printAll(Node head) {
		Node temp=head;
		while(temp!=null) {
			System.out.print(temp.data+" ");
			temp=temp.next;
		}
	}
	
	private static Node reverseLL(Node head) {
		Node prev=null;
		Node temp=head;
		while(temp!=null) {
			Node next=temp.next;
			temp.next=prev;
			prev=temp;
			temp=next;
		}
		return prev;
	}

	public static void main(String[] args) {
		int a[]= {1, 2, 3, 4};
		Node head=arraytoLL(a);
		printAll(head);
		System.out.println();
		head=reverseLL(head);
		printAll(head);
		System.out.println();
	}

}

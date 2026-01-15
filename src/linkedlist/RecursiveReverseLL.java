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

public class RecursiveReverseLL {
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
		if(head==null || head.next==null) {
			return head;
		}
		Node newhead=reverseLL(head.next);
		head.next.next=head;
		head.next=null;
		return newhead;
	}

	public static void main(String[] args) {
		int[] a= {11, 22, 33, 1, 2, 3, 88};
		Node head=arraytoLL(a);
		head=reverseLL(head);
		printAll(head);
		System.out.println();
		head=reverseLL(head);
		printAll(head);
		
	}

}





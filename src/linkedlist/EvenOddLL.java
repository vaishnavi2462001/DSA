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
public class EvenOddLL {
	private static Node array2LL(int[] a) {
		Node head=new Node(a[0]);
		Node prev=head;
		for(int i=1;i<a.length;i++) {
			 Node temp=new Node(a[i]);
			 prev.next=temp;
			 prev=temp;
			 //temp=temp.next;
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
	
	private static Node evenodd(Node head) {
		if(head==null || head.next==null) {
			return head;
		}
		Node odd=head;
		Node even=head.next;
		Node evenhead=head.next;
		while(even!=null && even.next!=null) {
			odd.next=odd.next.next;
			even.next=even.next.next;
			odd=odd.next;
			even=even.next;
		}
		odd.next=evenhead;
		return head;
	}

	public static void main(String[] args) {
		int[] a= {1, 2, 3, 4,5, 3,3,4};
		Node head=array2LL(a);
		printAll(head);
		System.out.println();
		head=evenodd(head);
		printAll(head);

	}

}

package linkedlist;
class Node{
	int data;
	Node next;
	Node back;
	Node(int data, Node next, Node back){
		this.data=data;
		this.next=next;
		this.back=back;
	}
	Node(int data){
		this.data=data;
		this.next=null;
		this.back=null;
	}
}

public class RemoveDuplicatesDLL {
	
	private static Node arrayDLL(int[] a) {
		Node head=new Node(a[0]);
		Node prev=head;
		for(int i=1;i<a.length;i++) {
			Node temp=new Node(a[i]);
			prev.next=temp;
			temp.back=prev;
			prev=temp;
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
	
	private static Node removedup(Node head) {
		Node temp=head;
		while(temp!=null && temp.next!=null) {
			Node newnode=temp.next;
			while(newnode!=null && temp.data==newnode.data) {
				newnode=newnode.next;
			}
			temp.next=newnode;
			if(newnode!=null) {
			newnode.back=temp;
		}
			temp=temp.next;
		}
		return head;
	}

	public static void main(String[] args) {
		int[] a= {1, 1, 1, 3, 4}; //a should be sorted
		Node head=arrayDLL(a);
		head=removedup(head);
		printAll(head);

	}

}

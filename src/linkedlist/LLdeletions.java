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

public class LLdeletions {
	
	//array to LL
	public static Node array2l(int[] a) {
		Node head=new Node(a[0]);
		Node node=head;
		for(int i=1;i<a.length;i++) {
			Node temp=new Node(a[i]);
			node.next=temp;
			node=temp;
		}
		return head;
	}
	
	//print linked list elements 
	public static void printAll(Node head) {
		Node temp=head;
		while(temp!=null) {
			System.out.print(temp.data+" ");
			temp=temp.next;
		}
	}
	
	
	//length of LL
	public static int LLlength(Node head) {
		int count=0;
		Node temp=head;
		while(temp!=null) {
			temp=temp.next;
			count++;
		}
		return count;
	}
	
	
	//search element in LL
	public static boolean checkElement(Node head, int ele) {
		Node temp=head;
		while(temp!=null) {
			if(temp.data==ele) {
				return true;
			}
			temp=temp.next;
		}
		return false;
	}
	
	
	
	//delete first node
	public static Node deleteFirst(Node head) {
		if(head==null) {
			return head;
		}
		head=head.next;
		return head;
	}
	
	
	//delete last node
	public static Node deleteLast(Node head) {
		if(head==null || head.next==null) return null;
		Node temp=head;
		while(temp.next.next!=null) {
			temp=temp.next;
		}
		temp.next=null;
		return head;
	}
	
	
	//delete kth element
	public static Node deleteKth(Node head, int k) {
		if(head==null) return head;
		if(k==1) {
			return deleteFirst(head);
		}
		int count=0;
		Node temp=head;
		Node prev=head;
		while(temp!=null) {
			count++;
			if(count==k) {
				prev.next=prev.next.next;
				break;
			}
			prev=temp;
			temp=temp.next;
			
		}
		return head;

	}
	
	//delete by value
	public static Node deleteEle(Node head, int value) {
		if(head==null) return head;
		if(head.data==value) {
			return deleteFirst(head);
		}
		Node temp=head;
		Node prev=head;
		while(temp!=null) {
			if(temp.data==value) {
				prev.next=prev.next.next;
				break;
			}
			prev=temp;
			temp=temp.next;
			
		}
		return head;
	}
	
	public static void main(String[] args) {
		int a[]= {111, 1,11,2, 22, 101, 88};
		Node head=array2l(a);
		System.out.println("length - "+LLlength(head));
		System.out.println("Element present -"+checkElement(head,111));
		head=deleteFirst(head);
		System.out.print("delete first-");
		printAll(head);
		System.out.println();
		deleteLast(head);
		System.out.print("delete last-");
		printAll(head);
		System.out.println();
		head=deleteKth(head,1);
		System.out.print("delete kth element ");
		printAll(head);
		System.out.println();
		head=deleteEle(head, 11);
		System.out.print("delete by value ");
		printAll(head);
		System.out.println();

	}

}

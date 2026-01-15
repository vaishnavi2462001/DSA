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

public class BruteForceSort012LL {
	private static Node array2LL(int[] a) {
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
	
	private static Node sortLL(Node head) {
		int count0=0, count1=0, count2=0;
		Node temp=head;
		while(temp!=null) {
			if(temp.data==0) {
				count0++;
			}
			else if(temp.data==1) {
				count1++;
			}
			else {
				count2++;
			}
			temp=temp.next;
		}
		temp=head;
		while(temp!=null) {
			if(count0>0) {
				temp.data=0;
				count0--;
			}
			else if(count1>0) {
				temp.data=1;
				count1--;
			}
			else {
				temp.data=2;
				count2--;
			}
			temp=temp.next;
		}
		return head;
	}
	
public static void main(String[] args) {
		int[] a= {1, 0, 0,1, 1,2, 2, 1, 1, 0};
		Node head=array2LL(a);
		printAll(head);
		System.out.println();
		head=sortLL(head);
		printAll(head);
	}

}

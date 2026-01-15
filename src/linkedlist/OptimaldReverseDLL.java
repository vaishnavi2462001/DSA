package linkedlist;

import java.util.*;

class Node {
	int data;
	Node next;
	Node back;

	Node(int data, Node next, Node back) {
		this.data = data;
		this.next = next;
		this.back = back;
	}

	Node(int data) {
		this.data = data;
		this.next = null;
		this.back = back;
	}
}


public class OptimaldReverseDLL {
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
	
	private static Node reverseDLL(Node head) {    //swapping front and back nodes 
		Node temp=head;
		Node prev=null;
		Node s=null;
		while(temp!=null) {
			s=temp.back;
			temp.back=temp.next;
			temp.next=s;
			prev=temp;
			temp=temp.back;
		}
		head=prev;
		return head;
	}

	private static Node printAll(Node head) {
		Node temp=head;
		while(temp!=null) {
			System.out.print(temp.data+" ");
			temp=temp.next;
		}
		return head;
	}
	public static void main(String[] args) {
		int[] a= {1, 2, 3, 4, 5};
	    Node head=arrayDLL(a);
	    head=reverseDLL(head);
	    printAll(head);
	}

}

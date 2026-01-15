package linkedlist;
import java.util.*;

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

	

public class BruteForceLLLoopStartlement {

		private static Node arraytoLL(int[] a){
	        Node head=new Node(a[0]);
	        Node prev=head;
	        for(int i=1;i<a.length;i++){
	        Node temp=new Node(a[i]);
	        prev.next=temp;
	        prev=temp;
	        temp=temp.next;
	        }
	        return head;
	    }
	    private static void printAll(Node head){
	        Node temp=head;
	        while(temp!=null){
	            System.out.print(temp.data+" ");
	            temp=temp.next;
	        }
	    }

	    private static Node start(Node head) {
	    	HashSet<Node> h=new HashSet<>();
	    	Node temp=head;
	    	while(temp!=null) {
	    		if(h.contains(temp)) {
	    			return temp;
	    		}
	    		h.add(temp);
	    		temp=temp.next;
	    	}
	    	return null;
	    }
	    
	public static void main(String[] args) {
		int[] a= {1, 22, 3};
		Node head=arraytoLL(a);
		head=start(head);
		printAll(head);

	}

}

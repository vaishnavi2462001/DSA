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
public class OptimalLLPalindrome {
	
	
	//diving LL into half and reversing second half and comparing both left and right side
	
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
    private static Node rev(Node head){
    	Node prev=null;
    	Node curr=head;
    	while(curr!=null) {
    		Node next=curr.next;
    		curr.next=prev;
    		prev=curr;
    		curr=next;
    	}
    	return prev;
    }
    
    private static boolean palin(Node head) {
    	Node left=head;
    	Node right=head.next;
    	while(right!=null && right.next!=null) {
    		left=left.next;
    		right=right.next.next;
    	}
    	
    	Node left1=head;
    	Node right1=rev(left.next);
    	while(right1!=null) {
    		if(left1.data!=right1.data) {
    			return false;
    		}
    		left1=left1.next;
    		right1=right1.next;
    	}
    	return true;
    }

	public static void main(String[] args) {
		int[] a= {1, 2, 2, 1, 2};
		Node head=arraytoLL(a);
	       boolean res=palin(head);
	       System.out.println(res);
	       

	}

}

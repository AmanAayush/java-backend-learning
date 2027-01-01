package com.collectionfw.linkedlist.day2;
import java.util.*;
class Node
{
	int element;
	Node prev;
	Node next;
	Node(int element)
	{
		this.element=element;
		this.prev=null;
		this.next=null;
		
	}
	
}
public class LinkedListSearch {

	public static String searchList(Node head,int targetElement)
	{
		Node currentNode=head;
		while(currentNode!=null)
		{
			if(currentNode.element==targetElement)
			{
				return "Found "+ targetElement + "! Stopping traversing immediately.";
			}
			currentNode=currentNode.next;
		}
		return "Element Not found in the list."; 
				}
	public static void main(String[] args) {
		Node head=new Node(29);
		Node second =new  Node(3);
		Node third=new Node(11);
		
		head.next=second;
		second.next=third;
		second.prev=head;
		third.prev=second;
		System.out.println(LinkedListSearch .searchList(head, 29));
		System.out.println();
		System.out.println(LinkedListSearch .searchList(head, 2002));

	}

}

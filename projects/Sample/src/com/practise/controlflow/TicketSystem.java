/*Scenario

A ticket counter prints ticket numbers from 1 to 10, skipping ticket 5.
 Your Debug Task
Why does the program run forever?
*/

package com.practise.controlflow;
import java.util.*;
public class TicketSystem {
	public static void main(String[] args) {

        int i = 1;

        while(i <= 10) {

            if(i == 5) {
            	i++;
                continue;
            }

            System.out.println("Ticket No: " + i);
            i++;
        }
    }

}

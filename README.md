# Patient Management System
​Youtube

https://youtube.com/shorts/aFIIYumboKE?si=BQSN_aCFMpxbHsWp


This project is a simple console application written in Java. It was created to demonstrate the use of data structures in a realistic hospital scenario. The system is divided into two main parts. The first part manages the patient waiting room. The second part manages patient history records.
A Queue was selected for the waiting room because patients are normally served in the order they arrive. This follows the FIFO principle, which means First In, First Out. The first patient who enters the queue is the first patient to be served. This behaviour matches how most hospitals organize non-emergency patients.
An emergency patient can also be inserted into a specific position. This simulates a real emergency where someone needs immediate attention. The program safely handles an empty queue without crashing.

The patient history is implemented using a Doubly Linked List. Each record stores the visit date, diagnosis, and treatment notes. The user can move forward and backward through the records. The program also allows jumping directly to the oldest or newest record. Navigation stops correctly at the beginning and end of the list.
A Doubly Linked List is a good choice because each record keeps references to both the previous and next record. This makes forward and backward navigation efficient. If the next or previous references were not updated correctly, records could become disconnected or impossible to access.

An Array or ArrayList can store records, but moving in both directions while inserting or removing elements is less flexible. A Doubly Linked List is more suitable for sequential navigation.
Possible improvements include saving patient information to a file or database, adding patient search by ID, supporting multiple waiting rooms, creating a graphical interface, and validating user input more thoroughly.

Three unit tests are included to verify FIFO behaviour, emergency insertion, and safe handling of an empty queue.

## Run
```bash
mvn test
mvn compile
(c)Andrii Andriichuk

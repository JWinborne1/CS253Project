# CS253Project 
## A.T.L.A.S (Assistant Trying to Limit Academic Suffering)

A.T.L.A.S is a Java program that helps you keep track of your tasks. It remembers your name and your tasks, so they are still there the next time you open it.

Made by Justin Tran and Jaiden Winborne for CS253.

### What it does:
  Add tasks with a name, due date, and priority
  Show the tasks you should do first
  Sort your tasks
  Edit, finish, or delete tasks
  Save everything automatically
  What you need

Java 11 or newer.

### How to run it
Download the project. Click the green Code button on this page and choose Download ZIP, then unzip it. Or run: 
git clone https://github.com/JWinborne1/CS253Project.git   
Open a terminal in the project folder (the one that has the ATLASPROJECT folder inside it) and compile: 
javac ATLASPROJECT/*.java  
Run it: java ATLASPROJECT.ATLAS

Always run it from the same folder. Your saved tasks are stored there in a file called atlas_memory.dat.

### How to use it

The first time, it asks for your name. After that, type a number from the menu and press <kbd>Enter</kbd>.

Main Menu Options and What it does:  
1	Add a task   
2	Show top recommended tasks   
3	Show all tasks (then edit or sort them)   
4	Show completed tasks   
0	Quit   
9	Reset (deletes everything) 

**To add a task you need:**

A name
A due date written like 20261202 (year, month, day)
A priority from 1 (most important) to 10 (least important)

To edit or delete a task, choose 3 to View all Tasks, then Edit a Task, and type the task's ID.

#### Files
ATLAS.java - the main program and menus   
Task.java - one task   
Memory.java - saves and loads your data   
ArrayRankedSequence.java and RankedSequence.java - the list that holds your tasks   
MergeSort.java - sorts the tasks   
LinkedPriorityQueue.java and Queue.java - picks the most important tasks  

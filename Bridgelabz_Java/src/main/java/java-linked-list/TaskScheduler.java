/*
 * Program     : Task Scheduler
 * Description : Circular Linked List: Task Scheduler
 *               Problem Statement: Create a task scheduler using a circular linked list. Each node in the list represents a task with Task ID, Task Name, Priority, and Due Date. Implement the following functionalities:
 *               Add a task at the beginning, end, or at a specific position in the circular list.
 *               Remove a task by Task ID.
 * Author      : Ashish Srivastava
 * Date        : 10/10/2026
 */
package main.java.linkedlist;

// Defines Task class logic and operations
class Task {
    int taskId;
    String taskName;
    String priority;
    String dueDate;
    Task next;
    public Task(int taskId, String taskName, String priority, String dueDate) { // Constructor to initialize a task record
        this.taskId = taskId;
        this.taskName = taskName;
        this.priority = priority;
        this.dueDate = dueDate;
    }
}
public class TaskScheduler { // Class to manage task records
    private Task head;
    private Task tail;
    private Task currentTask;
    // Performs add task at beginning logic
    public void addTaskAtBeginning(int taskId, String taskName, String priority, String dueDate) {
        Task newTask = new Task(taskId, taskName, priority, dueDate);
        // Validate condition and branch execution accordingly
        if (head == null) {
            head = newTask;
            tail = newTask;
            newTask.next = head;
        } else {
            newTask.next = head;
            tail.next = newTask;
            head = newTask;
        }
        System.out.println("Task added at the beginning.");
    }
    // Performs add task at end logic
    public void addTaskAtEnd(int taskId, String taskName, String priority, String dueDate) {
        Task newTask = new Task(taskId, taskName, priority, dueDate);
        // Validate condition and branch execution accordingly
        if (head == null) {
            head = newTask;
            tail = newTask;
            newTask.next = head;
        } else {
            tail.next = newTask;
            newTask.next = head;
            tail = newTask;
        }
        System.out.println("Task added at the end.");
    }
    // Performs add task at specific position logic
    public void addTaskAtSpecificPosition(int position, int taskId, String taskName, String priority, String dueDate) {
        // Validate condition and branch execution accordingly
        if (position == 1) {
            addTaskAtBeginning(taskId, taskName, priority, dueDate);
            return;
        }
        Task newTask = new Task(taskId, taskName, priority, dueDate);
        Task temp = head;
        // Iterate through elements to execute core computation
        for (int i = 1; i < position - 1 && temp != null; i++) {
            temp = temp.next;
        }
        // Validate condition and branch execution accordingly
        if (temp == null) {
            System.out.println("Position is out of bounds.");
            return;
        }
        newTask.next = temp.next;
        temp.next = newTask;
        // Validate condition and branch execution accordingly
        if (temp == tail) {
            tail = newTask;
        }
        System.out.println("Task added at the specific position.");
    }
    // Performs remove task by id logic
    public void removeTaskById(int taskId) {
        // Validate condition and branch execution accordingly
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        // Validate condition and branch execution accordingly
        if (head.taskId == taskId) {
            // Validate condition and branch execution accordingly
            if (head == tail) {
                head = null;
                tail = null;
            } else {
                head = head.next;
                tail.next = head;
            }
            // Validate condition and branch execution accordingly
            if (currentTask != null && currentTask.taskId == taskId) {
                currentTask = null;
            }
            System.out.println("Task with ID " + taskId + " deleted.");
            return;
        }
        Task temp = head;
        Task prev = null;
        // Repeat processing while the loop condition holds true
        while (temp != null && temp.taskId != taskId) {
            prev = temp;
            temp = temp.next;
        }
        // Validate condition and branch execution accordingly
        if (temp == null) {
            System.out.println("Task with ID " + taskId + " not found.");
            return;
        }
        prev.next = temp.next;
        // Validate condition and branch execution accordingly
        if (temp == tail) {
            tail = prev;
        }
        // Validate condition and branch execution accordingly
        if (currentTask != null && currentTask.taskId == taskId) {
            currentTask = null;
        }
        System.out.println("Task with ID " + taskId + " deleted.");
    }
    // Performs view current task logic
    public void viewCurrentTask() {
        // Validate condition and branch execution accordingly
        if (currentTask == null) {
            System.out.println("No current task set.");
            return;
        }
        System.out.println("Current Task: ID: " + currentTask.taskId + ", Name: " + currentTask.taskName + ", Priority: " + currentTask.priority + ", Due Date: " + currentTask.dueDate);
    }
    // Performs move to next task logic
    public void moveToNextTask() {
        // Validate condition and branch execution accordingly
        if (currentTask == null) {
            System.out.println("No current task set.");
            return;
        }
        currentTask = currentTask.next;
        System.out.println("Moved to next task.");
        viewCurrentTask();
    }
    // Performs display all tasks logic
    public void displayAllTasks() {
        // Validate condition and branch execution accordingly
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        Task temp = head;
        System.out.println("All Tasks:");
        do {
            System.out.println("ID: " + temp.taskId + ", Name: " + temp.taskName + ", Priority: " + temp.priority + ", Due Date: " + temp.dueDate);
            temp = temp.next;
        } while (temp != head);
    }
    // Performs search by priority logic
    public void searchByPriority(String priority) {
        Task temp = head;
        boolean found = false;
        System.out.println("Tasks with priority " + priority + ":");
        // Validate condition and branch execution accordingly
        if (temp != null) {
            do {
                // Validate condition and branch execution accordingly
                if (temp.priority.equals(priority)) {
                    System.out.println("ID: " + temp.taskId + ", Name: " + temp.taskName + ", Due Date: " + temp.dueDate);
                    found = true;
                }
                temp = temp.next;
            } while (temp != head);
        }
        // Validate condition and branch execution accordingly
        if (!found) {
            System.out.println("No tasks found with priority " + priority);
        }
    }
    // Performs set current task logic
    public void setCurrentTask(int taskId) {
        Task temp = head;
        // Validate condition and branch execution accordingly
        if (temp != null) {
            do {
                // Validate condition and branch execution accordingly
                if (temp.taskId == taskId) {
                    currentTask = temp;
                    System.out.println("Current task set to ID: " + taskId);
                    return;
                }
                temp = temp.next;
            } while (temp != head);
        }
        System.out.println("Task with ID " + taskId + " not found.");
    }
    // Entry point of the program
    public static void main(String[] args) {
        TaskScheduler taskScheduler = new TaskScheduler();
        taskScheduler.addTaskAtEnd(1, "Task 1", "High", "2022-01-01");
        taskScheduler.addTaskAtEnd(2, "Task 2", "Medium", "2022-01-02");
        taskScheduler.addTaskAtEnd(3, "Task 3", "Low", "2022-01-03");
        taskScheduler.displayAllTasks();
        taskScheduler.setCurrentTask(2);
        taskScheduler.viewCurrentTask();
        taskScheduler.moveToNextTask();
        taskScheduler.searchByPriority("High");
        taskScheduler.removeTaskById(2);
        taskScheduler.displayAllTasks();
    }
}

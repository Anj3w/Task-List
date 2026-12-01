# Task-List
List of assignments that need done and will lock down gaming applications if there is an assignment due in the next 36 hours.

The Problem
- I have a hard time remembering to do things and will sometimes just get on my games without even checking if anything is due causing me to miss a lot of work (Much like this project)

Project Goal (MVP)
- Create the java object of Task which stores fields of information [x]
- Convert the object info and push it into a csv file to store it past the single instance of the program [x]
- Be able to parse info and pull it back from the csv to recreate objects and visualize the stored information [x]
- Create basic CLI interface to view tasks on the list with the given info correlating to them [x]
- Use Windows batch scripts to call on commands like "taskkill" to shut down applications when a task is given the urgent status [x]

Final Product (V1.0)
Works as basic user-input task list that shuts down gaming applications when detecting urgent tasks [x]

Future Plans
- Automatically grab assignments from Brightspace to create tasks for them
- GUI Interface
- Snooze capabilities for urgent assignments

How It Works
1. Model (Tasks): Each assignment or task is stored within a java object known as a "Task" with an id, name, and dueDate as its given fields. A task determines whether it is urgent, this means that it is within 36 hours of the dueDate not before 36 hours or after the due date.

2. Storage (CsvHandler): The tasks that are created are stored within the tasks.csv so they are still there when the program closes. When the program starts, it reads all of the tasks that have been previously stored and rebuilds all of the task objects from that. 

3. Snooze Feature: Users can temporarily silence urgent alerts on tasks for a set amount of minutes changing the task to non-urgent until the given timeframe is up, allowing gaming apps to open.

4. Interface and blocker (CommandLineInterface & blocker.bat): A text menu that allows the user to view, add, and save tasks to the csv. 
The Run Blocker Check looks at tasks and finds if there are any urgent ones present to then run a bash script that uses taskkill to close gaming applications. 


Tech Stack
- Language
    - Java (JDK 17+) and Bash
- Java Libraries
    - java.time
    - java.io
    - java.util
- External tools
    - Windows Batch Script
    - Git / GitHub
    - VS Code
- Data Storage
    - local csv per user (tasks.csv)


Project Structure
Task-List/
├── objects/
│   ├── model/
│   │   └── Task.java                 # Task data model + urgency logic
│   ├── storage/
│   │   └── CsvHandler.java           # CSV save/load
│   └── ui/
│       └── CommandLineInterface.java # Menu loop and main() entry point
├── blocker.bat                       # Windows script that kills gaming apps
├── docs/
│   └── system-diagram.png            # Architecture diagram
├── tasks.csv                         # Created automatically on first save
└── README.md


Setup and Installation

- Prerequisites
    - Java JDk 17 or newer
        - You can check with java -version
    - Git

- Step 1: Clone Repository
    - git clone https://github.com/Anj3w/Task-List.git
    - cd Task-List

    - Switch Branch
        - git switch Snooze_Feature

- Step 2: Compile the Java source
    - Running from the repository root:
        - javac objects/model/Task.java objects/storage/CsvHandler.java objects/ui/CommandLineInterface.java

- Step 3: Run the Application
    - Launch the command-line interface:
        - java objects.ui.CommandLineInterface


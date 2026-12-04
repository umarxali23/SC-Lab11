# Lab 11 – Concurrency
SE-314: Software Construction

## Run in Eclipse
Import this folder as an existing Eclipse project (File > Import > General > Existing Projects into Workspace). Use a Java 8 or newer JDK. Expand `src`, right-click one of the four Java files and select Run As > Java Application.

| Class | Purpose | Expected result |
| --- | --- | --- |
| Task1 | Thread and Runnable | Numbers 1–10 and their squares, possibly interleaved |
| Task2 | synchronized counter | Final counter: 300 |
| Task3 | CopyOnWriteArrayList | Final size: 10, with two copies of each number 1–5 |
| Task4 | synchronized bank account | Final balance equals initial balance plus successful deposits minus successful withdrawals |

Thread scheduling and random amounts mean that output ordering and bank balance may differ between runs.

## Command line alternative
From this directory, run `javac -d bin src/*.java` and then `java -cp bin Task1` (replace Task1 with Task2, Task3, or Task4).

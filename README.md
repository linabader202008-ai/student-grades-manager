# Student Grades Manager

A Java console app for tracking a small class. Look up students by ID, calculate grade statistics and see how many students share a score.

## Try it

From the project folder, compile and run with JDK 17.

```sh
javac -d out src/*.java
java -cp out StudentGradesSystem
```

Set a capacity of **1 to 9 students**. Each record needs a unique integer ID, a name and a whole-number grade from 0 to 100. Records stay in memory until you exit.

| Menu | Action |
| --- | --- |
| 1–4 | Add, list, find or remove students |
| 5–6 | Check enrollment, average, highest and lowest grades |
| 7–8 | View the distribution or count a specific grade |
| 9 | Exit |

## When two students share a grade

Students 103 and 104 both scored **85**. Removing student 103 should leave one copy of that score in the grade bag.

```text
Student ID       101    102    103    104
Before            55     70     85     85
After             55     70      -     85
```

| Metric | Before | After |
| --- | ---: | ---: |
| Average | 73.75 | 70.00 |
| Highest | 85 | 85 |
| Lowest | 55 | 55 |
| Frequency of 85 | 2 | 1 |

Replay the [sample session](example.txt) in PowerShell after compiling.

```powershell
Get-Content example.txt | java -cp out StudentGradesSystem
```

## Grade distribution

The report starts with five empty counters each time it runs. Each score increments exactly one counter.

| Fail | Pass | Good | Very good | Excellent |
| --- | --- | --- | --- | --- |
| 0–59 | 60–69 | 70–79 | 80–89 | 90–100 |

## Implementation and complexity

[StudentGradesSystem](src/StudentGradesSystem.java) runs the menu. [StudentManager](src/StudentManager.java) stores IDs, names and grades in parallel arrays. A custom [Bag](src/Bag.java) stores repeated grades and removes one occurrence at a time.

| Operation | Worst-case time | Reason |
| --- | --- | --- |
| Count students | O(1) | Read the stored count |
| Add or find a student | O(n) | Check IDs sequentially |
| Remove a student | O(n) | Find the ID, shift records and remove one grade |
| List students, summarize grades or count a score | O(n) | Scan the active entries |

Here **n** is the current enrollment. The arrays reserve **O(c)** slots for capacity **c**. The reports use **O(1)** extra space because the number of grade bands is fixed.

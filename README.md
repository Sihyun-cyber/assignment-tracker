# Assignment Tracker

A Java console app for tracking assignments, due dates, and completion status.

## The Problem

When assignments from several classes are due around the same time, it can be
hard to remember what is due and which assignments are already finished.

## How It Works

The menu lets you add an assignment with a due date, view your assignments,
mark one as completed by its number, or exit. Enter due dates in `YYYY-MM-DD`
format. The program asks again if the format or calendar date is invalid.

The program uses Java's `Scanner` to read console input, `ArrayList` to store
assignments, and `LocalDate` to read and validate due dates. Assignments are
stored in memory and are cleared when you close the program. The app uses
Java's standard library and requires no external data sources.

![Assignment Tracker system flowchart](Assignment%20Tracker%20System%20Flowchart.drawio.png)

## Setup and Run

Install Git and a Java JDK. The program was tested with JDK 25. Run these
commands in a terminal:

```text
git clone https://github.com/Sihyun-cyber/assignment-tracker.git
cd assignment-tracker
javac Assignment.java AssignmentTracker.java
java AssignmentTracker
```

## Example

Choose `1`, enter `Math HW` as the name, and enter `2026-12-15` as the due date.
Then choose `2` to view the list.

```text
1. Math HW [Due: 2026-12-15] [Incomplete]
```

Choose `3` and enter assignment number `1` to mark it as completed. Choose `2`
again to see the updated status.

```text
1. Math HW [Due: 2026-12-15] [Completed]
```

## Roadmap

- [x] Add, view, and complete assignments
- [x] Add and validate due dates after the basic menu is working
- [ ] Save assignments to a file so they persist between runs

See the [Eisenhower Matrix](EISENHOWER_MATRIX.md) for project priorities.

## Demo

[Watch the video walkthrough](https://youtu.be/O7XAuU0L9rU)

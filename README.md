## Description
This project is perfect for Java beginners and intermediate developers who want to strengthen their Collections knowledge with a hands-on project.
A simple console-based Library Management System built using Core Java Collections Framework.
This project is designed for learning and refreshing Java Collections (List, Set, Map, Queue, Stack) with real-world use cases.

## Features

Book Management

Add new books (ensures uniqueness using HashSet)

View all available books

Member Management

Register new members (stored in HashMap)

Borrow & Return Books

Borrow books (decrease available copies)

If no copies left → member is added to a Queue (waiting list)

On return → next member in queue automatically gets the book

Borrowing History

Each member has a Stack to track borrowed books (LIFO order)

Search & Sort (Planned)

Search books by title/author using Streams

Sort books using Comparator and TreeSet

## Tech Used

Language: Java 17+ (works with Java 8 too)

Concepts: Java Collections Framework

ArrayList → store borrowed books

HashSet → unique book collection

HashMap → store members by ID

LinkedList as Queue → for waiting members

Stack → borrowing history

## 📂 Project Structure
src/
 ├── Book.java        # Book entity (with equals & hashCode)
 ├── Member.java      # Member entity with borrow/return/history
 ├── Library.java     # Core logic (add, borrow, return, queue)
 └── Main.java        # Runner class (menu-driven console app)

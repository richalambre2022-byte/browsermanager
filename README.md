Browser History and Bookmark Manager
A high-performance Java desktop application that simulates core web browser functionalities. This project focuses on the practical application of Data Structures and Algorithms (DSA) to manage navigation history, organize bookmarks, and analyze browsing traffic with maximum efficiency.

Key Features
Seamless Navigation: Industry-standard "Back" and "Forward" functionality.

Smart Bookmark Vault: Automatically categorizes and sorts bookmarks alphabetically.

Traffic Analytics: Real-time identification of the "Top 5" most visited sites.

Live Monitor: A responsive console providing real-time feedback on system operations and logic.

Professional UI: A clean, animated interface built with Java Swing.

Technical Architecture (DSA)
The project is optimized for speed using the following data structures:

Doubly Linked List: Powers navigation with O(1) time complexity.

Hash Table: Tracks site visit frequency with O(1) lookup/updates.

Red-Black Tree (TreeMap): Ensures bookmark categories are self-sorted in O(log n) time.

Max-Heap (PriorityQueue): Efficiently ranks top-tier traffic data without a full sort.

Tech Stack
Language: Java
DATA STRUCTURES: QUICK SUMMARY
Doubly Linked List

Used for: The Back and Forward buttons.

Why: It connects your history in a line, allowing you to move both ways easily without losing your place.

HashMap (Hash Table)

Used for: Counting visits for each site.

Why: It finds a URL instantly (O(1)) and updates how many times you've visited it so the analytics stay fast.

TreeMap (Red-Black Tree)

Used for: The Bookmark Vault.

Why: It automatically keeps your folders (categories) in alphabetical order, so you don't have to sort them manually.

PriorityQueue (Binary Heap)

Used for: The Top 5 Most Visited Sites.

Why: It "extracts" the biggest numbers (most visits) to the top, making it super fast to show your favorite sites.

UI Framework: Java Swing / AWT

Paradigm: Object-Oriented Programming (OOP)

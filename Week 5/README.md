# Week 5 Lab: Queue

This repository contains the completed Java solutions for all three exercises in Lab 5.

## Project structure

- `Exercise1`: Generic circular-array queue of student names
- `Exercise2`: Bank waiting line implemented with a singly linked list
- `Exercise3`: Palindrome recognition using custom array-based stack and queue classes

Each exercise is kept in its own directory because more than one exercise defines a class named `Queue` in the default package.

## Requirements

- JDK 8 or later
- A terminal or Java IDE

## Compile and run

Run each exercise from the repository root:

```bash
# Exercise 1
javac Exercise1/*.java
java -cp Exercise1 QueueUsingArrayDemo

# Exercise 2
javac Exercise2/*.java
java -cp Exercise2 BankDemo

# Exercise 3
javac Exercise3/*.java
java -cp Exercise3 PalindromeDemo
```

To remove generated `.class` files:

```bash
find . -name '*.class' -delete
```

## Exercise 1 question

After three `dequeue` operations, there is free space at the beginning of the backing array. With a linear queue that only performs `rear++`, `rear` is still at the final array index, so another enqueue tries to access an index beyond the array and causes an `ArrayIndexOutOfBoundsException`.

The solution is a **circular queue**. Both `rear` and `front` wrap around with modulo arithmetic:

```java
rear = (rear + 1) % items.length;
front = (front + 1) % items.length;
```

This implementation uses that approach, so the freed array positions can safely be reused.

## Student information

The Java source headers contain the student name and ID.


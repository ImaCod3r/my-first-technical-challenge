# My First Technical Challenge

Surely, i can't expose the entity behind this technical challenge :3
Here, i'm saving the problem that i've solved just for recordations.

## Problem

Write a Java program that, given a URL, analyzes the HTML and returns the text snippet located at the deepest level of the HTML structure.

- If there is more than one text at the same maximum level, return the first one.
- Optional (bonus): detect malformed HTML and return “malformed HTML”.

### HTML Assumptions

- HTML is divided into lines.
- Each line contains only one type: opening tag, closing tag, or text.
- Only tags with opening and closing tags (no self-closing tags).
- Tags do not have attributes.
- Indentation spaces and blank lines should be ignored.

### Technical Requirements

`Language`: Java (JDK 17).
Execution via command line.
Use of external libraries and JDK classes for HTML/XML/DOM is prohibited.
Compilation: `javac HtmlAnalyzer.java`
Execution: `java HtmlAnalyzer <url>`

Output to the console should only be one of the following options:

- Text found;
- “Malformed HTML” (if implemented);
- “URL connection error” (connection error).

## How to run

```bash
javac HtmlAnalyzer.java
java HtmlAnalyzer <url>
```

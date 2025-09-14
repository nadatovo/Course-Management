# Java Console FileSystem Project

> **Description:**
>
> A Java console application that simulates a simple file system for managing educational entities: Courses, Instructors, and Students. With this project, you can add, update, and delete courses, register instructors and students, grade courses, and view reports. The application demonstrates Java File I/O, object management, and CRUD operations in a console-based environment.

---

## Features

* Add, update, and delete Courses.
* Add Instructors and Students.
* Register Students in Courses.
* Grade Courses and assign scores.
* Display all Students, Courses, and Instructors.
* Store data in text files or structured files inside a `data/` folder.
* Basic search and sorting (e.g., by student name or course name).
* Error handling for invalid inputs.

---

## Requirements

* Java JDK 8 or higher
* (Optional) IDE such as IntelliJ IDEA or Eclipse


## How to Run

### From Terminal (without IDE)

1. Navigate to the project folder:

```bash
cd C:\path\to\JavaConsoleApp
```

2. Compile the code:

```bash
javac -d out $(find src -name "*.java")
```

> On Windows, use an alternative to `find` or compile manually from `src`.

Simpler Windows example (from inside `src` folder):

```bash
javac -d ../out com\example\app\Main.java
```

3. Run the application:

```bash
java -cp out com.example.app.Main
```

### From IDE (IntelliJ/Eclipse)

* Open the project as a Java project, mark `src` as source root, then run `Main.java`.

---

## Data Storage

* Entities can be saved as lines in text files inside the `data/` folder (e.g., `courses.txt`, `students.txt`, `instructors.txt`).
* Alternatively, use JSON format for readability (e.g., with Gson or Jackson library).

---

## Example Usage

* **Add a Course**: Enter course title, description, and Instructor ID.
* **Register a Student**: Provide Student ID and Course ID.
* **Grade a Course**: Select Course ID and input student grades.
* **View Students**: List of all students with their enrolled courses.

---

## Future Improvements

* Switch data storage from text files to JSON or a database (e.g., SQLite).
* Add a GUI (Swing/JavaFX) or REST API for a frontend.
* Implement unit tests for better code quality.
* Improve authentication and authorization (e.g., roles for students, instructors, admins).

---

## Contributing

1. Fork the repository
2. Create a feature branch: `git checkout -b feat/your-feature`
3. Commit your changes: `git commit -m "Add some feature"`
4. Push to the branch: `git push origin feat/your-feature`
5. Open a Pull Request

---

## License

This project is licensed under the MIT License — feel free to change it as needed.

---

## Contact

If you need help updating the README, adding a `.gitignore`, or creating build/run scripts, feel free to ask.

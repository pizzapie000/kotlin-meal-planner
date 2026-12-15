# Overview

I built a console-based meal planner to strengthen my ability to create practical software with Kotlin. The program allows users to add meals, view saved meals, search for meals by category, and remove meals from the planner. It also calculates useful summary information, including the total number of servings and the average preparation time.

The purpose of this software is to practice Kotlin syntax and object-oriented programming while creating a tool that could help someone organize meals for the week. The project demonstrates immutable and mutable variables, expressions, conditionals, loops, functions, classes, collections, data classes, and different uses of the `when` keyword. Input validation also makes the program more reliable and user-friendly.

The software demonstration video will be added when I am able to record the required walkthrough.

[Software Demo Video](http://youtube.link.goes.here)

# Development Environment

I developed and tested this program using Visual Studio Code, the VS Code integrated terminal, OpenJDK 21, and the Kotlin/JVM compiler. I also used shell commands to compile the Kotlin source file into an executable Java archive and run it with Java.

The program is written in Kotlin and uses only the Kotlin standard library; no external libraries are required. The `Meal` data class stores each meal's name, category, serving count, and preparation time. The `MealPlanner` class manages the mutable meal collection and user interaction. A `while` loop keeps the menu running, a `when` expression processes menu choices, and collection functions such as `filter`, `sumOf`, and `average` calculate and display useful information.

# Useful Websites

- [Kotlin Official Documentation](https://kotlinlang.org/docs/home.html)
- [Kotlin Collections Overview](https://kotlinlang.org/docs/collections-overview.html)
- [Kotlin Data Classes](https://kotlinlang.org/docs/data-classes.html)
- [Kotlin Control Flow](https://kotlinlang.org/docs/control-flow.html)
- [BYU-Idaho Kotlin Module](https://byui-cse.github.io/cse310-course/modules/language_kotlin/)

# Future Work

- Save meals to a file so they remain available after the program closes.
- Add meal editing and a weekly calendar view.
- Add ingredient lists and automatically generate a grocery list.

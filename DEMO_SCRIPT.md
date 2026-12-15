# 4–5 Minute Demo Guide

Use this as a simple outline while recording the software demo.

1. **Introduce the project (30 seconds)**
   - Explain that Meal Planner is a Kotlin console application for saving and organizing meals.
   - Mention that it can add, list, search, and remove meals.

2. **Demonstrate the program (2 minutes)**
   - List the starter meals.
   - Search for the `Dinner` category.
   - Add a meal such as `Beef Gyro`, category `Dinner`, 4 servings, and 30 minutes.
   - List meals again and point out the calculated total servings and average preparation time.
   - Remove a meal and show the updated list.

3. **Walk through the code (1.5–2 minutes)**
   - Show the `Meal` data class and explain its immutable `val` properties.
   - Show the mutable `meals` collection and explain how `add` and `removeAt` modify it.
   - Show the `while` loop and `when` expression used by the menu.
   - Point out functions such as `addMeal`, `listMeals`, and `readPositiveInt`.
   - Explain that collection functions such as `filter`, `map`, `sumOf`, and `average` calculate useful results.

4. **Close (15 seconds)**
   - Summarize that Kotlin's classes, collections, functions, loops, conditionals, and data classes work together to create a practical command-line tool.

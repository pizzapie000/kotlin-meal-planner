import java.util.Locale

data class Meal(
    val name: String,
    val category: String,
    val servings: Int,
    val prepMinutes: Int
)

class MealPlanner {
    private val meals = mutableListOf(
        Meal("Chicken Tikka Masala", "Dinner", 4, 45),
        Meal("Overnight Oats", "Breakfast", 1, 10),
        Meal("Turkey Sandwich", "Lunch", 1, 15)
    )

    fun run() {
        var isRunning = true
        println("Welcome to Meal Planner!")
        while (isRunning) {
            printMenu()
            val menuChoice = readlnOrNull()?.trim()?.toIntOrNull()
            if (menuChoice == null) {
                println("Input closed. Goodbye!")
                break
            }
            when (menuChoice) {
                1 -> addMeal()
                2 -> listMeals()
                3 -> searchByCategory()
                4 -> removeMeal()
                5 -> {
                    println("Thanks for planning your meals. Goodbye!")
                    isRunning = false
                }
                else -> println("Please choose a number from 1 to 5.")
            }
        }
    }

    private fun printMenu() {
        println("\nMenu")
        println("1. Add a meal")
        println("2. List all meals")
        println("3. Search by category")
        println("4. Remove a meal")
        println("5. Exit")
    }

    private fun addMeal() {
        val name = readText("Meal name: ")
        val category = readText("Category (Breakfast, Lunch, Dinner, Snack): ")
        val servings = readPositiveInt("Number of servings: ")
        val prepMinutes = readPositiveInt("Preparation time in minutes: ")
        meals.add(Meal(name, category.replaceFirstChar { it.uppercase() }, servings, prepMinutes))
        println("Added $name. Total meals: \${meals.size}.")
    }

    private fun listMeals() {
        if (meals.isEmpty()) {
            println("There are no meals saved yet.")
            return
        }
        println("\nSaved meals:")
        meals.forEachIndexed { index, meal ->
            println("\${index + 1}. \${meal.name} | \${meal.category} | \${meal.servings} serving(s) | \${meal.prepMinutes} minutes")
        }
        val totalServings = meals.sumOf { it.servings }
        val averagePrep = meals.map { it.prepMinutes }.average()
        println("Summary: $totalServings total servings, average preparation time \${String.format(Locale.US, "%.1f", averagePrep)} minutes.")
    }

    private fun searchByCategory() {
        val category = readText("Category to search for: ").lowercase()
        val matches = meals.filter { it.category.lowercase() == category }
        if (matches.isEmpty()) {
            println("No meals found in the $category category.")
        } else {
            println("Meals in the $category category:")
            matches.forEach { println("- \${it.name} (\${it.prepMinutes} minutes)") }
        }
    }

    private fun removeMeal() {
        listMeals()
        if (meals.isEmpty()) return
        val choice = readPositiveInt("Enter the number of the meal to remove: ")
        if (choice in 1..meals.size) {
            val removed = meals.removeAt(choice - 1)
            println("Removed \${removed.name}.")
        } else {
            println("That meal number does not exist.")
        }
    }

    private fun readText(prompt: String): String {
        while (true) {
            print(prompt)
            val input = readlnOrNull()?.trim().orEmpty()
            if (input.isNotEmpty()) return input
            println("Please enter a value.")
        }
    }

    private fun readInt(prompt: String): Int {
        print(prompt)
        return readlnOrNull()?.trim()?.toIntOrNull() ?: -1
    }

    private fun readPositiveInt(prompt: String): Int {
        while (true) {
            val value = readInt(prompt)
            if (value > 0) return value
            println("Please enter a positive whole number.")
        }
    }
}

fun main() {
    MealPlanner().run()
}

val groceryCategories = mapOf(
    "Fruits" to listOf("Apple", "Banana", "Orange", "Grapes",
        "Mango"),
    "Vegetables" to listOf("Carrot", "Broccoli", "Spinach",
        "Potato", "Onion"),
    "Dairy" to listOf("Milk", "Cheese", "Yogurt", "Butter"),
    "Snacks" to listOf("Chips", "Chocolate", "Biscuits",
        "Popcorn")
)

val shoppingList = mutableListOf<String>()

fun addItemToShoppingList(item: String) {
    if (groceryCategories.values.flatten().contains(item) && !shoppingList.contains(item)) {
        shoppingList.add(item)
        println("$item added to shopping list")
    } else {
        println("$item is not available in grocery categories or already in the shopping list")
    }
}

fun removeItemFromShoppingList(item: String) {
    if (shoppingList.contains(item)) {
        shoppingList.remove(item)
        println("$item removed from shopping list")
    } else {
        println("$item is not in the shopping list")
    }
}


fun displayShoppingList() {
    if (shoppingList.isEmpty()) {
        println("Shopping list is empty")
    } else {
        println("Shopping list:")
        for (item in shoppingList) {
            println("- $item")
        }
    }
}

fun displayShoppingListAlphabetical() {
    if (shoppingList.isEmpty()) {
        println("Shopping list is empty")
    } else {
        println("Shopping list (alphabetical):")
        for (item in shoppingList.sorted()) {
            println("- $item")
        }
    }
}

fun displayItemsStartingWith(letter: Char) {
    val filteredItems = shoppingList.filter { it.startsWith(letter, ignoreCase = true) }
    if (filteredItems.isEmpty()) {
        println("No items starting with '$letter'")
    } else {
        println("Items starting with '$letter': ")
        for (item in filteredItems) {
            println("- $item")
        }
    }
}

fun displayShoppingListByCategory(){
    for((category, items) in groceryCategories) {
        val itemsInCategory = shoppingList.filter { it in items }

        if(itemsInCategory.isNotEmpty()) {
            println(category + ":")
            for (item in itemsInCategory) {
                println("- $item")
            }
        }
    }
}

fun displayTotalUniqueItems() {
    println("Total unique items: ${shoppingList.size}")
}

fun main() {


    addItemToShoppingList("Apple")
    addItemToShoppingList("Milk")
    addItemToShoppingList("Chips")
    addItemToShoppingList("Apple")
    addItemToShoppingList("Pizza")

    println()


    displayShoppingList()

    println()


    displayShoppingListAlphabetical()

    println()


    displayItemsStartingWith('A')

    println()


    removeItemFromShoppingList("Milk")
    removeItemFromShoppingList("Banana") // not in shopping list

    println()


    displayShoppingList()

    println()


    displayShoppingListByCategory()

    println()


    displayTotalUniqueItems()
}

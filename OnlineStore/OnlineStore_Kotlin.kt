// Data class to represent a product
data class Product(val name: String, val price: Double)

// Data class to represent a payment card
data class Card(val cardNumber: String, val cardHolder: String, val expiry: String)

fun main() {
    println("Welcome to Kate's Online Store!\uD83D\uDED2")

    println("--------------------------------------------------")

    // List of available products in store
    val products = listOf(Product("Laptop", 11000.0), Product("Phone", 9000.00),
        Product("Headphones", 200.0), Product("Tv", 15000.0))

    val cart = mutableListOf<Product>()     // Cart to store products selected by the user

    // Function to display all products with their index, name, and price
    fun showProduct(){
        println("\nAvailable Products:")
        products.forEachIndexed {
            index, product ->
            println("${index + 1}. ${product.name} - R${"%.2f".format(product.price)}")
        }
    }
    showProduct()   // Display products at the start

    // Loop to allow the user to add products to the cart
    while (true){
        println("\nEnter the number of the product to add to your cart (0 to checkout): ")
        val input = readLine() ?: "0"            // Read user input; default to "0" if null
        val choice = input.toIntOrNull() ?: 0  // Convert input to integer; default to 0
        if (choice == 0)
            break                              // Exit loop if user wants to checkout
        if (choice in 1..products.size){
            val selectedProduct = products[choice - 1]    // Get product by index
            cart.add(selectedProduct)                     // Add selected product to cart
            println("${selectedProduct.name} added to your cart!")
        } else {
            println("Invalid choice, try again.")     // Handle wrong input
        }
    }
    // Display cart contents
    println("\nYour Cart:")
    cart.forEach {
        println("- ${it.name} -R${"%.2f".format(it.price)}")
    }
    // Calculate total price of all items in the cart
    val total = cart.sumOf { it.price }
         println("\nTotal: R${"%.2f".format(total)}")
         println("\nProceed to payment? (yes/no): ")      // Payment process
    val  proceed = readLine()?.lowercase()                // Read user's choice
    if (proceed == "yes"){
        println("Enter card number: ")
        val cardNumber = readLine() ?: ""
        println("Enter cart holder name: ")
        val cardHolder = readLine() ?: ""
        println("Enter expiry date (MM/YY): ")
        val expiry = readLine() ?: ""
        val mycard = Card(cardNumber, cardHolder, expiry)
        // Create card object
        println("\nPayment successful! \uD83D\uDCB3")
        println("Thank you fo shopping with us! \uD83D\uDECD\uFE0F")
    } else {
        println("Checkout cancelled.")     // User chose not to pay
    }
}



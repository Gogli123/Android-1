import kotlin.text.format

open class Account(
    val accountNumber: String,
    val ownerName: String
) {
    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("წარმატებით ჩაირიცხა თანხა")
        } else {
            println("დაფიქსირდა შეცდომა")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("წარმატებით გაიტანეთ თანხა")
        } else {
            println("დაფიქსირდა შეცდომა")
        }
    }

    fun printInfo() {
        println("Account Number: $accountNumber")
        println("Owner Name: $ownerName")
        println("Current Balance: $${"%.2f".format(balance)}")
    }
}
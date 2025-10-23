class VIPAccount(
    accountNumber: String,
    ownerName: String,
    val transactionFee: Double = 2.0
) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        val totalAmount = amount + transactionFee

        if (getBalance() >= totalAmount) {
            super.withdraw(totalAmount)
        } else {
            println("ოპერაცია ვერ შესრულდა")
        }
    }
}
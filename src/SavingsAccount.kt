class SavingsAccount(
    accountNumber: String,
    ownerName: String
) : Account(accountNumber, ownerName) {

    companion object {
        const val WITHDRAWAL_LIMIT = 500.0
    }

    override fun withdraw(amount: Double) {
        if (amount > WITHDRAWAL_LIMIT) {
            println("გატანა ვერ მოხერხდა რადგან გადასცდა მაქსიმალურ ლიმიტს 500$-ს")
        } else {
            super.withdraw(amount)
        }
    }
}
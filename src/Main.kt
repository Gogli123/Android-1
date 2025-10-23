fun main() {
    val acc1 = SavingsAccount("S101", "გიორგი გ.")
    val acc2 = VIPAccount("V202", "მარიამი ა.")

    acc1.deposit(1000.0)
    acc1.withdraw(300.0)  // (უნდა იმუშაოს)
    acc1.withdraw(600.0)  // (არ უნდა იმუშაოს ლიმიტის გამო)

    acc2.deposit(1000.0)
    acc2.withdraw(50.0)  // (უნდა გამოაკლოს $50 + $2 = 52)
    acc2.printInfo()

    val accounts: List<Account> = listOf(acc1, acc2)
    for (account in accounts) {
        account.deposit(50.0)  // გამოიძახებს მშობლის მეთოდს
        account.printInfo()
    }
}
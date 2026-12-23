
class BankAccount(val accountID: String, var balance: Double) {

    constructor() : this("Unknown", 0.0)

    fun deposit(amount: Double) {
        if (amount <= 0) {
            println("Error: Amount must be positive")
            return
        }
        balance += amount
        println("Deposited $amount -> New balance: $balance")
    }

    fun withdraw(amount: Double) {
        if (amount <= 0) {
            println("Error: Amount must be positive")
        } else if (amount > balance) {
            println("Error: Insufficient balance to withdraw $amount")
        } else {
            balance -= amount
            println("Withdrew $amount -> New balance: $balance")
        }
    }
}


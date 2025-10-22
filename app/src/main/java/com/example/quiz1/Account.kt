package com.example.quiz1

open class Account(
    val accountNumber: String,
    val ownerName:String,

    ){
    private var balance:Double = 0.0

    fun getBalance():Double{
        return balance
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("შეტანილია $amount ლარი. ახალი ბალანსი: $balance ლარი.")
        } else {
            println(" ოპერაცია ვერ შესრულდა ")
        }
    }
    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println(" გამოტანილია $amount ლარი. დარჩენილი ბალანსი: $balance ლარი.")
        } else {
            println("ოპერაცია ვერ შესრულდა")
        }
    }

    fun printInfo(){
        println("ანგარიში:$accountNumber")
        println("მფლობელი:$ownerName")
        println("ბალანსი:$balance")
    }
}
class savingAccounts(accountNumber: String,ownerName: String)
    :Account(accountNumber,ownerName) {
    override fun withdraw(amount: Double) {
        if (amount > 500) {
            println("ერთჯერადად მხოლოდ 500 ლარის გატანა შეგიძლია")
        } else {
            super.withdraw(amount)
        }
    }

    class VIPAccount(
        accountNumber: String,
        ownerName: String,
        private val transactionFee: Double = 2.0
    ) : Account(accountNumber, ownerName) {

        override fun withdraw(amount: Double) {
            val totalAmount = amount + transactionFee
            if (getBalance() >= totalAmount) {
                println("თანხა = $amount ლარი + საკომისიო = $transactionFee ლარი.")
                super.withdraw(totalAmount)
            } else {
                println("VIP ოპერაცია ვერ შესრულდა")
            }
        }
    }


    fun main() {
        val acc1 = savingAccounts("S101", "გიორგი გ.")
        val acc2 = VIPAccount("V202", "მარიამი ა.")

        println("SavingsAccount")
        acc1.deposit(1000.0)
        acc1.withdraw(300.0)
        acc1.withdraw(600.0)
        acc1.printInfo()

        println("\nVIPAccount")
        acc2.deposit(1000.0)
        acc2.withdraw(50.0)
        acc2.printInfo()

        println("\nპოლიმორფიზმი")
        val accounts: List<Account> = listOf(acc1, acc2)
        for (account in accounts) {
            account.deposit(50.0)
            account.printInfo()
        }

    }
}


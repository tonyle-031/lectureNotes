// #Sireum #Logika

//∀ ∃

import org.sireum._

var balance: Z = 0
var elite: B = F
val eliteMin: Z = 1000000 // $1M is the minimum balance for elite members

//these are the global invariants (checks if it's true initially)
@spec def inv = Invariant(
    // account balance must never be negative
  balance >= 0,

    // elite status tracks balance to be at least the 1,000,000 threshold
  elite == (balance >= eliteMin)
)

def deposit(amount: Z): Unit = {
    // what is an unwritten precondition about the global invariants?

    // balance >= 0, elite == (balance >= eliteMin)

    // what is an unwritten postcondition about the global invariants?

    // balance >= 0, elite == (balance >= eliteMin)

    Contract (
        Requires(amount >= 0),
        Modifies(balance, elite),
        Ensures(
            balance == In(balance) + amount,
            // no need to say anything about elite, 
            // since it's an unwritten postcondition and checkeds
        )

    )

    balance = balance + amount

    if (balance >= eliteMin) {
        elite = true
    }
}

def withdraw(amount: Z): Unit = {
    // what is an unwritten precondition about the global invariants?

    // balance >= 0, elite == (balance >= eliteMin)

    // what is an unwritten postcondition about the global invariants?

    // balance >= 0, elite == (balance >= eliteMin)
    
    Contract (
        Requires(amount <= balance),
        Modifies(balance, elite),
        Ensures(
            balance == In(balance) - amount
        )
    )

    balance = balance - amount

    if (balance >= eliteMin) {
        elite = true
    } else {
        elite = false
    }
}

//////////////// Test code /////////////////////

deposit(500000)
assert(balance == 500000 & !elite)
deposit(600000)
assert(balance == 1100000 & elite)
withdraw(150000)
assert(balance == 950000 & !elite)
deposit(200000)
assert(balance == 1150000 & elite)
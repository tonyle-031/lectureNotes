// #Sireum #Logika

import org.sireum._

def mult(x: Z, y: Z): Z = {
    Contract(
        Requires(y >= 0),
        Ensures(Res[Z] == x*y)
    )

    var sum: Z = 0
    var count: Z = 0

    //measure of work? (how many more iterations left?)
    //initially?
    //after 1 iteration?

    //in general?

    while (count < y) {
        Invariant(
            Modifies(sum, count),
            count <= y,
            sum == x*count
        )

        sum = sum + x
        count = count + 1


        //measure should decrease with each iteration
            //does it?

        //when I have no work left, then my loop should be done
            //is it?
    }

    return sum
}

/*

Use induction to prove that multRec(x, y) terminates for all 
nonnegative integers y (y >= 0)

-Base case. We must prove that multRec (x, y) terminates at y == 0 (the smallest integer in our domain)
We immediately return in this case, so the function terminates.

-Inductive step. We assume the inductive hypothesis that: multRec(x, k) 
terminates for some fixed k >= 0. We must prove that multRec(x, k+1) terminates.
We would go into the else branch, since k+1 is >= 1. The recursive call would be multRec(x, (k+1)-1),
which is really multRec(x, k), which terminates from our inductive hypothesis. 
The function then returns, so we terminate here as well.

*/


def multRec(x: Z, y: Z): Z = {
    Contract(
        Requires(y >= 0),
        Ensures(Res[Z] == x*y)
    )

    var answer: Z = 0

    if (y == 0) {
        answer = 0
    } else {
        var temp: Z = mult(x, y-1)
        answer = x + temp
    }

    return answer
}

def collatz(n: Z): Z = {
    Contract(
        Requires(n > 0),
        Ensures(Res[Z] == 1)
    )

    //what if n is 52?
    //cur = ?

    var cur: Z = n
    while (cur > 1) {
        Invariant(
            Modifies(cur),
            cur >= 1        //what else could we say?
        )

        if (cur % 2 == 0) {
            cur = cur / 2
        } else {
            cur = 3 * cur + 1
        }
    }

    return cur
}
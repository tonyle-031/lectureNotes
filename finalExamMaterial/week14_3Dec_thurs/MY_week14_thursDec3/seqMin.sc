// #Sireum #Logika

//∀ ∃

import org.sireum._

//return the smallest element in list
def min(list: ZS): Z = {
    //contract?

    Contract (
        Requires(list.size >= 1),
        Ensures(
            // what I am returning is less than or equal to all elements
            All(0 until list.size)(k => (Res[Z] <= list(k))),
            
            // what I am returning IS actually in the element
            Exists(0 until list.size)(k => Res[Z] == list(k)) 
        )
    )

    var small: Z = list(0)
    var i: Z = 1
    
    while (i < list.size) {
        //invariant?
        Invariant (
            Modifies(i, small),

            // bounding the loop counter
            i >= 1,
            i <= list.size,

            // don't need to say the size doesn't change, we're not modifying the list.

            // small realy is the smallest elements we've looked at.
            All(0 until i)(k => (small <= list(k))),
            
            // small is an element i've looked at so far.
            Exists(0 until i)(k => small == list(k)) 

        )

        if (list(i) < small) {
            small = list(i)
        }
        i = i + 1
    }

    return small
}

////////////// Calling code ///////////////////

var test: ZS = ZS(8,1,0,10,9,2,0)
var testMin: Z = min(test)

//what should testMin be?
assert(testMin == 0)
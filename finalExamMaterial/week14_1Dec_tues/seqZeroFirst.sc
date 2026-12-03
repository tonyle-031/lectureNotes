// #Sireum #Logika

import org.sireum._

//"Unit" is like a void return type
def makeFirstZero(seq: ZS): Unit = {
  //how would we write the function contract?
    //what do we want to require of seq?
    //how can we describe how seq will change?
  
  Contract (
    Requires(seq.size >= 1),
    Modifies(seq),
    Ensures(
      seq(0) == 0,
      All(1 until seq.size) (k => seq(k) == In(seq)(k))
    )
    // In(seq(k)) what the sequence was before the function call
    // seq(k) is what the sequence is after the function execution 
  )


  //what should the code do?
  seq(0) = 0
}

///// Test code ///////////

var nums: ZS = ZS(1,2,3)
makeFirstZero(nums)

//---> what should we assert?
assert(nums == ZS(0, 2, 3))
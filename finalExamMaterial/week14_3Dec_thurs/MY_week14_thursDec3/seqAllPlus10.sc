// #Sireum #Logika

//∀ ∃

import org.sireum._

//add 10 to all elements
def allPlus10(nums: ZS): Unit = {
  //function contract?
  Contract(
    // no requires, if there are 0 elements, technically we already set them all to 10.
    Modifies(nums),
    Ensures(
      // need to describe all values in nums at the end of the function execution
      All(0 until nums.size)(k => nums(k) == 10),
    )
  )

  var i: Z = 0
  while (i < nums.size) {
    //loop invariant block?

    nums(i) = nums(i) + 10
    i = i + 1
  }
}

///////////////////////////

var test: ZS = ZS(4,1,3,8,10,2)

allPlus10(test)

//what do we want to assert?
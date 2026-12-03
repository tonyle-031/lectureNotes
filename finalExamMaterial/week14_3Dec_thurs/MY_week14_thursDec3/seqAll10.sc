// #Sireum #Logika

import org.sireum._

//set all elements to 10
def all10(nums: ZS): Unit = {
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
    Invariant(
      Modifies(i, nums),
      // bound the loop counter.
      i >= 0,
      i <= nums.size,

      // we have to declare that our sequence (nums) is fixed sized.
      nums.size == In(nums).size,

      // say what has changed in the sequence
      All(0 until i) (k => (nums(k) == 10))
    )

    nums(i) = 10
    i = i + 1
  }
}

///////////////////////////

var test: ZS = ZS(4,1,3,8,10,2)

all10(test)

//what do we want to assert?
assert(test == ZS(10, 10, 10, 10, 10, 10))
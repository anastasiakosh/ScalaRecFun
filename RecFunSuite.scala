package recfun

class RecFunSuite extends munit.FunSuite:
  import RecFun.*

  // ------ balance tests -----------------------------------------------------

  test("balance: '(if (zero? x) max (/ 1 x))' is balanced") {
    assert(balance("(if (zero? x) max (/ 1 x))".toList))
  }

  test("balance: 'I told him ...' is balanced") {
    assert(balance("I told him (that it's not (yet) done).\n(But he wasn't listening)".toList))
  }

  test("balance: ':-)' is unbalanced") {
    assert(!balance(":-)".toList))
  }

  test("balance: counting is not enough") {
    assert(!balance("())(".toList))
  }

  // ------ balance edge cases -----------------------------------------------

  test("balance: empty string is balanced") {
    assert(balance("".toList))
  }

  test("balance: single '(' is unbalanced") {
    assert(!balance("(".toList))
  }

  test("balance: single ')' is unbalanced") {
    assert(!balance(")".toList))
  }

  test("balance: multiple nested parentheses") {
    assert(balance("((()))".toList))
  }

  test("balance: mixed characters with unbalanced parentheses") {
    assert(!balance("(abc(def)".toList))
  }

  test("balance: parentheses closed too early") {
    assert(!balance("())(()".toList))
  }

  // ------ countChange tests -------------------------------------------------

  test("countChange: example given in instructions") {
    assertEquals(countChange(4,List(1,2)), 3)
  }

  test("countChange: sorted CHF") {
    assertEquals(countChange(300,List(5,10,20,50,100,200,500)), 1022)
  }

  test("countChange: no pennies") {
    assertEquals(countChange(301,List(5,10,20,50,100,200,500)), 0)
  }

  test("countChange: unsorted CHF") {
    assertEquals(countChange(300,List(500,5,50,100,20,200,10)), 1022)
  }

  test("countChange: zero money should return 1") {
    assertEquals(countChange(0, List(1, 2, 5)), 1)
  }

  test("countChange: negative money should return 0") {
    assertEquals(countChange(-5, List(1, 2)), 0)
  }

  test("countChange: no coins should return 0 for positive money") {
    assertEquals(countChange(5, Nil), 0)
  }

  test("countChange: no coins but zero money should return 1") {
    assertEquals(countChange(0, Nil), 1)
  }

  test("countChange: large coin only") {
    assertEquals(countChange(5, List(10)), 0)
  }

  test("countChange: one coin repeated sum") {
    assertEquals(countChange(4, List(1)), 1)
  }

  // ------ pascal tests ------------------------------------------------------

  test("pascal: col=0,row=2") {
    assertEquals(pascal(0, 2), 1)
  }

  test("pascal: col=1,row=2") {
    assertEquals(pascal(1, 2), 2)
  }

  test("pascal: col=1,row=3") {
    assertEquals(pascal(1, 3), 3)
  }

  // edges of a triangle
  test("pascal: top of triangle (col=0,row=0)") {
    assertEquals(pascal(0, 0), 1)
  }

  test("pascal: invalid column (col > row)") {
    assertEquals(pascal(3, 2), 0)
}

  test("pascal: middle of row 4") {
    assertEquals(pascal(2, 4), 6)
  }

  test("pascal: last element in a row") {
    assertEquals(pascal(4, 4), 1)
  }

  import scala.concurrent.duration.*
  override val munitTimeout = 10.seconds

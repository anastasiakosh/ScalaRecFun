package recfun

object RecFun extends RecFunInterface:

  def main(args: Array[String]): Unit =
    println("Pascal's Triangle")
    for row <- 0 to 10 do
      for col <- 0 to row do
        print(s"${pascal(col, row)} ")
      println()

  /**
   * Exercise 1
   */
  def pascal(c: Int, r: Int): Int =
    if c == 0 || c == r then 1
    else if (c < 0 || c > r) then 0
    else pascal(c - 1, r - 1) + pascal(c, r - 1)

  /**
   * Exercise 2
   */

  def balance(chars: List[Char]): Boolean =
    def loop(rest: List[Char], open: Int): Boolean =
      if open < 0 then false
      else if rest.isEmpty then open == 0
      else
        rest.head match
          case '(' => loop(rest.tail, open + 1)
          case ')' => loop(rest.tail, open - 1)
          case _ => loop(rest.tail, open)
    loop(chars, 0)

  /**
   * Exercise 3
   */
  def countChange(money: Int, coins: List[Int]): Int =
    if money == 0 then 1
    else if money < 0 || coins.isEmpty then 0
    else
      countChange(money, coins.tail) + countChange(money - coins.head, coins)
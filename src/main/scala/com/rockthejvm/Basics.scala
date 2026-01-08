package com.rockthejvm

object Basics extends App{
  val something : Int = 123 // mentioning type is optional

  // regular types - Int, Boolean, Char, Doubles, Float, String

  // string operations
  val thing : String = "try" + " " + "me !!"
  val interPolatedString : String = s"Wanna $thing??"
  println(interPolatedString)

  // expression - structures that can be reduced to a value
  // when you define a val, the right hand side can be any expression, or u can just give value over there as well
  val additionOfNumbers : Int = 12345 + 98765
  println(additionOfNumbers)

  // In scala, we use the values and compose those values to obtain the other values

  // if-expression
  val ifExpression : Boolean = if (additionOfNumbers > 10) true else false
  println(ifExpression)

  // Reading input from user
  import scala.io.StdIn._ // standard object that provides various ways of reading an input
//  println("Please enter inputs here - \n")
//  val commonWay = readLine() // reads entire line of text entered by the user, until the next-line character arrives
//  println(s"Most Common Way to read a user input, it reads every input as string - $commonWay")
//
//  val readingParticularType1 = readDouble()
//  println(s"This will read type Double as input - $readingParticularType1")
//
//  val readingParticularType2 = readInt()
//  println(s"This will read integers as input - $readingParticularType2")

//  val readingParticularType3 = readChar()
//  val readingParticularType4 = readShort()
//  val readingParticularType5 = readByte() // ranges from -128 to 127 inclusive
//  val readingParticularType6 = readFloat()
//  val readingParticularType7 = readLong()
//  val readingParticularType8 = readBoolean()

//  println(s" similarly for others - Char - $readingParticularType3, Short - $readingParticularType4, Byte - $readingParticularType5, Float - $readingParticularType6, Long - $readingParticularType7, Boolean - $readingParticularType8")

//  when working with java libraries we might be using java.util.scanner

  val chainedIfExpression =
    if (additionOfNumbers < 12) // 'then' keyword is not used in scala 2.12 then only can be used in scala 3 or above
      "Number is raally small" // also condition after if statement should be in Parentheses
    else if (additionOfNumbers < 100)
      "Number is not that big"
    else if (additionOfNumbers < 1000)
      "okk its big but not more than 1000"
    else if (additionOfNumbers == 0)
      "Broo Number is Zeroo - 0"
    else
      "Okk Fine, its very Big!!"

  println(chainedIfExpression)

  // code block
  val codeBlock = {
    val number1 = 1233

    // final value of the block is the value of last expression
    number1 + 1110000
  }
  println(codeBlock)

  // define a function
  def function1(a : String, b: String) : String = {
    a + " meets " + b
  }
//  def Function1(a : String, b: String) : String =
//    a + " meets " + b        // This also works fine without curly braces
  val a = "Tiger"
  val b = "Lion"
  println(function1(a,b))

  // recursive function
  def factorial(n : Int) : Int =
    if (n==0 || n==1) // or operator in scala 2.12 or 2.13 is used by using || {double pipe operator} or you could also use | {single pipe operator} but it is mostly used for pattern matching
      1
    else
      n * factorial(n-1)

  println(factorial(10))

  // In Scala we don't use loops or iterations we use RECURSION !!

  // Unit Type - it has no meaningful values, and only value that it returns is - ()
  def unitTypeFunction(): Unit =
    println("an unit type function")

  unitTypeFunction()
}
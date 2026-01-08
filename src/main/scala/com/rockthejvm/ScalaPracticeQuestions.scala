package com.rockthejvm

object ScalaPracticeQuestions extends App{
  // pract 1. Write a Scala program to print "Hello, world" and version of the Scala language.
  class pract1 {
    def printing() = {
      println("Hello, World")
      println("Scala Version -", util.Properties.versionString)
    }
  }

  // Write a Scala program to compute the sum of the two given integer values. If the two values are the same, then return triples their sum.
  class pract2 {
    def summationAndTriple(a:Int, b:Int):Int =
      if (a==b) {a+b * 3}
      else
        a+b
  }

  // Write a Scala program to get the absolute difference between n and 51. If n is greater than 51 return triple the absolute difference.
  class pract3 {
    def differenceAndTriple(n:Int) :Int = {
      if (n > 51) {
        Math.abs(n-51)*3
      }
      else
        Math.abs(51-n)
    }
  }

  // Write a Scala program to check two given integers, and return true if one of them is 30 or if their sum is 30.
  class pract4 {
    def checkTwoIntegers(a :Int, b:Int) : Boolean = {
      if (a==30 || b==30 || a+b == 30) {
        true
      }
      else
        false
    }
  }






  val p1 = new pract1().printing()

  val p2 = new pract2().summationAndTriple(12,13)
  println(s"Sum of 2 numbers : $p2")
  val p2_1 = new pract2().summationAndTriple(12,12)
  println(s"Sum and Triple of 2 equal numbers : $p2_1")

  val p3 = new pract3().differenceAndTriple(54)
  println(s"absolute difference and triple of 54 and 51 is $p3")
  val p3_1 = new pract3().differenceAndTriple(24)
  println(s"absolute difference of 24 and 51 is $p3_1")

  val p4 = new pract4().checkTwoIntegers(12,18)
  if (p4) {
    println("Either one of the number is 30 or their sum is 30")
  }
  else
    println("Neither the numbers or nor the sum of those number is 30")
  val p4_1 = new pract4().checkTwoIntegers(15,12)
  if (p4_1) {
    println("Either one of the number is 30 or their sum is 30")
  }
  else
    println("Neither the numbers or nor the sum of those number is 30")
  val p4_2 = new pract4().checkTwoIntegers(30,143)
  if (p4_2) {
    println("Either one of the number is 30 or their sum is 30")
  }
  else
    println("Neither the numbers or nor the sum of those number is 30")


}



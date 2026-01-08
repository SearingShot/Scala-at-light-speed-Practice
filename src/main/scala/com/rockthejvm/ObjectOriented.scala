package com.rockthejvm

object ObjectOriented extends App{

  // class and its instance
  class Animal {
    // Defining Fields
    val Type = "Animal"

    // Defining Methods
    def eat(): Unit =
      println("Eating Food")
  }

  val animal = new Animal
  animal.eat()

  // Inheritance
  class Dog (val name : String) extends Animal { // class definition is also the constructor definition
    // In scala, we must use curly braces {} for defining class body, not a colon :
    // but if class body is not there then u can just mention the class definition like this - class Dog extends Animal
//    override def eat() : Unit = // overriding the function of parent class with override keyword
//      println("Dog eats Doggies Food")
  }

  val dog = new Dog("Jacky")
  println(dog.Type)
  println(dog.name) // constructor arguments are not fields by default, hence to initialize those constructor arguments
  // they should be initialized by using 'val' keyword in class definition/constructor definition
  dog.eat()

  // Subtype Polymorphism
   // also called inclusion polymorphism or dynamic polymorphism
  // a concept that allows objects of different classes to be treated as instances of common supertype

  // When we create an instance of a child class but assign it to a reference (or variable) of the parent class type,
  //and then call an inherited or overridden method through that reference —
  //the method of the child class is called at runtime (not compile time),
  //thanks to dynamic binding (also known as late binding).
  //
  //This runtime behavior — where the same parent type can point to different subclass objects and execute their respective implementations —
  //is called Subtype Polymorphism. or dynamic dispatch or runtime polymorphism or inclusion polymorphism

  trait Animal1 { // trait can act as an Abstract class
    def speak():Unit
  }

  class Tiger extends Animal1 {
    override def speak(): Unit = {
      println("Roars!!!")
    }
  }

  class Cat extends Animal1 {
    override def speak(): Unit = {
      println("Meowww!!!!!")
    }
  }

  val animal1 : Animal1 = new Tiger()
  animal1.speak()

  // val animal2 : Animal1 = new Cat()
  // animal2.speak()

  // note : Subtype Polymorphism applies to methods not fields
  // method calls are run-time bound ( dynamic binding ), While field access (Val/Var) are compile-time bound ( static binding )

  // when you access a field (variable/member), it is determined by the declared type of reference not the actual object type
  // field or Val are resolved by the declared type of the reference

  trait Animal2 {
    def sound() :Unit
    val Sound : String = "sound"
  }

  class Tiger2 extends Animal2 {
    override def sound():Unit = {
      println("TIger Roars !!!")
    }
    override val Sound :String = "Roars!!"
  }

  val t : Animal2 = new Tiger2()
  t.sound()  // Roars!!
  println(t.Sound)  // sound

  // Because method calls are runtime bind, and field access like val and var are compile time bind.

  // Abstract Class



}

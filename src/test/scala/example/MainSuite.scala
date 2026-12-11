package example

class MainSuite extends munit.FunSuite:
  test("greeting") {
    assertEquals(Main.greeting("World"), "Hello, World!")
  }

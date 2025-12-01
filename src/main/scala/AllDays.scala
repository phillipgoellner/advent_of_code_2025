package com.pgoellner

object AllDays {
  @main def runAllDays(): Unit = {
    val puzzleInput = os.read(os.pwd / "src" / "main" / "resources" / "day01.txt")

    println("===== DAY 01 =====")
    println(s"Result part 1: ${Day01.part1(puzzleInput)}")
    println(s"Result part 2: ${Day01.part2(puzzleInput)}")
  }
}

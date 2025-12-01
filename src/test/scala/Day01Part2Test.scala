package com.pgoellner

import org.scalatest.flatspec.AnyFlatSpec

class Day01Part2Test extends AnyFlatSpec {
  private val input =
    """L68
      |L30
      |R48
      |L5
      |R60
      |L55
      |L1
      |L99
      |R14
      |L82""".stripMargin

  "amount of 0 positions" should "be 6" in {
    assert(Day01.part2(input) == 6)
  }

  "AggregatedRotationSequence" should "translate right rotation" in {
    val actual = AggregatedRotationSequence(50, 0).rotateWithMethod0x434C49434B(Rotation(Direction.Right, 1000))
    assert(actual == AggregatedRotationSequence(50, 10))
  }

  "AggregatedRotationSequence" should "translate right rotation2" in {
    val actual = AggregatedRotationSequence(50, 0).rotateWithMethod0x434C49434B(Rotation(Direction.Right, 653))
    assert(actual == AggregatedRotationSequence(3, 7))
  }

  "AggregatedRotationSequence" should "translate starting on 0" in {
    val actual = AggregatedRotationSequence(0, 0).rotateWithMethod0x434C49434B(Rotation(Direction.Left, 847))
    assert(actual == AggregatedRotationSequence(53, 8))
  }

  "AggregatedRotationSequence" should "rotating over and ending on 0" in {
    val actual = AggregatedRotationSequence(99, 0).rotateWithMethod0x434C49434B(Rotation(Direction.Right, 101))
    assert(actual == AggregatedRotationSequence(0, 2))
  }

  "AggregatedRotationSequence" should "rotating over once left" in {
    val actual = AggregatedRotationSequence(5, 0).rotateWithMethod0x434C49434B(Rotation(Direction.Left, 101))
    assert(actual == AggregatedRotationSequence(4, 1))
  }
}

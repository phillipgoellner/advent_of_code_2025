package com.pgoellner

import org.scalatest.flatspec.AnyFlatSpec

class Day01Part1Test extends AnyFlatSpec {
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

  "amount of 0 positions" should "be 3" in {
    assert(Day01.part1(input) == 3)
  }

  "AggregatedRotationSequence" should "translate right rotation" in {
    val actual = AggregatedRotationSequence(50, 0).rotate(Rotation(Direction.Right, 1))
    assert(actual == AggregatedRotationSequence(51, 0))
  }

  "AggregatedRotationSequence" should "translate left rotation" in {
    val actual = AggregatedRotationSequence(50, 0).rotate(Rotation(Direction.Left, 1))
    assert(actual == AggregatedRotationSequence(49, 0))
  }

  "AggregatedRotationSequence" should "over-rotate right" in {
    val actual = AggregatedRotationSequence(50, 0).rotate(Rotation(Direction.Right, 51))
    assert(actual == AggregatedRotationSequence(1, 0))
  }

  "AggregatedRotationSequence" should "over-rotate left" in {
    val actual = AggregatedRotationSequence(50, 0).rotate(Rotation(Direction.Left, 51))
    assert(actual == AggregatedRotationSequence(99, 0))
  }

  "AggregatedRotationSequence" should "land exactly on 0" in {
    val actual = AggregatedRotationSequence(50, 0).rotate(Rotation(Direction.Left, 50))
    assert(actual == AggregatedRotationSequence(0, 1))
  }

  "AggregatedRotationSequence" should "rotation with more than 100 left" in {
    val actual = AggregatedRotationSequence(50, 0).rotate(Rotation(Direction.Left, 500))
    assert(actual == AggregatedRotationSequence(50, 0))
  }

  "AggregatedRotationSequence" should "rotation with more than 100 right" in {
    val actual = AggregatedRotationSequence(50, 0).rotate(Rotation(Direction.Right, 500))
    assert(actual == AggregatedRotationSequence(50, 0))
  }
}

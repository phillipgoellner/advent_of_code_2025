package com.pgoellner

import scala.jdk.StreamConverters.*

object Day01:
  def part1(input: String): Int =
    input
      .lines
      .map(parseOneLine)
      .toScala(List)
      .foldLeft(AggregatedRotationSequence(50, 0))((aggregator, rotation) => aggregator.rotate(rotation))
      .timesOnZero

  def part2(input: String): Int =
    input
      .lines
      .map(parseOneLine)
      .toScala(List)
      .foldLeft(AggregatedRotationSequence(50, 0))((aggregator, rotation) => aggregator.rotateWithMethod0x434C49434B(rotation))
      .timesOnZero


case class AggregatedRotationSequence(startingPosition: Int, timesOnZero: Int):
  def rotate(rotation: Rotation): AggregatedRotationSequence = {
    val newPosition = loopRotate(startingPosition, rotation.direction, rotation.clicks)
    AggregatedRotationSequence(newPosition, timesOnZero + (if (newPosition == 0) 1 else 0))
  }

  private def loopRotate(start: Int, direction: Direction, clicks: Int): Int = {
    var newPosition = direction match {
      case Direction.Left => start - clicks
      case Direction.Right => start + clicks
    }

    while (newPosition > 99) {
      newPosition -= 100
    }
    while (newPosition < 0) {
      newPosition += 100
    }

    newPosition
  }

  def rotateWithMethod0x434C49434B(rotation: Rotation): AggregatedRotationSequence = {
    val (newPosition, timesOn0) = loopRotateAndCount0s(startingPosition, rotation.direction, rotation.clicks)
    val newTimesOnZero = timesOnZero + timesOn0

    AggregatedRotationSequence(newPosition, newTimesOnZero)
  }

  private def loopRotateAndCount0s(start: Int, direction: Direction, clicks: Int): (Int, Int) = {
    if (direction == Direction.Left) {
      val effectiveClicks = clicks % 100
      val underflowCount = clicks / 100

      if (effectiveClicks >= start) {
        if (start == 0)
          (((start - effectiveClicks) + 100) % 100, underflowCount)
        else
          (((start - effectiveClicks) + 100) % 100, 1 + underflowCount)
      } else
        (start - effectiveClicks, underflowCount)
    } else {
      val newPosition = start + clicks
      (newPosition % 100, newPosition / 100)
    }
  }


case class Rotation(direction: Direction, clicks: Int)

enum Direction:
  case Left, Right


def parseOneLine(line: String): Rotation = line.charAt(0) match {
  case 'L' => Rotation(Direction.Left, Integer.parseInt(line.substring(1)))
  case _ => Rotation(Direction.Right, Integer.parseInt(line.substring(1)))
}

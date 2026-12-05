// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.Conveyor;
import frc.robot.subsystems.Drive;
import frc.robot.subsystems.ExampleSubsystem;
import frc.robot.subsystems.Intake;

public final class Autos {
  // The drive time needs to be tuned
  public static final double DISTANCE_TO_FLUX_GRID_INCHES = 54.5;
  public static final double DRIVE_TIME_SECONDS = 2.5;

  // Tunables
  public static final double DRIVE_SPEED = 0.5;
  public static final double FORWARD_TIME_SECONDS = 2.5;
  public static final double RETURN_TIME_SECONDS = 2.5;
  public static final double INTAKE_SPEED = 0.7;
  public static final double INTAKE_TIME_SECONDS = 2.5;
  public static final double SCORE_TIME_SECONDS = 3.0;

  public static final double ESTIMATED_TOTAL_SECONDS =
      2 * SCORE_TIME_SECONDS + FORWARD_TIME_SECONDS + INTAKE_TIME_SECONDS + RETURN_TIME_SECONDS;

  /** Example static factory for an autonomous command. */
  public static Command exampleAuto(ExampleSubsystem subsystem) {
    return Commands.sequence(subsystem.exampleMethodCommand(), new ExampleCommand(subsystem));
  }

  /**
   * Drives straight for a set time */
  private static Command driveFor(Drive drive, double speed, double seconds) {
    return Commands.run(() -> drive.drive(speed, 0.0), drive)
        .withTimeout(seconds)
        .finallyDo(() -> drive.drive(0.0, 0.0));
  }

  /** Runs the conveyor to deposit the held Flux into the Power Port */
  public static Command shootPreloadAuto(Drive drive, Conveyor conveyor) {
    return Commands.startEnd(conveyor::startConveyor, conveyor::stopConveyor, conveyor)
        .withTimeout(SCORE_TIME_SECONDS).withName("ScorePowerPort");
  }

  /** Crosses the Alliance Zone */
  public static Command leaveAllianceZone(Drive drive) {
    return driveFor(drive, DRIVE_SPEED, FORWARD_TIME_SECONDS).withName("LeaveZone");
  }

  /** Stops on the Flux and intakes it. The conveyor helps pull it into the robot. */
  public static Command intakeFromField(Conveyor conveyor, Intake intake) {
    return Commands.parallel(
        Commands.startEnd(
            () -> intake.setIntakeSpeed(INTAKE_SPEED), intake::stopIntake, intake),
        Commands.startEnd(conveyor::startConveyor, conveyor::stopConveyor, conveyor))
        .withTimeout(INTAKE_TIME_SECONDS).withName("IntakeFromField");
  }

  /** Backs up to the Power Port and deposits the second Flux */
  public static Command returnAndScore(Drive drive, Conveyor conveyor) {
    return Commands.sequence(
        driveFor(drive, -DRIVE_SPEED, DRIVE_TIME_SECONDS),
        shootPreloadAuto(drive, conveyor));
  }

  public static Command Auto(Drive drive, Conveyor conveyor, Intake intake) {
    return Commands.sequence(
        shootPreloadAuto(drive, conveyor), // +3 Power Port
        leaveAllianceZone(drive), // +3 cross line
        intakeFromField(conveyor, intake), // +2 intake
        returnAndScore(drive, conveyor)); // +3 Power Port
  }

  private Autos() {
    throw new UnsupportedOperationException("This is a utility class!");
  }
}
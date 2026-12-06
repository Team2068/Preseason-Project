// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot.commands;

import org.wpilib.command2.Command;
import first.robot.utility.IO;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class shoot extends Command {

  public IO io;

  /** Creates a new shoot. */
  public shoot(IO io) {
    // Use addRequirements() here to declare subsystem dependencies.
    this.io = io;
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    io.shooter.pivotAngle(60);
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    if ((Math.abs(io.shooter.getAngle()) - 60) <= 2) {
      io.shooter.setRPM(5000);
    }
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    io.shooter.stopShooter();
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}

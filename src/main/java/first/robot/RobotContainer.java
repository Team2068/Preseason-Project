// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import org.wpilib.command2.Command;
import org.wpilib.command2.Commands;

// converting below:

import com.pathplanner.lib.auto.AutoBuilder;
import com.reduxrobotics.canand.CanandEventLoop;

// import edu.wpi.first.cameraserver.CameraServer;
import org.wpilib.vision.stream.CameraServer;

// import edu.wpi.first.cscore.HttpCamera;
import org.wpilib.vision.camera.HttpCamera;

// import edu.wpi.first.math.geometry.Pose2d;
import org.wpilib.math.geometry.Pose2d;

// import edu.wpi.first.math.geometry.Rotation2d;
import org.wpilib.math.geometry.Rotation2d;

// import edu.wpi.first.math.geometry.Translation2d;
import org.wpilib.math.geometry.Translation2d;

// import edu.wpi.first.networktables.NetworkTableInstance;
import org.wpilib.networktables.NetworkTableInstance;

// import edu.wpi.first.networktables.StructPublisher;
import org.wpilib.networktables.StructPublisher;

/* import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard; 
el dashboard esta gone */
import org.wpilib.telemetry.*;

// import edu.wpi.first.wpilibj2.command.Command; i think this is already at the top

// import edu.wpi.first.wpilibj2.command.PrintCommand;
import org.wpilib.command2.PrintCommand;

// import frc.robot.utility.IO;
import first.robot.utility.IO;

// import frc.robot.utility.Util;
import first.robot.utility.Util;

// import frc.robot.utility.AutomatedController;
import first.robot.utility.AutomatedController;

public class RobotContainer {
  public RobotContainer() {
    configureBindings();
  }

  private void configureBindings() {}

  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }
}

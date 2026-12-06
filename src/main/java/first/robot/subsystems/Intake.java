// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot.subsystems;

import org.wpilib.command2.SubsystemBase;
import org.wpilib.hardware.bus.CANPort;
import org.wpilib.telemetry.Telemetry;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;


public class Intake extends SubsystemBase {
  SparkMax intake = new SparkMax(CANPort.CAN_D1, 0, MotorType.kBrushless);

  SparkMaxConfig intakeConfig = new SparkMaxConfig();

  /** Creates a new Intake. */
  public Intake() {
    intakeConfig.closedLoop.pid(0, 0, 0);
  }

  public void intakeSpeed(double speed) {
    intake.setThrottle(0);
  }

  public void stopIntake()
  {
    intake.stopMotor();
  }

  public double getSpeed()
  {
    return intake.getThrottle();
  }


  public boolean getStatus() {
    if (intake.getThrottle() > 0)
    {
      return true;
    }
    else
    {
      return false;
    }
  }


  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    Telemetry.log("Intake Speed", getSpeed());
  }
}

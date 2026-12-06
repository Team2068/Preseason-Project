// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot.subsystems;

import org.wpilib.command2.SubsystemBase;
import org.wpilib.hardware.bus.CANPort;
import org.wpilib.telemetry.Telemetry;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.ControlType;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

public class Shooter extends SubsystemBase {

  TalonFX shooter = new TalonFX(1, new CANBus("rio"));
  SparkMax pivot = new SparkMax(CANPort.CAN_D0, 0, MotorType.kBrushless);

  SparkMaxConfig pivotConfig = new SparkMaxConfig();
  TalonFXConfiguration shooterConfig = new TalonFXConfiguration();

  /** Creates a new Shooter. */
  public Shooter() {
    pivotConfig.closedLoop.pid(0.02, 0, 0);
    pivotConfig.smartCurrentLimit(60);
    pivotConfig.idleMode(IdleMode.kBrake);

    shooterConfig.Slot0.kP = 0;
    shooterConfig.Slot0.kD = 0;

    shooterConfig.MotorOutput.NeutralMode = NeutralModeValue.Coast;

    pivot.configure(pivotConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    shooter.getConfigurator().apply(shooterConfig);
  }

  public void shooterSpeed(double speed)
  {
    shooter.setThrottle(speed);
  }

  public void pivotSpeed(double speed)
  {
    pivot.setThrottle(speed);
  }

  public void stopShooter()
  {
    shooter.stopMotor();
  }
  
  public void stopPivot()
  {
    pivot.stopMotor();
  }

  public void pivotAngle(double angle)
  {
    pivot.getClosedLoopController().setSetpoint(angle, ControlType.kPosition);
  }

  public void setRPM(double velocity)
  {
    VelocityVoltage request = new VelocityVoltage(velocity);
    shooter.setControl(request.withSlot(0));
  }

  public double getRPM() {
    return shooter.getVelocity().getValueAsDouble();
  }

  public double getAngle()
  {
    return pivot.getEncoder().getPosition().get();
  }
  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    Telemetry.log("Shooter RPM", getRPM());
  }
}

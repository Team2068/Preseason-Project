// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot.subsystems;

import org.wpilib.command2.SubsystemBase;

import com.reduxrobotics.canandmag.Canandmag;

public class Encoder extends SubsystemBase {
  Canandmag encoder = new Canandmag(1);

  /** Creates a new Encoder. */
  public Encoder() 
  {
    
  }
  public double getRotations() 
  {
    return encoder.getAbsPosition();
  }

  public double getDegrees() 
  {
    return getRotations()*360.0;
  }

  public double getRadians() 
  {
    return getRotations()* (Math.PI *2);
  }



  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}

// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot.utility;
// pasted

// import edu.wpi.first.wpilibj.DriverStation;
import org.wpilib.driverstation.*;

// import edu.wpi.first.wpilibj.PowerDistribution;
import org.wpilib.hardware.power.PowerDistribution;

// import edu.wpi.first.wpilibj.PowerDistribution.ModuleType;
import org.wpilib.hardware.power.PowerDistribution.ModuleType;

// import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import org.wpilib.telemetry.Telemetry;

import first.robot.subsystems.Intake;
import first.robot.subsystems.Shooter;
import first.robot.swerve.Swerve;

// import edu.wpi.first.wpilibj2.command.*;
import org.wpilib.command2.*;

public class IO extends SubsystemBase {
        public final Swerve chassis = new Swerve();
        public final Shooter shooter = new Shooter();
        public final Intake intake = new Intake();

        // public final PowerDistribution pdp = new PowerDistribution(1, ModuleType.kRev);
        public final PowerDistribution pdp = new PowerDistribution(null, 1, ModuleType.REV);
        
        public IO() {
           // DriverStation.silenceJoystickConnectionWarning(true);
        }

        @Override
        public void periodic() {
                // SmartDashboard.putNumber("Total Power", pdp.getTotalPower());
                Telemetry.log("Total Power", pdp.getTotalPower());
                
        }
}

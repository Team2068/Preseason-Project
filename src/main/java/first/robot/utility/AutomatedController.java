// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot.utility;

import java.util.function.BooleanSupplier;
// fixing

// import edu.wpi.first.wpilibj.GenericHID;
import org.wpilib.driverstation.GenericHID;

// import edu.wpi.first.wpilibj.smartdashboard.SendableChooser; change to telemetry
import org.wpilib.telemetry.*;
import org.wpilib.tunable.Selectable;

// import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import org.wpilib.command2.button.CommandXboxController;

public class AutomatedController {
    public final CommandXboxController controller;
    
    // public final SendableChooser<Runnable> selector = new SendableChooser<Runnable>();
    public final Selectable<Runnable> selector = new Selectable<Runnable>();

    public int mode = 0;
    // public GenericHID rumble = new GenericHID(0);
    public GenericHID rumble = new GenericHID(0);

    IO io;

    public AutomatedController(int port, IO io) {
        this.io = io;

        /* selector.setDefaultOption("Automated", () -> {
            mode = 0;
        }); */
        // idk if this should be setdefault or adddefault
        selector.setDefault("Automated"); {
            mode = 0;
        }
        
        /* selector.addOption("Manual", () -> {
            mode = 1;
        }); */
        selector.add("Manual", () -> {
            mode = 1;
        });

        /* selector.addOption("Characterise", () -> {
            mode = 2;
        }); */
        selector.add("Characterise", () -> {
            mode = 2;
        });

        /* selector.addOption("Debug", () -> {
            mode = 3;
        }); */
        selector.add("Debug", () -> {
            mode = 3;
        });

        selector.onChange((x) -> {
            x.run();
        });

        controller = new CommandXboxController(port);
    }

    public BooleanSupplier mode(int targetMode) {
        return () -> {
            return mode == targetMode;
        };
    }

    public BooleanSupplier automated() {
        return mode(0);
    }

    public BooleanSupplier manual() {
        return mode(1);
    }

    public BooleanSupplier characterise() {
        return mode(2);
    }

    public BooleanSupplier debug() {
        return mode(3);
    }

    public void switchMode() {
        mode = (mode + 1) % 3;
    }

    public void configure() {
        controller.start().and(controller.getHID()::getBackButtonPressed).onTrue(Util.Do(this::switchMode));
        configureAutomated();
        configureManual();
        configureCharacterisaton();
        configureDebug();

    }

    void configureAutomated() {}

    public void configureManual() {}

    void configureCharacterisaton() {}

    void configureDebug() {}

}
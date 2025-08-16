// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.commands.DriveTrainCommand;
import frc.robot.commands.Intake;
import frc.robot.commands.IntakeAndShoot;
import frc.robot.commands.ShooterCommand;
import frc.robot.subsystems.DriveTrain;
import frc.robot.subsystems.Transfer;
import edu.wpi.first.wpilibj.PS5Controller;
import edu.wpi.first.wpilibj2.command.button.Trigger;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {
  private final PS5Controller controller = new PS5Controller(1);

  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {
    configureBindings();
    CallDriveTrainCommand();
  }
  

  
  private void configureBindings() {
    new Trigger(() -> !Transfer.getInstance().isBothSensors() && controller.getTriangleButton()).onTrue(new Intake());
    new Trigger(() -> (controller.getCircleButton() && Transfer.getInstance().isSensor1()) 
            || Transfer.getInstance().isSensor2()).onTrue(new ShooterCommand());
    new Trigger(() -> (controller.getL1Button())).whileTrue(new IntakeAndShoot());
  
  }
  private void CallDriveTrainCommand() {
    DriveTrain.getInstance().setDefaultCommand(
      new DriveTrainCommand(() -> controller.getLeftY(),  () -> controller.getRightY()));
  }



}

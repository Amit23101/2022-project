// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants;
import frc.robot.CurrentAction;
import frc.robot.subsystems.IntakeArm;
import frc.robot.subsystems.IntakeRollers;
import frc.robot.subsystems.Shooter;
import frc.robot.subsystems.Transfer;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class Intake extends Command {
  /** Creates a new Intake. */
  public Intake() {
    addRequirements(IntakeArm.getInstance(), IntakeRollers.getInstance(), Transfer.getInstance(), Shooter.getInstance());
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    CurrentAction.setAction("Intake");
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    IntakeRollers.getInstance().setVoltage(Constants.intakeAndTransferWheelsVoltage);
    Transfer.getInstance().setVoltage(Constants.intakeAndTransferWheelsVoltage);
    IntakeArm.getInstance().setControl(Constants.openArm);
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    IntakeRollers.getInstance().setVoltage(0);
    Transfer.getInstance().setVoltage(0);
    Shooter.getInstance().setVoltage(Constants.shooterWheelsVoltage);
    IntakeArm.getInstance().setControl(Constants.closeArm);
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return Transfer.getInstance().isBothSensors();
  }
}

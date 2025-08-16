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
public class IntakeAndShoot extends Command {
  /** Creates a new IntakeAndShooter. */
  public IntakeAndShoot() {
    addRequirements(IntakeArm.getInstance(), IntakeRollers.getInstance(), Transfer.getInstance(), Shooter.getInstance());
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    CurrentAction.setAction("IntakeAndShoot");

  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    IntakeArm.getInstance().setControl(Constants.openArm);
    Shooter.getInstance().setVoltage(Constants.shooterWheelsVoltage);
    if (Shooter.getInstance().getAverageRPM() > 5000){
      Transfer.getInstance().setVoltage(Constants.intakeAndTransferWheelsVoltage);
    }
    if(!Transfer.getInstance().isBothSensors()){
      IntakeRollers.getInstance().setVoltage(Constants.intakeAndTransferWheelsVoltage);
    }
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    IntakeArm.getInstance().setControl(Constants.closeArm);
    IntakeRollers.getInstance().setVoltage(0);
    Transfer.getInstance().setVoltage(0);
    Shooter.getInstance().setVoltage(0);
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}

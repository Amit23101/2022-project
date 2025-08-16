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
public class ShooterCommand extends Command {
  /** Creates a new Shooter. */
  public ShooterCommand() {
    addRequirements(IntakeArm.getInstance(), IntakeRollers.getInstance(), Transfer.getInstance(), Shooter.getInstance());
    // Use addRequirements() here to declare subsystem dependencies.
  }

  @Override
  public void initialize() {
    CurrentAction.setAction("ShooterCommand");

  }

  @Override
  public void execute() {
    Shooter.getInstance().setVoltage(Constants.shooterWheelsVoltage);
    if (Shooter.getInstance().getAverageRPM() > 5000){
      Transfer.getInstance().setVoltage(Constants.intakeAndTransferWheelsVoltage);
    }
  }

  @Override
  public void end(boolean interrupted) {
    Shooter.getInstance().setVoltage(0);
    Transfer.getInstance().setVoltage(0);

  }

  @Override
  public boolean isFinished() {
    return (!Transfer.getInstance().isSensor1() && !Transfer.getInstance().isSensor2());
  }
}

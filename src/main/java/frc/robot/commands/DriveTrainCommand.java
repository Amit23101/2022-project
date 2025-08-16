
package frc.robot.commands;

import java.util.function.Supplier;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.DriveTrain;

public class DriveTrainCommand extends Command {
  private Supplier<Double> leftJoystickPos;
  private Supplier<Double> rightJoystickPos;
  /** Creates a new DriveTrainCommand. */
  public DriveTrainCommand(Supplier<Double> leftJoystickPos, Supplier<Double> rightJoystickPos) {
    this.leftJoystickPos = leftJoystickPos;
    this.rightJoystickPos = rightJoystickPos;
    addRequirements(DriveTrain.getInstance());
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    DriveTrain.getInstance().setLeftVoltage(leftJoystickPos.get() * 12);
    DriveTrain.getInstance().setRightVoltage(rightJoystickPos.get() * 12);
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    DriveTrain.getInstance().setLeftVoltage(0);
    DriveTrain.getInstance().setRightVoltage(0);
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}

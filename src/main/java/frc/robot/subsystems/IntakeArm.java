// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.BaseStatusSignal;
import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Voltage;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.PortMap;

public class IntakeArm extends SubsystemBase {
  public static IntakeArm intakeArm;
  private final TalonFX motor;
  private final TalonFXConfiguration motorConfig;
  private final StatusSignal<Voltage> voltage;
  private final StatusSignal<Current> current;
  private final StatusSignal<Angle> position;
  private final PositionVoltage control;
  
  /** Creates a new IntakeArm. */
  public IntakeArm() {
    motor  = new TalonFX(PortMap.IntakePorts.armMotorID);
    motorConfig = new TalonFXConfiguration();
    voltage = motor.getMotorVoltage();
    current = motor.getStatorCurrent();
    position = motor.getPosition();
    control = new PositionVoltage(0);

    motorConfig.Feedback.SensorToMechanismRatio = Constants.intakeArmGear;
    motorConfig.Slot0.kP = Constants.kP;
    motorConfig.Slot0.kI = Constants.kI;
    motorConfig.Slot0.kD = Constants.kD;
    motorConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    motor.getConfigurator().apply(motorConfig);
  }
  //for changing the arm's angle
  public void setControl(double setPoint){
    motor.setControl(control.withPosition(setPoint).withSlot(0));
  }
  //count rounds and not degrees, so 0.25 of a round * 360 = 90 degrees
  public double getPositon(){
    return position.getValueAsDouble()*360;
  }
  public double getCurrent(){
    return current.getValueAsDouble();
  }
  public double getVoltage(){
    return voltage.getValueAsDouble();
  }

  public static IntakeArm getInstance(){
    if(intakeArm == null){
      intakeArm = new IntakeArm();
    }
    return intakeArm;
  }

  @Override
  public void periodic() {
    BaseStatusSignal.refreshAll(voltage, current, position);
  }
}

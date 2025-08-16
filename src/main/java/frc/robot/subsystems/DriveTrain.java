// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.BaseStatusSignal;
import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Voltage;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.PortMap;

public class DriveTrain extends SubsystemBase{
  public static DriveTrain driveTrain;
  private final TalonFX leftMotor;
  private final TalonFXConfiguration leftMotorConfig;
  private final StatusSignal<Voltage> leftVoltage;
  private final StatusSignal<Current> leftCurrent;
  private final StatusSignal<AngularVelocity> leftVelocity;

  private final TalonFX rightMotor;
  private final TalonFXConfiguration rightMotorConfig;
  private final StatusSignal<Voltage> rightVoltage;
  private final StatusSignal<Current> rightCurrent;
  private final StatusSignal<AngularVelocity> rightVelocity;

  /** Creates a new DriveTrain. */
  public DriveTrain() {
    leftMotor = new TalonFX(PortMap.DriveTrainPorts.leftMotorID);
    leftMotorConfig = new TalonFXConfiguration();
    leftVoltage = leftMotor.getMotorVoltage();
    leftCurrent = leftMotor.getStatorCurrent();
    leftVelocity = leftMotor.getVelocity();

    rightMotor= new TalonFX(PortMap.DriveTrainPorts.rightMotorID);
    rightMotorConfig = new TalonFXConfiguration();
    rightVoltage = rightMotor.getMotorVoltage();
    rightCurrent = rightMotor.getStatorCurrent();
    rightVelocity = rightMotor.getVelocity();

    leftMotorConfig.Feedback.SensorToMechanismRatio = Constants.driveTrainGear;
    leftMotorConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;

    rightMotorConfig.Feedback.SensorToMechanismRatio = Constants.driveTrainGear;
    rightMotorConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;

    leftMotor.getConfigurator().apply(leftMotorConfig);
    rightMotor.getConfigurator().apply(rightMotorConfig);
    }
    //left getters and setters
  public double getLeftVoltage(){
    return leftVoltage.getValueAsDouble();
  }
  public void setLeftVoltage(double voltage){
    if (voltage > 12) voltage = 12;
    if (voltage < -12) voltage = -12;
    leftMotor.setVoltage(voltage);
  }
  public double getLeftCurrent(){
    return leftCurrent.getValueAsDouble();
  }
  public double getLeftVelocity(){
    return leftVelocity.getValueAsDouble()*60;
  }
  //right getters and setters
  public double getRightVoltage(){
    return rightVoltage.getValueAsDouble();
  }
  public void setRightVoltage(double voltage){
    if (voltage > 12) voltage = 12;
    if (voltage < -12) voltage = -12;
    rightMotor.setVoltage(voltage);
  }
  public double getRightCurrent(){
    return rightCurrent.getValueAsDouble();
  }
  public double getRightVelocity(){
    return rightVelocity.getValueAsDouble()*60;
  }
  public static DriveTrain getInstance(){
    if(driveTrain == null){
      driveTrain = new DriveTrain();
    }
    return driveTrain;
  }

  @Override
  public void periodic() {
    BaseStatusSignal.refreshAll(leftVoltage, leftCurrent, leftVelocity, rightVelocity, rightVoltage, rightCurrent);
  }
}

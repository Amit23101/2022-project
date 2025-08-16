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

public class Shooter extends SubsystemBase {
  public static Shooter shooter;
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
  /** Creates a new Shooter. */
  public Shooter() {
    leftMotor = new TalonFX(PortMap.ShooterPorts.leftMotorID);
    leftMotorConfig = new TalonFXConfiguration();
    leftVoltage = leftMotor.getMotorVoltage();
    leftCurrent = leftMotor.getStatorCurrent();
    leftVelocity = leftMotor.getVelocity();

    leftMotorConfig.Feedback.SensorToMechanismRatio = Constants.shooterGear;
    leftMotorConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;

    leftMotor.getConfigurator().apply(leftMotorConfig);

    rightMotor = new TalonFX(PortMap.ShooterPorts.rightMotorID);
    rightMotorConfig = new TalonFXConfiguration();
    rightVoltage = leftMotor.getMotorVoltage();
    rightCurrent = leftMotor.getStatorCurrent();
    rightVelocity = leftMotor.getVelocity();

    rightMotorConfig.Feedback.SensorToMechanismRatio = Constants.shooterGear;
    rightMotorConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    rightMotor.getConfigurator().apply(rightMotorConfig);
  }
  public void setVoltage(double voltage){
    leftMotor.setVoltage(voltage);
    rightMotor.setVoltage(voltage);
    
  }
  public double getAverageRPM(){
    double RPM1 = leftMotor.getVelocity().getValueAsDouble()*60;
    double RPM2 = rightMotor.getVelocity().getValueAsDouble()*60;
    return (RPM1 + RPM2)/2;
  }
  //left getters and setters
  public double getLeftVoltage(){
    return leftVoltage.getValueAsDouble();
  }
  public void setLeftVoltage(double voltage){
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
    rightMotor.setVoltage(voltage);
  }
  public double getRightCurrent(){
    return rightCurrent.getValueAsDouble();
  }
  public double getRightVelocity(){
    return rightVelocity.getValueAsDouble()*60;
  }
  public static Shooter getInstance(){
    if(shooter == null){
      shooter = new Shooter();
    }
    return shooter;
  }

  @Override
  public void periodic() {
    BaseStatusSignal.refreshAll(leftVoltage, leftCurrent, leftVelocity, rightVelocity, rightVoltage, rightCurrent);
  }
}

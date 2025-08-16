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
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.PortMap;

public class IntakeRollers extends SubsystemBase {
  //for singleton
  public static IntakeRollers intakeRollers;

  private final TalonFX motor;
  private final TalonFXConfiguration motorConfig;
  private final StatusSignal<Voltage> voltage;
  private final StatusSignal<Current> current;
  private final StatusSignal<AngularVelocity> velocity;
  private final DigitalInput beamBreaker;

  /** Creates a new IntakeRollers. */
  public IntakeRollers() {
    motor = new TalonFX(PortMap.IntakePorts.rollersMotorID);
    motorConfig = new TalonFXConfiguration();
    voltage = motor.getMotorVoltage();
    current = motor.getStatorCurrent();
    velocity = motor.getVelocity();
    beamBreaker = new DigitalInput(PortMap.IntakePorts.intakeSensor);


    motorConfig.Feedback.SensorToMechanismRatio = Constants.intakeRollersGear;
    motorConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    motor.getConfigurator().apply(motorConfig);
  }
  public void setVoltage(double voltage){
    motor.setVoltage(voltage);
  }
  public double getVoltage(){
    return voltage.getValueAsDouble();
  }
  public double getCurrent(){
    return current.getValueAsDouble();
  }
  public double getVelocity(){
    return velocity.getValueAsDouble()*60;
  }
  //getSensor returns if the sensor is currently on true or false;
  public boolean getSensor(){
    return beamBreaker.get();
  }
  //singleton makes sure that only one instance of the subsystem exists.
  public static IntakeRollers getInstance(){
    if(intakeRollers == null){
      intakeRollers = new IntakeRollers();
    }
    return intakeRollers;
  }

  @Override
  public void periodic() {
    BaseStatusSignal.refreshAll(voltage, current, velocity);
  }
}

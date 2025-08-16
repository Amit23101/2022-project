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
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.PortMap;

public class Transfer extends SubsystemBase {
  public static Transfer transfer;
  private final TalonFX motor;
  private final TalonFXConfiguration motorConfig;
  private final StatusSignal<Voltage> voltage;
  private final StatusSignal<Current> current;
  private final StatusSignal<AngularVelocity> velocity;
  private final DigitalInput beamBreaker1;
  private final DigitalInput beamBreaker2;
    /** Creates a new Transport. */
  public Transfer() {
    motor = new TalonFX(PortMap.TransferPorts.motorID);
    motorConfig = new TalonFXConfiguration();
    voltage = motor.getMotorVoltage();
    current=  motor.getStatorCurrent();
    velocity = motor.getVelocity();
  

    beamBreaker1 = new DigitalInput(PortMap.TransferPorts.sensor1);
    beamBreaker2 = new DigitalInput(PortMap.TransferPorts.sensor2);

    motorConfig.Feedback.SensorToMechanismRatio = Constants.transferGear;
    motorConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    motor.getConfigurator().apply(motorConfig);
  }
  public void setVoltage(double voltage){
    motor.setVoltage(voltage);
  }
  public boolean isSensor1(){
    return beamBreaker1.get();
  }
  public boolean isSensor2(){
    return beamBreaker2.get();
    }
  public boolean isBothSensors(){
    return beamBreaker1.get() && beamBreaker2.get();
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
  public int ballsInTransfer(){
    int cnt = 0;
    if (beamBreaker1.get()) {cnt++;}
    if(beamBreaker2.get()){cnt++;}
    return cnt;
  }
  public static Transfer getInstance(){
    if(transfer == null){
      transfer = new Transfer();
    }
    return transfer;
  }

  @Override
  public void periodic() {
    BaseStatusSignal.refreshAll(voltage, current, velocity);
    SmartDashboard.putNumber("there are in transfer: ", ballsInTransfer());

  }
}

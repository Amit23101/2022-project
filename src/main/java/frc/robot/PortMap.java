// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

/** Add your docs here. */
public class PortMap {
    public class DriveTrainPorts{
        public static final int rightMotorID = 2; 
        public static final int leftMotorID = 3;
    }
    public class IntakePorts{
        public static final int armMotorID = 5; 
        public static final int rollersMotorID = 6; 
        public static final int intakeSensor = 3;
    }
    public class TransferPorts{
        public static final int motorID = 8;
        public static final int sensor1 = 1;
        public static final int sensor2 = 2; 
    }
    public class ShooterPorts{
        public static final int leftMotorID = 10;
        public static final int rightMotorID = 12;
    }    
}

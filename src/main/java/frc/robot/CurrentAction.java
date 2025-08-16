package frc.robot;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

public class CurrentAction {
  private static String current = "";

  public static void setAction(String action) {
    current = action;
    SmartDashboard.putString("Current Action", current);
  }

  public static String getAction() { return current; }
}
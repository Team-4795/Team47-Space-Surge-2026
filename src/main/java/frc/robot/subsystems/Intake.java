package frc.robot.subsystems;

import edu.wpi.first.wpilibj.motorcontrol.VictorSP;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class Intake extends SubsystemBase {
    private final VictorSP m_intakeMotor = new VictorSP(Constants.IntakerConstants.INTAKER_MOTOR_CAN_ID);

    public Intake(){
        this.setDefaultCommand(Commands.run(() -> this.stopIntake(), this));
    }

    public void setIntakeVoltage(double voltage){
        m_intakeMotor.setVoltage(voltage);
    }

    public void setIntakeSpeed(double speed) {
        m_intakeMotor.set(speed);
    }

    public void stopIntake(){
        m_intakeMotor.setVoltage(0);
    }
}

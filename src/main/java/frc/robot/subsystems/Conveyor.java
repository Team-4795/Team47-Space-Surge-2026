package frc.robot.subsystems;

import edu.wpi.first.wpilibj.motorcontrol.PWMTalonSRX;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class Conveyor extends SubsystemBase {
    private final PWMTalonSRX m_topMotor = new PWMTalonSRX(Constants.ConveyorConstants.CONVEYOR_MOTOR_TOP_CAN_ID);

    public Conveyor(){
        m_topMotor.setInverted(true);
    }

    public void startConveyor(){
       m_topMotor.set(1);
    }
 
    public void stopConveyor(){
        m_topMotor.set(0);
    }   
}

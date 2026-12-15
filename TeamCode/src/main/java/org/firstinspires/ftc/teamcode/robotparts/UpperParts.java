package org.firstinspires.ftc.teamcode.robotparts;

import  com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;

public class UpperParts {

    private DcMotorEx intake;
    private DcMotorEx transfer;

    private DcMotorEx shooterLeft;
    private DcMotorEx shooterRight;

    public void init(HardwareMap map) {

        intake = map.get(DcMotorEx.class, "Intake");
        transfer = map.get(DcMotorEx.class, "Transfer");
        shooterLeft = map.get(DcMotorEx.class, "ShooterLeft");
        shooterRight = map.get(DcMotorEx.class, "ShooterRight");

        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        transfer.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        shooterLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        shooterRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);





    }

    public void Intake(boolean IntakeOn){

         if (IntakeOn) {
             intake.setPower(1);
         }
    }

    public void Transfer(boolean TransferOn){

        if (TransferOn) {
            transfer.setPower(1);
        }
    }
    public void Shooter(boolean ShooterOn){
        shooterLeft.setPower(1);
        shooterRight.setPower(-1);
    }
    public void Shooter1(boolean ShooterOn){
        shooterRight.setPower(-1);
    }
    public void Shooter2(boolean ShooterOn){
        shooterLeft.setPower(1);
    }


    public double IntakeCurrent(){
        return intake.getCurrent(CurrentUnit.MILLIAMPS);
    }

    public double ShooterCurrent(){
        double Lcurrent =shooterLeft.getCurrent(CurrentUnit.MILLIAMPS);
        double Rcurrent =shooterRight.getCurrent(CurrentUnit.MILLIAMPS);
        double shootercurrent = (Lcurrent + Rcurrent / 2);
        return shootercurrent;
    }















}

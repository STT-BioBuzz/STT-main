package org.firstinspires.ftc.teamcode.robotparts;

import  com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;

public class Shooteronly {

    private DcMotorEx shooterLeft;
    private DcMotorEx shooterRight;

    private Servo curry;

    public void init(HardwareMap map) {
        shooterLeft = map.get(DcMotorEx.class, "ShooterLeft");
        shooterRight = map.get(DcMotorEx.class, "ShooterRight");
        curry = map.get(Servo.class, "Curry");
    }

    public double ServoPos(){
        double servopos = curry.getPosition();
        return servopos;
    }

    public void SetServo(double servopos){
        curry.setPosition(servopos);
    }
    public void Shooter3(boolean ShooterOn){
        if (ShooterOn) {
            shooterLeft.setPower(-1);
            shooterRight.setPower(1);
        } else {
            shooterLeft.setPower(0);
            shooterRight.setPower(0);
        }
    }
    public void Shooter1(boolean ShooterOn){
        if (ShooterOn) {
            shooterRight.setPower(1);
        } else {
            shooterRight.setPower(0);
        }
    }

    public void Shooter2(boolean ShooterOn){
        if (ShooterOn) {
            shooterLeft.setPower(-1);
        } else {
            shooterLeft.setPower(0);
        }
    }

    public double ShooterCurrentLeft(){
        double Lcurrent =shooterLeft.getCurrent(CurrentUnit.MILLIAMPS);
        return Lcurrent;
    }

    public double ShooterCurrentRight(){
        double Rcurrent =shooterRight.getCurrent(CurrentUnit.MILLIAMPS);
        return Rcurrent;
    }


    public double ShooterCurrentAvg(){
        double Lcurrent =shooterLeft.getCurrent(CurrentUnit.MILLIAMPS);
        double Rcurrent =shooterRight.getCurrent(CurrentUnit.MILLIAMPS);
        double shootercurrent = (Lcurrent + Rcurrent) / 2;
        return shootercurrent;
    }















}

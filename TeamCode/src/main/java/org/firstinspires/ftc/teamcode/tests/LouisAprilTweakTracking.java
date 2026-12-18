//package org.firstinspires.ftc.teamcode.tests;
//
////Dit werkt niet natuurlijk
//
//import com.qualcomm.robotcore.hardware.DcMotor;
//import com.qualcomm.robotcore.hardware.DcMotorEX;
//import com.qualcomm.robotcore.hardware.DcMotorEx;
//import com.qualcomm.robotcore.hardware.HardwareMap;
//import com.qualcomm.robotcore.util.ElapsedTime;
//
////Is dat voor de import van de werkende DcMotorEx hieronder?
//
//public class LouisAprilTweakTracking {
//    //De naam van mijn class veranderd niet
//
//    private  DcMotorEX ShooterRight;
//    private DcMotorEx ShooterLeft;
//    private Actuator ShooterCenter;
//    private  Actuator  Pivot;
//    private  Actuator  Rotator;
//
//    //De shit in rode werkt natuurlijk niet
//
//    private double kP = 0.0001;
//    private double kD = 0.0000;
//    private double goalX = 0;
//    private double lastError = 0;
//    private double angleTolerance = 0.2;
//    private final double MAX_POWER = 0.6;
//    private double power = 0;
//
//    private final ElapsedTime timer = new ElapsedTime();
//    //ElapsedTime is unknown
//
//    private void init(HardwareMap hwMap) {
//        //HardwareMap is unknown
//        ShooterRight = hwMap.get(DcMotorEx.class, "SR");
//        ShooterRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        //Hij kan de dingen niet uit de package halen. Dus is het rood bij alles.
//        //Is het zeker dat ik voor de shooter without encoder wil runnen? Want is de snelheid niet gelijk?
//        //Misschien niet als de afstand te groot is.
//        ShooterLeft = hwMap.get(DcMotorEx.class, "SL");
//        ShooterLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        //Hij kan de dingen niet uit de package halen. Dus is het rood bij alles.
//        ShooterCenter = hwMap.get(DcMotorEx.class, "SC");
//        ShooterCenter.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        //Hij kan de dingen niet uit de package halen. Dus is het rood bij alles.
//        Pivot = hwMap.get(Actuator.class, "Pi");
//        Pivot.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        //Hij kan de dingen niet uit de package halen. Dus is het rood bij alles.
//        Rotator = hwMap.get(Actuator.class, "Pi");
//        Rotator.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//
//    }
//
//    public void setkP(double newkP) {
//        kP = newkP;
//    }
//
//    public double getkP() {
//        return kP;
//    }
//
//    public void setkD(double newkD) {
//        kP = newkD;
//    }
//
//    public double getkD() {
//        return kD;
//    }
//
//    public void resetTimer() {
//        timer.reset();
//        //Why error
//    }
//
//
//
//}

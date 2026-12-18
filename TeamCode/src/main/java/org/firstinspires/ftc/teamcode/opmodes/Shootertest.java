package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.robotparts.Shooteronly;


@TeleOp(name = "Shootertest", group = "TeleOp")
public class Shootertest extends LinearOpMode {

    Shooteronly Shooteronly = new Shooteronly();

    @Override
    public void runOpMode() {


        Shooteronly.init(hardwareMap);

        waitForStart();

        double Ssum = 0;
        double Scount = 0;
        double Saverage =0;
        double runtimereset = getRuntime();
        double totalballs = 100;
        double servopos = 0;
        boolean Balldetected = false;


        while (opModeIsActive()) {

            double runtime = getRuntime();

            boolean shooteron1 = false;
            boolean shooteron2 = false;
            boolean shooteron3 = false;
            double shooter1 = gamepad1.right_trigger;
            double shooter2 = gamepad1.left_trigger;
            boolean shooter3 = gamepad1.x;

            double Lshootercurrent = Shooteronly.ShooterCurrentLeft();
            double Rshootercurrent = Shooteronly.ShooterCurrentRight();
            double shootercurrent = Shooteronly.ShooterCurrentAvg();
            double servoposdetect = Shooteronly.ServoPos();

            Ssum += shootercurrent;
            Scount ++;
            Saverage = Ssum / Scount;
            double Sdeltacurrent = Math.abs(Saverage - shootercurrent);

            if (Sdeltacurrent > 100 && !Balldetected) {
                totalballs --;
                Balldetected = true;
            }

            if (Sdeltacurrent < 50){
                Balldetected = false;
            }

            if (Math.abs(runtimereset - runtime) > 30) {
                Ssum = 0;
                Scount = 0;
                Saverage = 0;
                runtimereset = runtime;

            }

            if (shooter1 > 0.1){
                shooteron1 = true;
            }

            if (shooter2 > 0.1){
                shooteron2 = true;
            }

            if (shooter3) {
                shooteron3 = true;
            }
            if (shooteron3) {
                Shooteronly.Shooter3(true);
            } else {
                Shooteronly.Shooter1(shooteron1);
                Shooteronly.Shooter2(shooteron2);
            }

            if (gamepad1.right_bumper){
                if (servopos < 1){servopos += 0.01;}
            }

            if (gamepad1.left_bumper){
                if (servopos >0){servopos -= 0.01;}
            }

            Shooteronly.SetServo(servopos);

            telemetry.addData("runtime", runtime);
            telemetry.addLine();
            telemetry.addData("servo position", servoposdetect);
            telemetry.addData("Servo Target", servopos);
            telemetry.addLine();
            telemetry.addData("Shooter current Left", Lshootercurrent);
            telemetry.addData("Shooter current Right", Rshootercurrent);
            telemetry.addData("Shooter current X", shootercurrent);
            telemetry.addLine();
            telemetry.addData("S-current average", Saverage);
            telemetry.addData("delta S-current", Sdeltacurrent);
            telemetry.addLine();
            telemetry.addData("balls", totalballs);
            telemetry.update();

        }
    }
}

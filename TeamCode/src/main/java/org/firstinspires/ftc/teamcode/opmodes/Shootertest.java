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

        while (opModeIsActive()) {

            double runtime = getRuntime();

            boolean shooteron1 = false;
            boolean shooteron2 = false;
            boolean shooteron3 = false;
            double totalballs = 100;
            double shooter1 = gamepad1.right_trigger;
            double shooter2 = gamepad1.left_trigger;
            boolean shooter3 = gamepad1.x;



            double runtimereset = runtime;

            double Lshootercurrent = Shooteronly.ShooterCurrentLeft();
            double Rshootercurrent = Shooteronly.ShooterCurrentRight();
            double shootercurrent = Shooteronly.ShooterCurrentAvg();
            double Ssum =+ shootercurrent;
            double Scount =+ 1;
            double Saverage = Ssum / Scount;
            double Sdeltacurrent = Math.abs(Saverage - shootercurrent);

            if (Sdeltacurrent > 100) {
                totalballs =- 1;
            }

            if (Math.abs(runtimereset - runtime) > 30000) {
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




            Shooteronly.Shooter3(shooteron3);
            Shooteronly.Shooter1(shooteron1);
            Shooteronly.Shooter2(shooteron2);
            telemetry.addData("runtime", runtime);
            telemetry.addData("Shooter current Left", Lshootercurrent);
            telemetry.addData("Shooter current Right", Rshootercurrent);
            telemetry.addData("Shooter current X", shootercurrent);
            telemetry.addData("S-current average", Saverage);
            telemetry.addData("delta S-current", Sdeltacurrent);
            telemetry.addData("balls", totalballs);
            telemetry.update();

        }
    }
}
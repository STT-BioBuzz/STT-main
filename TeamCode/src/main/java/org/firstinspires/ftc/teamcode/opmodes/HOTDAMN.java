package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.robotparts.UpperParts;
import org.firstinspires.ftc.teamcode.robotparts.MecanumDrivetrain;

@TeleOp(name = "HOTDAMN", group = "TeleOp")
public class HOTDAMN extends LinearOpMode {

    MecanumDrivetrain MecanumDrivetrain = new MecanumDrivetrain();
    UpperParts UpperParts = new UpperParts();

    @Override
    public void runOpMode() {

        MecanumDrivetrain.init(hardwareMap);
        UpperParts.init(hardwareMap);

        waitForStart();
        
        while (opModeIsActive()) {

            double runtime = getRuntime();

            boolean shooter = false;
            boolean intake = true;
            boolean transfer = false;
            double totalballs = 0;

            double y = gamepad1.left_stick_y;
            double x = gamepad1.left_stick_x;
            double r = gamepad1.right_stick_x;
            double shooterpower = gamepad1.right_trigger;

            double runtimereset = runtime;

            double intakecurrent = UpperParts.IntakeCurrent();
            double Isum =+ intakecurrent;
            double Icount =+ 1;
            double Iaverage = Isum / Icount;
            double Ideltacurrent = Math.abs(Iaverage - intakecurrent);

            double shootercurrent = UpperParts.ShooterCurrent();
            double Ssum =+ shootercurrent;
            double Scount =+ 1;
            double Saverage = Ssum / Scount;
            double Sdeltacurrent = Math.abs(Saverage - shootercurrent);

            if (Ideltacurrent > 100) {
                totalballs =+ 0.5;
                double Tcurrentruntime = runtime;
                transfer = true;
                if (runtime - Tcurrentruntime > 500){
                    transfer = false;
                }
            }

            if (Sdeltacurrent > 100) {
                totalballs =- 1;
            }

            if (Math.abs(runtimereset - runtime) > 30000) {
                Isum = 0;
                Ssum = 0;
                Icount = 0;
                Scount = 0;
                Iaverage = 0;
                Saverage = 0;
                runtimereset = runtime;

            }

            if (shooterpower > 0.1){
                shooter = true;
            }







            UpperParts.Shooter(shooter);
            UpperParts.Intake(intake);
            UpperParts.Transfer(transfer);
            MecanumDrivetrain.drive(y,x,r,1);
            telemetry.addData("runtime", runtime);
            telemetry.addData("Intake current", intakecurrent);
            telemetry.addData("I-current average", Iaverage);
            telemetry.addData("delta I-current", Ideltacurrent);
            telemetry.addData("Shooter current", shootercurrent);
            telemetry.addData("S-current average", Saverage);
            telemetry.addData("delta S-current", Sdeltacurrent);
            telemetry.addData("balls", totalballs);
            telemetry.update();

        }
    }
}
// yo Nigger

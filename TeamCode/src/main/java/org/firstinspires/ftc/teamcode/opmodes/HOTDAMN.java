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

        waitForStart();
        
        while (opModeIsActive()) {

            double runtime = getRuntime();

            boolean shooter = false;
            boolean intake = true;
            boolean transfer = false;

            double y = gamepad1.left_stick_y;
            double x = gamepad1.left_stick_x;
            double r = gamepad1.right_stick_x;
            double shooterpower = gamepad1.right_trigger;

            double current = UpperParts.Current();
            double sum =+ current;
            double count =+ 1;
            double average = sum / count;
            double deltacurrent = Math.abs(average - current);

            if (deltacurrent > 100) {
                double currentruntime = runtime;
                transfer = true;
                if (runtime - currentruntime > 1000){
                    transfer = false;
                }

            }

            if (shooterpower > 1){
                shooter = true;
            }







            UpperParts.Shooter(shooter);
            UpperParts.Intake(intake);
            UpperParts.Transfer(transfer);
            MecanumDrivetrain.drive(y,x,r,1);
            telemetry.addData("runtime", runtime);
            telemetry.addData("current", current);
            telemetry.update();

        }
    }
}
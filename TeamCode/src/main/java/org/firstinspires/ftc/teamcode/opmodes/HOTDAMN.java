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

            double transfercurrent = UpperParts.TransferCurrent();
            double Tsum =+ transfercurrent;
            double Tcount =+ 1;
            double Taverage = Tsum / Tcount;
            double Tdeltacurrent = Math.abs(Taverage - transfercurrent);

            double shootercurrent = UpperParts.ShooterCurrent();
            double Ssum =+ shootercurrent;
            double Scount =+ 1;
            double Saverage = Ssum / Scount;
            double Sdeltacurrent = Math.abs(Saverage - shootercurrent);

            if (Tdeltacurrent > 100) {
                double Tcurrentruntime = runtime;
                transfer = true;
                if (runtime - Tcurrentruntime > 1000){
                    transfer = false;
                }

            }

            if (Sdeltacurrent > 100) {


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
            telemetry.addData("")
            telemetry.update();

        }
    }
}
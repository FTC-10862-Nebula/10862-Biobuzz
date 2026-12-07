
package org.firstinspires.ftc.teamcode.Test;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Subsystems.Intake;

@TeleOp
public class IntakeTest extends OpMode {

    private Intake intake;

    @Override
    public void init() {
        intake = new Intake(hardwareMap);
        telemetry.update();
    }

    @Override
    public void loop() {

        if (gamepad1.a) {
            intake.setPower(0.3);


        } else if (gamepad1.b) {
            intake.setPower(-0.3);


        } else {
            intake.stop();

        }

        telemetry.update();
    }

    @Override
    public void stop() {
        intake.stop();
    }
}

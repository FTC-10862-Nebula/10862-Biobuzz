
package org.firstinspires.ftc.teamcode.Test;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Subsystems.Shooter;

@TeleOp
public class ShooterTest extends OpMode {

    private Shooter shooter;

    @Override
    public void init() {
        shooter = new Shooter(hardwareMap);
        telemetry.update();
    }

    @Override
    public void loop() {

        if (gamepad1.a) {
            shooter.setPower(0.3);


        } else if (gamepad1.b) {
            shooter.setPower(-0.3);


        } else {
            shooter.stop();

        }

        telemetry.update();
    }

    @Override
    public void stop() {
        shooter.stop();
    }
}

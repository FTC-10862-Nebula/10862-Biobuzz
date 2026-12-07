
package org.firstinspires.ftc.teamcode.opmode;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@TeleOp
public class DriveMotorTest extends LinearOpMode {

    @Override
    public void runOpMode() {

        DcMotorEx fL = hardwareMap.get(DcMotorEx.class, "fL");
        DcMotorEx bL = hardwareMap.get(DcMotorEx.class, "bL");
        DcMotorEx bR = hardwareMap.get(DcMotorEx.class, "bR");
        DcMotorEx fR = hardwareMap.get(DcMotorEx.class, "fR");

        fL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        bL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        bR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        fR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);


        waitForStart();

        if (isStopRequested()) return;

        fL.setPower(0.2);
        bL.setPower(0.2);
        bR.setPower(0.2);
        fR.setPower(0.2);

        sleep(1000);

        fL.setPower(0);
        bL.setPower(0);
        bR.setPower(0);
        fR.setPower(0);

    }
}

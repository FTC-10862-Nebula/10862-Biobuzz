package org.firstinspires.ftc.teamcode.opmode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Shooter;

@TeleOp
public class DriveCentric1 extends LinearOpMode {

    private DcMotorEx fL, fR, bL, bR;
    private Servo servoL, servoR;

    private Intake intake;
    private Shooter shooter;
    private double servoPosition = 0.5;
    private static final double SERVO_SPEED = 0.5;

    private Servo servoH;

    private double hoodPosition = 0.5;
    private static final double HOOD_SPEED = 0.5;
    private double hoodLastTime = 0;
    @Override
    public void runOpMode() {

        fL = hardwareMap.get(DcMotorEx.class, "fL");
        fR = hardwareMap.get(DcMotorEx.class, "fR");
        bL = hardwareMap.get(DcMotorEx.class, "bL");
        bR = hardwareMap.get(DcMotorEx.class, "bR");

        fL.setDirection(DcMotorSimple.Direction.REVERSE);
        bL.setDirection(DcMotorSimple.Direction.REVERSE);
        bR.setDirection(DcMotorSimple.Direction.FORWARD);
        fR.setDirection(DcMotorSimple.Direction.FORWARD);

        fL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        fR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        bL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        bR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        intake = new Intake(hardwareMap);
        shooter = new Shooter(hardwareMap);

        servoL = hardwareMap.get(Servo.class, "servoL");
        servoR = hardwareMap.get(Servo.class, "servoR");
        servoH = hardwareMap.get(Servo.class, "Hood");
        servoH.setDirection(Servo.Direction.FORWARD);
        servoH.setPosition(hoodPosition);

        servoL.setPosition(servoPosition);
        servoR.setPosition(servoPosition);

        waitForStart();

        double lastTime = getRuntime();

        while (opModeIsActive()) {

            // DRIVETRAIN
            double y = gamepad1.left_stick_y;
            double x = gamepad1.left_stick_x;
            double turn = gamepad1.right_stick_x;

            double denominator = Math.max(
                    Math.abs(y) + Math.abs(x) + Math.abs(turn), 1.0
            );

            fL.setPower((y + x + turn) / denominator);
            bL.setPower((y - x + turn) / denominator);
            fR.setPower((y - x - turn) / denominator);
            bR.setPower((y + x - turn) / denominator);

            // INTAKE
            if (gamepad1.dpad_down) {
                intake.outtake();
            } else if (gamepad1.right_bumper) {
                intake.intake();
            } else {
                intake.stop();
            }

            // SHOOTER
            if (gamepad1.dpad_down) {
                shooter.reverse();
            } else if (gamepad1.left_bumper) {
                shooter.shoot();
            } else {
                shooter.stop();
            }
            //HOOD SERVO

            double hoodCurrentTime = getRuntime();
            double hoodDeltaTime = hoodCurrentTime - hoodLastTime;
            hoodLastTime = hoodCurrentTime;

           // D-Pad LEFT = Move Hood UP
            if (gamepad1.dpad_left) {
                hoodPosition += HOOD_SPEED * hoodDeltaTime;
            }

           // D-Pad Left = Move Hood DOWN
            if (gamepad1.dpad_right) {
                hoodPosition -= HOOD_SPEED * hoodDeltaTime;
            }

            // Keep servo position within limits
            hoodPosition = Math.max(0.0, Math.min(1.0, hoodPosition));

            servoH.setPosition(hoodPosition);
            //SERVO Flower
            double currentTime = getRuntime();
            double deltaTime = currentTime - lastTime;
            lastTime = currentTime;

            if (gamepad1.right_trigger > 0.05) {
                servoPosition += SERVO_SPEED * deltaTime
                        * gamepad1.right_trigger;
            }

            if (gamepad1.left_trigger > 0.05) {
                servoPosition -= SERVO_SPEED * deltaTime
                        * gamepad1.left_trigger;
            }


            servoPosition = Math.max(0.0, Math.min(1.0, servoPosition));

            servoL.setPosition(servoPosition);
            servoR.setPosition(servoPosition);
            servoR.setDirection(Servo.Direction.FORWARD);
            servoL.setDirection(Servo.Direction.REVERSE);
        }

        stopRobot();
    }


    private void stopRobot() {
        fL.setPower(0);
        fR.setPower(0);
        bL.setPower(0);
        bR.setPower(0);
        intake.stop();
        shooter.stop();
    }
}
/*Current Controls
Shooter= Left Bumper
Intake= Right Bumper
Outtake= D-pad down
Flower= Right Trigger goes down and Left Trigger goes up
Hood= D-pad Left and to go down is D-pad Right
DriveTrain= X and Y values of JoySticks on Controller
 */
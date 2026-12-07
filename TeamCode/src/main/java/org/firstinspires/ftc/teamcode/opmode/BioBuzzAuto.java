package org.firstinspires.ftc.teamcode.opmode;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.PoseVelocity2d;
import com.acmerobotics.roadrunner.Vector2d;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.MecanumDrive;

@Autonomous(name = "BioBuzz Auto")
public class BioBuzzAuto extends LinearOpMode {

    @Override
    public void runOpMode() {

        Pose2d startPose = new Pose2d(0, 0, 0);

        MecanumDrive drive = new MecanumDrive(
                hardwareMap,
                startPose
        );

        // Movement power
        double power = 0.2;

        // Movement duration in milliseconds
        long movementTime = 5000;

        waitForStart();

        if (isStopRequested()) return;

        try {

            // Move forward
            drive.setDrivePowers(
                    new PoseVelocity2d(
                            new Vector2d(-power, 0),
                            0
                    )
            );

            sleep(movementTime);

        } finally {

            // Stop motors
            drive.setDrivePowers(
                    new PoseVelocity2d(
                            new Vector2d(0, 0),
                            0
                    )
            );
        }
    }
}

package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.controllers.Controller;
import com.pedropathing.revhub.drivetrains.CoaxialPodConfig;
import com.pedropathing.revhub.drivetrains.SwerveConfig;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

public class DoNotUse {
    // ---------------------------------------------------------------------
    // Swerve drivetrain config
    // ---------------------------------------------------------------------
    // Global settings for the swerve drivetrain. Stays as-is for now.
    //   zeroPowerBehavior: how the wheels act when you stop driving.
    //   manualBrakeMode: the robot resists rolling when power is zero.
    //   voltageCompensation: keeps speed steady as the battery drops. Off here.
    public static SwerveConfig driveConfig = new SwerveConfig(
            c -> {
                c.zeroPowerBehavior.set(SwerveConfig.ZeroPowerBehavior.IGNORE_ANGLE_CHANGES);
                c.manualBrakeMode.set(true);
                c.voltageCompensation.set(false);
            }
    );

    // ---------------------------------------------------------------------
    // Swerve pods
    // ---------------------------------------------------------------------
    // Each pod has its own motor, steering servo, and steering encoder. Names
    // must match your Driver Station configuration exactly.
    //
    // Two things per pod are NOT set yet. Leave them commented until you tune:
    //   1. analogMinVoltage / analogMaxVoltage: found by the pod tuner. Slowly
    //      turn each pod about five full rotations. The min and max voltages
    //      are printed to telemetry. Uncomment and fill in after tuning.
    //   2. angleOffsetRad: the angle, in radians, that the pod reads when it is
    //      facing forward. Use Math.toRadians(offset_in_degrees) to convert from
    //      degrees. Uncomment and fill in after tuning.
    //
    // podOffset: where the pod sits on the robot, in inches. Uses dtLength and
    // dtWidth. Uncomment after measuring the robot.
    //   backRight:  (-dtLength, -dtWidth)
    //   frontLeft:  ( dtLength,  dtWidth)
    //   frontRight: ( dtLength, -dtWidth)
    //   backLeft:   (-dtLength,  dtWidth)
    public static CoaxialPodConfig backRight = new CoaxialPodConfig(
            c -> {
                c.name.set("rightBack");
                c.motorName.set("rb");
                c.servoName.set("rbTurn");
                c.servoEncoderName.set("rbTurnEncoder");
                c.turnController.set(Controller.pid(0.3, 0, 0.005)
                        .plus(Controller.proportionalFeedforward(0)));
                c.driveDirection.set(DcMotorSimple.Direction.FORWARD);
                c.servoDirection.set(DcMotorSimple.Direction.FORWARD);


                /* UNCOMMENT AFTER TUNING THE VOLTAGE RANGE AND ANGLE OFFSET
                c.analogMinVoltage.set(min);
                c.analogMaxVoltage.set(max);

                c.angleOffsetRad.set(Math.toRadians(offset_in_degrees));
                 */

                /* UNCOMMENT AFTER MEASURING THE ROBOT (dtLength and dtWidth)
                c.podOffset.set(Vector2D.cartesian(-dtLength, -dtWidth));
                 */
            }
    );

    public static CoaxialPodConfig frontLeft = new CoaxialPodConfig(
            c -> {
                c.name.set("leftFront");
                c.motorName.set("lf");
                c.servoName.set("lfTurn");
                c.servoEncoderName.set("lfTurnEncoder");
                c.turnController.set(Controller.pid(0.3, 0, 0.005)
                        .plus(Controller.proportionalFeedforward(0)));
                c.driveDirection.set(DcMotorSimple.Direction.FORWARD);
                c.servoDirection.set(DcMotorSimple.Direction.FORWARD);

                /* UNCOMMENT AFTER TUNING THE VOLTAGE RANGE AND ANGLE OFFSET
                c.analogMinVoltage.set(min);
                c.analogMaxVoltage.set(max);

                c.angleOffsetRad.set(Math.toRadians(offset_in_degrees));
                */

                /* UNCOMMENT AFTER MEASURING THE ROBOT (dtLength and dtWidth)
                c.podOffset.set(Vector2D.cartesian(dtLength, dtWidth));
                 */
            }
    );

    public static CoaxialPodConfig frontRight = new CoaxialPodConfig(
            c -> {
                c.name.set("rightFront");
                c.motorName.set("rf");
                c.servoName.set("rfTurn");
                c.servoEncoderName.set("rfTurnEncoder");
                c.turnController.set(Controller.pid(0.3, 0, 0.005)
                        .plus(Controller.proportionalFeedforward(0)));
                c.driveDirection.set(DcMotorSimple.Direction.FORWARD);
                c.servoDirection.set(DcMotorSimple.Direction.FORWARD);

                /* UNCOMMENT AFTER TUNING THE VOLTAGE RANGE AND ANGLE OFFSET
                c.analogMinVoltage.set(min);
                c.analogMaxVoltage.set(max);

                c.angleOffsetRad.set(Math.toRadians(offset_in_degrees));
                 */

                /* UNCOMMENT AFTER MEASURING THE ROBOT (dtLength and dtWidth)
                c.podOffset.set(Vector2D.cartesian(dtLength, -dtWidth));
                 */
            }
    );

    public static CoaxialPodConfig backLeft = new CoaxialPodConfig(
            c -> {
                c.name.set("leftBack");
                c.motorName.set("lb");
                c.servoName.set("lbTurn");
                c.servoEncoderName.set("lbTurnEncoder");
                c.turnController.set(Controller.pid(0.3, 0, 0.0086)
                        .plus(Controller.proportionalFeedforward(0)));
                c.driveDirection.set(DcMotorSimple.Direction.FORWARD);
                c.servoDirection.set(DcMotorSimple.Direction.FORWARD);

                /* UNCOMMENT AFTER TUNING THE VOLTAGE RANGE AND ANGLE OFFSET
                c.analogMinVoltage.set(min);
                c.analogMaxVoltage.set(max);

                c.angleOffsetRad.set(Math.toRadians(offset_in_degrees));
                 */

                /* UNCOMMENT AFTER MEASURING THE ROBOT (dtLength and dtWidth)
                c.podOffset.set(Vector2D.cartesian(-dtLength, dtWidth));
                 */
            }
    );
}

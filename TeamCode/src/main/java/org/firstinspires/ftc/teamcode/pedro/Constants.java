package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.revhub.drivetrains.CoaxialPodConfig;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.drivetrains.SwerveConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

/*
 * Constants
 *
 * This file holds every number and name the Pedro Pathing follower needs:
 * robot measurements, drivetrain setup, localizer (odometry) setup, Foresight
 * tuning values, and the swerve pod setup.
 *
 * Tuning order:
 *   1. Measure dtLength and dtWidth (inches).
 *   2. Measure the Pinpoint pod offsets (inches) and set localizerConfig.
 *   3. Run the Foresight AutoTuner and paste its values into foresightConfig.
 *   4. Tune each swerve pod's voltage range and angle offset, then uncomment
 *      those lines in the pod configs.
 *
 * Units: everything is in inches unless a comment says otherwise.
 */
public class Constants {

    // ---------------------------------------------------------------------
    // Robot measurements
    // ---------------------------------------------------------------------
    // Measure these on the robot in INCHES, from the center of each pod
    // (not the edge of the chassis).
    //   dtLength: distance from the front pods to the back pods (front-to-back).
    //   dtWidth:  distance from the left pods to the right pods (left-to-right).
    // The pod offsets below are built from these two numbers. Until you measure,
    // they are 0, which puts every pod at the robot's center.
    public static double dtLength; // distance front to back, in inches (measure this)
    public static double dtWidth;  // distance left to right, in inches (measure this)

    // ---------------------------------------------------------------------
    // Drivetrain config (Mecanum)
    // ---------------------------------------------------------------------
    // This section describes a MECANUM drivetrain: four wheels with motor names
    // and directions. It is used by create() and the tuners below.
    // NOTE: the swerve pods further down are a different drivetrain type. Make
    // sure the drivetrain you're tuning matches the one you actually built.
    //   Motor names must match your Driver Station configuration exactly.
    //   Directions: if a wheel spins the wrong way during tuning, flip its
    //   FORWARD/REVERSE value.
    public static MecanumConfig drivetrainConfig = new MecanumConfig(
            c -> {
                c.frontLeftName.set("front_left");
                c.backLeftName.set("back_left");
                c.frontRightName.set("front_right");
                c.backRightName.set("back_right");

                c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
                c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
                c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
                c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
                c.manualBrakeMode.set(true); // robot resists rolling when power is zero
            }
    );

    // ---------------------------------------------------------------------
    // Foresight (algorithm) config
    // ---------------------------------------------------------------------
    // Foresight controls how the robot follows paths. These values are NOT
    // measured by hand. Run the Foresight AutoTuner (see Tuning.java), then
    // paste the values it reports into this block.
    // Leave this empty until the AutoTuner has run.
    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                // values from the AutoTuner go here
            }
    );

    // ---------------------------------------------------------------------
    // Localizer config (Pinpoint odometry computer)
    // ---------------------------------------------------------------------
    // The Pinpoint tracks the robot's position using two odometry pods and its
    // own built-in IMU. Because the Pinpoint has its own IMU, you don't need
    // the REV Hub IMU or orientation setup from the two-wheel localizer.
    //   - the FORWARD pod rolls when the robot drives forward/back
    //   - the STRAFE pod rolls when the robot drives sideways
    // The pods plug into the Pinpoint's ports: forward -> Y port, strafe -> X port.
    //
    // Wiring: connect the Pinpoint to a REV Hub with an I2C cable, not to
    // port 0 (the REV Hub's IMU is there).
    //
    // The name "pinpoint" must match the I2C device name in the Driver Station.
    //
    // Measure both offsets in INCHES, from the robot's center of rotation:
    //   xPodOffset (strafe pod): how far sideways the strafe pod sits from center.
    //   yPodOffset (forward pod): how far forward/back the forward pod sits from center.
    // The values below (0.5 and -5.0) are placeholders, NOT your robot's values.
    // Replace them after measuring, then run the Pinpoint tuner (see Tuning.java).
    //
    // Pod directions: if the robot's X or Y reading goes the wrong way when you
    // push it by hand, flip that pod's direction (FORWARD <-> REVERSE).
    public static PinpointConfig localizerConfig = new PinpointConfig(
            c -> {
                c.name.set("pinpoint");
                c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
                c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
                c.xPodOffset.set(0.5);   // strafe pod offset, in inches (replace after measuring)
                c.yPodOffset.set(-5.0);  // forward pod offset, in inches (replace after measuring)
                c.offsetUnits.set(DistanceUnit.INCH);
                c.globalDistanceUnit.set(DistanceUnit.INCH);
                c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
            }
    );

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

    // ---------------------------------------------------------------------
    // Follower creation
    // ---------------------------------------------------------------------
    // create() builds the Follower the robot drives with. It combines the
    // localizer (Pinpoint), the drivetrain (currently Mecanum), and Foresight.
    // If you switch to swerve, this line must use the swerve drivetrain instead
    // of Mecanum, matching the pods above.
    public static Follower create(HardwareMap h) {
        // return new Follower(Drivetrain, Localizer, Foresight);
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }


}
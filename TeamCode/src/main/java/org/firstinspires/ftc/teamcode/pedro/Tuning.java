package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.pedropathing.tuning.autotune.Procedure;
import com.pedropathing.tuning.autotune.Tuner;

import org.firstinspires.ftc.teamcode.pedro.procedures.ForesightTuner;
import org.firstinspires.ftc.teamcode.pedro.procedures.MecanumTuner;
import org.firstinspires.ftc.teamcode.pedro.procedures.PinpointTuner;
import org.firstinspires.ftc.teamcode.pedro.procedures.Tests;

/*
 * Tuning
 *
 * This class lists the tuning OpModes that appear on the Driver Station.
 * Each method marked @Tuner is one entry you can run from the Driver Station.
 *
 * Note
 * The tuning order shown below is just a suggestion.
 * Check the official Pedro Pathing website for the correct order for your version.
 *
 * Run them in this order:
 *   1. mecanumTuner / pinpointTuner: check that the drivetrain and the Pinpoint
 *      work (wheel directions, pod directions, and so on).
 *   2. foresightTuner: runs the Foresight AutoTuner. Paste its results into
 *      foresightConfig in Constants.java.
 *   3. tests: runs the test procedures to confirm everything works together.
 *
 * Note: the tuners use the Mecanum drivetrain and the Pinpoint localizer.
 * If you are tuning swerve, these need to change to match.
 */
public class Tuning {
    // Tuners go here

    // Drivetrain tuner for a Mecanum drive. Run this first to check motor
    // directions and basic drivetrain behavior.
    @Tuner
    public static Procedure mecanumTuner() {

        return new MecanumTuner();

    }

    // Runs the test procedures with the drivetrain, localizer, and Foresight
    // from Constants.java. Use this to confirm the full setup works.
    @Tuner
    public static Procedure tests() {
        return new Tests(hardwareMap -> new Mecanum(hardwareMap, Constants.drivetrainConfig), (hardwareMap -> new PinpointLocalizer(hardwareMap, Constants.localizerConfig)), () -> new Foresight(Constants.foresightConfig));
    }

    // Pinpoint tuner. Run this to check the Pinpoint's forward and strafe pod
    // readings and directions, and to check the pod offsets in Constants.java.
    @Tuner
    public static Procedure pinpointTuner() {
        return new PinpointTuner();
    }

    // Foresight AutoTuner. Run this after the localizer and drivetrain are set
    // up. It reports values for foresightConfig; paste them into Constants.java.
    @Tuner
    public static Procedure foresightTuner() {
        return new ForesightTuner((hardwareMap) -> new PinpointLocalizer(hardwareMap, Constants.localizerConfig), (hardwareMap) -> new Mecanum(hardwareMap, Constants.drivetrainConfig));
    }
}
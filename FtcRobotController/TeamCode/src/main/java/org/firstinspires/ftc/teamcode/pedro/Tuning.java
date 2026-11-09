package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.tuning.autotune.Procedure;
import com.pedropathing.tuning.autotune.Tuner;
import org.firstinspires.ftc.teamcode.pedro.procedures.*;

public class Tuning {
    @Tuner
    public static MecanumTuner mecanumTuner() {
        return new MecanumTuner();
    }

    @Tuner
    public static TwoWheelTuner twoWheelTuner() {
        return new TwoWheelTuner();
    }

    @Tuner
    public static ThreeWheelTuner threeWheelTuner() {
        return new ThreeWheelTuner();
    }

    @Tuner
    public static ThreeWheelIMUTuner threeWheelIMUTuner() {
        return new ThreeWheelIMUTuner();
    }

    @Tuner
    public static PinpointTuner pinpointTuner() {
        return new PinpointTuner();
    }

    @Tuner
    public static OctoQuadTuner octoQuadTuner() {
        return new OctoQuadTuner();
    }

    @Tuner
    public static OTOSTuner ostoTuner() {
        return new OTOSTuner();
    }

    @Tuner
    public static ForesightTuner foresightTuner() {
        return new ForesightTuner(null, null);
    }

    @Tuner
    public static Tests tests() {
        return new Tests(null, null, null);
    }
}

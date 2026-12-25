package com.jeremykenedy.jellyfishtides;

import java.util.Arrays;
import java.util.Random;

public final class TidesTest {
  private static void check(boolean condition) {
    if (!condition) throw new AssertionError();
  }

  public static void main(String[] args) {
    String[] values = new String[TidesOptions.SCHEMA.length];
    for (int row = 0; row < values.length; row++) values[row] = TidesOptions.SCHEMA[row][2];
    TidesOptions defaults = new TidesOptions(values, new Random(1), false);
    check(
        defaults.scene == 0
            && defaults.water == 0
            && defaults.zoom == 1
            && defaults.speed == 1
            && defaults.brightness == 1);
    check(!TidesOptions.supported(null, "random"));
    check(!TidesOptions.supported("scene", null));
    check(!TidesOptions.supported("scene", "invalid"));
    check(!TidesOptions.supported("randomize_all", "random"));
    check(TidesOptions.supported("randomize_all", "true"));
    check(TidesOptions.supported("randomize_all", "false"));
    for (int row = 0; row < values.length; row++) {
      String[] spec = TidesOptions.SCHEMA[row];
      check(TidesOptions.row(spec[0]) == row);
      for (int option = 3; option < spec.length; option++) {
        values[row] = spec[option];
        check(TidesOptions.supported(spec[0], values[row]));
        TidesOptions resolved = new TidesOptions(values, new Random(1), false);
        check(resolved.speed > 0 && resolved.brightness > 0);
      }
      values[row] = null;
      TidesOptions fallback = new TidesOptions(values, new Random(1), false);
      check(fallback.speed > 0);
      values[row] = spec[2];
      check(TidesOptions.supported(spec[0], "random"));
    }
    Arrays.fill(values, "random");

    values[0] = "amber";
    values[1] = "detail";
    values[3] = "night";
    values[4] = "daylight";
    values[5] = "off";
    TidesOptions custom = new TidesOptions(values, new Random(0), false);
    check(
        custom.scene == 2
            && custom.water == 2
            && custom.shade == 0
            && custom.brightness < .5
            && custom.zoom > 1);
    values[0] = "random";
    values[2] = "random";
    boolean slow = false, fast = false;
    for (int seed = 0; seed < 100; seed++) {
      TidesOptions opts = new TidesOptions(values, new Random(seed * 73), seed % 2 == 0);
      check(opts.scene >= 0 && opts.scene <= 2 && opts.zoom >= 1 && opts.shade >= 0);
      slow |= opts.speed < 1;
      fast |= opts.speed > 1;
    }
    check(slow && fast);
    values[0] = "invalid";
    check(new TidesOptions(values, new Random(5), false).scene == 0);
  }
}

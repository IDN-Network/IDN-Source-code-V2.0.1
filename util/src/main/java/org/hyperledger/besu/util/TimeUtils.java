/*
 * Copyright ConsenSys AG.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file except in compliance with
 * the License. You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on
 * an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the License for the
 * specific language governing permissions and limitations under the License.
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.idnecology.idn.util;

import java.time.Duration;
import java.time.Instant;
import java.util.Objects;

/** Lightweight helpers for Unix timestamps and duration formatting used by node utilities. */
public final class TimeUtils {

  private TimeUtils() {}

  /**
   * Current Unix time in whole seconds.
   *
   * @return seconds since the epoch
   */
  public static long unixSeconds() {
    return Instant.now().getEpochSecond();
  }

  /**
   * Current Unix time in milliseconds.
   *
   * @return milliseconds since the epoch
   */
  public static long unixMillis() {
    return Instant.now().toEpochMilli();
  }

  /**
   * Convert whole seconds to milliseconds, rejecting overflow.
   *
   * @param seconds the second count
   * @return {@code seconds * 1000}
   */
  public static long secondsToMillis(final long seconds) {
    try {
      return Math.multiplyExact(seconds, 1000L);
    } catch (final ArithmeticException ex) {
      throw new IllegalArgumentException("seconds value overflows milliseconds: " + seconds, ex);
    }
  }

  /**
   * Convert milliseconds to whole seconds, truncating toward zero.
   *
   * @param millis the millisecond count
   * @return {@code millis / 1000}
   */
  public static long millisToSeconds(final long millis) {
    return millis / 1000L;
  }

  /**
   * Whether {@code deadlineEpochMillis} is at or before the current time.
   *
   * @param deadlineEpochMillis the deadline in Unix milliseconds
   * @return true if the deadline has passed
   */
  public static boolean isExpired(final long deadlineEpochMillis) {
    return unixMillis() >= deadlineEpochMillis;
  }

  /**
   * Clamp {@code value} into the inclusive range {@code [min, max]}.
   *
   * @param value the timestamp or duration to clamp
   * @param min the inclusive lower bound
   * @param max the inclusive upper bound
   * @return the clamped value
   */
  public static long clamp(final long value, final long min, final long max) {
    if (min > max) {
      throw new IllegalArgumentException("min must not exceed max");
    }
    if (value < min) {
      return min;
    }
    if (value > max) {
      return max;
    }
    return value;
  }

  /**
   * Format a duration as a compact {@code HhMmSs} string, omitting zero higher units.
   *
   * @param duration the duration to format
   * @return a human-readable duration such as {@code 1h2m3s}
   */
  public static String formatDuration(final Duration duration) {
    Objects.requireNonNull(duration, "duration");
    if (duration.isNegative()) {
      throw new IllegalArgumentException("duration must not be negative");
    }
    final long totalSeconds = duration.getSeconds();
    final long hours = totalSeconds / 3600;
    final long minutes = (totalSeconds % 3600) / 60;
    final long seconds = totalSeconds % 60;
    final StringBuilder sb = new StringBuilder();
    if (hours > 0) {
      sb.append(hours).append('h');
    }
    if (minutes > 0 || hours > 0) {
      sb.append(minutes).append('m');
    }
    sb.append(seconds).append('s');
    return sb.toString();
  }
}

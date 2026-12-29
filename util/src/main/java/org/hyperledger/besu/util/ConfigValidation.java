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
import java.util.Collection;

/**
 * Validation helpers for node configuration values. Each check returns the validated value and
 * throws {@link InvalidConfigurationException} naming the offending setting when it is rejected.
 */
public final class ConfigValidation {

  private static final int MAX_PORT = 65535;

  private ConfigValidation() {}

  /**
   * Require a non-null, non-blank string.
   *
   * @param name the configuration key
   * @param value the configured value
   * @return {@code value}
   */
  public static String requireNonBlank(final String name, final String value) {
    if (value == null || value.isBlank()) {
      throw new InvalidConfigurationException(name + " must not be blank");
    }
    return value;
  }

  /**
   * Require a strictly positive number.
   *
   * @param name the configuration key
   * @param value the configured value
   * @return {@code value}
   */
  public static long requirePositive(final String name, final long value) {
    if (value <= 0) {
      throw new InvalidConfigurationException(name + " must be positive, got " + value);
    }
    return value;
  }

  /**
   * Require a number within an inclusive range.
   *
   * @param name the configuration key
   * @param value the configured value
   * @param min the inclusive lower bound
   * @param max the inclusive upper bound
   * @return {@code value}
   */
  public static long requireInRange(
      final String name, final long value, final long min, final long max) {
    if (min > max) {
      throw new IllegalArgumentException("min must not exceed max");
    }
    if (value < min || value > max) {
      throw new InvalidConfigurationException(
          name + " must be between " + min + " and " + max + ", got " + value);
    }
    return value;
  }

  /**
   * Require a valid TCP/UDP port. Port 0 is accepted and denotes an ephemeral port.
   *
   * @param name the configuration key
   * @param port the configured port
   * @return {@code port}
   */
  public static int requirePort(final String name, final int port) {
    requireInRange(name, port, 0, MAX_PORT);
    return port;
  }

  /**
   * Require a non-null, strictly positive duration.
   *
   * @param name the configuration key
   * @param duration the configured duration
   * @return {@code duration}
   */
  public static Duration requirePositiveDuration(final String name, final Duration duration) {
    if (duration == null || duration.isZero() || duration.isNegative()) {
      throw new InvalidConfigurationException(name + " must be a positive duration");
    }
    return duration;
  }

  /**
   * Require a non-null, non-empty collection.
   *
   * @param name the configuration key
   * @param values the configured collection
   * @param <T> the collection type
   * @return {@code values}
   */
  public static <T extends Collection<?>> T requireNonEmpty(final String name, final T values) {
    if (values == null || values.isEmpty()) {
      throw new InvalidConfigurationException(name + " must contain at least one entry");
    }
    return values;
  }

  /**
   * Require a non-negative number. Zero is accepted.
   *
   * @param name the configuration key
   * @param value the configured value
   * @return {@code value}
   */
  public static long requireNonNegative(final String name, final long value) {
    if (value < 0) {
      throw new InvalidConfigurationException(name + " must not be negative, got " + value);
    }
    return value;
  }

  /**
   * Require a valid even-length hexadecimal string, with or without a {@code 0x} prefix.
   *
   * @param name the configuration key
   * @param value the configured value
   * @return {@code value}
   */
  public static String requireHex(final String name, final String value) {
    if (!HexStringUtils.isValidHex(value)) {
      throw new InvalidConfigurationException(name + " must be a valid even-length hex string");
    }
    return value;
  }

  /**
   * Require a 20-byte hexadecimal account address.
   *
   * @param name the configuration key
   * @param value the configured value
   * @return the normalized {@code 0x}-prefixed lower-case address
   */
  public static String requireAddress(final String name, final String value) {
    if (!AddressUtils.isAddress(value)) {
      throw new InvalidConfigurationException(name + " must be a 20-byte hex address");
    }
    return AddressUtils.normalize(value);
  }
}

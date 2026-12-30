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

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Lightweight string helpers for configuration, logging and RPC formatting. */
public final class StringUtils {

  private StringUtils() {}

  /**
   * Whether {@code value} is null, empty or only whitespace.
   *
   * @param value the candidate string
   * @return true if the value has no textual content
   */
  public static boolean isBlank(final String value) {
    return value == null || value.isBlank();
  }

  /**
   * Return {@code value} with surrounding whitespace removed, or an empty string if null.
   *
   * @param value the candidate string
   * @return a non-null trimmed string
   */
  public static String trimToEmpty(final String value) {
    return value == null ? "" : value.trim();
  }

  /**
   * Truncate {@code value} to at most {@code maxLength} characters.
   *
   * @param value the source string
   * @param maxLength the maximum length, must not be negative
   * @return the original string if short enough, otherwise a prefix
   */
  public static String truncate(final String value, final int maxLength) {
    Objects.requireNonNull(value, "value");
    if (maxLength < 0) {
      throw new IllegalArgumentException("maxLength must not be negative");
    }
    if (value.length() <= maxLength) {
      return value;
    }
    return value.substring(0, maxLength);
  }

  /**
   * Split {@code value} on commas and drop blank segments.
   *
   * @param value a comma-separated list, may be null
   * @return the non-blank trimmed items in order
   */
  public static List<String> splitCsv(final String value) {
    final List<String> out = new ArrayList<>();
    if (isBlank(value)) {
      return out;
    }
    for (final String part : value.split(",")) {
      final String trimmed = part.trim();
      if (!trimmed.isEmpty()) {
        out.add(trimmed);
      }
    }
    return out;
  }

  /**
   * Null-safe case-insensitive equality.
   *
   * @param left the left-hand string
   * @param right the right-hand string
   * @return true if both are null or equal ignoring case
   */
  public static boolean equalsIgnoreCase(final String left, final String right) {
    if (left == null || right == null) {
      return left == right;
    }
    return left.equalsIgnoreCase(right);
  }
}

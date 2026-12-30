/*
 * Copyright contributors to Idn ecology Idn.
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
package org.idnecology.idn.util.number;

/** Binary size units and helpers for converting between them. */
public final class ByteUnits {
  /** The constant KILOBYTE. */
  public static final int KILOBYTE = 1 << 10;

  /** The constant MEGABYTE. */
  public static final int MEGABYTE = 1 << 20;

  /** The constant GIGABYTE. */
  public static final int GIGABYTE = 1 << 30;

  private ByteUnits() {}

  /**
   * Convert a whole number of kibibytes to bytes.
   *
   * @param kibibytes the kibibyte count
   * @return {@code kibibytes * 1024}
   */
  public static long kibibytesToBytes(final long kibibytes) {
    return Math.multiplyExact(kibibytes, KILOBYTE);
  }

  /**
   * Convert a whole number of mebibytes to bytes.
   *
   * @param mebibytes the mebibyte count
   * @return {@code mebibytes * 1024 * 1024}
   */
  public static long mebibytesToBytes(final long mebibytes) {
    return Math.multiplyExact(mebibytes, MEGABYTE);
  }

  /**
   * Convert a byte count to whole kibibytes, truncating toward zero.
   *
   * @param bytes the byte count
   * @return {@code bytes / 1024}
   */
  public static long bytesToKibibytes(final long bytes) {
    return bytes / KILOBYTE;
  }

  /**
   * Convert a byte count to whole mebibytes, truncating toward zero.
   *
   * @param bytes the byte count
   * @return {@code bytes / 1024 / 1024}
   */
  public static long bytesToMebibytes(final long bytes) {
    return bytes / MEGABYTE;
  }

  /**
   * Convert a byte count to whole gibibytes, truncating toward zero.
   *
   * @param bytes the byte count
   * @return {@code bytes / 1024 / 1024 / 1024}
   */
  public static long bytesToGibibytes(final long bytes) {
    return bytes / GIGABYTE;
  }

  /**
   * Format a byte count as a compact binary size such as {@code 512 B} or {@code 3 MiB}.
   *
   * @param bytes the byte count, must not be negative
   * @return a human-readable size
   */
  public static String format(final long bytes) {
    if (bytes < 0) {
      throw new IllegalArgumentException("byte count must not be negative");
    }
    if (bytes >= GIGABYTE && bytes % GIGABYTE == 0) {
      return (bytes / GIGABYTE) + " GiB";
    }
    if (bytes >= MEGABYTE && bytes % MEGABYTE == 0) {
      return (bytes / MEGABYTE) + " MiB";
    }
    if (bytes >= KILOBYTE && bytes % KILOBYTE == 0) {
      return (bytes / KILOBYTE) + " KiB";
    }
    return bytes + " B";
  }
}

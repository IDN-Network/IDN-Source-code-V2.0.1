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

import java.util.Objects;

/** Lightweight byte-array helpers used by node utilities and configuration code. */
public final class BytesUtils {

  private BytesUtils() {}

  /**
   * Concatenate two byte arrays into a newly allocated array.
   *
   * @param left the left-hand bytes
   * @param right the right-hand bytes
   * @return {@code left || right}
   */
  public static byte[] concat(final byte[] left, final byte[] right) {
    Objects.requireNonNull(left, "left");
    Objects.requireNonNull(right, "right");
    final byte[] out = new byte[left.length + right.length];
    System.arraycopy(left, 0, out, 0, left.length);
    System.arraycopy(right, 0, out, left.length, right.length);
    return out;
  }

  /**
   * Whether every byte in the array is zero. An empty array is treated as all-zero.
   *
   * @param bytes the bytes to inspect
   * @return true if all bytes are zero
   */
  public static boolean isZero(final byte[] bytes) {
    Objects.requireNonNull(bytes, "bytes");
    for (final byte b : bytes) {
      if (b != 0) {
        return false;
      }
    }
    return true;
  }

  /**
   * Constant-time equality check for two byte arrays of equal length.
   *
   * <p>Returns false immediately on a null input or a length mismatch, because those outcomes are
   * not secret. For equal lengths the comparison always walks every byte so that the running time
   * does not depend on the position of the first difference.
   *
   * @param left the left-hand bytes
   * @param right the right-hand bytes
   * @return true if both arrays are non-null, equal length, and identical
   */
  public static boolean constantTimeEquals(final byte[] left, final byte[] right) {
    if (left == null || right == null || left.length != right.length) {
      return false;
    }
    int diff = 0;
    for (int i = 0; i < left.length; i++) {
      diff |= left[i] ^ right[i];
    }
    return diff == 0;
  }

  /**
   * Return a newly allocated copy of {@code bytes} with the element order reversed.
   *
   * @param bytes the bytes to reverse
   * @return the reversed copy
   */
  public static byte[] reverse(final byte[] bytes) {
    Objects.requireNonNull(bytes, "bytes");
    final byte[] out = new byte[bytes.length];
    for (int i = 0; i < bytes.length; i++) {
      out[i] = bytes[bytes.length - 1 - i];
    }
    return out;
  }

  /**
   * XOR two equal-length arrays into a newly allocated array.
   *
   * @param left the left-hand bytes
   * @param right the right-hand bytes
   * @return {@code left XOR right}
   * @throws IllegalArgumentException if the arrays have different lengths
   */
  public static byte[] xor(final byte[] left, final byte[] right) {
    Objects.requireNonNull(left, "left");
    Objects.requireNonNull(right, "right");
    if (left.length != right.length) {
      throw new IllegalArgumentException(
          "xor requires equal lengths, got " + left.length + " and " + right.length);
    }
    final byte[] out = new byte[left.length];
    for (int i = 0; i < left.length; i++) {
      out[i] = (byte) (left[i] ^ right[i]);
    }
    return out;
  }

  /**
   * Copy a half-open range {@code [start, end)} out of {@code bytes}.
   *
   * @param bytes the source array
   * @param start the inclusive start index
   * @param end the exclusive end index
   * @return a newly allocated slice
   */
  public static byte[] slice(final byte[] bytes, final int start, final int end) {
    Objects.requireNonNull(bytes, "bytes");
    if (start < 0 || end < start || end > bytes.length) {
      throw new IndexOutOfBoundsException(
          "invalid slice [" + start + ", " + end + ") for length " + bytes.length);
    }
    final byte[] out = new byte[end - start];
    System.arraycopy(bytes, start, out, 0, out.length);
    return out;
  }

  /**
   * Left-pad {@code bytes} with zeros so that the result has length {@code size}.
   *
   * @param bytes the source array
   * @param size the desired length
   * @return {@code bytes} unchanged if already long enough, otherwise a zero-padded copy
   */
  public static byte[] leftPad(final byte[] bytes, final int size) {
    Objects.requireNonNull(bytes, "bytes");
    if (size < 0) {
      throw new IllegalArgumentException("size must not be negative");
    }
    if (bytes.length >= size) {
      return bytes.clone();
    }
    final byte[] out = new byte[size];
    System.arraycopy(bytes, 0, out, size - bytes.length, bytes.length);
    return out;
  }

  /**
   * Right-pad {@code bytes} with zeros so that the result has length {@code size}.
   *
   * @param bytes the source array
   * @param size the desired length
   * @return {@code bytes} unchanged if already long enough, otherwise a zero-padded copy
   */
  public static byte[] rightPad(final byte[] bytes, final int size) {
    Objects.requireNonNull(bytes, "bytes");
    if (size < 0) {
      throw new IllegalArgumentException("size must not be negative");
    }
    if (bytes.length >= size) {
      return bytes.clone();
    }
    final byte[] out = new byte[size];
    System.arraycopy(bytes, 0, out, 0, bytes.length);
    return out;
  }

  /**
   * Trim leading zero bytes. An all-zero or empty array becomes an empty array.
   *
   * @param bytes the source array
   * @return a copy without leading zeros
   */
  public static byte[] trimLeadingZeros(final byte[] bytes) {
    Objects.requireNonNull(bytes, "bytes");
    int start = 0;
    while (start < bytes.length && bytes[start] == 0) {
      start++;
    }
    return slice(bytes, start, bytes.length);
  }
}

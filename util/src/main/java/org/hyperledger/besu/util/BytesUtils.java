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
}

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

/**
 * Dependency-free helpers for encoding and decoding {@code 0x}-prefixed hexadecimal strings, as used
 * throughout the Ethereum JSON-RPC surface.
 */
public final class HexStringUtils {

  private static final char[] HEX_CHARS = "0123456789abcdef".toCharArray();

  private HexStringUtils() {}

  /**
   * Whether the given string begins with a {@code 0x} or {@code 0X} prefix.
   *
   * @param value the string to test, may be null
   * @return true if value has a hex prefix
   */
  public static boolean hasPrefix(final String value) {
    return value != null
        && value.length() >= 2
        && value.charAt(0) == '0'
        && (value.charAt(1) == 'x' || value.charAt(1) == 'X');
  }

  /**
   * Return the given string without a leading {@code 0x} prefix, if present.
   *
   * @param value the string to strip
   * @return value without its hex prefix
   */
  public static String stripPrefix(final String value) {
    return hasPrefix(value) ? value.substring(2) : value;
  }

  /**
   * Encode raw bytes as a lower-case {@code 0x}-prefixed hex string.
   *
   * @param bytes the bytes to encode
   * @return the {@code 0x}-prefixed hex representation
   */
  public static String encode(final byte[] bytes) {
    final StringBuilder sb = new StringBuilder(2 + bytes.length * 2);
    sb.append("0x");
    for (final byte b : bytes) {
      sb.append(HEX_CHARS[(b >> 4) & 0x0f]);
      sb.append(HEX_CHARS[b & 0x0f]);
    }
    return sb.toString();
  }

  /**
   * Decode a hex string, with or without a {@code 0x} prefix, into raw bytes.
   *
   * @param value the hex string to decode
   * @return the decoded bytes
   * @throws IllegalArgumentException if value is null, has odd length, or contains a non-hex
   *     character
   */
  public static byte[] decode(final String value) {
    if (value == null) {
      throw new IllegalArgumentException("hex string must not be null");
    }
    final String body = stripPrefix(value);
    if (body.length() % 2 != 0) {
      throw new IllegalArgumentException("hex string must have an even number of digits");
    }
    final byte[] out = new byte[body.length() / 2];
    for (int i = 0; i < out.length; i++) {
      final int hi = digit(body.charAt(i * 2));
      final int lo = digit(body.charAt(i * 2 + 1));
      out[i] = (byte) ((hi << 4) | lo);
    }
    return out;
  }

  /**
   * Whether the given string is a valid hex string (optionally {@code 0x}-prefixed) of even length.
   *
   * @param value the string to validate, may be null
   * @return true if value is valid hex
   */
  public static boolean isValidHex(final String value) {
    if (value == null) {
      return false;
    }
    final String body = stripPrefix(value);
    if (body.isEmpty() || body.length() % 2 != 0) {
      return false;
    }
    for (int i = 0; i < body.length(); i++) {
      if (!isHexChar(body.charAt(i))) {
        return false;
      }
    }
    return true;
  }

  private static boolean isHexChar(final char c) {
    return (c >= '0' && c <= '9') || (c >= 'a' && c <= 'f') || (c >= 'A' && c <= 'F');
  }

  private static int digit(final char c) {
    if (c >= '0' && c <= '9') {
      return c - '0';
    }
    if (c >= 'a' && c <= 'f') {
      return c - 'a' + 10;
    }
    if (c >= 'A' && c <= 'F') {
      return c - 'A' + 10;
    }
    throw new IllegalArgumentException("invalid hex character: " + c);
  }
}

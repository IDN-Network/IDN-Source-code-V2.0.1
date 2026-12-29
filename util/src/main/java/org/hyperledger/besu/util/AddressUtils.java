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
 * Helpers for 20-byte Ethereum-style account addresses used by RPC, genesis and permissioning code.
 *
 * <p>Checksum (EIP-55) is not enforced here so that callers can accept both mixed-case and
 * lower-case inputs. Use {@link #normalize(String)} when a canonical form is required.
 */
public final class AddressUtils {

  /** Length of an address in bytes. */
  public static final int ADDRESS_BYTE_LENGTH = 20;

  /** Length of the hex body of an address, excluding any {@code 0x} prefix. */
  public static final int ADDRESS_HEX_LENGTH = ADDRESS_BYTE_LENGTH * 2;

  private static final String ZERO_BODY = "0000000000000000000000000000000000000000";

  private AddressUtils() {}

  /**
   * Whether {@code value} is a 20-byte hex address, with or without a {@code 0x} prefix.
   *
   * @param value the candidate address, may be null
   * @return true if the value is a well-formed address
   */
  public static boolean isAddress(final String value) {
    if (value == null) {
      return false;
    }
    final String body = HexStringUtils.stripPrefix(value);
    if (body.length() != ADDRESS_HEX_LENGTH) {
      return false;
    }
    for (int i = 0; i < body.length(); i++) {
      if (!isHexChar(body.charAt(i))) {
        return false;
      }
    }
    return true;
  }

  /**
   * Whether {@code value} is the all-zero address.
   *
   * @param value the candidate address, may be null
   * @return true if the value is a well-formed zero address
   */
  public static boolean isZeroAddress(final String value) {
    return isAddress(value) && HexStringUtils.stripPrefix(value).equalsIgnoreCase(ZERO_BODY);
  }

  /**
   * Normalize an address to a lower-case {@code 0x}-prefixed hex string.
   *
   * @param value the address to normalize
   * @return the canonical form
   * @throws IllegalArgumentException if {@code value} is not a well-formed address
   */
  public static String normalize(final String value) {
    if (!isAddress(value)) {
      throw new IllegalArgumentException("invalid address: " + value);
    }
    return "0x" + HexStringUtils.stripPrefix(value).toLowerCase();
  }

  /**
   * Compare two addresses ignoring case and the presence of a {@code 0x} prefix.
   *
   * @param left the left-hand address
   * @param right the right-hand address
   * @return true if both values are well-formed and denote the same 20 bytes
   */
  public static boolean equal(final String left, final String right) {
    if (!isAddress(left) || !isAddress(right)) {
      return false;
    }
    return HexStringUtils.stripPrefix(left).equalsIgnoreCase(HexStringUtils.stripPrefix(right));
  }

  /**
   * Decode a well-formed address into 20 raw bytes.
   *
   * @param value the address to decode
   * @return the 20-byte representation
   */
  public static byte[] toBytes(final String value) {
    if (!isAddress(value)) {
      throw new IllegalArgumentException("invalid address: " + value);
    }
    return HexStringUtils.decode(value);
  }

  private static boolean isHexChar(final char c) {
    return (c >= '0' && c <= '9') || (c >= 'a' && c <= 'f') || (c >= 'A' && c <= 'F');
  }
}

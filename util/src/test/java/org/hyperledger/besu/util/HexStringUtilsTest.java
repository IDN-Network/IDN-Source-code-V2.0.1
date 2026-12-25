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

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

public class HexStringUtilsTest {

  @Test
  public void hasPrefixDetectsBothCases() {
    assertThat(HexStringUtils.hasPrefix("0xab")).isTrue();
    assertThat(HexStringUtils.hasPrefix("0Xab")).isTrue();
    assertThat(HexStringUtils.hasPrefix("ab")).isFalse();
    assertThat(HexStringUtils.hasPrefix(null)).isFalse();
  }

  @Test
  public void stripPrefixRemovesOnlyWhenPresent() {
    assertThat(HexStringUtils.stripPrefix("0xABCD")).isEqualTo("ABCD");
    assertThat(HexStringUtils.stripPrefix("ABCD")).isEqualTo("ABCD");
  }

  @Test
  public void encodeProducesLowercasePrefixedHex() {
    assertThat(HexStringUtils.encode(new byte[] {0x0f, (byte) 0xa5, 0x00}))
        .isEqualTo("0x0fa500");
    assertThat(HexStringUtils.encode(new byte[0])).isEqualTo("0x");
  }

  @Test
  public void decodeRoundTripsWithEncode() {
    final byte[] original = new byte[] {0x00, (byte) 0xde, (byte) 0xad, (byte) 0xbe, (byte) 0xef};
    assertThat(HexStringUtils.decode(HexStringUtils.encode(original))).isEqualTo(original);
  }

  @Test
  public void decodeAcceptsUnprefixedAndMixedCase() {
    assertThat(HexStringUtils.decode("DeAd")).isEqualTo(new byte[] {(byte) 0xde, (byte) 0xad});
  }

  @Test
  public void decodeRejectsOddLength() {
    assertThatThrownBy(() -> HexStringUtils.decode("0xabc"))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  public void decodeRejectsNonHex() {
    assertThatThrownBy(() -> HexStringUtils.decode("0xzz"))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  public void decodeRejectsNull() {
    assertThatThrownBy(() -> HexStringUtils.decode(null))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  public void isValidHexChecks() {
    assertThat(HexStringUtils.isValidHex("0xdeadbeef")).isTrue();
    assertThat(HexStringUtils.isValidHex("deadbeef")).isTrue();
    assertThat(HexStringUtils.isValidHex("0xabc")).isFalse();
    assertThat(HexStringUtils.isValidHex("0xzz")).isFalse();
    assertThat(HexStringUtils.isValidHex("")).isFalse();
    assertThat(HexStringUtils.isValidHex(null)).isFalse();
  }
}

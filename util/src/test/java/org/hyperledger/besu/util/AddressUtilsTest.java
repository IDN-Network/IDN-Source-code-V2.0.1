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

public class AddressUtilsTest {

  private static final String MIXED = "0xAbCDef0123456789aBCdef0123456789ABcDef01";

  @Test
  public void isAddressAcceptsPrefixedAndBareHex() {
    assertThat(AddressUtils.isAddress(MIXED)).isTrue();
    assertThat(AddressUtils.isAddress(MIXED.substring(2))).isTrue();
    assertThat(AddressUtils.isAddress("0x1234")).isFalse();
    assertThat(AddressUtils.isAddress("0xzzcdef0123456789abcdef0123456789abcdef01")).isFalse();
    assertThat(AddressUtils.isAddress(null)).isFalse();
  }

  @Test
  public void zeroAddressDetectionAndNormalize() {
    assertThat(AddressUtils.isZeroAddress("0x0000000000000000000000000000000000000000")).isTrue();
    assertThat(AddressUtils.isZeroAddress(MIXED)).isFalse();
    assertThat(AddressUtils.normalize(MIXED))
        .isEqualTo("0xabcdef0123456789abcdef0123456789abcdef01");
  }

  @Test
  public void equalIgnoresCaseAndPrefix() {
    assertThat(AddressUtils.equal(MIXED, MIXED.toLowerCase())).isTrue();
    assertThat(AddressUtils.equal(MIXED, "0x" + MIXED.substring(2).toLowerCase())).isTrue();
    assertThat(AddressUtils.equal(MIXED, "0x0000000000000000000000000000000000000000")).isFalse();
  }

  @Test
  public void toBytesDecodesTwentyBytes() {
    assertThat(AddressUtils.toBytes("0x0000000000000000000000000000000000000001")).hasSize(20);
    assertThatThrownBy(() -> AddressUtils.toBytes("0x01"))
        .isInstanceOf(IllegalArgumentException.class);
  }
}

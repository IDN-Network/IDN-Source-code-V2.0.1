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

public class BytesUtilsTest {

  @Test
  public void concatJoinsArrays() {
    assertThat(BytesUtils.concat(new byte[] {1, 2}, new byte[] {3}))
        .isEqualTo(new byte[] {1, 2, 3});
  }

  @Test
  public void isZeroDetectsAllZeroAndEmpty() {
    assertThat(BytesUtils.isZero(new byte[0])).isTrue();
    assertThat(BytesUtils.isZero(new byte[] {0, 0})).isTrue();
    assertThat(BytesUtils.isZero(new byte[] {0, 1})).isFalse();
  }

  @Test
  public void constantTimeEqualsComparesContents() {
    assertThat(BytesUtils.constantTimeEquals(new byte[] {1, 2}, new byte[] {1, 2})).isTrue();
    assertThat(BytesUtils.constantTimeEquals(new byte[] {1, 2}, new byte[] {1, 3})).isFalse();
    assertThat(BytesUtils.constantTimeEquals(new byte[] {1}, new byte[] {1, 0})).isFalse();
  }

  @Test
  public void reverseCopiesInOppositeOrder() {
    assertThat(BytesUtils.reverse(new byte[] {1, 2, 3})).isEqualTo(new byte[] {3, 2, 1});
  }

  @Test
  public void xorRequiresEqualLengths() {
    assertThat(BytesUtils.xor(new byte[] {0x0f, 0x00}, new byte[] {0x01, (byte) 0xff}))
        .isEqualTo(new byte[] {0x0e, (byte) 0xff});
    assertThatThrownBy(() -> BytesUtils.xor(new byte[] {1}, new byte[] {1, 2}))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  public void sliceAndPadAndTrim() {
    assertThat(BytesUtils.slice(new byte[] {9, 8, 7, 6}, 1, 3)).isEqualTo(new byte[] {8, 7});
    assertThat(BytesUtils.leftPad(new byte[] {1, 2}, 4)).isEqualTo(new byte[] {0, 0, 1, 2});
    assertThat(BytesUtils.rightPad(new byte[] {1, 2}, 4)).isEqualTo(new byte[] {1, 2, 0, 0});
    assertThat(BytesUtils.trimLeadingZeros(new byte[] {0, 0, 5})).isEqualTo(new byte[] {5});
    assertThat(BytesUtils.trimLeadingZeros(new byte[] {0, 0})).isEqualTo(new byte[0]);
  }
}

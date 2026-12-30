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
package org.idnecology.idn.util.number;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

public class ByteUnitsTest {

  @Test
  public void convertsAndFormatsBinaryUnits() {
    assertThat(ByteUnits.KILOBYTE).isEqualTo(1024);
    assertThat(ByteUnits.MEGABYTE).isEqualTo(1024 * 1024);
    assertThat(ByteUnits.kibibytesToBytes(3)).isEqualTo(3072L);
    assertThat(ByteUnits.mebibytesToBytes(2)).isEqualTo(2L * 1024 * 1024);
    assertThat(ByteUnits.bytesToKibibytes(4096)).isEqualTo(4L);
    assertThat(ByteUnits.bytesToMebibytes(3L * ByteUnits.MEGABYTE)).isEqualTo(3L);
    assertThat(ByteUnits.bytesToGibibytes(2L * ByteUnits.GIGABYTE)).isEqualTo(2L);
    assertThat(ByteUnits.format(512)).isEqualTo("512 B");
    assertThat(ByteUnits.format(2048)).isEqualTo("2 KiB");
    assertThat(ByteUnits.format(3L * ByteUnits.MEGABYTE)).isEqualTo("3 MiB");
  }

  @Test
  public void rejectsNegativeFormat() {
    assertThatThrownBy(() -> ByteUnits.format(-1)).isInstanceOf(IllegalArgumentException.class);
  }
}

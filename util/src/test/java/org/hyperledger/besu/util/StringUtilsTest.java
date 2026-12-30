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

public class StringUtilsTest {

  @Test
  public void blankTrimAndTruncate() {
    assertThat(StringUtils.isBlank(null)).isTrue();
    assertThat(StringUtils.isBlank("  ")).isTrue();
    assertThat(StringUtils.isBlank("idn")).isFalse();
    assertThat(StringUtils.trimToEmpty(null)).isEqualTo("");
    assertThat(StringUtils.trimToEmpty("  ab ")).isEqualTo("ab");
    assertThat(StringUtils.truncate("abcdef", 3)).isEqualTo("abc");
    assertThat(StringUtils.truncate("ab", 3)).isEqualTo("ab");
    assertThatThrownBy(() -> StringUtils.truncate("ab", -1))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  public void splitCsvAndEqualsIgnoreCase() {
    assertThat(StringUtils.splitCsv(" a, ,b, c ")).containsExactly("a", "b", "c");
    assertThat(StringUtils.splitCsv(null)).isEmpty();
    assertThat(StringUtils.equalsIgnoreCase("IDN", "idn")).isTrue();
    assertThat(StringUtils.equalsIgnoreCase(null, null)).isTrue();
    assertThat(StringUtils.equalsIgnoreCase("a", null)).isFalse();
  }
}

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

import java.time.Duration;
import java.util.List;
import org.junit.jupiter.api.Test;

public class ConfigValidationTest {

  @Test
  public void acceptsWellFormedValues() {
    assertThat(ConfigValidation.requireNonBlank("rpc-http-host", "127.0.0.1"))
        .isEqualTo("127.0.0.1");
    assertThat(ConfigValidation.requirePositive("max-peers", 25)).isEqualTo(25);
    assertThat(ConfigValidation.requireNonNegative("min-gas-price", 0)).isEqualTo(0);
    assertThat(ConfigValidation.requirePort("p2p-port", 0)).isEqualTo(0);
    assertThat(ConfigValidation.requirePort("rpc-http-port", 8545)).isEqualTo(8545);
    assertThat(ConfigValidation.requirePositiveDuration("timeout", Duration.ofSeconds(1)))
        .isEqualTo(Duration.ofSeconds(1));
    assertThat(ConfigValidation.requireNonEmpty("bootnodes", List.of("enode://a"))).hasSize(1);
    assertThat(ConfigValidation.requireHex("genesis-hash", "0xdead")).isEqualTo("0xdead");
    assertThat(
            ConfigValidation.requireAddress(
                "coinbase", "AbCDef0123456789aBCdef0123456789ABcDef01"))
        .isEqualTo("0xabcdef0123456789abcdef0123456789abcdef01");
  }

  @Test
  public void rejectsInvalidValues() {
    assertThatThrownBy(() -> ConfigValidation.requireNonBlank("name", "  "))
        .isInstanceOf(InvalidConfigurationException.class);
    assertThatThrownBy(() -> ConfigValidation.requireNonNegative("n", -1))
        .isInstanceOf(InvalidConfigurationException.class);
    assertThatThrownBy(() -> ConfigValidation.requirePort("port", 70000))
        .isInstanceOf(InvalidConfigurationException.class);
    assertThatThrownBy(() -> ConfigValidation.requireHex("hex", "0xabc"))
        .isInstanceOf(InvalidConfigurationException.class);
    assertThatThrownBy(() -> ConfigValidation.requireAddress("addr", "0x1234"))
        .isInstanceOf(InvalidConfigurationException.class);
  }
}

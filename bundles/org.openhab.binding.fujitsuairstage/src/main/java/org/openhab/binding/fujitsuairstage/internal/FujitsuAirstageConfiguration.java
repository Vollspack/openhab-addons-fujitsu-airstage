/*
 * Copyright (c) 2010-2026 Contributors to the openHAB project
 *
 * See the NOTICE file(s) distributed with this work for additional
 * information.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0
 *
 * SPDX-License-Identifier: EPL-2.0
 */
package org.openhab.binding.fujitsuairstage.internal;

/**
 * Thing configuration for a local Fujitsu Airstage WLAN module.
 *
 * @author Codex - Initial contribution
 */
public class FujitsuAirstageConfiguration {
    public String host = "";
    public String deviceId = "";
    public int refreshInterval = 30;
    public int timeout = 3000;
}

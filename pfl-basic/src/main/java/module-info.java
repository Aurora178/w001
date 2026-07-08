/*
 * Copyright (c) 2025 Contributors to the Eclipse Foundation
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0, which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 *
 * This Source Code may also be made available under the following Secondary
 * Licenses when the conditions for such availability set forth in the
 * Eclipse Public License v. 2.0 are satisfied: GNU General Public License,
 * version 2 with the GNU Classpath Exception, which is available at
 * https://www.gnu.org/software/classpath/license.html.
 *
 * SPDX-License-Identifier: EPL-2.0 OR GPL-2.0 WITH Classpath-exception-2.0
 */

module com.cvicse.inforsuite.pfl.basic {

    requires jdk.unsupported;
    requires java.logging;
    requires transitive java.management;

    exports com.cvicse.inforsuite.pfl.basic.algorithm;
    exports com.cvicse.inforsuite.pfl.basic.concurrent;
    exports com.cvicse.inforsuite.pfl.basic.contain;
    exports com.cvicse.inforsuite.pfl.basic.facet;
    exports com.cvicse.inforsuite.pfl.basic.fsm;
    exports com.cvicse.inforsuite.pfl.basic.func;
    exports com.cvicse.inforsuite.pfl.basic.graph;
    exports com.cvicse.inforsuite.pfl.basic.logex;
    exports com.cvicse.inforsuite.pfl.basic.proxy;
    exports com.cvicse.inforsuite.pfl.basic.reflection;
}

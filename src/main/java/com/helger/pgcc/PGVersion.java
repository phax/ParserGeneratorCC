/*
 * Copyright 2017-2026 Philip Helger, pgcc@helger.com
 *
 * Copyright 2011 Google Inc. All Rights Reserved.
 * Author: sreeni@google.com (Sreeni Viswanadha)
 *
 * Copyright (c) 2006, Sun Microsystems, Inc.
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 *     * Redistributions of source code must retain the above copyright notice,
 *       this list of conditions and the following disclaimer.
 *     * Redistributions in binary form must reproduce the above copyright
 *       notice, this list of conditions and the following disclaimer in the
 *       documentation and/or other materials provided with the distribution.
 *     * Neither the name of the Sun Microsystems, Inc. nor the names of its
 *       contributors may be used to endorse or promote products derived from
 *       this software without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE
 * LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
 * CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
 * SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
 * INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
 * CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
 * ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF
 * THE POSSIBILITY OF SUCH DAMAGE.
 */
package com.helger.pgcc;

import com.helger.base.exception.InitializationException;
import com.helger.base.string.StringHelper;
import com.helger.base.version.BuildVersionInfo;

/**
 * Supply the version number.
 */
public final class PGVersion
{
  /**
   * The major version of this generator.
   */
  public static final String MAJOR_VERSION;
  /**
   * The minor version of this generator.
   */
  public static final String MINOR_VERSION;
  /**
   * The patch version of this generator.
   */
  public static final String PATCH_VERSION;

  /** e.g. 1.0 */
  public static final String MAJOR_DOT_MINOR;
  /**
   * e.g. 1.0.0-SNAPSHOT
   *
   * @deprecated Use {@link #BUILD_VERSION} instead
   */
  @Deprecated (forRemoval = true, since = "3.0.1")
  public static final String VERSION_NUMBER;

  /**
   * The full version number of this generator as read from the properties file, e.g.
   * 1.0.0-SNAPSHOT
   *
   * @since 3.0.1
   */
  public static final String BUILD_VERSION;
  /**
   * The build timestamp of this generator as read from the properties file.
   *
   * @since 3.0.1
   */
  public static final String BUILD_TIMESTAMP;

  static
  {
    final BuildVersionInfo aInfo = BuildVersionInfo.readFromClassPath (PGVersion.class, "pgcc-version.properties");
    final String sProjectVersion = aInfo.getVersion ();
    final String sProjectTimestamp = aInfo.getTimestamp ();
    if (BuildVersionInfo.UNDEFINED.equals (sProjectVersion))
      throw new InitializationException ("Failed to load " + CPG.APP_NAME + " version number");
    if (BuildVersionInfo.UNDEFINED.equals (sProjectTimestamp))
      throw new InitializationException ("Failed to load " + CPG.APP_NAME + " build timestamp");

    final String [] aParts = StringHelper.getExplodedArray ('.', sProjectVersion, 3);

    MAJOR_VERSION = aParts[0];
    MINOR_VERSION = aParts.length > 1 ? aParts[1] : "";
    PATCH_VERSION = aParts.length > 2 ? aParts[2] : "";
    MAJOR_DOT_MINOR = MAJOR_VERSION + "." + MINOR_VERSION;
    VERSION_NUMBER = MAJOR_VERSION + "." + MINOR_VERSION + "." + PATCH_VERSION;
    BUILD_VERSION = sProjectVersion;
    BUILD_TIMESTAMP = sProjectTimestamp;
  }

  private PGVersion ()
  {}
}

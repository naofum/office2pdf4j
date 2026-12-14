/*
 * Copyright 2026 Naofumi Fukue
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package io.github.naofum.office2pdf4j.api;

/**
 * Common base class for fatal conversion errors raised by every converter.
 *
 * <p>{@link #pageName()} identifies the failing part of the document: a sheet
 * name for Excel, a "Slide N" label for PowerPoint and a "Page N" label for
 * Word. Format-specific subclasses offer more descriptive accessors.</p>
 */
public class Office2PdfException extends Exception {

    private final ErrorCode code;
    private final String pageName;
    private final String location;

    public Office2PdfException(ErrorCode code, String message) {
        this(code, message, null, null, null);
    }

    public Office2PdfException(ErrorCode code, String message, Throwable cause) {
        this(code, message, null, null, cause);
    }

    public Office2PdfException(ErrorCode code, String message, String pageName, String location) {
        this(code, message, pageName, location, null);
    }

    public Office2PdfException(ErrorCode code, String message, String pageName,
                               String location, Throwable cause) {
        super(message, cause);
        this.code = code;
        this.pageName = pageName;
        this.location = location;
    }

    public ErrorCode code() {
        return code;
    }

    public String pageName() {
        return pageName;
    }

    public String location() {
        return location;
    }
}

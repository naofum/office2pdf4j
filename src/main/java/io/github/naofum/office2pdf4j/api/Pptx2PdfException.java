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
 * Fatal error raised by the PowerPoint converter.
 */
public class Pptx2PdfException extends Office2PdfException {

    public Pptx2PdfException(ErrorCode code, String message) {
        super(code, message);
    }

    public Pptx2PdfException(ErrorCode code, String message, Throwable cause) {
        super(code, message, cause);
    }

    public Pptx2PdfException(ErrorCode code, String message, String slideName, String location) {
        super(code, message, slideName, location);
    }

    public Pptx2PdfException(ErrorCode code, String message, String slideName,
                             String location, Throwable cause) {
        super(code, message, slideName, location, cause);
    }

    /** "Slide N" label of the failing slide, if known. */
    public String slideName() {
        return pageName();
    }
}

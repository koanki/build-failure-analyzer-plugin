/*
 * The MIT License
 *
 * Copyright 2024 Sony Mobile Communications Inc. All rights reserved.
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 */
package com.sonyericsson.jenkins.plugins.bfa.model;

/**
 * Holds the occurrence count of a failure cause, used for the trend dashboard widget.
 */
public class CauseCount {

    private final String causeId;
    private final String causeName;
    private final int count;

    /**
     * Standard constructor.
     * @param causeId   the id of the failure cause.
     * @param causeName the display name of the failure cause.
     * @param count     the number of occurrences.
     */
    public CauseCount(String causeId, String causeName, int count) {
        this.causeId = causeId;
        this.causeName = causeName;
        this.count = count;
    }

    /**
     * Getter for the cause id.
     * @return the cause id.
     */
    public String getCauseId() {
        return causeId;
    }

    /**
     * Getter for the cause name.
     * @return the cause name.
     */
    public String getCauseName() {
        return causeName;
    }

    /**
     * Getter for the occurrence count.
     * @return the count.
     */
    public int getCount() {
        return count;
    }
}

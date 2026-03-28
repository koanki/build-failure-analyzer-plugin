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

package com.sonyericsson.jenkins.plugins.bfa.model.FailureCauseTrendAction;

topCauses = it.topCauses;

if (topCauses != null && !topCauses.isEmpty()) {
    def maxCount = topCauses[0].count ?: 1

    div(style: "margin-top: 1em; margin-bottom: 1em;") {
        h2(style: "font-size: 1em; margin-bottom: 0.5em;",
           "Top Failure Causes (last ${it.trendDays} days)")
        table(style: "width: 100%; border-collapse: collapse;") {
            for (cause in topCauses) {
                def barPct = (int) Math.round(cause.count * 100.0 / maxCount)
                tr {
                    td(style: "padding: 2px 6px 2px 0; white-space: nowrap; font-size: 0.9em;",
                       title: cause.causeId) {
                        text(cause.causeName)
                    }
                    td(style: "width: 100%; padding: 2px 0;") {
                        div(style: "background: #d9534f; height: 14px; width: ${barPct}%; min-width: 2px;")
                    }
                    td(style: "padding: 2px 0 2px 6px; white-space: nowrap; font-size: 0.9em; font-weight: bold;") {
                        text(cause.count)
                    }
                }
            }
        }
    }
}

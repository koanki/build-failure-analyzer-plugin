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

import com.sonyericsson.jenkins.plugins.bfa.PluginImpl;
import com.sonyericsson.jenkins.plugins.bfa.db.KnowledgeBase;
import edu.umd.cs.findbugs.annotations.NonNull;
import hudson.model.InvisibleAction;
import hudson.model.Job;

import java.util.Collections;
import java.util.List;

/**
 * Job-level action that provides a "top failure causes" trend widget for the last 30 days.
 * Rendered via jobMain.groovy on the project page.
 */
public class FailureCauseTrendAction extends InvisibleAction {

    /** Number of past days to include in the trend query. */
    public static final int TREND_DAYS = 30;
    /** Maximum number of causes to display. */
    public static final int TREND_LIMIT = 5;

    private final Job<?, ?> job;

    /**
     * Standard constructor.
     * @param job the job this action is attached to.
     */
    public FailureCauseTrendAction(@NonNull Job<?, ?> job) {
        this.job = job;
    }

    /**
     * Returns the top failure causes for this job over the last {@value #TREND_DAYS} days,
     * ordered by occurrence count descending.
     *
     * @return list of {@link CauseCount}, empty if statistics are disabled or unavailable.
     */
    public List<CauseCount> getTopCauses() {
        KnowledgeBase kb = PluginImpl.getInstance().getKnowledgeBase();
        if (!kb.isEnableStatistics()) {
            return Collections.emptyList();
        }
        try {
            return kb.getTopFailureCauses(job.getFullName(), TREND_DAYS, TREND_LIMIT);
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }

    /**
     * Returns the number of days covered by the trend widget.
     * @return the number of days.
     */
    public int getTrendDays() {
        return TREND_DAYS;
    }
}

/**
 * Copyright (c) 2026 Hrushikesh Panda.
 *
 * All rights are reserved . Reproduction in whole and in part is prohibited
 * without writing consent to the copyright owner.
 *
 */

package com.hkp.action;

import com.hkp.model.Task;

/**
 * Complete Task Action is a class implemented from Task Action interface.
 */
public class CompleteTaskAction implements TaskAction {

    private Task task;

    public CompleteTaskAction(Task task) {
        this.task = task;
    }

    @Override
    public void execute() {
        task.completeStatus();
        System.out.println(
                "CompleteTaskAction: EXECUTED");
    }

    @Override
    public void undo() {
        task.reopenStatus();
        System.out.println(
                "CompleteTaskAction: UNDONE");
    }

}

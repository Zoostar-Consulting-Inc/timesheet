package com.zoostarinc.timesheet.app.response;

import java.util.Collection;
import java.util.HashSet;
import java.util.function.Function;

import com.zoostarinc.timesheet.core.model.TimesheetResponse;
import com.zoostarinc.timesheet.core.model.WorkflowableTimesheet;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class WorkflowableTimesheetResponseFunction implements Function<WorkflowableTimesheet, TimesheetResponse> {

	@Override
	public TimesheetResponse apply(WorkflowableTimesheet workflowable) {
		log.info("Processing workflowable: {}...", workflowable);
		var state = workflowable.getState();
		Collection<String> actions = HashSet.newHashSet(state.getActions().size());
		state.getActions().forEach(action -> actions.add(action.getName()));
		return new TimesheetResponse(workflowable.getPeriodEnding(), workflowable.getHours(), state.getName(), actions);
	}

}

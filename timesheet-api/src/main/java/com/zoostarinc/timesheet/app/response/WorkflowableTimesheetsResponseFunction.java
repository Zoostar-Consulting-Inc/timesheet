package com.zoostarinc.timesheet.app.response;

import java.util.ArrayList;
import java.util.Collection;
import java.util.function.Function;

import com.zoostarinc.timesheet.core.model.TimesheetRequest;
import com.zoostarinc.timesheet.dao.entity.TimesheetEntity;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
public class WorkflowableTimesheetsResponseFunction implements Function<Collection<TimesheetEntity>, Collection<TimesheetRequest>> {

	@Override
	public Collection<TimesheetRequest> apply(Collection<TimesheetEntity> entities) {
		log.info("Processing {} workflowables...", entities.size());
		Collection<TimesheetRequest> timesheets = new ArrayList<>(entities.size());
		entities.forEach(e -> timesheets.add(new TimesheetRequest(e.getKey().getPeriodEnding(), e.getHours())));
		return timesheets;
	}

}

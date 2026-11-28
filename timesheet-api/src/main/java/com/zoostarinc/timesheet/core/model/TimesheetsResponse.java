package com.zoostarinc.timesheet.core.model;

import java.util.Collection;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class TimesheetsResponse {

	private final String state;

	private final Collection<String> actions;
	
	private final Collection<TimesheetRequest> requests;

}

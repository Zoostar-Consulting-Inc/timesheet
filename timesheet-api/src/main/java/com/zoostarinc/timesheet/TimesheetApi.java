package com.zoostarinc.timesheet;

import java.util.Collection;
import java.util.function.Function;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

import com.zoostarinc.timesheet.app.response.WorkflowableTimesheetResponseFunction;
import com.zoostarinc.timesheet.app.response.WorkflowableTimesheetsResponseFunction;
import com.zoostarinc.timesheet.core.model.TimesheetRequest;
import com.zoostarinc.timesheet.core.model.TimesheetResponse;
import com.zoostarinc.timesheet.core.model.WorkflowableTimesheet;
import com.zoostarinc.timesheet.dao.entity.TimesheetEntity;

import lombok.Generated;

@Generated
@SpringBootApplication
@EnableAspectJAutoProxy
@ComponentScan(basePackages = { "net.zoostar", "com.zoostarinc" })
public class TimesheetApi extends SpringBootServletInitializer {

	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(TimesheetApi.class);
	}

	public static void main(String[] args) {
		SpringApplication.run(TimesheetApi.class, args);
	}

	@Bean
	Function<WorkflowableTimesheet, TimesheetResponse> timesheetResponseFunction() {
		return new WorkflowableTimesheetResponseFunction();
	}

	@Bean
	Function<Collection<TimesheetEntity>, Collection<TimesheetRequest>> timesheetsResponseFunction() {
		return new WorkflowableTimesheetsResponseFunction();
	}

}

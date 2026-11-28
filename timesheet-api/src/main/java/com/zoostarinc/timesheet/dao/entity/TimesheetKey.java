package com.zoostarinc.timesheet.dao.entity;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Embeddable
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
public class TimesheetKey implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2469744089439862998L;

	@Column(name = "user_id", nullable = false)
	private String userId;

	@Column(name = "period_ending", nullable = false)
	private LocalDate periodEnding;

}
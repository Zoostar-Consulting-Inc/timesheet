package com.zoostarinc.timesheet.dao.entity;

import java.util.Objects;
import java.util.UUID;

import org.springframework.data.domain.Persistable;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Entity
@Table(name = "timesheet", uniqueConstraints = @UniqueConstraint(
		name = "uk_timesheet_user_period",
		columnNames = { "user_id", "period_ending" }))
@ToString
@NoArgsConstructor
public class TimesheetEntity implements Persistable<UUID> {

	@Id
	@Column(name = "id", nullable = false, updatable = false)
	private UUID id;

	@Embedded
	private TimesheetKey key;

	@Column(nullable = false)
	private Integer hours = 0;

	@Column(nullable = false)
	private String state;

	public TimesheetEntity(TimesheetKey key) {
		this.key = key;
	}

	@PrePersist
	void assignId() {
		if (id == null) {
			id = UUID.randomUUID();
		}
	}

	@Override
	public boolean isNew() {
		return id == null;
	}

	@Override
	public int hashCode() {
		return Objects.hash(key);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof TimesheetEntity)) {
			return false;
		}
		TimesheetEntity other = (TimesheetEntity) obj;
		return Objects.equals(key, other.key);
	}

}
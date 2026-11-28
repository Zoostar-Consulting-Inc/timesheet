package com.zoostarinc.timesheet.dao.repository;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.repository.CrudRepository;

import com.zoostarinc.timesheet.dao.entity.TimesheetEntity;
import com.zoostarinc.timesheet.dao.entity.TimesheetKey;

public interface TimesheetRepository extends CrudRepository<TimesheetEntity, UUID> {

	Optional<TimesheetEntity> findByKey(TimesheetKey key);

	Collection<TimesheetEntity> findByKeyUserIdAndState(String userId, String state);

}
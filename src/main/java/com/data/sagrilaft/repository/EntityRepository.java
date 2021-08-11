package com.data.sagrilaft.repository;

import com.data.sagrilaft.domain.EntityPersist;
import org.springframework.data.repository.CrudRepository;

public interface EntityRepository  extends CrudRepository<EntityPersist, Long> {

}

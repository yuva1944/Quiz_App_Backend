package com.nirmaan.pro.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nirmaan.pro.Entity.OptionEntity;
@Repository
public interface OptionRepository extends JpaRepository<OptionEntity, Integer> {

}

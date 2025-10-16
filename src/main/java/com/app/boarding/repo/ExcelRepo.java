package com.app.boarding.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.app.boarding.Model.BoardingMembers;

public interface ExcelRepo extends JpaRepository<BoardingMembers, Long>{
	List<BoardingMembers> findByAddress(String address);
	@Query("Select b from BoardingMembers b where b.empName = :emp")
	List<BoardingMembers> findByEmppNameJpql(@Param("emp") String emp);
	@Query(value="Select * from boarding_members b where b.board_id = :board_id",nativeQuery=true)
	List<BoardingMembers> findByIdNativee(@Param("board_id") long id);
}

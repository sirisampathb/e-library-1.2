package com.archivalia.borrow;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface BorrowRepository extends JpaRepository<BorrowRecord,Long>{ List<BorrowRecord> findByUsername(String username); }

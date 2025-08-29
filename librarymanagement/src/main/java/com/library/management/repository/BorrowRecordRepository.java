package com.library.management.repository;

import com.library.management.entity.BorrowRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {
    @Query("SELECT br FROM BorrowRecord br WHERE br.member.memberId = :memberId AND br.returnDate IS NULL")
    List<BorrowRecord> findActiveBorrowsByMember(Long memberId);
}
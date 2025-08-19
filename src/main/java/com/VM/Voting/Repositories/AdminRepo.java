package com.VM.Voting.Repositories;

import com.VM.Voting.Entities.AdminEn;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminRepo extends JpaRepository<AdminEn,Long> {
    AdminEn findByAdminName(String AdminName);
}

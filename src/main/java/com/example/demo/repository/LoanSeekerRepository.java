package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.beans.LoanSeekerBean;
import java.util.List;

@Repository
public interface LoanSeekerRepository extends JpaRepository<LoanSeekerBean, String> {

	public List<LoanSeekerBean> findByEmail(String email);
}

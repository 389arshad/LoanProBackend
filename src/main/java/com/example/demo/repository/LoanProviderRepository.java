package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.beans.LoanProviderBean;

@Repository
public interface LoanProviderRepository extends JpaRepository<LoanProviderBean, String> {

	public List<LoanProviderBean> findByEmail(String email);
}

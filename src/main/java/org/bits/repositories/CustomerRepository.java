package org.bits.repositories;

import org.bits.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<User, Long> 
{
	User findByEmail(String email);
}

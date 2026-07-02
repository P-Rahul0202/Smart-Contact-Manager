package com.scm.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.scm.entities.Contact;
import com.scm.entities.User;


@Repository
public interface ContactRepo extends JpaRepository<Contact,String> {
    // find the contact by user

    Page<Contact> findByUser(User user,Pageable pageable);

    @Query("select c from Contact c where c.user.id = :userId")
    List<Contact> findByUserId(@Param("userId") String userId);

    // count no of contacts under dashboard page 
    long countByUser(User user);

    // search in the contact form
    Page<Contact> findByNameContainingAndUser(String nameKeyword,User user, Pageable pageable);
    Page<Contact> findByEmailContainingAndUser(String emailKeyword,User user, Pageable pageable);
    Page<Contact> findByPhoneNumberContainingAndUser(String phoneKeyword,User user, Pageable pageable);
}

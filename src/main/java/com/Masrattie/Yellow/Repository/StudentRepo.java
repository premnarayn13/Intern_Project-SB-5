package com.Masrattie.Yellow.Repository;

import com.Masrattie.Yellow.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository

public interface StudentRepo extends JpaRepository<Student, Integer> {

    List<Student> findByGenderAndTech(String gender,String tech);
    List<Student> findByTech(String tech);

    @Query(nativeQuery = true,
    value="SELECT * FROM Student where gender=:gender And tech=:tech")

    List<Student> findByGenAndTech(
            @Param("gender")  String gender,
            @Param("tech") String tech
    );

    @Query("SELECT s FROM Student s WHERE s.getname() =: 'jonny'")
    List<Student> findByName();
}

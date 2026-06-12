package com.jatin.SpringJDBCeg.repository;

import com.jatin.SpringJDBCeg.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Service
public class StudentRepos
{
    @Autowired

    private JdbcTemplate jdbc;

    public void save(Student student)
    {
        String sql = "insert into student (age,rollNo,name ) values (?,?,?)";
      int rows = jdbc.update(sql,student.getAge(),student.getRollNo(),student.getName());
      System.out.println(rows + " effected");
    }

    public List<Student> findAll(Student student)
    {
        String sql = "select * from student";
        RowMapper<Student> mapper = new RowMapper<Student>() {
            @Override
            public Student mapRow(ResultSet rs, int rowNum) throws SQLException
            {
                Student student = new Student();
                student.setAge(rs.getInt("age"));
                student.setRollNo(rs.getInt("rollNo"));
                student.setName((rs.getString("name")));
                return student;
            }
        };
        return jdbc.query(sql,mapper);

        //        LAMBDA EXPRESSION

//        RowMapper<Student> mapper =(ResultSet rs, int rowNum) ->
//        {
//            student.setAge(rs.getInt("age"));
//            student.setRollNo(rs.getInt("rollNo"));
//            student.setName(rs.getString("name"));
//            return student;
//        };
//
//        return jdbc.query(sql,mapper);

//        return jdbc.query(sql,(ResultSet rs, int rowNum) ->
//        {
//            student.setAge(rs.getInt("age"));
//            student.setRollNo(rs.getInt("rollNo"));
//            student.setName(rs.getString("name"));
//            return student;
//        }
//        );
    }
    public JdbcTemplate getJdbc() {
        return jdbc;
    }

    public void setJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }


}

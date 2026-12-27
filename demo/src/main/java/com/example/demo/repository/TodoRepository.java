package com.example.demo.repository;
import com.example.demo.entity.Todo;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import  java.util.List;
@Repository
public class TodoRepository {
    private final JdbcTemplate jdbc;
        public TodoRepository(JdbcTemplate jdbc){
            this.jdbc=jdbc;
        }
        public List<Todo> findAll(){
            String sql="SELECT id,title,done,due_date FROM todo ORDER BY id DESC";
            return jdbc.query(sql,(rs,rowNum)->{
                Todo t=new Todo();
                t.setId(rs.getInt("id"));
                t.setTitle(rs.getString("title"));
                t.setDone(rs.getBoolean("done"));
                java.sql.Date d=rs.getDate("due_date");
                t.setDueDate(d==null?null:d.toLocalDate());
                return t;
            });
        }
        public int insert(String title,LocalDate dueDate){
            return jdbc.update("insert into todo(title,due_date) value(?,?)",title,dueDate);
            //增加一条课程，id有自增
        }
        public int updateDone(Integer id,Boolean done){
            return jdbc.update("update todo set done =? where id=?",done,id);
        }//通过id搜索课程是否上完
        public int deleteById(Integer id){
            return  jdbc.update("delete from todo where id=?",id);
        }//删除功能，也是用id查找

    }


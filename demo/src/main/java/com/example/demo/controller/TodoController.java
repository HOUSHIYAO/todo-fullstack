package com.example.demo.controller;
import com.example.demo.entity.Todo;
import com.example.demo.repository.TodoRepository;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.time.LocalDate;
import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.Map;
import org.springframework.web.bind.annotation.RequestMapping;
@RestController//这是一个"处理网页请求的类"，请把它管起来
//这个类里方法的返回值，直接当响应内容发回给浏览器
//处理返回值变成json值
@RequestMapping("/api/todos")//下面接口路径都是以这个开口
@CrossOrigin//开启跨域支持
public class TodoController {
    private final TodoRepository repository;//数据库访问接口，调用关于数据库的方法
    public  TodoController(TodoRepository respository){
        this.repository=respository;//固定写法，Spring自动把 TodoRepository 的实例传进来
    }
    @GetMapping//处理HTTP get请求 加上前面前缀接口
    public List<Todo>list(){
        return repository.findAll();//查询todo表所有记录
    }
    @PostMapping//新增
    public Map<String, Object> add(@RequestBody Map<String, String> body) {
        String title=body.get("title");
        String due=body.get("dueDate");
        LocalDate dueDate=(due==null||due.isEmpty())?null :LocalDate.parse(due);
        repository.insert(title,dueDate);
        return Map.of("code", 0, "msg", "添加成功");
    }

    @PutMapping("/{id}")//更新
    public Map<String, Object> update(@PathVariable Integer id,
                                      @RequestBody
                                      //把请求体里的 JSON 读出来，反序列化成后面声明的 Java 类型
                                      Map<String, Boolean> body) {
        repository.updateDone(id, body.get("done"));
        return Map.of("code", 0, "msg", "更新成功");
    }

    @DeleteMapping("/{id}")//删除
    //{}占位符，路径后面加入id路径，处理请求
    public Map<String, Object> delete(@PathVariable Integer id) {//接受路径id值
        repository.deleteById(id);//运行方法
        return Map.of("code", 0, "msg", "删除成功");
    }         //快速创建一个Map集合  //0代表成功，业务状态码    //前端提示信息
}

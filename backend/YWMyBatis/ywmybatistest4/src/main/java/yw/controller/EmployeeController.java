package yw.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import yw.mapper.DepartmentMapper;
import yw.mapper.EmployeeMapper;
import yw.pojo.vo.DepartmentVO;
import yw.pojo.vo.EmployeeVO;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // 允许跨域
public class EmployeeController {

    @Autowired
    private EmployeeMapper employeeMapper;

    @Autowired
    private DepartmentMapper departmentMapper;

    /**
     * 获取所有员工（一对一联查）
     */
    @GetMapping("/employees")
    public List<EmployeeVO> getEmployees() {
        return employeeMapper.selectEmployeeWithDept();
    }

    /**
     * 获取所有部门（一对多联查）
     */
    @GetMapping("/departments")
    public List<DepartmentVO> getDepartments() {
        return departmentMapper.selectDeptWithEmployees();
    }

    /**
     * 添加员工（带验证）
     */
    @PostMapping("/employees")
    public Map<String, String> addEmployee(@Valid @RequestBody EmployeeDTO employeeDTO) {
        // 在此处本应调用 mapper.insert，但根据实战任务要求，主要是完成联查逻辑。
        // 为了演示表单提交提示和验证，我们这里模拟执行成功。
        System.out.println("收到新增员工请求: " + employeeDTO);
        return Map.of("message", "员工 " + employeeDTO.getName() + " 添加成功！");
    }

    /**
     * 内部 DTO 类，用于输入校验
     */
    public static class EmployeeDTO {
        @NotBlank(message = "姓名不能为空")
        private String name;

        @NotNull(message = "年龄不能为空")
        @Min(value = 18, message = "年龄不能小于18岁")
        private Integer age;

        @NotBlank(message = "性别不能为空")
        private String gender;

        @NotNull(message = "部门ID不能为空")
        private Integer deptId;

        // Getters and Setters
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public Integer getAge() { return age; }
        public void setAge(Integer age) { this.age = age; }
        public String getGender() { return gender; }
        public void setGender(String gender) { this.gender = gender; }
        public Integer getDeptId() { return deptId; }
        public void setDeptId(Integer deptId) { this.deptId = deptId; }

        @Override
        public String toString() {
            return "EmployeeDTO{name='" + name + "', age=" + age + ", gender='" + gender + "', deptId=" + deptId + "}";
        }
    }
}

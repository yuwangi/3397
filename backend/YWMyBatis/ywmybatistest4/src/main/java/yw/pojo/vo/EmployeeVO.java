package yw.pojo.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import yw.pojo.entity.Department;

/**
 * 员工VO类 - 用于一对一查询，包含所属部门信息
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeVO {
    private Integer id;      // 员工ID
    private String name;     // 员工姓名
    private Integer age;     // 员工年龄
    private String gender;   // 性别
    private Department department;  // 所属部门信息 (一对一)
}

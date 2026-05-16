package yw.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 员工实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
    private Integer id;      // 员工ID
    private String name;     // 员工姓名
    private Integer age;     // 员工年龄
    private String gender;   // 性别
    private Integer deptId;  // 所属部门ID
}

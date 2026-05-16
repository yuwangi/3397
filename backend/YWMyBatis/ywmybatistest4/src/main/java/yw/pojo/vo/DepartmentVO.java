package yw.pojo.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import yw.pojo.entity.Employee;
import java.util.List;

/**
 * 部门VO类 - 用于一对多查询，包含部门下的所有员工
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentVO {
    private Integer id;       // 部门ID
    private String deptName;  // 部门名称
    private String location;  // 办公地点
    private List<Employee> employees; // 部门下的员工列表 (一对多)
}

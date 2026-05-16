package yw.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 部门实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Department {
    private Integer id;       // 部门ID
    private String deptName;  // 部门名称
    private String location;  // 办公地点
}

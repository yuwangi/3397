package yw.mapper;

import org.apache.ibatis.annotations.Mapper;
import yw.pojo.entity.Department;
import yw.pojo.vo.DepartmentVO;
import java.util.List;

/**
 * 部门Mapper接口
 */
@Mapper
public interface DepartmentMapper {
    // 基础查询方法
    List<Department> selectAll();

    // 一对多查询：获取部门及其下所有员工信息
    List<DepartmentVO> selectDeptWithEmployees();
}

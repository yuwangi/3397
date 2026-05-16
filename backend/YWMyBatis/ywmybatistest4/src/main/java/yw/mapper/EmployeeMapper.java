package yw.mapper;

import org.apache.ibatis.annotations.Mapper;
import yw.pojo.entity.Employee;
import yw.pojo.vo.EmployeeVO;
import java.util.List;

/**
 * 员工Mapper接口
 */
@Mapper
public interface EmployeeMapper {
    // 基础查询方法
    List<Employee> selectAll();

    // 一对一查询：获取员工及其所属部门信息
    List<EmployeeVO> selectEmployeeWithDept();
}

package yw;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import yw.mapper.DepartmentMapper;
import yw.mapper.EmployeeMapper;
import yw.pojo.vo.DepartmentVO;
import yw.pojo.vo.EmployeeVO;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class MyBatisTest {

    @Autowired
    private EmployeeMapper employeeMapper;

    @Autowired
    private DepartmentMapper departmentMapper;

    @Test
    public void testSelectEmployeeWithDept() {
        System.out.println("======= 开始测试 一对一查询 (员工及其所属部门) =======");
        List<EmployeeVO> list = employeeMapper.selectEmployeeWithDept();
        assertNotNull(list);
        assertFalse(list.isEmpty());
        list.forEach(vo -> {
            System.out.println("员工: " + vo.getName() + ", 部门: " + 
                (vo.getDepartment() != null ? vo.getDepartment().getDeptName() : "无"));
        });
        System.out.println("======= 一对一查询测试完成 =======");
    }

    @Test
    public void testSelectDeptWithEmployees() {
        System.out.println("======= 开始测试 一对多查询 (部门及其下所有员工) =======");
        List<DepartmentVO> list = departmentMapper.selectDeptWithEmployees();
        assertNotNull(list);
        assertFalse(list.isEmpty());
        list.forEach(vo -> {
            System.out.println("部门: " + vo.getDeptName() + ", 员工人数: " + 
                (vo.getEmployees() != null ? vo.getEmployees().size() : 0));
            if (vo.getEmployees() != null) {
                vo.getEmployees().forEach(emp -> System.out.println("  - 员工: " + emp.getName()));
            }
        });
        System.out.println("======= 一对多查询测试完成 =======");
    }
}

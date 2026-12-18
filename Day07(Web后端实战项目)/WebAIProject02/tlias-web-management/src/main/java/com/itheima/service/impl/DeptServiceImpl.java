package com.itheima.service.impl;

import com.itheima.exception.DeleteException;
import com.itheima.mapper.DeptMapper;
import com.itheima.pojo.Dept;
import com.itheima.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
//这里选择去用@Service,而不是@Component,主要原因是我们已经知道service是业务层了,然后这个@Service底层其实已经封装了@Component
//总而言之,这个注解的主要目的,也是把他放在IOC容器里面

//在说说其他的
//- `@Component`：通用，不知道属于哪一层的时候用
//- `@Service`：专门给业务层（Service）用，语义上标明这是业务逻辑
//- `@Repository`：专门给 Mapper(MyBaits框架下) / DAO 层(数据访问层)用
//- `@Controller`：专门给控制层用,当然这个东西已经被封装到了@RestController下(@RestController=@RestBody+@Controller)

public class DeptServiceImpl implements DeptService {

    //注入的必须是Mapper接口:MyBatis只会给接口生成代理对象放进IOC容器
    //之前那个DeptMapperImpl是普通类,贴@Mapper也不会成为Bean,已删除
    @Autowired
    private DeptMapper deptMapper;

    @Override
    public List<Dept> findAll() {
        return deptMapper.findAll() ;
    }

    @Override
    public void deleteById(Integer id) {

        //这里还要去加个需求如果下面有员工则提示:返回给前端
        //对不起，当前部门下有员工，不能直接删除！
            Integer count= deptMapper.countEmp(id);
            if(count>0){
                throw new DeleteException("对不起，当前部门下有员工，不能直接删除！");
            }
            else {
                deptMapper.deleteByID(id);
            }

    }

    @Override
    public void add(Dept dept) {

        //1.补全基础属性-createTime ,updateTime,(这里的createTime ,updateTime 其实设置都是当前系统时间)
         dept.setCreateTime(LocalDateTime.now());
         dept.setUpdateTime(LocalDateTime.now());

         //同样注意:用注入的代理对象 deptMapper(小写)调用,而不是接口名 DeptMapper
         deptMapper.insert(dept);
    }

    @Override
    public Dept getById(Integer id) {
        return deptMapper.getByID(id);
    }

    @Override
    public void update(Dept dept) {
        //1.补全基础属性-createTime ,updateTime,(这里的createTime ,updateTime 其实设置都是当前系统时间)
        dept.setUpdateTime(LocalDateTime.now());

        //同样注意:用注入的代理对象 deptMapper(小写)调用,而不是接口名 DeptMapper
        deptMapper.update(dept);
    }

}

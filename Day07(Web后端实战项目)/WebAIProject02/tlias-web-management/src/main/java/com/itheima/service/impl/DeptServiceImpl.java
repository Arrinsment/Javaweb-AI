package com.itheima.service.impl;

import com.itheima.mapper.DeptMapper;
import com.itheima.pojo.Dept;
import com.itheima.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
        deptMapper.deleteByID(id);
    }
}

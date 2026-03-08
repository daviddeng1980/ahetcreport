package com.etc.daily.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.etc.daily.common.PageQuery;
import com.etc.daily.common.PageResult;
import com.etc.daily.dto.UserDTO;
import com.etc.daily.entity.SysUser;
import com.etc.daily.entity.SysUserRole;
import com.etc.daily.exception.BusinessException;
import com.etc.daily.mapper.SysUserMapper;
import com.etc.daily.mapper.SysUserRoleMapper;
import com.etc.daily.service.UserService;
import com.etc.daily.vo.UserVO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final SysUserMapper userMapper;
    private final SysUserRoleMapper userRoleMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public PageResult<UserVO> getUserPage(PageQuery query, String keyword) {
        Page<SysUser> page = new Page<>(query.getCurrent(), query.getSize());
        
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysUser::getDeleted, 0);
        
        if (keyword != null && !keyword.isEmpty()) {
            wrapper.and(w -> w.like(SysUser::getUsername, keyword)
                    .or()
                    .like(SysUser::getRealName, keyword)
                    .or()
                    .like(SysUser::getPhone, keyword));
        }
        
        wrapper.orderByDesc(SysUser::getCreateTime);
        
        Page<SysUser> userPage = userMapper.selectPage(page, wrapper);
        
        List<UserVO> records = userPage.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        
        return PageResult.of(userPage.getTotal(), query.getCurrent(), query.getSize(), records);
    }

    @Override
    public UserVO getUserById(Long id) {
        SysUser user = userMapper.selectById(id);
        if (user == null || user.getDeleted() == 1) {
            throw new BusinessException("用户不存在");
        }
        return convertToVO(user);
    }

    @Override
    @Transactional
    public void createUser(UserDTO userDTO) {
        // 检查用户名是否已存在
        SysUser existUser = userMapper.selectOne(
            new LambdaQueryWrapper<SysUser>()
                .eq(SysUser::getUsername, userDTO.getUsername())
                .eq(SysUser::getDeleted, 0)
        );
        
        if (existUser != null) {
            throw new BusinessException("用户名已存在");
        }
        
        SysUser user = new SysUser();
        BeanUtils.copyProperties(userDTO, user);
        
        // 默认密码
        String defaultPassword = userDTO.getPassword() != null ? userDTO.getPassword() : "123456";
        user.setPassword(passwordEncoder.encode(defaultPassword));
        
        if (user.getStatus() == null) {
            user.setStatus(1);
        }
        
        userMapper.insert(user);
        
        // 关联角色
        if (userDTO.getRoleId() != null) {
            SysUserRole userRole = new SysUserRole();
            userRole.setUserId(user.getId());
            userRole.setRoleId(userDTO.getRoleId());
            userRoleMapper.insert(userRole);
        }
    }

    @Override
    @Transactional
    public void updateUser(UserDTO userDTO) {
        SysUser user = userMapper.selectById(userDTO.getId());
        if (user == null || user.getDeleted() == 1) {
            throw new BusinessException("用户不存在");
        }
        
        // 检查用户名是否被其他用户使用
        SysUser existUser = userMapper.selectOne(
            new LambdaQueryWrapper<SysUser>()
                .eq(SysUser::getUsername, userDTO.getUsername())
                .ne(SysUser::getId, userDTO.getId())
                .eq(SysUser::getDeleted, 0)
        );
        
        if (existUser != null) {
            throw new BusinessException("用户名已存在");
        }
        
        BeanUtils.copyProperties(userDTO, user, "password");
        userMapper.updateById(user);
        
        // 更新角色
        if (userDTO.getRoleId() != null) {
            userRoleMapper.delete(
                new LambdaQueryWrapper<SysUserRole>()
                    .eq(SysUserRole::getUserId, user.getId())
            );
            
            SysUserRole userRole = new SysUserRole();
            userRole.setUserId(user.getId());
            userRole.setRoleId(userDTO.getRoleId());
            userRoleMapper.insert(userRole);
        }
    }

    @Override
    @Transactional
    public void deleteUser(Long id) {
        SysUser user = userMapper.selectById(id);
        if (user == null || user.getDeleted() == 1) {
            throw new BusinessException("用户不存在");
        }
        
        userMapper.deleteById(id);
        
        // 删除角色关联
        userRoleMapper.delete(
            new LambdaQueryWrapper<SysUserRole>()
                .eq(SysUserRole::getUserId, id)
        );
    }

    @Override
    public void updateStatus(Long id, Integer status) {
        SysUser user = userMapper.selectById(id);
        if (user == null || user.getDeleted() == 1) {
            throw new BusinessException("用户不存在");
        }
        
        user.setStatus(status);
        userMapper.updateById(user);
    }

    @Override
    public void resetPassword(Long id, String newPassword) {
        SysUser user = userMapper.selectById(id);
        if (user == null || user.getDeleted() == 1) {
            throw new BusinessException("用户不存在");
        }
        
        user.setPassword(passwordEncoder.encode(newPassword));
        userMapper.updateById(user);
    }

    private UserVO convertToVO(SysUser user) {
        UserVO userVO = new UserVO();
        BeanUtils.copyProperties(user, userVO);
        
        List<String> roles = userMapper.selectUserRoles(user.getId());
        userVO.setRoles(roles);
        
        return userVO;
    }
}

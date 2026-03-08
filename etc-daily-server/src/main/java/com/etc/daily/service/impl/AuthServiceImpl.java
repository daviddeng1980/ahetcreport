package com.etc.daily.service.impl;

import com.alibaba.fastjson2.JSON;
import com.etc.daily.dto.LoginDTO;
import com.etc.daily.dto.UserDTO;
import com.etc.daily.entity.SysMenu;
import com.etc.daily.entity.SysUser;
import com.etc.daily.mapper.SysMenuMapper;
import com.etc.daily.mapper.SysUserMapper;
import com.etc.daily.service.AuthService;
import com.etc.daily.utils.JwtUtil;
import com.etc.daily.vo.LoginVO;
import com.etc.daily.vo.MenuVO;
import com.etc.daily.vo.UserVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final StringRedisTemplate redisTemplate;
    private final SysUserMapper userMapper;
    private final SysMenuMapper menuMapper;

    private static final String TOKEN_PREFIX = "token:";

    @Override
    public LoginVO login(LoginDTO loginDTO) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                loginDTO.getUsername(),
                loginDTO.getPassword()
            )
        );

        SysUser user = (SysUser) authentication.getPrincipal();
        
        // 生成Token
        String token = jwtUtil.generateToken(user.getId(), user.getUsername());
        
        // 存储到Redis
        String tokenKey = TOKEN_PREFIX + user.getId();
        redisTemplate.opsForValue().set(tokenKey, token, jwtUtil.getExpiration(), TimeUnit.MILLISECONDS);

        // 构建返回数据
        LoginVO loginVO = new LoginVO();
        loginVO.setToken(token);
        loginVO.setTokenType(jwtUtil.getTokenPrefix());
        loginVO.setExpiresIn(jwtUtil.getExpiration());
        
        LoginVO.UserInfoVO userInfo = new LoginVO.UserInfoVO();
        userInfo.setId(user.getId());
        userInfo.setUsername(user.getUsername());
        userInfo.setRealName(user.getRealName());
        userInfo.setAvatar(user.getAvatar());
        
        // 获取角色
        List<String> roles = userMapper.selectUserRoles(user.getId());
        userInfo.setRoles(roles);
        
        // 获取菜单
        List<SysMenu> menus = menuMapper.selectMenusByUserId(user.getId());
        List<MenuVO> menuVOList = buildMenuTree(menus);
        userInfo.setMenus(menuVOList);
        
        // 获取权限
        List<String> permissions = userMapper.selectUserPermissions(user.getId());
        userInfo.setPermissions(permissions);
        
        loginVO.setUserInfo(userInfo);
        
        return loginVO;
    }

    @Override
    public LoginVO refreshToken(String token) {
        Long userId = jwtUtil.getUserIdFromToken(token);
        String username = jwtUtil.getUsernameFromToken(token);
        
        String newToken = jwtUtil.generateToken(userId, username);
        
        String tokenKey = TOKEN_PREFIX + userId;
        redisTemplate.opsForValue().set(tokenKey, newToken, jwtUtil.getExpiration(), TimeUnit.MILLISECONDS);
        
        LoginVO loginVO = new LoginVO();
        loginVO.setToken(newToken);
        loginVO.setTokenType(jwtUtil.getTokenPrefix());
        loginVO.setExpiresIn(jwtUtil.getExpiration());
        
        return loginVO;
    }

    @Override
    public void logout(String token) {
        Long userId = jwtUtil.getUserIdFromToken(token);
        String tokenKey = TOKEN_PREFIX + userId;
        redisTemplate.delete(tokenKey);
    }

    @Override
    public UserVO getCurrentUser(Long userId) {
        SysUser user = userMapper.selectById(userId);
        if (user == null) {
            return null;
        }
        
        UserVO userVO = new UserVO();
        BeanUtils.copyProperties(user, userVO);
        
        List<String> roles = userMapper.selectUserRoles(userId);
        userVO.setRoles(roles);
        
        return userVO;
    }

    private List<MenuVO> buildMenuTree(List<SysMenu> menus) {
        List<MenuVO> menuVOList = menus.stream().map(this::convertToMenuVO).collect(Collectors.toList());
        return buildTree(menuVOList, 0L);
    }

    private MenuVO convertToMenuVO(SysMenu menu) {
        MenuVO menuVO = new MenuVO();
        BeanUtils.copyProperties(menu, menuVO);
        return menuVO;
    }

    private List<MenuVO> buildTree(List<MenuVO> menus, Long parentId) {
        return menus.stream()
                .filter(menu -> menu.getParentId().equals(parentId))
                .peek(menu -> menu.setChildren(buildTree(menus, menu.getId())))
                .collect(Collectors.toList());
    }
}

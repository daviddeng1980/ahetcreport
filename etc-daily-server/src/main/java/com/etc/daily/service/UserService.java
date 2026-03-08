package com.etc.daily.service;

import com.etc.daily.common.PageQuery;
import com.etc.daily.common.PageResult;
import com.etc.daily.dto.UserDTO;
import com.etc.daily.vo.UserVO;

import java.util.List;

public interface UserService {
    PageResult<UserVO> getUserPage(PageQuery query, String keyword);
    UserVO getUserById(Long id);
    void createUser(UserDTO userDTO);
    void updateUser(UserDTO userDTO);
    void deleteUser(Long id);
    void updateStatus(Long id, Integer status);
    void resetPassword(Long id, String newPassword);
}

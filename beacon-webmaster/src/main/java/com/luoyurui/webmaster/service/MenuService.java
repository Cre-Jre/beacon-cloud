package com.luoyurui.webmaster.service;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public interface MenuService {

    /**
     * 根据用户id查询用户的信息
     * @param id
     * @return
     */
    List<Map<String, Object>> findUserMenu(Integer id);
}

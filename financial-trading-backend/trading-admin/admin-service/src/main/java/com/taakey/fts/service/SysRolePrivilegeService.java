package com.taakey.fts.service;

import com.taakey.fts.domain.SysMenu;
import com.taakey.fts.domain.SysRolePrivilege;
import com.baomidou.mybatisplus.extension.service.IService;
import com.taakey.fts.model.RolePrivilegesParam;

import java.util.List;

public interface SysRolePrivilegeService extends IService<SysRolePrivilege>{

    /**
     * 查询角色的权限
     * @param roleId
     * @return
     */
    List<SysMenu> findSysMenuAndPrivileges(Long roleId);


    /**
     * 给角色授权权限
     * @param rolePrivilegesParam
     * @return
     */
    boolean grantPrivileges(RolePrivilegesParam rolePrivilegesParam);
}

<<<<<<< HEAD
package com.noodles.community.adapter.web.user;

import com.noodles.community.application.user.command.CreateUserCommand;
import com.noodles.community.application.user.dto.UserDTO;
import com.noodles.community.application.user.service.UserApplicationService;
import com.noodles.community.common.response.Result;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 用户控制器
 * Adapter层 - 对外提供RESTful API接口
 *
 * @author Noodles Community Team
 */
@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserApplicationService userApplicationService;

    /**
     * 创建用户
     */
    @PostMapping("/create")
    public Result<UserDTO> createUser(@RequestBody @Valid CreateUserCommand command) {
        UserDTO userDTO = userApplicationService.createUser(command);
        return Result.success(userDTO);
    }

    /**
     * 激活用户
     */
    @PutMapping("/{userId}/activate")
    public Result<UserDTO> activateUser(@PathVariable Long userId) {
        UserDTO userDTO = userApplicationService.activateUser(userId);
        return Result.success(userDTO);
    }

    /**
     * 禁用用户
     */
    @PutMapping("/{userId}/disable")
    public Result<UserDTO> disableUser(@PathVariable Long userId) {
        UserDTO userDTO = userApplicationService.disableUser(userId);
        return Result.success(userDTO);
    }

}
=======
public class UserController {
    
}
>>>>>>> 77808ed8390b048f73f16872ba383d3fb32ae39a

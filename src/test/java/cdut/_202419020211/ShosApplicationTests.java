package cdut._202419020211;

import cdut._202419020211.DTO.SmsCodeDTO;
import cdut._202419020211.DTO.UserLoginDTO;
import cdut._202419020211.DTO.WxLoginDTO;
import cdut._202419020211.controller.UserController;
import cdut._202419020211.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.HashMap;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ShosApplicationTests {

    private MockMvc mockMvc;
    private UserService userService;
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        userService = mock(UserService.class);
        mockMvc = MockMvcBuilders.standaloneSetup(new UserController(userService)).build();
        objectMapper = new ObjectMapper();

        doNothing().when(userService).sendSmsCode(anyString());
        when(userService.loginByWxMini(anyString())).thenReturn(new HashMap<>());
    }

    // ==================== sendSmsCode 测试 ====================

    @Test
    void testSendSmsCode_Success() throws Exception {
        SmsCodeDTO dto = new SmsCodeDTO();
        dto.setPhone("13800138000");

        mockMvc.perform(post("/api/user/send/smsCode")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void testSendSmsCode_MissingPhone() throws Exception {
        SmsCodeDTO dto = new SmsCodeDTO();

        mockMvc.perform(post("/api/user/send/smsCode")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void testSendSmsCode_InvalidJson() throws Exception {
        mockMvc.perform(post("/api/user/send/smsCode")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("invalid json"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testSendSmsCode_EmptyBody() throws Exception {
        mockMvc.perform(post("/api/user/send/smsCode")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }

    // ==================== wxMiniLogin 测试 ====================

    @Test
    void testWxMiniLogin_Success() throws Exception {
        WxLoginDTO dto = new WxLoginDTO();
        dto.setCode("test_wx_code_123");

        mockMvc.perform(post("/api/user/login/wxMini")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void testWxMiniLogin_EmptyCode() throws Exception {
        WxLoginDTO dto = new WxLoginDTO();
        dto.setCode("");

        mockMvc.perform(post("/api/user/login/wxMini")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void testWxMiniLogin_MissingCodeField() throws Exception {
        mockMvc.perform(post("/api/user/login/wxMini")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void testWxMiniLogin_EmptyBody() throws Exception {
        mockMvc.perform(post("/api/user/login/wxMini")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }

    // ==================== phoneLogin 测试 ====================

    @Test
    void testPhoneLogin_Success() throws Exception {
        when(userService.loginByPhone("13800138000", "123456"))
                .thenReturn(new HashMap<>() {{ put("token", "test-token"); }});

        UserLoginDTO dto = new UserLoginDTO();
        dto.setPhone("13800138000");
        dto.setSmsCode("123456");

        mockMvc.perform(post("/api/user/login/phone")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void testPhoneLogin_MissingPhone() throws Exception {
        UserLoginDTO dto = new UserLoginDTO();
        dto.setSmsCode("123456");

        mockMvc.perform(post("/api/user/login/phone")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void testPhoneLogin_MissingSmsCode() throws Exception {
        UserLoginDTO dto = new UserLoginDTO();
        dto.setPhone("13800138000");

        mockMvc.perform(post("/api/user/login/phone")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void testPhoneLogin_EmptyBody() throws Exception {
        mockMvc.perform(post("/api/user/login/phone")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }

    // ==================== 参数映射验证测试 ====================

    @Test
    void testWxMiniLogin_ParameterBinding() throws Exception {
        WxLoginDTO dto = new WxLoginDTO();
        dto.setCode("wx_auth_code_abc");

        mockMvc.perform(post("/api/user/login/wxMini")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk());

        verify(userService).loginByWxMini("wx_auth_code_abc");
    }

    @Test
    void testSendSmsCode_ParameterBinding() throws Exception {
        SmsCodeDTO dto = new SmsCodeDTO();
        dto.setPhone("13900001111");

        mockMvc.perform(post("/api/user/send/smsCode")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk());

        verify(userService).sendSmsCode("13900001111");
    }

    @Test
    void testPhoneLogin_ParameterBinding() throws Exception {
        when(userService.loginByPhone("13900001111", "999999"))
                .thenReturn(new HashMap<>() {{ put("token", "test-token-2"); }});

        UserLoginDTO dto = new UserLoginDTO();
        dto.setPhone("13900001111");
        dto.setSmsCode("999999");

        mockMvc.perform(post("/api/user/login/phone")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk());

        verify(userService).loginByPhone("13900001111", "999999");
    }
}
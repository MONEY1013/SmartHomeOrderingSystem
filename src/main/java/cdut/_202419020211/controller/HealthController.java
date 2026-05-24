package cdut._202419020211.controller;

import cdut._202419020211.common.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/health")
@Tag(name = "健康检查")
public class HealthController {

    @Autowired(required = false)
    private DataSource dataSource;

    @Operation(summary = "服务健康检查")
    @GetMapping
    public Result<Map<String, Object>> health() {
        Map<String, Object> info = new LinkedHashMap<>();
        info.put("status", "UP");
        info.put("message", "服务运行正常");
        info.put("timestamp", LocalDateTime.now().toString());
        info.put("javaVersion", System.getProperty("java.version"));
        info.put("osName", System.getProperty("os.name"));
        return Result.success(info);
    }

    @Operation(summary = "数据库连接检查")
    @GetMapping("/db")
    public Result<Map<String, Object>> dbCheck() {
        Map<String, Object> info = new LinkedHashMap<>();
        try (Connection connection = dataSource.getConnection()) {
            info.put("status", "UP");
            info.put("message", "数据库连接正常");
            info.put("database", connection.getMetaData().getDatabaseProductName());
            info.put("driverVersion", connection.getMetaData().getDriverVersion());
            info.put("url", connection.getMetaData().getURL());
        } catch (Exception e) {
            info.put("status", "DOWN");
            info.put("message", "数据库连接失败");
            info.put("error", e.getMessage());
            return Result.error(500, "数据库连接失败: " + e.getMessage());
        }
        return Result.success(info);
    }
}

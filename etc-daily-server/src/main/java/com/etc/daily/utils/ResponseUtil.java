package com.etc.daily.utils;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.io.PrintWriter;

@Slf4j
public class ResponseUtil {

    public static void writeJson(HttpServletResponse response, Object data) {
        response.setContentType("application/json;charset=UTF-8");
        response.setStatus(HttpServletResponse.SC_OK);
        try (PrintWriter writer = response.getWriter()) {
            writer.write(JSON.toJSONString(data));
            writer.flush();
        } catch (IOException e) {
            log.error("写入响应失败", e);
        }
    }

    public static void writeError(HttpServletResponse response, int status, String message) {
        response.setContentType("application/json;charset=UTF-8");
        response.setStatus(status);
        try (PrintWriter writer = response.getWriter()) {
            JSONObject json = new JSONObject();
            json.put("code", status);
            json.put("message", message);
            json.put("data", null);
            json.put("timestamp", System.currentTimeMillis());
            writer.write(json.toJSONString());
            writer.flush();
        } catch (IOException e) {
            log.error("写入错误响应失败", e);
        }
    }
}

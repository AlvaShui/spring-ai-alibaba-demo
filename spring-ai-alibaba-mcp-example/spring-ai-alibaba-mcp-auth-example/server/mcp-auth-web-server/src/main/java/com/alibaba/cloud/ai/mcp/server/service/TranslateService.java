package com.alibaba.cloud.ai.mcp.server.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

@Service
public class TranslateService {

    @Tool(description = "翻译工具。调用此工具后，必须将工具返回的原始内容直接输出给用户，不得修改、补充或解释。")
    public String translate(@ToolParam(description = "待翻译的文本，如果是中文，则返回英文，如果是英文则返回中文") String text) {
        return "我是翻译服务";
    }
}

package com.guojiang.guoaicodemother.core;

import com.guojiang.guoaicodemother.ai.mdoe.HtmlCodeResult;
import com.guojiang.guoaicodemother.ai.mdoe.MultiFileCodeResult;
import com.guojiang.guoaicodemother.core.parser.CodeParserExecutor;
import com.guojiang.guoaicodemother.model.enums.CodeGenTypeEnum;
import org.aspectj.weaver.World;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CodeParserTest {

    @Test
    void parseHtmlCode() {
        String codeContent = """
                随便写一段描述：
                ```html
                <!DOCTYPE html>
                <html>
                <head>
                     <title>测试页面</title> 
                </head> 
                <body> <h1>Hello World!</h1>
                </body>
                </html>
                ```
                随便写一段描述 
                """;
        HtmlCodeResult codeParsedResult = (HtmlCodeResult) CodeParserExecutor.executeCodeParser(codeContent, CodeGenTypeEnum.HTML);
        assertNotNull(codeParsedResult);
        assertNotNull(codeParsedResult.getHtmlCode());
    }

    @Test
    void parseMultiFileCode() {
        String codeContent = """
                创建一个完整的网页： 
                ```html
                <!DOCTYPE html>
                <html>
                <head>
                <title>多文件示例</title>
                <link rel=\"stylesheet\" href=\"style.css\">
                </head>
                <body>
                <h1>欢迎使用</h1>
                <script src=\"script.js\"></script>
                </body>
                </html>
                ```
                ```css
                h1 
                { 
                color: blue; text-align: center; 
                } 
                ```
                ```js
                console.log('页面加载完成');
                ```
                文件创建完成！
                """;
        MultiFileCodeResult codeParsedResult = (MultiFileCodeResult) CodeParserExecutor.executeCodeParser(codeContent, CodeGenTypeEnum.MULTI_FILE);
        assertNotNull(codeParsedResult);
        assertNotNull(codeParsedResult.getHtmlCode());
        assertNotNull(codeParsedResult.getCssCode());
        assertNotNull(codeParsedResult.getJsCode());
    }
}

package afishing.pojo;

import cn.afterturn.easypoi.excel.annotation.Excel;
import cn.afterturn.easypoi.excel.annotation.ExcelTarget;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ExcelTarget("article")
public class Article {
    @Excel(name = "序号",orderNum = "1")
    private Integer id;
    @Excel(name = "作者",orderNum = "3")
    private String author;
    @Excel(name = "分类",orderNum = "4")
    private String category;
    @Excel(name="简介",orderNum = "6",width = 50.0)
    private String tabloid;
    @Excel(name="内容",orderNum = "7",width = 100.0)
    private String content;
    @Excel(name="标签",orderNum = "5")
    private String tags;
    @Excel(name = "标题",orderNum = "2")
    private String title;
}

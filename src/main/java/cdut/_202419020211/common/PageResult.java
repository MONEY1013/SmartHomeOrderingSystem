package cdut._202419020211.common;

import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.Data;

import java.util.Collections;
import java.util.List;

@Data
public class PageResult<T> {

    private long total;
    private int pages;
    private List<T> list;

    public PageResult(long total, int pages, List<T> list) {
        this.total = total;
        this.pages = pages;
        this.list = list;
    }

    public static <T> PageResult<T> of(IPage<T> page) {
        return new PageResult<>(page.getTotal(), (int) page.getPages(), page.getRecords());
    }

    public static <T> PageResult<T> empty() {
        return new PageResult<>(0, 0, Collections.emptyList());
    }
}
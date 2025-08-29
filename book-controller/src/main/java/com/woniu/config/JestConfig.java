package com.woniu.config;

import com.woniu.entity.Book;
import com.woniu.mapper.BookMapper;
import io.searchbox.client.JestClient;
import io.searchbox.client.JestClientFactory;
import io.searchbox.client.config.HttpClientConfig;
import io.searchbox.core.Index;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.annotation.Resource;
import java.util.List;

@Configuration
public class JestConfig implements ApplicationRunner {
    @Bean
    public JestClient jestClient() {
        JestClientFactory factory = new JestClientFactory();
        factory.setHttpClientConfig(new HttpClientConfig.Builder("http://localhost:9200")
                .multiThreaded(true)
                .build());
        return factory.getObject();
    }
    @Resource
    private BookMapper bookMapper;
    @Override
    public void run(ApplicationArguments args) throws Exception {
        List<Book> list = bookMapper.queryAll();
        for (Book book : list) {
            Index index = new Index.Builder(book)
                    .index("t_book")
                    .type("bookDetail")
                    .id(book.getId().toString())
                    .build();
            jestClient().execute(index);
        }
        System.out.println("索引创建完成");
    }
}

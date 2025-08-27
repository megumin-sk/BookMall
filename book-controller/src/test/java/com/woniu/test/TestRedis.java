package com.woniu.test;

import com.woniu.BookMallApplication;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = BookMallApplication.class)
public class TestRedis {
    @Autowired
    private RedisTemplate redisTemplateInit;

    @Test
    public void test(){
        redisTemplateInit.opsForValue().set("username", "王五", 20, TimeUnit.SECONDS);
    }

    @Test
    public void test1(){
        Object object = redisTemplateInit.opsForValue().get("username");
        System.out.println(object);
    }

    @Test
    public void testStringCommands() {
        System.out.println("--- 测试 String (字符串) 命令 ---");
        // 设置, 获取, 删除
        redisTemplateInit.opsForValue().set("name", "Gemini");
        System.out.println("获取 name -> " + redisTemplateInit.opsForValue().get("name"));
        redisTemplateInit.delete("name");
        System.out.println("删除后 name -> " + redisTemplateInit.opsForValue().get("name"));

    }

    @Test
    public void testListCommands() {
        String key = "list";
        redisTemplateInit.delete(key);
        // 左侧推入, 右侧推入
        redisTemplateInit.opsForList().leftPush(key, "1");
        redisTemplateInit.opsForList().leftPush(key, "2");
        redisTemplateInit.opsForList().rightPush(key, "3");
        redisTemplateInit.opsForList().leftPush(key, "4"); //4  2  1  3
        List list = redisTemplateInit.opsForList().range(key, 0, -1);
        System.out.println(list);

        // 左侧弹出, 右侧弹出
        System.out.print(redisTemplateInit.opsForList().leftPop(key));
        System.out.print(" -> " + redisTemplateInit.opsForList().rightPop(key));
        System.out.print(" -> " + redisTemplateInit.opsForList().leftPop(key));
        System.out.print(" -> " + redisTemplateInit.opsForList().leftPop(key));
    }

    @Test
    public void testHashCommands() {
        String key = "user";
        redisTemplateInit.delete(key);

        // 设置单个字段, 获取单个字段
        redisTemplateInit.opsForHash().put(key, "name", "张三");
        redisTemplateInit.opsForHash().put(key, "age", "30");
        System.out.println(key + " -> " + redisTemplateInit.opsForHash().get(key, "name"));

        // 获取所有字段
        System.out.println(key + " -> " + redisTemplateInit.opsForHash().entries(key));

        // 获取所有键, 获取所有值
        System.out.println(key + " 的所有键 -> " + redisTemplateInit.opsForHash().keys(key));
        System.out.println(key + " 的所有值 -> " + redisTemplateInit.opsForHash().values(key));
    }

    @Test
    public void testSetCommands() {
        System.out.println("--- 测试 Set (集合) 命令 ---");
        String key1 = "test:set:developers";
        String key2 = "test:set:designers";
        redisTemplateInit.delete(key1); // 测试前清理
        redisTemplateInit.delete(key2);

        // 添加成员, 获取所有成员
        redisTemplateInit.opsForSet().add(key1, "张三", "李四", "王五");
        redisTemplateInit.opsForSet().add(key2, "王五", "赵六", "田七");
        System.out.println("获取集合 " + key1 + " 的所有成员 -> " + redisTemplateInit.opsForSet().members(key1));

        // 判断是否为成员
        System.out.println("判断 李四 是否是 " + key1 + " 的成员 -> " + redisTemplateInit.opsForSet().isMember(key1, "李四"));

        // 并集, 交集, 差集
        System.out.println("并集 -> " + redisTemplateInit.opsForSet().union(key1, key2));
        System.out.println("交集 -> " + redisTemplateInit.opsForSet().intersect(key1, key2));
        System.out.println("差集 " + key1 + " - " + key2 + " -> " + redisTemplateInit.opsForSet().difference(key1, key2));
        redisTemplateInit.delete(key1);
        redisTemplateInit.delete(key2);
        System.out.println("--- Set 命令测试结束 ---");
    }

    @Test
    public void testZSetCommands() {
        System.out.println("--- 测试 ZSet (有序集合) 命令 ---");
        String key = "test:zset:leaderboard";
        redisTemplateInit.delete(key); // 测试前清理

        // 添加带分数的成员
        redisTemplateInit.opsForZSet().add(key, "玩家一", 100);
        redisTemplateInit.opsForZSet().add(key, "玩家二", 85);
        redisTemplateInit.opsForZSet().add(key, "玩家三", 95);

        // 按分数升序范围, 按分数降序范围
        System.out.println("升序获取 " + key + " -> " + redisTemplateInit.opsForZSet().range(key, 0, -1));
        System.out.println("降序获取 " + key + " -> " + redisTemplateInit.opsForZSet().reverseRange(key, 0, -1));

        // 获取成员及分数
        Set<ZSetOperations.TypedTuple<Object>> typedTuples = redisTemplateInit.opsForZSet().reverseRangeWithScores(key, 0, -1);
        System.out.println("降序获取成员及分数 -> " + typedTuples);

        // 获取成员分数
        System.out.println("获取 玩家三 的分数 -> " + redisTemplateInit.opsForZSet().score(key, "玩家三"));

        // 增加成员分数
        redisTemplateInit.opsForZSet().incrementScore(key, "玩家二", 20);
        System.out.println("玩家二 分数增加20后 -> " + redisTemplateInit.opsForZSet().score(key, "玩家二"));
        redisTemplateInit.delete(key);
        System.out.println("--- ZSet 命令测试结束 ---");
    }
}
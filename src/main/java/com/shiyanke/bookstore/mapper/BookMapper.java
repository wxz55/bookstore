package com.shiyanke.bookstore.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.shiyanke.bookstore.entity.Book;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface BookMapper extends BaseMapper<Book> {
    // 基础的CRUD由MyBatis-Plus提供，复杂SQL可在此扩展
}

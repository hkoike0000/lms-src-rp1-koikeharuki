package jp.co.sss.training.q2_1;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface BookMapper2_1 {

	List<Book> findAll();

	void insert(Book book);
}

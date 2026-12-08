package jp.co.sss.training.q2_2;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface BookMapper2_2 {
	
	List<Book> findAll();
	
	Book findById(@Param("id") Integer id);
	boolean update(Book book);

}

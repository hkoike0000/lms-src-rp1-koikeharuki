package jp.co.sss.training.q3_1;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface BookMapper3_1 {
	
	List<Book3_1> findAll();

    void insert(Book3_1 book);

}

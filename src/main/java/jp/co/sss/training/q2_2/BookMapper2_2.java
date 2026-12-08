package jp.co.sss.training.q2_2;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface BookMapper2_2 {
	
	Book findById(@Param("id") Integer id);
	boolean update(Book book);

}

package jp.co.sss.training.q2_3;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface BookMapper2_3 {
	
	List<Book2_3> findByKeyword(@Param("keyword")String keyword);

}

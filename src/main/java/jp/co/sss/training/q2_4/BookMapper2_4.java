package jp.co.sss.training.q2_4;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface BookMapper2_4 {
	
	List<BookDisplayDTO> findByKeyword(@Param("keyword") String keyword);

}

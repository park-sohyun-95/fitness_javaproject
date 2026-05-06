package net.scit.dao;

import java.util.List;
import java.util.Map;

import net.scit.vo.Board;

public interface BoardMapper {
   // 게시글 등록
   public int writeBoard(Board board);
   
   // 게시글 조회
   public Board readBoard(int boardnum);
   
   //글 전체 출력
   public List<Board> listBoard();
      
   //카테고리별 글 검색
   public List<Board> searchCategory(Map<String, Object> map);
   
   //글 삭제
   public int deleteBoard(int boardnum);
   
   //글 수정
   public int updateBoard(Board board);
   
   //조회수 증가
   public int incrementHitcount(int boardnum);
   
   //전체글 개수
   public int getCount();
}
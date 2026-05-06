package net.scit.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import net.scit.vo.Board;
import net.scit.vo.Reply;

public class BoardDAO {
   SqlSessionFactory factory = MybatisConfig.getSqlSessionFactory();
   
   // 게시글 전체 출력
   public List<Board> listBoard(){
      SqlSession session = null;
      
      session = factory.openSession();
      BoardMapper mapper = session.getMapper(BoardMapper.class);
      
      List<Board> list = mapper.listBoard();
      
      return list;
   }
   
   // 게시글 등록
   public int writeBoard(Board board) {
      SqlSession session = null;
      
      session = factory.openSession();
      BoardMapper mapper = session.getMapper(BoardMapper.class);
      
      int result = mapper.writeBoard(board);
      session.commit();
      
      return result;
   }
   
   // 게시글 조회
   public Board readBoard(int boardnum){
      SqlSession session = null;
      
      session = factory.openSession();
      BoardMapper mapper = session.getMapper(BoardMapper.class);
      
      Board board = mapper.readBoard(boardnum);
      mapper.incrementHitcount(boardnum);
      
      session.commit();
      
      return board;
   }
   
   // 카테고리별 게시글 검색
   public List<Board> searchCategory(Map<String, Object> map){
      SqlSession session = null;
      
      session = factory.openSession();
      BoardMapper mapper = session.getMapper(BoardMapper.class);
      
      List<Board> list = mapper.searchCategory(map);
      
      return list;
   }
   
   // 게시글 삭제
   public int deleteBoard(int boardnum) {
      SqlSession session = null;
      
      session = factory.openSession();
      BoardMapper mapper = session.getMapper(BoardMapper.class);
      
      int result = mapper.deleteBoard(boardnum);
      session.commit();
      
      return result;
   }
   
   // 게시글 수정
   public int updateBoard(Board board) {
      SqlSession session = null;
      
      session = factory.openSession();
      BoardMapper mapper = session.getMapper(BoardMapper.class);
      
      int result = mapper.updateBoard(board);
      session.commit();
      
      return result;
   }
   
   // 전체글 개수
   public int getCount() {
      SqlSession session = null;
      
      session = factory.openSession();
      BoardMapper mapper = session.getMapper(BoardMapper.class);
      
      int result = mapper.getCount();
      session.commit();
      
      return result;
   }

}
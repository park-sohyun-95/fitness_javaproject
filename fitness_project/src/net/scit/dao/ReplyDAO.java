package net.scit.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import net.scit.vo.Board;
import net.scit.vo.Reply;

public class ReplyDAO {
   SqlSessionFactory factory = MybatisConfig.getSqlSessionFactory();
   
   // 댓글 읽기
   public Reply readReply(int replynum) {
      SqlSession session = null;
      
      session = factory.openSession();
      ReplyMapper mapper = session.getMapper(ReplyMapper.class);
      
      Reply reply = mapper.readReply(replynum);
      
      return reply;
   }
   
   // 댓글 목록
   public List<Reply> listReply(int boardnum){
      SqlSession session = null;
      
      session = factory.openSession();
      ReplyMapper mapper = session.getMapper(ReplyMapper.class);
      
      List<Reply> list = mapper.listReply(boardnum);
      
      return list;
   }
   
   // 댓글 쓰기
   public int writeReply(Reply reply) {
      SqlSession session = null;
      
      session = factory.openSession();
      ReplyMapper mapper = session.getMapper(ReplyMapper.class);
      
      int result = mapper.writeReply(reply);
      session.commit();
      
      return result;
      
   }
   
   // 댓글 수정
   public int updateReply(Reply reply) {
      SqlSession session = null;
      
      session = factory.openSession();
      ReplyMapper mapper = session.getMapper(ReplyMapper.class);
      
      int result = mapper.updateReply(reply);
      session.commit();
      
      return result;
   }

   public int deleteBoard(int replynum) {
      SqlSession session = null;
      
      session = factory.openSession();
      ReplyMapper mapper = session.getMapper(ReplyMapper.class);
      
      int result = mapper.deleteReply(replynum);
      session.commit();
      
      return result;
   }
   
   //게시글 번호에 따른 댓글 리스트 출력
   public List<Reply> findByBoardNum(int boardNum) {
      SqlSession session = null;
      
      session = factory.openSession();
      ReplyMapper mapper = session.getMapper(ReplyMapper.class);
      
      List<Reply> list = mapper.findByBoardNum(boardNum);
      
      return list;
   }
}
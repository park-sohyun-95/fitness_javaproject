package net.scit.dao;

import java.util.List;

import net.scit.vo.Reply;

public interface ReplyMapper {
   // 댓글 읽기
   public Reply readReply(int replynum);
   
   // 댓글 목록
   public List<Reply> listReply(int boardnum);
   
   // 댓글 쓰기
   public int writeReply(Reply reply);
   
   // 댓글 수정
   public int updateReply(Reply reply);

   // 댓글 삭제
   public int deleteReply(int replynum);

   //게시글 번호에 따른 댓글 리스트 출력
   public List<Reply> findByBoardNum(int boardNum);
}
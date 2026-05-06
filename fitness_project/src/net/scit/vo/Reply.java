package net.scit.vo;


public class Reply {
   private int replyNum;
   private int boardNum;
   private String writer;
   private String text;
   private String regdate;
   
   public Reply() {
      super();
   }
   
//생성자 다시 보기   
   public Reply(int boardNum, String writer, String text) {
      super();
      this.boardNum = boardNum;
      this.writer = writer;
      this.text = text;
   }

   public Reply(int replyNum, int boardNum, String writer, String text, String regdate) {
      super();
      this.replyNum = replyNum;
      this.boardNum = boardNum;
      this.writer = writer;
      this.text = text;
      this.regdate = regdate;
   }
   
   public int getReplyNum() {
      return replyNum;
   }
   public void setReplyNum(int replyNum) {
      this.replyNum = replyNum;
   }
   public int getBoardNum() {
      return boardNum;
   }
   public void setBoardNum(int boardNum) {
      this.boardNum = boardNum;
   }
   public String getWriter() {
      return writer;
   }
   public void setWriter(String writer) {
      this.writer = writer;
   }
   public String getText() {
      return text;
   }
   public void setText(String text) {
      this.text = text;
   }
   public String getRegdate() {
      return regdate;
   }
   public void setRegdate(String regdate) {
      this.regdate = regdate;
   }
   
   @Override
   public String toString() {
      String temp = String.format("%4d %8s %8s %10s", replyNum, writer, text, regdate);
      return temp;
      
   }
}
package net.scit.vo;

public class Board {
   private int boardNum;
   private String writer;
   private String title;
   private String text;
   private int hitCount;
   private String regdate;
   
   public Board() {
      super();
   }
   
   public Board(String writer, String title, String text) {
      this.writer = writer;
      this.title = title;
      this.text = text;
   }
   
   public Board(int boardNum, String writer, String title, String text, int hitCount, String regdate) {
      super();
      this.boardNum = boardNum;
      this.writer = writer;
      this.title = title;
      this.text = text;
      this.hitCount = hitCount;
      this.regdate = regdate;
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
   public String getTitle() {
      return title;
   }
   public void setTitle(String title) {
      this.title = title;
   }
   public String getText() {
      return text;
   }
   public void setText(String text) {
      this.text = text;
   }
   public int getHitCount() {
      return hitCount;
   }
   public void setHitCount(int hitCount) {
      this.hitCount = hitCount;
   }
   public String getRegdate() {
      return regdate;
   }
   public void setRegdate(String regdate) {
      this.regdate = regdate;
   }
   @Override
   public String toString() {
      String temp = String.format("%4d %6s %-23s %3d %s",
            boardNum, writer, title, hitCount, regdate);
      return temp;
   }
}
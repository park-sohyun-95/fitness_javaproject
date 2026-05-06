package net.scit.ui;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import net.scit.dao.BoardDAO;
import net.scit.dao.ManagerDAO;
import net.scit.dao.MemberDAO;
import net.scit.dao.ReplyDAO;

import net.scit.vo.Board;
import net.scit.vo.Manager;
import net.scit.vo.Member;
import net.scit.vo.Reply;

public class BoardUI {

   Scanner scanner = new Scanner(System.in);
   BoardDAO boardDao = new BoardDAO();
   ReplyDAO replyDao = new ReplyDAO();
   ManagerDAO managerDao = new ManagerDAO();
   MemberDAO memberDao = new MemberDAO();
   
   //처음부터 게시물 목록을 쫘라락 보여준다
   public void board() {
      while(true) {
         String answer, choice;
         List<Board> list = boardDao.listBoard();

         System.out.println("\n== SCIT FITNESS 오픈 게시판 ==");

         int count = boardDao.getCount();
         System.out.println(">> 전체 게시글 수 : " + count);

         //count == 0이면 게시물 작성할건지 여부 묻기
         if(count == 0) {
            System.out.println("** 등록된 게시물이 없습니다.");
            System.out.println("게시물을 작성하시겠습니까?(y/n) ");
            answer = scanner.nextLine();

            if(!answer.equals("y")) {
               System.out.println("** 게시물 작성을 취소하셨습니다. 이전 화면으로 돌아갑니다.");
               return;     
            }
            else {
               registerBoard();//게시물 작성 메소드로
            }
         }
         System.out.println(" 글번호  작성자          글제목                 조회수  작성일");
         System.out.println("-------------------------------------------------------");
         
         list.forEach(board -> System.out.println(board));

         mainMenu();

         choice = scanner.nextLine();

         switch(choice) {
         case "1" : registerBoard(); break;
         case "2" : readBoard(); break;
         case "3" : deleteBoard(); break;
         case "4" : updateBoard(); break;
         case "5" : searchBoard(); break;
         case "0" : System.out.println("** 이전 화면으로 돌아갑니다.\n"); return;
         default : System.out.println("** 메뉴를 다시 선택해 주세요.");
         }
      }
   }

//게시글 메인 메뉴   
   private void mainMenu() {
      System.out.println();
      System.out.println("======== [오픈 게시판 항목] ========");
      System.out.println("1. 글 쓰기");
      System.out.println("2. 글 읽기");
      System.out.println("3. 글 삭제");
      System.out.println("4. 글 수정");
      System.out.println("5. 카테고리별 글 검색");
      System.out.println("0. 이전 화면으로");
      System.out.println("============================");
      System.out.print("> 선택 : ");
   }

//글 쓰기
   private void registerBoard() {
      String writer, title, text;
      
      Board boardVo = new Board();
      System.out.println("\n== 게시글 등록 화면에 입장하셨습니다 == ");

      System.out.print("> 작성자명 : ");
      writer = scanner.nextLine();
      
      System.out.print("> 글제목 : ");
      title = scanner.nextLine();

      System.out.print("> 글내용 : ");
      text = scanner.nextLine();
      
      Member memName = memberDao.findByName(writer);
      Manager manaName = managerDao.findByName(writer);
      
      if(memName != null && manaName == null) {
         boardVo.setWriter(writer.concat("(회원)"));
         boardVo.setTitle(title);
         boardVo.setText(text);
         int result = boardDao.writeBoard(boardVo);
         System.out.printf("** %d개의 게시글이 등록되었습니다\n\n", result);
      }
      else if (memName == null && manaName != null) {
         boardVo.setWriter(writer.concat("(매니저)"));
         boardVo.setTitle(title);
         boardVo.setText(text);
         int result = boardDao.writeBoard(boardVo);         
         System.out.printf("** %d개의 게시글이 등록되었습니다\n\n", result);
      }
      else {
         boardVo.setWriter(writer.concat("(익명)"));
         boardVo.setTitle(title);
         boardVo.setText(text);
         int result = boardDao.writeBoard(boardVo);         
         System.out.printf("** %d개의 게시글이 등록되었습니다\n\n", result);
      }
      //이 다음에 진행되어야 할 것 : 처음으로 돌아가기
   }

//하나의 글 읽기
   private void readBoard() {      
      System.out.println();
      System.out.println("== 게시물 읽기 화면에 입장하셨습니다 ==");
      System.out.print("> 게시글 번호 : ");
      int boardNum = scanner.nextInt();
      scanner.nextLine();

      Board board = boardDao.readBoard(boardNum);

      if(board == null) {
         System.out.println("** 선택하신 게시글은 존재하지 않습니다");
         return;
      }
      List<Reply> replyList = replyDao.listReply(boardNum);
      outputSpecificBoard(board, replyList); //특정 게시글 출력
      subMenu(board, replyList); //댓글에 관한 서브 메뉴 출력
   }

//글 삭제
   private void deleteBoard() {
      int boardNum;
      String answer;

      System.out.println();
      System.out.println("== 게시글 삭제 화면에 입장하셨습니다 ==");
      System.out.print("> 게시글 번호 : ");
      boardNum = scanner.nextInt();
      scanner.nextLine();

      Board board = boardDao.readBoard(boardNum);

      if(board == null) {
         System.out.println("** 삭제할 글 번호를 다시 입력해 주세요\n");
         return;
      }
      else {
         outputBoard(board);
         System.out.println();

         System.out.println("** 해당 글을 삭제하시겠습니까? (y/n)");
         answer = scanner.nextLine();
         scanner.nextLine();
         if(!answer.equals("y")) {
            System.out.println("** 삭제가 취소되었습니다");
            return;
         }
         else {
            int result = boardDao.deleteBoard(boardNum);
            System.out.printf("** %d개의 게시글이 삭제되었습니다\n", result);
         }   
      }
   }

//글 수정   
   private void updateBoard() {
      String choice, title, text;

      System.out.println();
      System.out.println("== 게시글 수정 화면에 입장하셨습니다 ==");
      System.out.print("> 게시글 번호 : ");

      int boardNum = scanner.nextInt();
      scanner.nextLine();

      Board board = boardDao.readBoard(boardNum);

      if(board == null) {
         System.out.println("** 수정할 글 번호를 다시 입력해 주세요");
         return;
      }
      else {
         System.out.println("\n글번호      작성자           글제목         내용            조회수   작성일");
         System.out.println("---------------------------------------------------------------------");
         System.out.printf("%4d %6s %s %s %5d %s", board.getBoardNum(), board.getWriter(), 
               board.getTitle(), board.getText(), board.getHitCount(), 
               board.getRegdate());

         System.out.print("\n> 글제목 : ");
         title =   scanner.nextLine();
         System.out.print("> 글내용 : ");
         text = scanner.nextLine();

         System.out.println("** 게시글을 수정하시겠습니까?(y/n)");
         choice = scanner.nextLine();
         if(!choice.equals("y")) {
            System.out.println("** 수정이 취소되었습니다.");
            return;
         }
         else {
            board.setTitle(title);
            board.setText(text);            
         }
         int result = boardDao.updateBoard(board);
         System.out.printf("** %d개의 게시글이 수정되었습니다\n", result);
      }
   }

//카테고리별 글 검색   
   private void searchBoard() {
      String choice;
      String searchWord = null, category = null;

      System.out.println();
      System.out.println("== 카테고리별 게시글 검색 화면에 입장하셨습니다 ==");
      System.out.println("** 검색하고자 하는 카테고리를 선택하세요");
      System.out.println(" 1) 제목   2)작성자   3) 내용   0) 이전화면으로");
      System.out.println("=====================================");
      System.out.print("> 카테고리 번호 : ");
      choice = scanner.nextLine();
      switch(choice) {
      case "1" : 
         category = "title"; break;
      case "2" :          
         category = "writer"; break;
      case "3" : 
         category = "text"; break;
      case "0" : System.out.println("** 이전화면으로 돌아갑니다"); return;
      default : System.out.println("** 카테고리 번호를 다시 입력해 주세요"); return;
      }

      System.out.print("\n** 검색어를 입력하세요 : ");
      searchWord = scanner.nextLine();

      //map으로 카테고리명과 그에 관한 list로 받기
      Map<String, Object> map = new HashMap<>();
      map.put("category", category);
      map.put("searchWord", searchWord);

      List<Board> list = boardDao.searchCategory(map);

      System.out.println("\n글번호  작성자          글제목                 조회수  작성일");
      System.out.println("-------------------------------------------------------");

      if(list.size() == 0) {
         System.out.println("** 조건에 해당하는 게시글이 없습니다.\n");
         return;
      }
      list.forEach(x -> System.out.println(x));
   }

//게시글 출력   
   private void outputBoard(Board board) {
      System.out.println(" 글번호      작성자          글제목          조회수   작성일");
      System.out.println("-----------------------------------------------------------------");
      System.out.printf("%4d %6s %s %5d %s", board.getBoardNum(), 
            board.getWriter(), board.getTitle(), board.getHitCount(), 
            board.getRegdate());
   }

//게시글 + 댓글 출력   
   private void outputSpecificBoard(Board board, List<Reply> replyList) {
      String answer;
      System.out.println("\n글번호      작성자           글제목         내용            조회수   작성일");
      System.out.println("---------------------------------------------------------------------");
      System.out.printf("%4d %6s %s %s %5d %s", board.getBoardNum(), board.getWriter(), 
            board.getTitle(), board.getText(), board.getHitCount(), 
            board.getRegdate());
      System.out.println();

      //댓글 출력
      if(replyList.size() == 0) {
         System.out.println("** 댓글은 존재하지 않습니다.");
         System.out.println("** 댓글을 등록하시겠습니까?(y/n)");
         answer = scanner.nextLine();
         if(!answer.equals("y")) {
            System.out.println("** 이전 화면으로 돌아갑니다");
            return;
         }
         registerReply(board.getBoardNum(), board); //y 누르면 댓글 등록창으로
         
      }
      //댓글이 있으면
      System.out.println();
      System.out.println(" 댓글번호  작성자          댓글제목                 작성일");
      System.out.println("-------------------------------------------------------");
      List<Reply> currentList = replyDao.findByBoardNum(board.getBoardNum());
      currentList.forEach(reply->System.out.println(reply));

   }

//댓글 서브 메뉴
   private void subMenu(Board board, List<Reply> replyList) {
      String choice;
      
      while(true) {
         System.out.println();
         System.out.println("== 댓글 관리 메뉴 ==");
         System.out.println("1. 댓글 입력");
         System.out.println("2. 댓글 삭제");
         System.out.println("3. 댓글 수정");
         System.out.println("0. 이전 화면으로");
         System.out.println("===============");
         System.out.print("> 선택 : ");

         choice = scanner.nextLine();
         switch(choice) {
         case "1" : registerReply(board.getBoardNum(), board); break;
         case "2" : deleteReply(board); break;
         case "3" : updateReply(board); break;
         case "0" : System.out.println("** 이전 화면으로 돌아갑니다\n"); 
         System.out.println(); return;
         default : System.out.println("** 메뉴를 다시 선택해 주세요.\n");
         }
      }
   }

//댓글 추가   
   private void registerReply(int boardNum, Board board) {
      System.out.println();
      Reply replyVo = new Reply();
      System.out.println("== 댓글을 추가합니다 ==");
      System.out.print("> 댓글 작성자 : ");
      String writer = scanner.nextLine();
      System.out.print("> 댓글 내용 : ");
      String text = scanner.nextLine();

      Member memName = memberDao.findByName(writer);
      Manager manaName = managerDao.findByName(writer);

      if(memName != null && manaName == null) {
         replyVo.setBoardNum(boardNum);
         replyVo.setWriter(writer.concat("(회원)"));
         replyVo.setText(text);
         int result = replyDao.writeReply(replyVo);
         System.out.printf("** %d개의 댓글이 등록되었습니다", result);
         scanner.nextLine();
         
         //댓글이 있으면
        System.out.println();
        System.out.println(" 댓글번호  작성자          댓글제목                 작성일");
        System.out.println("-------------------------------------------------------");
        List<Reply> currentList = replyDao.findByBoardNum(board.getBoardNum());
        currentList.forEach(currentReply->System.out.println(currentReply));
        return;
      }
      else if (memName == null && manaName != null) {
         replyVo.setBoardNum(boardNum);
         replyVo.setWriter(writer.concat("(관리자)"));
         replyVo.setText(text);
         int result = replyDao.writeReply(replyVo);
         System.out.printf("** %d개의 댓글이 등록되었습니다", result);
         scanner.nextLine();
         
         //댓글이 있으면
        System.out.println();
        System.out.println(" 댓글번호  작성자          댓글제목                 작성일");
        System.out.println("-------------------------------------------------------");
        List<Reply> currentList = replyDao.findByBoardNum(board.getBoardNum());
        currentList.forEach(currentReply->System.out.println(currentReply));
        return;
      }
      else {
         replyVo.setBoardNum(boardNum);
         replyVo.setWriter(writer.concat("(익명)"));
         replyVo.setText(text);
         int result = replyDao.writeReply(replyVo);
         System.out.printf("** %d개의 댓글이 등록되었습니다", result);
         scanner.nextLine();
         
         //댓글이 있으면
        System.out.println();
        System.out.println(" 댓글번호  작성자          댓글제목                 작성일");
        System.out.println("-------------------------------------------------------");
        List<Reply> currentList = replyDao.findByBoardNum(board.getBoardNum());
        currentList.forEach(currentReply->System.out.println(currentReply));
        return;
      }
   }

   //댓글 수정
   private void updateReply(Board board) {
      String answer, text;

      System.out.println("\n== 댓글을 수정합니다 ==");
      System.out.print("> 댓글 번호 : ");
      int replynum = scanner.nextInt();
      scanner.nextLine();

      Reply reply = replyDao.readReply(replynum);

      if(reply == null) {
         System.out.println("** 수정하실 댓글 번호를 확인해 주세요");
      }
      else {
         System.out.println(reply);
         System.out.print("> 댓글 내용 : ");
         text = scanner.nextLine();

         reply.setText(text);
         int result = replyDao.updateReply(reply);
         System.out.printf("** %d개의 댓글이 수정되었습니다\n", result);
         
         //댓글이 있으면
        System.out.println();
        System.out.println(" 댓글번호  작성자          댓글제목                 작성일");
        System.out.println("-------------------------------------------------------");
        List<Reply> currentList = replyDao.findByBoardNum(board.getBoardNum());
        currentList.forEach(currentReply->System.out.println(currentReply));
        return;
      }
   }

//댓글 삭제   
   private void deleteReply(Board board) {
      String answer;

      System.out.println("\n== 댓글을 삭제합니다 ==");
      System.out.print("> 댓글 번호 : ");
      int replynum = scanner.nextInt();
      scanner.nextLine();

      Reply reply = replyDao.readReply(replynum);

      if(reply == null) {
         System.out.println("** 삭제하실 댓글 번호를 확인해 주세요.");
         return;
      }
      else {
         System.out.print("** 댓글을 삭제하시겠습니까? (y/n)");
         answer = scanner.nextLine();
         if(!answer.equals("y")) {
            System.out.println("** 삭제가 취소되었습니다");
            return;
         }
         else {
            int result = replyDao.deleteBoard(replynum);
            System.out.printf("** %d개의 댓글이 삭제되었습니다\n", result);

            //댓글이 있으면
            System.out.println();
            System.out.println(" 댓글번호  작성자          댓글제목                 작성일");
            System.out.println("-------------------------------------------------------");
            List<Reply> currentList = replyDao.findByBoardNum(board.getBoardNum());
            currentList.forEach(currentReply->System.out.println(currentReply));
            return;
         }
      }
   }
}
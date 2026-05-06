package net.scit.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import net.scit.vo.Member;

public class MemberDAO {

	private SqlSessionFactory factory = MybatisConfig.getSqlSessionFactory();
	
	//회원 가입
	public int join(Member vo) {
		SqlSession session = null;
		session = factory.openSession();
		
		MemberMapper mapper = session.getMapper(MemberMapper.class);
		
		int result = mapper.join(vo);
		session.commit();
		return result;
	}

	//전체 조회
	public List<Member> findAll() {
		SqlSession session = null;
		session = factory.openSession();
		
		MemberMapper mapper = session.getMapper(MemberMapper.class);
		
		List<Member> list = mapper.findAll();
		return list;
	}
	
	//회원 정보 삭제
	public int delete(int memberid) {
		SqlSession session = null;
		session = factory.openSession();
		
		MemberMapper mapper = session.getMapper(MemberMapper.class);
		
		int result = mapper.delete(memberid);
		session.commit();
		return result;
	}

	//회원 정보 수정
	public int update(Member vo) {
		SqlSession session = null;
		session = factory.openSession();
		
		MemberMapper mapper = session.getMapper(MemberMapper.class);
		
		int result = mapper.update(vo);
		session.commit();
		return result;
	}
	
	//인원수 확인
	public int getCount() {
		SqlSession session = null;
		session = factory.openSession();
		
		MemberMapper mapper = session.getMapper(MemberMapper.class);
		
		int result = mapper.getCount();
		
		return result;
	}

	//회원 아이디로 조회
	public Member findById(int memberId) {
		SqlSession session = null;
		session = factory.openSession();
		
		MemberMapper mapper = session.getMapper(MemberMapper.class);
		
		Member vo = mapper.findById(memberId);
		
		return vo;
	}

	//입력한 매니저의 ID를 내 프로그램의 매니저로 등록
	public int registerMyManager(Member member) {
		SqlSession session = null;
		session = factory.openSession();
		
		MemberMapper mapper = session.getMapper(MemberMapper.class);
		
		int result = mapper.registerMyManager(member);
	
		session.commit();
		
		return result;
	}
	
	//회원 이름으로 조회
	   public Member findByName(String memberName) {
	      SqlSession session = null;
	      session = factory.openSession();

	      MemberMapper mapper = session.getMapper(MemberMapper.class);

	      Member vo = mapper.findByName(memberName);

	      return vo;   
	   }

	public Member findByMember(Member member) {
		SqlSession session = null;
		session = factory.openSession();
		
		MemberMapper mapper = session.getMapper(MemberMapper.class);
		
		Member vo = mapper.findByMember(member);
		
		return vo;
	}   
	   
	
//없어도 될듯	
//	public Member findByPw(String memberPw) {
//		SqlSession session = null;
//		session = factory.openSession();
//		
//		MemberMapper mapper = session.getMapper(MemberMapper.class);
//		
//		Member vo = mapper.findByPw(memberPw);
//		return vo;
//	}
}
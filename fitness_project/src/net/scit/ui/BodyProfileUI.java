package net.scit.ui;

import net.scit.dao.BodyProfileDAO;
import net.scit.dao.ExerciseDAO;
import net.scit.dao.ProgramDAO;
import net.scit.service.BodyProfileService;
import net.scit.service.ProgramService;
import net.scit.vo.BodyProfile;
import net.scit.vo.Exercise;
import net.scit.vo.Member;
import net.scit.vo.Program;

import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class BodyProfileUI {

	private Scanner scanner = new Scanner(System.in);
	private MemberUI memberUI;
	private BodyProfileService bodyProfileService;
	private ProgramService programService;
	private BodyProfileDAO bodyDAO = new BodyProfileDAO();
	private ProgramDAO programDAO = new ProgramDAO();
	private ExerciseDAO exerDAO = new ExerciseDAO();
	
	public BodyProfileUI(MemberUI memberUI) {
		this.memberUI = memberUI;
		this.bodyProfileService = new BodyProfileService();
		this.programService = new ProgramService();
	}

	// 3.바디 프로필 관리
	public void manageBodyProfile(Member member) {
		subMenu_bodyProfile(member);
		String choice = scanner.nextLine();

		switch (choice) {
		case "1":
			registerProfile(member);
			break;
		case "2":
			selectInbody(member);
			break;
		case "3":
			myFuture(member);
			break;
		case "0":
			System.out.println("상위 메뉴로 돌아갑니다");
			memberUI.mainUI(member);
		default:
			System.out.println("번호를 다시 입력해 주세요");
		}
	}

	// 3.바디 프로필 서브 메뉴
	private void subMenu_bodyProfile(Member member) {
		System.out.println("== " + member.getMemberName() + "님의 바디 프로필 관리 ==");
		System.out.println("1. 바디 프로필 등록");
		System.out.println("2. 현재 인바디 조회");
		System.out.println("3. 미래의 " + member.getMemberName() + "님의 모습");
		System.out.println("0. 상위 메뉴");
		System.out.print(">>선택 : ");
	}

	// 3.바디 프로필 등록
	private void registerProfile(Member member) {
//			int memberId;
//			Member member = managerDao.findById(memberId);
//			if(member == null) {
//			}
		double smm = 0;
		String smmResult = null;
		
		BodyProfile profile = new BodyProfile();
		System.out.println(member.getMemberName() + " 회원님 바디 프로필 등록 페이지입니다");
		System.out.println(" << 현재 몸상태를 체크 하기위해 몇가지 정보를 입력해주세요 >>");
		System.out.print("몸무게 : ");
		int weight = scanner.nextInt();
		System.out.print("키 : ");
		int height = scanner.nextInt();
		if(member.getGender().equals("남")) {
			smm = (weight * 0.48);
			if (smm >= 34.8) {
				smmResult = "높음";
			} else if (smm >= 28.5) {
				smmResult = "표준";
			} else {
				smmResult = "낮음";
			}
		}else if(member.getGender().equals("여")) {
			smm = (weight * 0.36);
			if (smm >= 17.02) {
				smmResult = "높음";
			} else if (smm >= 15.41) {
				smmResult = "표준";
			} else {
				smmResult = "낮음";
			}
		}
		
		
		profile.setMemberId(member.getMemberId());
		profile.setWeight(weight);
		profile.setHeight(height);
		profile.setSmm(smm);
		profile.setBalance(100);
		profile.setStress(100);
		profile.setSmmResult(smmResult);
		
		int result = bodyProfileService.register(profile);
		System.out.printf("** %d 개의 바디 프로필이 등록되었습니다 %n", result);

	}

	// 3.인바디 조회
	private void selectInbody(Member member) {
		System.out.println(member.getMemberName() + " 회원님의 현재 인바디 상태를 불러 옵니다.");

		BodyProfile currentBodyProfile = bodyProfileService.findRecentBodyProfile(member.getMemberId());
		if (currentBodyProfile == null) {
			System.out.println("등록된 바디 프로필이 없습니다. 새로운 바디프로필을 등록해주세요");
			return;
		}
		System.out.println("[프로필 번호]  [몸무게]       [키]        [bmi / 상태]     [골격근량 / 상태]     [밸런스 / 상태]    [스트레스지수 / 상태]");
		System.out.println("=============================================================================================================");
		System.out.println(currentBodyProfile);
		System.out.println("=============================================================================================================");
	}

	// 3.미래의 나 (프로그램을 통해 얻을 수 있는 수치)
	private void myFuture(Member member) {
		System.out.println("\n=========["+ member.getMemberName()+ " 님의 미래 모습 설계(My Future)]===============");
		System.out.println( member.getMemberName()+ " 회원님의 최근 바디프로필을 불러옵니다. ");
		
		BodyProfile currentBodyProfile = bodyProfileService.findRecentBodyProfile(member.getMemberId());
		
		System.out.println("\n[프로필 번호]  [몸무게]       [키]        [bmi / 상태]     [골격근량 / 상태]     [밸런스 / 상태]    [스트레스지수 / 상태]");
		System.out.println("=============================================================================================================");
		System.out.println(currentBodyProfile);
		System.out.println("=============================================================================================================");
		        
        System.out.println("<< 프로그램 전체 목록입니다. 원하시는 프로그램을 골라보세요 >>");
        System.out.println("[프로그램번호]     [프로그램이름]     [소모칼로리]     [골격근량 증가량]     [스트레스 감소량]     [밸런스 증가량]   ");
        System.out.println("====================================================================================================");
        List<Program> allPrograms = programService.findAllPrograms();
        allPrograms.forEach(System.out::println);
        System.out.println("====================================================================================================");

        System.out.print(" >> 진행하실 프로그램 번호를 입력해주세요 : ");
        int programNumber = scanner.nextInt();
        scanner.nextLine();
            
        currentBodyProfile.setMemberId(member.getMemberId());
        currentBodyProfile.setProgramId(programNumber);
            
            
		System.out.println("\n"+ programNumber + " 번 프로그램으로 미래의 인바디를 예측 합니다.");
		
		System.out.print(">> 회원님의 운동 주기를 입력해주세요(1주 운동 횟수) : ");
		int perweek = scanner.nextInt();
		System.out.print(">> 현재 프로그램을 몇달간 진행 하시겠습니까 ? : ");
		int period = scanner.nextInt();
      	int count = perweek * period * 4; // 총운동횟수
      	System.out.println(member.getMemberName() + " 회원님은 " + period + " 달 동안 " + count + " 번의 프로그램을 진행하게 됩니다.");
		
      	Program program = programDAO.findByNumber(programNumber);
      	
      	double caloryTotal = program.getTotalCalory() * count;
      	double muscleTotal = program.getTotalMuscle() * count;
      	double balanceTotal = program.getTotalBalance() * count;
      	double stressTotal = program.getTotalStress() * count;
      	
      	// 7000 kcal 당 1kg , 스트레스 하루 10씩 증가
      	int futureWeight = (int) (currentBodyProfile.getWeight() - caloryTotal/7000);
      	double futureMuscle = currentBodyProfile.getSmm() + muscleTotal;
      	double futureBalance = currentBodyProfile.getBalance() + balanceTotal;
      	double futureStress = currentBodyProfile.getStress() - stressTotal + (period*30*5);
      	
      	System.out.println("=====[프로그램 진행시 예상되는 변화량]=======");
      	System.out.println();
      	System.out.printf("예상 몸무게 감소량 : %.2f", caloryTotal/7000);
      	System.out.println("\n골격근량 증가량 : " + muscleTotal);
      	System.out.println("밸런스 증가량 : " + balanceTotal);
      	System.out.println("스트레스 감소량 : " + stressTotal);
      	System.out.println();
      	System.out.println("======================================");
      	System.out.println();
      	System.out.println("=====[미래의 인바디 예상변화]=====");
      	System.out.println();
      	System.out.println("[프로필 번호]  [몸무게]       [키]        [bmi / 상태]     [골격근량 / 상태]       [밸런스 / 상태]      [스트레스지수 / 상태]");
		System.out.println("=================================================[ 현 재 ]====================================================");
		System.out.println(currentBodyProfile);
		System.out.println("=============================================================================================================");
		BodyProfile futureProfile = new BodyProfile();
		double smm = 0;
		String smmResult = null;
		
		futureProfile.setMemberId(currentBodyProfile.getMemberId());
		futureProfile.setWeight(futureWeight);
		futureProfile.setHeight(currentBodyProfile.getHeight());
		futureProfile.setSmm(futureMuscle);
		futureProfile.setBalance(futureBalance);
		futureProfile.setStress(futureStress);
				
		if(member.getGender().equals("남")) {
			if (futureMuscle >= 34.8) {
				smmResult = "높음";
			} else if (futureMuscle >= 28.5) {
				smmResult = "표준";
			} else {
				smmResult = "낮음";
			}
		}else if(member.getGender().equals("여")) {
			if (futureMuscle >= 17.02) {
				smmResult = "높음";
			} else if (futureMuscle >= 15.41) {
				smmResult = "표준";
			} else {
				smmResult = "낮음";
			}
		}
		
		try {
			Thread.sleep(1000);
			System.out.println("                분노 조절 장애를 치유 중입니다...");
			Thread.sleep(1000);
			System.out.println("            지방을 태우고 있습니다...");
			Thread.sleep(1000);
			System.out.println("       근육 세포를 파괴 중입니다...");
			Thread.sleep(1000);
			System.out.println("   코어 근육 밸런스 아몰랑...");
			Thread.sleep(1000);
//			for (int i = 0; i < 4; i++) {
//				Thread.sleep(2000);
//				System.out.println("운동을 진행중입니다...");
//			}
		}catch(Exception e) {
			System.out.println(e);
		}
		
		futureProfile.setSmmResult(smmResult);
		int result = bodyProfileService.register(futureProfile);
		
		BodyProfile changedProfile = bodyProfileService.findRecentBodyProfile(member.getMemberId());
		
		
		System.out.println("*****[운동 프로그램 진행 결과]*****");
		System.out.println();
      	System.out.println("총 운동 횟수 : " + count);
      	System.out.printf("총 소모한 칼로리 : " + caloryTotal);
      	System.out.println();
      	System.out.println("******************************");
      	System.out.println();
		
		
		System.out.println("[프로필 번호]  [몸무게]       [키]        [bmi / 상태]     [골격근량 / 상태]    [밸런스 / 상태]      [스트레스지수 / 상태]   ");
		System.out.println("=================================================[ 미 래 ]====================================================");
		System.out.println(changedProfile);		
		System.out.println("=============================================================================================================\n");
		
		// 미래 바디프로필을 보고 수치들을 가지고 어느정도 운동을 제안해 준다.
		analysis(changedProfile);
		
	}

	private void analysis(BodyProfile profile) {
		try {			
			for (int i = 0; i < 3; i++) {
				Thread.sleep(1000);
				System.out.println("bmi를 분석중입니다...");
			}
		}catch(Exception e) {
			System.out.println(e);
		}
		
		if (profile.getBmi() >= 35) {
			System.out.println("다이어트가 필요해보입니다. 이런 운동은 어떨까요? ");
			List<Exercise> typeList = exerDAO.findByType("다이어트");
			Collections.shuffle(typeList);
			typeList.stream().limit(2).forEach(exercise->System.out.println(exercise));
			}
		else if (profile.getBmi() >= 25)
			System.out.println("체중 관리를 위해 다이어트 운동을 추가해보세요 ");
		else if (profile.getBmi() >= 18.5)
			System.out.println(" 잘 하고 있습니다. 꾸준함을 유지해 주세요");
		else
			System.out.println("** 운동도 좋지만 영양 섭취에 신경써주세요~~");
		
		try {			
			for (int i = 0; i < 3; i++) {
				Thread.sleep(1000);
				System.out.println("골격근량을 분석중입니다...");
			}
		}catch(Exception e) {
			System.out.println(e);
		}
		
		if (profile.getSmmResult().equals("낮음")) {
			System.out.println("근력 운동이 필요해보입니다. 이런 운동은 어떨까요? ");
			List<Exercise> typeList = exerDAO.findByType("근력");
			Collections.shuffle(typeList);
			typeList.stream().limit(2).forEach(exercise->System.out.println(exercise));
			}
		else if(profile.getSmmResult().equals("표준")) {
			System.out.println("잘하고 있습니다. 꾸준함을 유지해 주세요");
		}else System.out.println("충분한 근육량..다른 타입의 운동도 병행해 보세요 ");
		
		try {			
			for (int i = 0; i < 3; i++) {
				Thread.sleep(1000);
				System.out.println("스트레스 수치를 분석중입니다...");
			}
		}catch(Exception e) {
			System.out.println(e);
		}
		
		if (profile.getStress() >= 130) {
			System.out.println("*** 과도한 스트레스로 인해 건강이 우려됩니다.\n");
			System.out.println("다양한 운동으로 마음의 안정을 찾아보세요");
			List<Exercise> typeList = exerDAO.findByType("마음안정");
			Collections.shuffle(typeList);
			typeList.stream().limit(3).forEach(exercise->System.out.println(exercise));
		}
		else if (profile.getStress() >= 90)
			System.out.println("적절한 운동으로 스트레스를 조금씩 해소해 보세요");
		else if (profile.getStress() >= 70)
			System.out.println("좋은 컨디션을 유지하고 있지만 항상 스트레스 조심하세요! ");
		else System.out.println("스트레스를 받지 않는 멋진 사람이군요?! ");
			
		try {			
			for (int i = 0; i < 3; i++) {
				Thread.sleep(1000);
				System.out.println("밸런스 수치를 분석중입니다...");
			}
		}catch(Exception e) {
			System.out.println(e);
		}
		
		if (profile.getBalance() >= 140)
			System.out.println("신체 밸런스가 훌륭합니다. 이 상태를 유지해보세요! ");
		else if (profile.getBalance() >= 80)
			System.out.println("다양한 운동으로 밸런스와 코어근육 단련에 힘써보세요!");
		else if (profile.getBalance() >= 600)
			System.out.println("균형 잡힌 운동이 필요해보입니다. SCIT Fitness 를 이용해보세요");
		else {
			System.out.println("밸런스 수치가 낮은 회원님에게 추천하는 운동입니다..\n");
			List<Exercise> typeList = exerDAO.findByType("밸런스");
			Collections.shuffle(typeList);
			typeList.stream().limit(3).forEach(exercise->System.out.println(exercise));
		}
		
		try {			
			for (int i = 0; i < 5; i++) {
				Thread.sleep(1000);
				System.out.println(5-i);
			}
		}catch(Exception e) {
			System.out.println(e);
		}
		
		System.out.println("**분석한 바디프로필을 저장합니다. 다음에 확인해보세요!\n");
	}
	
}

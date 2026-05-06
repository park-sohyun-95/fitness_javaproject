package net.scit.ui;

import net.scit.dao.BodyProfileDAO;
import net.scit.dao.ExerciseDAO;
import net.scit.dao.ProgramDAO;
import net.scit.service.BodyProfileService;
import net.scit.service.ExerciseService;
import net.scit.service.ProgramService;
import net.scit.vo.BodyProfile;
import net.scit.vo.ExerType;
import net.scit.vo.Exercise;
import net.scit.vo.Member;
import net.scit.vo.Program;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class ProgramManageUI {

    private Scanner scanner;
    private MemberUI memberUI;
    private ProgramService programService;
    private BodyProfileService bodyProfileService;
    private ExerciseService exerciseService;
    private ProgramDAO programDAO = new ProgramDAO();
    private ExerciseDAO exerDAO = new ExerciseDAO();  
    private BodyProfileDAO bodyDAO = new BodyProfileDAO();

    public ProgramManageUI(MemberUI memberUI) {
        this.scanner = new Scanner(System.in);
        this.memberUI = memberUI;
        this.programService = new ProgramService();
        this.bodyProfileService = new BodyProfileService();
        this.exerciseService = new ExerciseService();
    }

    // 2. 운동 프로그램 관리
    public void manageProgram(Member member) {
        subMenu_program(member);
        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                selectPresentProgram(member);
                break; // 1.현재 운동 프로그램 조회
            case "2":
                changeProgram(member);
                break; // 2.운동 프로그램 변경
            case "3":
                createMyProgram(member);
                break; // 2.나만의 운동 프로그램 생성
            case "0":
                System.out.println("상위 메뉴로 돌아갑니다");
                memberUI.mainUI(member);
            default:
                System.out.println("번호를 다시 입력해 주세요");
                break;
        }
    }

    // 2. 운동 프로그램 관리 서브메뉴
    private void subMenu_program(Member member) {
        System.out.println("\n== " + member.getMemberName() + "님의 운동 프로그램 관리 ==");
        System.out.println("1. 현재 운동 프로그램 조회");
        System.out.println("2. 운동 프로그램 변경");
        System.out.println("3. 나만의 운동 프로그램 생성");
        System.out.println("0. 상위 메뉴");
        System.out.print(">>선택 : \n");
    }

    // 2.현재 운동 프로그램 조회
    private void selectPresentProgram(Member member) {

        System.out.println("\n<< " + member.getMemberName() + " 회원님의 현재 운동 프로그램 조회 >> ");
        System.out.println("현재 회원님이 진행중인 운동 프로그램입니다.");
        System.out.println("[프로그램번호]     [프로그램이름]        [소모칼로리]     [골격근량 증가량]    [스트레스 감소량]    [밸런스 증가량]");
        System.out.println("==================================================================================================");
        BodyProfile currentBodyProfile = bodyProfileService.findRecentBodyProfile(member.getMemberId());
        if(currentBodyProfile.getProgramId() == 0) {
        	System.out.println("\n ** 현재 진행중인 프로그램이 없습니다. 바디프로필 등록후 운동을 우선 등록해주세요\n");
        	return;
        }
        System.out.println(programDAO.findByProgramID(currentBodyProfile.getProgramId())); 
//        programService.findProgramByMemberId(member.getMemberId())
//                        .ifPresent(System.out::println);
        System.out.println("=================================================================================================");

    }

    // 2.운동 프로그램 변경
    private void changeProgram(Member member) {

        while (true) {
            System.out.println("\n<< " + member.getMemberName() + " 회원님의 운동 프로그램 변경 >> ");

            System.out.println("\n<< 프로그램 전체 목록입니다. 원하시는 프로그램을 골라보세요 >>\n");
            System.out.println("[프로그램번호]     [프로그램이름]     [소모칼로리]     [골격근량 증가량]    [스트레스 감소량]    [밸런스 증가량]");
            System.out.println("====================================================================================================");
            List<Program> allPrograms = programService.findAllPrograms();
            allPrograms.forEach(System.out::println);
            System.out.println("====================================================================================================");

            System.out.println(" >> 변경하실 프로그램 번호를 입력해주세요");
            int programNumber = scanner.nextInt();
            scanner.nextLine();
            
            BodyProfile currentBodyProfile = bodyProfileService.findRecentBodyProfile(member.getMemberId());
            
            currentBodyProfile.setMemberId(member.getMemberId());
            currentBodyProfile.setProgramId(programNumber);
                       
            bodyDAO.updateProgramID(currentBodyProfile);     
//            
//          bodyProfileService.updateBodyProfile(currentBodyProfile);
            
            System.out.println("정상 변경 되었습니다.\n");return;
//            Optional<Program> findProgram = allPrograms.stream()
//                    .filter(program -> program.getProgramID() == programNumber)
//                    .findAny();
            
//            if (findProgram.isPresent()) {
//            	System.out.println(member.getManagerId());
//                BodyProfile recentBodyProfile = bodyProfileService.findRecentBodyProfile(member.getMemberId());
//                recentBodyProfile.setProgramId(programNumber); // 변경된 프로그램 번호 저장
//                bodyProfileService.updateBodyProfile(recentBodyProfile); // db에 저장
//                break;
//            }           
        } 
    }

    // 2.나만의 운동 프로그램 생성
    private void createMyProgram(Member member) {

        System.out.println("\n << 나만의 운동 프로그램 등록 >>");

        System.out.print("> 프로그램의 이름을 입력해주세요 : ");
        String ProgramName = scanner.nextLine();

        System.out.print("> 프로그램의 상세 정보를 입력해주세요 : ");
        String ProgramInfo = scanner.nextLine();

        Program program = programService.registerProgram(new Program(ProgramName, ProgramInfo));

        List<Exercise> exercises = new ArrayList<Exercise>();
        System.out.print("프로그램에 몇개의 운동을 넣으시겠습니까? : ");
        int count = scanner.nextInt();

        System.out.println(count + " 개의 운동이 포함된 프로그램을 생성합니다. ");
        scanner.nextLine();

        System.out.println("\n > 이 프로그램에 넣고 싶은 운동들을 입력해주세요");
        int calory = 0;
        double muscle = 0;
        double balance = 0;
        int stress = 0;

        for (int i = 0; i < count; i++) {
        	
            Exercise exercise = inputExercise(i);

            exercises.add(exercise);

            calory += exercise.getConsumedCalory();
            muscle += exercise.getGainedMuscle();
            balance += exercise.getGetBalance();
            stress += exercise.getLowerStress();
        }

        program.setTotalCalory(calory);
        program.setTotalMuscle(muscle);
        program.setTotalBalance(balance);
        program.setTotalStress(stress);

        programService.updateProgram(program);

        int programId = program.getProgramID();
        for (Exercise exercise : exercises) {
            exerciseService.updateProgramID(exercise, programId);
        }

        System.out.println("**새로운 운동 프로그램이 정상 등록 되었습니다.\n");
        
        
        BodyProfile currentBodyProfile = bodyProfileService.findRecentBodyProfile(member.getMemberId());
        
        currentBodyProfile.setProgramId(programId);
        
        bodyProfileService.updateBodyProfile(currentBodyProfile);
        
    
       
    }

    private Exercise inputExercise(int i) {
        while (true) {
        	System.out.print("1) 근력  2) 다이어트  3) 밸런스  4) 마음안정");
        	System.out.print("** 추가하고 싶은 운동 타입이름을 입력해주세요 : ");
        	String type = scanner.nextLine();
        	if(!(type.equals("근력")||type.equals("다이어트")||type.equals("밸런스")||type.equals("마음안정"))) {
            	System.out.println("메뉴에 있는 타입 중에서 골라주세요\n");
            	continue;
            }
        	List<Exercise> typeList = exerDAO.findByType(type);
        	System.out.println("\n[운동번호]     [운동이름]    [운동타입]    [운동시간(분)] " + "[소모칼로리] [골격근량 증가량] [스트레스 감소량] [밸런스 증가량]");
    		System.out.println("=================================================================================");
        	typeList.forEach(exercise->System.out.println(exercise));
        	System.out.println("=================================================================================");
           
        	System.out.println("프로그램에 추가할 " + (i + 1) + " 번째 운동 이름을 입력해주세요");
            String name = scanner.nextLine();
            
            Optional<Exercise> exercise = exerciseService.findExerciseByName(name);

            if (exercise.isPresent()) {
                return exercise.get();
            }
            System.out.println("운동이름이 틀렸습니다. 다시 입력해주세요.");
        }
    }
}

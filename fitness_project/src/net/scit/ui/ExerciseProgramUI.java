package net.scit.ui;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import net.scit.dao.ExerciseDAO;
import net.scit.dao.ProgramDAO;
import net.scit.service.ExerciseService;
import net.scit.service.ProgramService;
import net.scit.vo.BodyProfile;
import net.scit.vo.Exercise;
import net.scit.vo.Program;

public class ExerciseProgramUI {
	private Scanner scanner = new Scanner(System.in);
	private ExerciseDAO edao = new ExerciseDAO();
	private ProgramDAO pdao = new ProgramDAO();
	private ProgramService programService = new ProgramService();
	private ExerciseService exerciseService = new ExerciseService();
	

	public void StartProgram() {
		mainMenu();
		String choice = scanner.nextLine();

		switch (choice) {
		case "1":
			list();
			break;
		case "2":
			add();
			break;
		case "3":
			delete();
			break;
		case "4":
			inform();
			break;
		case "0":
			System.out.println("** 이전 메뉴로 돌아갑니다.");
			return;
		default:
			System.out.println("err) 메뉴를 다시 선택해 주세요");
		}
		// scanner.nextLine(); // 버퍼 비우기
	}

	private void mainMenu() {
		System.out.println("===== [운동 프로그램 관리] =====");
		System.out.println("       1. 등록된 프로그램 전체 조회");
		System.out.println("       2. 운동 프로그램 등록");
		System.out.println("       3. 등록된 운동 프로그램 삭제 하기");
		System.out.println("       4. 운동 프로그램 상세 정보");
		System.out.println("       0. 이전 메뉴로 돌아갑니다.");
		System.out.println("============================");
		System.out.print("          선택> ");

	}

	private void list() {
		System.out.println("\n<< 등록된 프로그램 전체 조회 >>");
		System.out.println("[프로그램번호]     [프로그램이름]         [소모칼로리]      [골격근량 증가량]     [스트레스 감소량]    [밸런스 증가량]");
		System.out.println(
				"====================================================================================================");
		List<Program> listAll = pdao.programList();

		listAll.forEach(pro -> System.out.println(pro));
		System.out.println(
				"====================================================================================================");

		int total = pdao.totalPrograms();
		System.out.println("현재 등록된 프로그램은 총 " + total + " 개입니다.");
	}

	private void add() {
		System.out.println("\n << 새로운 운동 프로그램 등록 >>");

		System.out.println("> 프로그램의 이름을 입력해주세요");
		String ProgramName = scanner.nextLine();

		System.out.println("> 프로그램의 상세 정보를 입력해주세요");
		String ProgramInfo = scanner.nextLine();

		Program program = programService.registerProgram(new Program(ProgramName, ProgramInfo));

		List<Exercise> exercises = new ArrayList<Exercise>();
		System.out.println("프로그램에 몇개의 운동을 넣으시겠습니까? ");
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

		System.out.println(" 새로운 운동 프로그램이 정상 등록 되었습니다.");

	}

	private Exercise inputExercise(int i) {
		while (true) {
			System.out.println("** 추가하고 싶은 운동 타입이름을 입력해주세요");
			System.out.print("1) 근력  2) 다이어트  3) 밸런스  4) 마음안정\n");
			String type = scanner.nextLine();

			List<Exercise> typeList = edao.findByType(type);
			System.out.println("[운동번호]     [운동이름]    [운동타입]    [운동시간(분)] " + "[소모칼로리] [골격근량 증가량] [스트레스 감소량] [밸런스 증가량]");
			System.out.println("=================================================================================");
			typeList.forEach(exercise -> System.out.println(exercise));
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

	private void delete() {
		System.out.println("\n << 등록된 운동 프로그램 삭제 하기 >>");

		System.out.println("\n<< 등록된 프로그램 전체 조회 >>");
		System.out.println("[프로그램번호]     [프로그램이름]         [소모칼로리]      [골격근량 증가량]     [스트레스 감소량]    [밸런스 증가량]");
		System.out.println(
				"====================================================================================================");
		List<Program> listAll = pdao.programList();

		listAll.forEach(pro -> System.out.println(pro));
		System.out.println(
				"====================================================================================================");
		
		System.out.println("> 삭제할 프로그램의 번호를 입력하세요");
		int ProgramID = scanner.nextInt();

		Program foundProgram = pdao.findByProgramID(ProgramID);

		if(foundProgram==null) {
			System.out.println("입력하신 프로그램을 찾을 수 없습니다.");
			return;
		}
		System.out.println(" > 삭제할 프로그램의 정보");
		System.out.println(foundProgram);
		scanner.nextLine();
		System.out.println("정말로 삭제 하시겠습니까? (y/n)");
		String answer = scanner.nextLine();
		if (!answer.equals("y")) {
			System.out.println("삭제 작업을 취소합니다. ");
			return;
		}
		// 자식클래스의 programID를 먼저 바꿔줘야 한다.
		List<Exercise> list = edao.findByProgramID(ProgramID);

		for (Exercise exer : list) {
			edao.whenDeleteIdUpdate(exer.getExerNum());
		}
//		
//		pdao.deleteProgram(ProgramID);
//		
		System.out.println("***삭제 작업이 완료 되었습니다.");

	}

	private void inform() {
		System.out.println("<< 운동 프로그램 상세 정보 >>");
		System.out.println("\n<< 등록된 프로그램 전체 조회 >>");
		System.out.println("[프로그램번호]     [프로그램이름]         [소모칼로리]      [골격근량 증가량]     [스트레스 감소량]    [밸런스 증가량]");
		System.out.println(
				"====================================================================================================");
		List<Program> listAll = pdao.programList();

		listAll.forEach(pro -> System.out.println(pro));
		System.out.println(
				"====================================================================================================");
	
		System.out.println("상세 정보를 확인할 프로그램 번호를 입력하세요 ");
		int ProgramID = scanner.nextInt();

		Program foundProgram = pdao.findByProgramID(ProgramID);

		System.out.println("<< 조회 하신 프로그램의 Information >>");
		if(foundProgram.getProgramInfo().isEmpty()) {
			System.out.println("** 프로그램 상세정보가 없습니다. 작성 부탁드립니다.");
			System.out.println(" >> 프로그램 정보");
			String information = scanner.nextLine();
			
			foundProgram.setProgramInfo(information);
		}
		System.out.println(foundProgram.getProgramInfo());

		System.out.println("=======================[ " + foundProgram.getProgramName()
				+ " 에 포함된 운동들]============================");
		System.out.println("[운동번호]     [운동이름]    [운동타입]    [운동시간(분)] " + "[소모칼로리] [골격근량 증가량] [스트레스 감소량] [밸런스 증가량]");
		System.out.println("=================================================================================");
		List<Exercise> list = edao.findByProgramID(ProgramID);
		list.forEach(exer -> System.out.println(exer));
		System.out.println("=================================================================================");
	}

}

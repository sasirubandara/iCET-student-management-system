import java.util.*;

class StudentManagementSystem {
	public static Scanner input = new Scanner(System.in);
	
	// Batch Enrollment Status
	public static final int ENROLLMENTOPEN = 1;
	public static final int ENROLLMENTCLOSED = 0;
	
	// Batch Data
	public static int[] batchNameArray = { 105, 106, 107, 108, 109, 110 };
	public static int[] batchStatusArray = { 0, 0, 0, 0, 1, 1 };
	
	// Student ID [PR-->Physical Registration | OR-->Online Registration]
	public static String[] regNoArray = {
		"PR24105001", "PR24105002", "PR24105003", "PR24105004", "PR24105005", "PR24105006", "PR24105007", "PR24105008", "PR24105009",
		"PR24105010", "OR24105011", "OR24105012", "OR24105013", "OR24105014", "OR24105015", "PR24105016", "PR24105017", "PR24105018",
		"OR24105019", "OR24105020", "PR24105021", "PR24105022", "OR24105023", "OR24105024", "PR24105025", "PR24106001", "PR24106002",
		"PR24106003", "PR24106004", "PR24106005", "PR24106006", "PR24106007", "PR24106008", "PR24106009", "PR24106010", "OR24106011",
		"OR24106012", "OR24106013", "OR24106014", "OR24106015", "PR24106016", "PR24106017", "PR24106018", "OR24106019", "OR24106020",
		"PR24106021", "PR24106022", "OR24106023", "OR24106024", "PR24106025", "PR24107001", "PR24107002", "PR24107003", "PR24107004",
		"PR24107005", "PR24107006", "PR24107007", "PR24107008", "PR24107009", "PR24107010", "OR24107011", "OR24107012", "OR24107013",
		"OR24107014", "OR24107015", "PR24107016", "PR24107017", "PR24107018", "OR24107019", "OR24107020", "PR24107021", "PR24107022",
		"OR24107023", "OR24107024", "PR24107025", "PR24108001", "PR24108002", "PR24108003", "PR24108004", "PR24108005", "PR24108006",
		"PR24108007", "PR24108008", "PR24108009", "PR24108010", "OR24108011", "OR24108012", "OR24108013", "OR24108014", "OR24108015",
		"PR24108016", "PR24108017", "PR24108018", "OR24108019", "OR24108020", "PR24108021", "PR24108022", "OR24108023", "OR24108024",
		"PR24108025", "PR24109001", "PR24109002", "PR24109003", "PR24109004", "PR24109005", "PR24109006", "PR24109007", "PR24109008",
		"PR24109009", "PR24109010", "OR24109011", "OR24109012", "OR24109013", "OR24109014", "OR24109015", "PR24109016", "PR24109017",
		"PR24109018", "OR24109019", "OR24109020", "PR24109021", "PR24109022", "OR24109023", "OR24109024", "PR24109025", "PR24110001",
		"PR24110002", "PR24110003", "PR24110004", "PR24110005", "PR24110006", "PR24110007", "PR24110008", "PR24110009", "PR24110010",
		"OR24110011", "OR24110012", "OR24110013", "OR24110014", "OR24110015", "PR24110016", "PR24110017", "PR24110018", "OR24110019",
		"OR24110020", "PR24110021", "PR24110022", "OR24110023", "OR24110024", "PR24110025"
	};
	// Student NIC
	public static String[] nicArray = {
		"000000000001", "000000000002", "000000000003", "000000000004", "000000000005", "000000000006", "000000000007", "000000000008",
		"000000000009", "000000000010", "000000000011", "000000000012", "000000000013", "000000000014", "000000000015", "000000000016",
		"000000000017", "000000000018", "000000000019", "000000000020", "000000000021", "000000000022", "000000000023", "000000000024",
		"000000000025", "000000000026", "000000000027", "000000000028", "000000000029", "000000000030", "000000000031", "000000000032",
		"000000000033", "000000000034", "000000000035", "000000000036", "000000000037", "000000000038", "000000000039", "000000000040",
		"000000000041", "000000000042", "000000000043", "000000000044", "000000000045", "000000000046", "000000000047", "000000000048",
		"000000000049", "000000000050", "000000000051", "000000000052", "000000000053", "000000000054", "000000000055", "000000000056",
		"000000000057", "000000000058", "000000000059", "000000000060", "000000000061", "000000000062", "000000000063", "000000000064",
		"000000000065", "000000000066", "000000000067", "000000000068", "000000000069", "000000000070", "000000000071", "000000000072",
		"000000000073", "000000000074", "000000000075", "000000000076", "000000000077", "000000000078", "000000000079", "000000000080",
		"000000000081", "000000000082", "000000000083", "000000000084", "000000000085", "000000000086", "000000000087", "000000000088",
		"000000000089", "000000000090", "000000000091", "000000000092", "000000000093", "000000000094", "000000000095", "000000000096",
		"000000000097", "000000000098", "000000000099", "000000000100", "000000000101", "000000000102", "000000000103", "000000000104",
		"000000000105", "000000000106", "000000000107", "000000000108", "000000000109", "000000000110", "000000000111", "000000000112",
		"000000000113", "000000000114", "000000000115", "000000000116", "000000000117", "000000000118", "000000000119", "000000000120",
		"000000000121", "000000000122", "000000000123", "000000000124", "000000000125", "000000000126", "000000000127", "000000000128",
		"000000000129", "000000000130", "000000000131", "000000000132", "000000000133", "000000000134", "000000000135", "000000000136",
		"000000000137", "000000000138", "000000000139", "000000000140", "000000000141", "000000000142", "000000000143", "000000000144",
		"000000000145", "000000000146", "000000000147", "000000000148", "000000000149", "000000000150"
	};
	
	// Student Names
	public static String[] nameArray = {
		"Demo Student AA", "Demo Student BV", "Demo Student DQ", "Demo Student FL", "Demo Student BM", "Demo Student DH",
		"Demo Student FC", "Demo Student BD", "Demo Student CY", "Demo Student ET", "Demo Student AU",
		"Demo Student CP", "Demo Student EK", "Demo Student AL", "Demo Student CG", "Demo Student EB", "Demo Student AC",
		"Demo Student BX", "Demo Student DS", "Demo Student FN", "Demo Student BO", "Demo Student DJ", "Demo Student FE",
		"Demo Student BF", "Demo Student DA", "Demo Student EV", "Demo Student AW", "Demo Student CR", "Demo Student EM",
		"Demo Student AN", "Demo Student CI", "Demo Student ED", "Demo Student AE", "Demo Student BZ", "Demo Student DU",
		"Demo Student FP", "Demo Student BQ", "Demo Student DL", "Demo Student FG", "Demo Student BH", "Demo Student DC",
		"Demo Student EX", "Demo Student AY", "Demo Student CT", "Demo Student EO", "Demo Student AP", "Demo Student CK",
		"Demo Student EF", "Demo Student AG", "Demo Student CB", "Demo Student DW", "Demo Student FR", "Demo Student BS",
		"Demo Student DN", "Demo Student FI", "Demo Student BJ", "Demo Student DE", "Demo Student EZ", "Demo Student BA",
		"Demo Student CV", "Demo Student EQ", "Demo Student AR", "Demo Student CM", "Demo Student EH", "Demo Student AI",
		"Demo Student CD", "Demo Student DY", "Demo Student FT", "Demo Student BU", "Demo Student DP", "Demo Student FK",
		"Demo Student BL", "Demo Student DG", "Demo Student FB", "Demo Student BC", "Demo Student CX", "Demo Student ES",
		"Demo Student AT", "Demo Student CO", "Demo Student EJ", "Demo Student AK", "Demo Student CF", "Demo Student EA",
		"Demo Student AB", "Demo Student BW", "Demo Student DR", "Demo Student FM", "Demo Student BN", "Demo Student DI",
		"Demo Student FD", "Demo Student BE", "Demo Student CZ", "Demo Student EU", "Demo Student AV", "Demo Student CQ",
		"Demo Student EL", "Demo Student AM", "Demo Student CH", "Demo Student EC", "Demo Student AD", "Demo Student BY",
		"Demo Student DT", "Demo Student FO", "Demo Student BP", "Demo Student DK", "Demo Student FF", "Demo Student BG",
		"Demo Student DB", "Demo Student EW", "Demo Student AX", "Demo Student CS", "Demo Student EN", "Demo Student AO",
		"Demo Student CJ", "Demo Student EE", "Demo Student AF", "Demo Student CA", "Demo Student DV", "Demo Student FQ",
		"Demo Student BR", "Demo Student DM", "Demo Student FH", "Demo Student BI", "Demo Student DD", "Demo Student EY","Demo Student AZ",
		"Demo Student CU", "Demo Student EP", "Demo Student AQ", "Demo Student CL", "Demo Student EG", "Demo Student AH",
		"Demo Student CC", "Demo Student DX", "Demo Student FS", "Demo Student BT", "Demo Student DO", "Demo Student FJ",
		"Demo Student BK", "Demo Student DF", "Demo Student FA", "Demo Student BB", "Demo Student CW", "Demo Student ER",
		"Demo Student AS", "Demo Student CN", "Demo Student EI", "Demo Student AJ", "Demo Student CE", "Demo Student DZ"
	};
	
	// PRF Marks [-1 = Absent | -2 = Not Conducted]
	public static int[] prfArray = {
		85, 39, -1, 72, 44, 91, 60, 38, 95, 49, -1, 67, 23, 58, 88, 81, 73, 29, 62, -1, 79, 53, 94, 47, 35, 93, 15, -1, 82, 45,
		88, 23, 79, 37, -1, 68, 100, 59, 29, 92, 12, 77, 38, 66, 9, 84, 51, 32, -1, 97, 95, -1, 63, 88, 32, 76, 97, 54, -1, 23,
		90, 35, 81, 61, 44, 67, 100, 17, 85, 29, 70, 42, -1, 60, 86, 86, 57, 91, 35, -1, 76, 48, 94, 23, 69, -1, 80, 55, 88, 32,
		100, 67, 43, -1, 90, 60, 77, 25, 71, 84, 92, 68, 59, 85, 63, 76, 91, 70, 84, 63, 72, 89, 45, 81, 77, 68, 63, 88, 75, 90,
		57, 79, 92, 62, 100, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2
	};
	
	// DBMS Marks [-1 = Absent | -2 = Not Conducted]
	public static int[] dbmsArray = {
		66, 45, 93, 58, -1, 37, 88, 21, 79, 40, 76, 54, -1, 69, 92, 25, 84, 33, 60, 71, 59, -1, 98, 27, 48, 35, 91, 60, -1, 72,
		49, 26, 80, 14, 89, 67, -1, 31, 94, 53, 78, 5, 90, 24, 86, 39, -1, 61, 73, 100, 38, 91, -1, 74, 55, 82, 66, 49, 99, 13,
		80, 70, 93, 36, 59, 85, 47, 90, -1, 22, 77, 34, 63, 100, 29, 79, 62, 87, -1, 54, 46, 99, 39, 70, -1, 75, 83, 58, 92, 30,
		91, 40, 63, 95, 68, -1, 66, 21, 88, 37, 67, 91, 85, 73, 70, 63, 76, 88, 55, 64, 79, 80, 59, 92, 68, 100, 77, 83, 45, 62,
		66, 59, 78, 85, 56, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2
	};
	
	public static int[] lastStudentNumberArray = new int[batchNameArray.length];
	
	public static void main(String[] args) {
		loadLastStudentNumbers();
		homePage();
	}
	
	// Home Page
	public static void homePage() {
		while (true) {
			clearConsole();
			System.out.println("-------------------------------------------------------------------------");
			System.out.println("|                     iCET Student Management System                    |");
			System.out.println("-------------------------------------------------------------------------\n");
			
			System.out.println("[1] Student Management\n");
			System.out.println("[2] Batch Management\n");
			System.out.println("[3] Grade Management\n");
			System.out.println("[4] Report Generator\n");
			System.out.println("[5] Exit\n\n");
			
			System.out.print("Enter an option to continue > ");
			String choice = input.nextLine();
			while (choice.length() != 1) {
				System.out.print("Enter one menu number: ");
				choice = input.nextLine();
			}
			char option = choice.charAt(0);
			
			switch (option) {
				case '1':
					studentManagement();
					break;
				case '2':
					batchManagement();
					break;
				case '3':
					gradeManagement();
					break;
				case '4':
					reportGenerator();
					break;
				case '5':
					exit();
					return;
				default:
					System.out.println("Invalid option. Please choose a number from the menu.");
					System.out.print("Press Enter to continue...");
					input.nextLine();
			}
		}
	}
	
	public static void studentManagement() {
		while (true) {
			clearConsole();
			System.out.println("-------------------------------------------------------------------------");
			System.out.println("|                           Student Management                          |");
			System.out.println("-------------------------------------------------------------------------\n");
			
			System.out.println("[1] Add Student\n");
			System.out.println("[2] Update Student\n");
			System.out.println("[3] View Student Profile\n");
			System.out.println("[4] Delete Student Profile\n");
			System.out.println("[5] Exit\n\n");
			
			System.out.print("Enter an option to continue > ");
			String choice = input.nextLine();
			while (choice.length() != 1) {
				System.out.print("Enter one menu number: ");
				choice = input.nextLine();
			}
			char option = choice.charAt(0);
			
			switch (option) {
				case '1':
					addStudent();
					return;
				case '2':
					updateStudent();
					return;
				case '3':
					viewStudentProfile();
					return;
				case '4':
					deleteStudentProfile();
					return;
				case '5':
					return;
				default:
					System.out.println("Invalid option. Please choose a number from the menu.");
					System.out.print("Press Enter to continue...");
					input.nextLine();
			}
		}
	}
	
	public static void batchManagement() {
		while (true) {
			clearConsole();
			System.out.println("-------------------------------------------------------------------------");
			System.out.println("|                            Batch Management                           |");
			System.out.println("-------------------------------------------------------------------------\n");
			
			System.out.println("[1] Add Batch\n");
			System.out.println("[2] Update Batch\n");
			System.out.println("[3] View Batches\n");
			System.out.println("[4] Exit\n\n");
			
			System.out.print("Enter an option to continue > ");
			String choice = input.nextLine();
			while (choice.length() != 1) {
				System.out.print("Enter one menu number: ");
				choice = input.nextLine();
			}
			char option = choice.charAt(0);
			
			switch (option) {
				case '1':
					addBatch();
					return;
				case '2':
					updateBatch();
					return;
				case '3':
					viewBatches();
					return;
				case '4':
					return;
				default:
					System.out.println("Invalid option. Please choose a number from the menu.");
					System.out.print("Press Enter to continue...");
					input.nextLine();
			}
		}
	}
	
	public static void gradeManagement() {
		while (true) {
			clearConsole();
			System.out.println("-------------------------------------------------------------------------");
			System.out.println("|                            Grade Management                           |");
			System.out.println("-------------------------------------------------------------------------\n");
			
			System.out.println("[1] PRF Marks Update\n");
			System.out.println("[2] DBMS Marks Update\n");
			System.out.println("[3] Exit\n\n");
			
			System.out.print("Enter an option to continue > ");
			String choice = input.nextLine();
			while (choice.length() != 1) {
				System.out.print("Enter one menu number: ");
				choice = input.nextLine();
			}
			char option = choice.charAt(0);
			
			switch (option) {
				case '1':
					prfMarksUpdate();
					return;
				case '2':
					dbmsMarksUpdate();
					return;
				case '3':
					return;
				default:
					System.out.println("Invalid option. Please choose a number from the menu.");
					System.out.print("Press Enter to continue...");
					input.nextLine();
			}
		}
	}
	
	public static void reportGenerator() {
		while (true) {
			clearConsole();
			System.out.println("-------------------------------------------------------------------------");
			System.out.println("|                            Report Generator                           |");
			System.out.println("-------------------------------------------------------------------------\n");
			
			System.out.println("[1] Student Registration Report\n");
			System.out.println("[2] Batch-wise Student Report\n");
			System.out.println("[3] Industry Training Eligibility Report\n");
			System.out.println("[4] Exit\n\n");
			
			System.out.print("Enter an option to continue > ");
			String choice = input.nextLine();
			while (choice.length() != 1) {
				System.out.print("Enter one menu number: ");
				choice = input.nextLine();
			}
			char option = choice.charAt(0);
			
			switch (option) {
				case '1':
					studentRegistrationReport();
					return;
				case '2':
					batchReport();
					return;
				case '3':
					industryEligibilityReport();
					return;
				case '4':
					return;
				default:
					System.out.println("Invalid option. Please choose a number from the menu.");
					System.out.print("Press Enter to continue...");
					input.nextLine();
			}
		}
	}
	
	// 2. Student management
	public static void addStudent() {
		String answer;
		do {
			clearConsole();
			System.out.println("-------------------------------------------------------------------------");
			System.out.println("|                              Add Student                              |");
			System.out.println("-------------------------------------------------------------------------\n");
			
			System.out.print("Enter Batch Number (Students should be added): ");
			String batchText = input.nextLine();
			while (!isWholeNumber(batchText)) {
				System.out.print("Please enter one whole number: ");
				batchText = input.nextLine();
			}
			int batchNumber = Integer.parseInt(batchText);
			int batchIndex = findBatch(batchNumber);
			
			// Checking whether the index exists before using it in an array.
			if (batchIndex == -1) {
				System.out.println("\nThis batch does not exist in the system.");
			} else if (batchStatusArray[batchIndex] == ENROLLMENTCLOSED) {
				System.out.println("\n\n\tStudents cannot be added to this batch because enrollment is closed.");
			} else if (lastStudentNumberArray[batchIndex] == 999) {
				System.out.println("\nThis batch has used all three-digit student numbers.");
			} else {
				registerStudent(batchIndex);
			}
			if (batchIndex == -1 || batchStatusArray[batchIndex] == ENROLLMENTCLOSED) {
				System.out.print("\nDo you want to add student to another Batch (Y/N): ");
			} else {
				System.out.print("\nDo you want to add another student (Y/N): ");
			}
			answer = input.nextLine();
			while (!answer.equalsIgnoreCase("Y") && !answer.equalsIgnoreCase("N")) {
				System.out.print("Please enter Y or N: ");
				answer = input.nextLine();
			}
		} while (answer.equalsIgnoreCase("Y"));
	}
	
	public static void registerStudent(int batchIndex) {
		System.out.print("\nEnter Student NIC: ");
		String studentNIC = input.next();
		input.nextLine();
		int studentIndex = findNIC(studentNIC);
		
		if (studentIndex != -1) {
			System.out.println("\n\tThis student is already added to the system.");
			printProfile(studentIndex);
			return;
		}
		
		System.out.print("\nEnter Student Name: ");
		String studentName = input.nextLine();
		while (!hasName(studentName)) {
			System.out.print("Please enter a student name: ");
			studentName = input.nextLine();
		}
		System.out.print("\nEnter Lecture Mode (1-PHYSICAL 0-ONLINE): ");
		String mode = input.nextLine();
		while (mode.length() != 1 || mode.charAt(0) < '0' || mode.charAt(0) > '1') {
			System.out.print("Please enter 1 or 0: ");
			mode = input.nextLine();
		}
		char lectureMode = mode.charAt(0);
		
		String registrationNumber = generateRegistrationNo(batchIndex, lectureMode);
		addStudentData(registrationNumber, studentNIC, studentName);
		lastStudentNumberArray[batchIndex]++;
		
		System.out.println("\n\n\tStudent Registration No - " + registrationNumber);
		System.out.println("\nStudent was successfully added to the system.");
	}
	
	public static void updateStudent() {
		String answer;
		do {
			clearConsole();
			System.out.println("-------------------------------------------------------------------------");
			System.out.println("|                             Update Student                            |");
			System.out.println("-------------------------------------------------------------------------\n");
			
			System.out.print("Enter Student Registration No: ");
			String registrationNumber = input.next();
			input.nextLine();
			int studentIndex = findStudent(registrationNumber);
			if (studentIndex == -1) {
				studentNotFound();
			} else {
				printBasicDetails(studentIndex);
				System.out.println("\nWhat do you want to update ?");
				System.out.println("\t(01) Student Name");
				System.out.println("\t(02) Student NIC");
				System.out.print("\nEnter your option - ");
				String option = input.nextLine();
				while (option.length() != 1 || option.charAt(0) < '1' || option.charAt(0) > '2') {
					System.out.print("Please enter 1 or 2: ");
					option = input.nextLine();
				}
				
				if (option.charAt(0) == '1') {
					clearConsole();
					System.out.println("Student Name Update");
					System.out.println("===================\n");
					System.out.println("Registration No      : " + regNoArray[studentIndex]);
					System.out.println("Student NIC          : " + nicArray[studentIndex]);
					System.out.println("Student Current Name : " + nameArray[studentIndex]);
					System.out.print("\nEnter student name to update - ");
                    String newName = input.nextLine();
                    
                    while (!hasName(newName)) {
						System.out.print("Please enter a student name: ");
						newName = input.nextLine();
					}
					nameArray[studentIndex] = newName;
					System.out.println("\n\n\tStudent name updated successfully...");
				} else {
					updateStudentNIC(studentIndex);
				}
			}
			System.out.print("\nDo you want to update another student details (Y/N): ");
			answer = input.nextLine();
			while (!answer.equalsIgnoreCase("Y") && !answer.equalsIgnoreCase("N")) {
				System.out.print("Please enter Y or N: ");
				answer = input.nextLine();
			}
		} while (answer.equalsIgnoreCase("Y"));
	}
	
	public static void updateStudentNIC(int studentIndex) {
		clearConsole();
		System.out.println("Student NIC Update");
		System.out.println("==================\n");
		System.out.println("Registration No     : " + regNoArray[studentIndex]);
		System.out.println("Student Name        : " + nameArray[studentIndex]);
		System.out.println("Student Current NIC : " + nicArray[studentIndex]);
		System.out.print("\nEnter student NIC to update - ");
		String newNIC = input.next();
		input.nextLine();
		if (nicArray[studentIndex].equalsIgnoreCase(newNIC)) {
			System.out.println("\nThe NIC is unchanged.");
		} else if (findNIC(newNIC) != -1) {
			System.out.println("\n\tThis NIC already belongs to another student.");
		} else {
			nicArray[studentIndex] = newNIC;
			System.out.println("\n\tStudent NIC updated successfully...");
		}
	}
	
	public static void viewStudentProfile() {
		String answer;
		do {
			clearConsole();
			System.out.println("-------------------------------------------------------------------------");
			System.out.println("|                         View Student's Profile                        |");
			System.out.println("-------------------------------------------------------------------------\n");
			
			System.out.print("Enter Student Registration No: ");
			String registrationNumber = input.next();
			input.nextLine();
			int studentIndex = findStudent(registrationNumber);
			if (studentIndex == -1) {
				studentNotFound();
			} else {
				clearConsole();
				System.out.println("-------------------------------------------------------------------------");
				System.out.println("|                         View Student's Profile                        |");
				System.out.println("-------------------------------------------------------------------------\n");
				printProfile(studentIndex);
			}
			System.out.print("\nDo you want to search another student details (Y/N): ");
			answer = input.nextLine();
			while (!answer.equalsIgnoreCase("Y") && !answer.equalsIgnoreCase("N")) {
				System.out.print("Please enter Y or N: ");
				answer = input.nextLine();
			}
		} while (answer.equalsIgnoreCase("Y"));
	}
	
	public static void deleteStudentProfile() {
		String answer;
		do {
			clearConsole();
			System.out.println("-------------------------------------------------------------------------");
			System.out.println("|                         Delete Student Profile                        |");
			System.out.println("-------------------------------------------------------------------------\n");
			
			System.out.print("Enter Student Registration No: ");
			String registrationNumber = input.next();
			input.nextLine();
			int studentIndex = findStudent(registrationNumber);
			if (studentIndex == -1) {
				studentNotFound();
			} else {
				clearConsole();
				System.out.println("-------------------------------------------------------------------------");
				System.out.println("|                         Delete Student Profile                        |");
				System.out.println("-------------------------------------------------------------------------\n");
				printProfile(studentIndex);
				System.out.print("\nDo you want to delete this student profile (Y/N): ");
				String yesNo = input.nextLine();
				while (!yesNo.equalsIgnoreCase("Y") && !yesNo.equalsIgnoreCase("N")) {
					System.out.print("Please enter Y or N: ");
					yesNo = input.nextLine();
				}
				if (yesNo.equalsIgnoreCase("Y")) {
					removeStudentData(studentIndex);
					System.out.println("\n\tStudent was successfully deleted from the system.");
				} else {
					System.out.println("\nDeletion cancelled.");
				}
			}
			System.out.print("\nDo you want to delete another student profile (Y/N): ");
			answer = input.nextLine();
			while (!answer.equalsIgnoreCase("Y") && !answer.equalsIgnoreCase("N")) {
				System.out.print("Please enter Y or N: ");
				answer = input.nextLine();
			}
		} while (answer.equalsIgnoreCase("Y"));
	}
	
	// 3. Batch management
	public static void addBatch() {
		String answer;
		do {
			clearConsole();
			System.out.println("-------------------------------------------------------------------------");
			System.out.println("|                               Add Batch                               |");
			System.out.println("-------------------------------------------------------------------------\n");
			
			System.out.print("Enter Batch Number : ");
			String batchText = input.nextLine();
			while (!isWholeNumber(batchText)) {
				System.out.print("Please enter one whole number: ");
				batchText = input.nextLine();
			}
			int batchNumber = Integer.parseInt(batchText);
			if (batchNumber < 100 || batchNumber > 999) {
				System.out.println("\nThe batch number must be between 100 and 999.");
			} else if (findBatch(batchNumber) != -1) {
				System.out.println("\nBatch is already added to the system.");
			} else {
				addBatchData(batchNumber);
				System.out.println("\nBatch was successfully added to the system.");
			}
			System.out.print("\nDo you want to add another batch to the system (Y/N): ");
			answer = input.nextLine();
			while (!answer.equalsIgnoreCase("Y") && !answer.equalsIgnoreCase("N")) {
				System.out.print("Please enter Y or N: ");
				answer = input.nextLine();
			}
		} while (answer.equalsIgnoreCase("Y"));
	}
	
	public static void addBatchData(int batchNumber) {
		int oldSize = batchNameArray.length;
		int[] batchNumbers = new int[oldSize + 1];
		int[] statuses = new int[oldSize + 1];
		int[] lastNumbers = new int[oldSize + 1];
		
		for (int i = 0; i < oldSize; i++) {
			batchNumbers[i] = batchNameArray[i];
			statuses[i] = batchStatusArray[i];
			lastNumbers[i] = lastStudentNumberArray[i];
		}
		
		batchNumbers[oldSize] = batchNumber;
		statuses[oldSize] = ENROLLMENTOPEN;
		lastNumbers[oldSize] = 0;
		
		batchNameArray = batchNumbers;
		batchStatusArray = statuses;
		lastStudentNumberArray = lastNumbers;
	}
	
	public static void updateBatch() {
		String answer;
		do {
			clearConsole();
			System.out.println("-------------------------------------------------------------------------");
			System.out.println("|                              Update Batch                             |");
			System.out.println("-------------------------------------------------------------------------\n");
			
			System.out.print("Enter Batch Number : ");
			String batchText = input.nextLine();
			while (!isWholeNumber(batchText)) {
				System.out.print("Please enter one whole number: ");
				batchText = input.nextLine();
			}
			int batchNumber = Integer.parseInt(batchText);
			int batchIndex = findBatch(batchNumber);
			if (batchIndex == -1) {
				System.out.println("\nThis batch does not exist in the system.");
			} else {
				int currentStatus = batchStatusArray[batchIndex];
				int newStatus;
				if (currentStatus == ENROLLMENTOPEN) {
					newStatus = ENROLLMENTCLOSED;
				} else {
					newStatus = ENROLLMENTOPEN;
				}
				
				System.out.println("Current Status : " + statusText(currentStatus));
				System.out.print("\nDo you want to change the batch status to " + statusText(newStatus) + " (Y/N)? ");
				String yesNo = input.nextLine();
				while (!yesNo.equalsIgnoreCase("Y") && !yesNo.equalsIgnoreCase("N")) {
					System.out.print("Please enter Y or N: ");
					yesNo = input.nextLine();
				}
				if (yesNo.equalsIgnoreCase("Y")) {
					batchStatusArray[batchIndex] = newStatus;
					System.out.println("\n\tBatch Status updated successfully...");
				}
			}
			System.out.print("\nDo you want to update another batch details (Y/N): ");
			answer = input.nextLine();
			while (!answer.equalsIgnoreCase("Y") && !answer.equalsIgnoreCase("N")) {
				System.out.print("Please enter Y or N: ");
				answer = input.nextLine();
			}
		} while (answer.equalsIgnoreCase("Y"));
	}
	
	public static void viewBatches() {
		String answer;
		do {
			clearConsole();
			System.out.println("-------------------------------------------------------------------------");
			System.out.println("|                               View Batch                              |");
			System.out.println("-------------------------------------------------------------------------\n");
			
			System.out.println("------------------------------------------------------");
			System.out.printf("%-5s %-12s %-16s %s\n", "No", "Batch No", "Student Count", "Status");
			System.out.println("------------------------------------------------------");
			for (int i = 0; i < batchNameArray.length; i++) {
				int batchNumber = batchNameArray[i];
				int studentCount = countStudents(batchNumber);
				String status = statusText(batchStatusArray[i]);
				System.out.printf("%-5d %-12d %-16d %s\n", i + 1, batchNumber, studentCount, status);
				System.out.println("------------------------------------------------------");
			}
			System.out.print("\nDo you want to go to the home page (Y/N): ");
			answer = input.nextLine();
			while (!answer.equalsIgnoreCase("Y") && !answer.equalsIgnoreCase("N")) {
				System.out.print("Please enter Y or N: ");
				answer = input.nextLine();
			}
		} while (answer.equalsIgnoreCase("N"));
	}
	
	public static int countStudents(int batchNumber) {
		int count = 0;
		for (int i = 0; i < regNoArray.length; i++) {
			int studentBatch = getBatchNumber(regNoArray[i]);
			if (studentBatch == batchNumber) {
				count++;
			}
		}
		return count;
	}
	
	// 4. Grade management
	public static void prfMarksUpdate() {
		updateMarks("PRF", prfArray);
	}
	
	// DBMS Marks Update
	public static void dbmsMarksUpdate() {
		updateMarks("DBMS", dbmsArray);
	}
	
	public static void updateMarks(String module, int[] marksArray) {
		String answer;
		do {
			clearConsole();
			if (module.equalsIgnoreCase("PRF")) {
				System.out.println("-------------------------------------------------------------------------");
				System.out.println("|                            PRF Marks Update                           |");
				System.out.println("-------------------------------------------------------------------------\n");
			} else {
				System.out.println("-------------------------------------------------------------------------");
				System.out.println("|                           DBMS Marks Update                           |");
				System.out.println("-------------------------------------------------------------------------\n");
			}
			
			System.out.print("Enter Student Registration No: ");
			String registrationNumber = input.next();
			input.nextLine();
			int studentIndex = findStudent(registrationNumber);
			if (studentIndex == -1) {
				studentNotFound();
			} else {
				clearConsole();
				if (module.equalsIgnoreCase("PRF")) {
					System.out.println("-------------------------------------------------------------------------");
					System.out.println("|                            PRF Marks Update                           |");
					System.out.println("-------------------------------------------------------------------------\n");
				} else {
					System.out.println("-------------------------------------------------------------------------");
					System.out.println("|                           DBMS Marks Update                           |");
					System.out.println("-------------------------------------------------------------------------\n");
				}
				printBasicDetails(studentIndex);
				int currentMarks = marksArray[studentIndex];
				
				boolean enterMarks = true;
				if (currentMarks >= 0) {
					System.out.println("\nThis student has already completed the " + module + " module.");
					System.out.println("\t" + module + " Marks : " + currentMarks);
					System.out.print("\nDo you want to update this student's " + module + " marks (Y/N)? ");
					String yesNo = input.nextLine();
					while (!yesNo.equalsIgnoreCase("Y") && !yesNo.equalsIgnoreCase("N")) {
						System.out.print("Please enter Y or N: ");
						yesNo = input.nextLine();
					}
					enterMarks = yesNo.equalsIgnoreCase("Y");
				} else if (currentMarks == -1) {
					System.out.println("\nThis student was absent from the exam. You can update the marks if they participate in it.");
				}
				
				if (enterMarks) {
					int newMarks;
					do {
						System.out.print("\tEnter " + module + " Marks : ");
						String marksText = input.nextLine();
						while (!isWholeNumber(marksText)) {
							System.out.print("Please enter one whole number: ");
							marksText = input.nextLine();
						}
						newMarks = Integer.parseInt(marksText);
						if (newMarks < -1 || newMarks > 100) {
							System.out.println("\nInvalid marks. Enter -1 or 0 to 100.");
						}
					} while (newMarks < -1 || newMarks > 100);
					
					marksArray[studentIndex] = newMarks;
					System.out.println("\n\tStudent " + module + " Marks updated successfully...");
				}
			}
			System.out.print("\nDo you want to update another student's " + module + " marks (Y/N): ");
			answer = input.nextLine();
			while (!answer.equalsIgnoreCase("Y") && !answer.equalsIgnoreCase("N")) {
				System.out.print("Please enter Y or N: ");
				answer = input.nextLine();
			}
		} while (answer.equalsIgnoreCase("Y"));
	}
	
	// 5. Searching
	public static int findBatch(int batchNumber) {
		for (int i = 0; i < batchNameArray.length; i++) {
			if (batchNameArray[i] == batchNumber) {
				return i;
			}
		}
		return -1;
	}
	
	public static int findStudent(String regNo) {
		for (int i = 0; i < regNoArray.length; i++) {
			if (regNoArray[i].equalsIgnoreCase(regNo)) {
				return i;
			}
		}
		return -1;
	}
	
	public static int findNIC(String nic) {
		for (int i = 0; i < nicArray.length; i++) {
			if (nicArray[i].equalsIgnoreCase(nic)) {
				return i;
			}
		}
		return -1;
	}
	
	// 6. Registration numbers
	public static int getBatchNumber(String regNo) {
		String batchText = regNo.substring(4, 7);
		int batchNumber = Integer.parseInt(batchText);
		return batchNumber;
	}
	
	public static void loadLastStudentNumbers() {
		for (int i = 0; i < regNoArray.length; i++) {
			String registrationNumber = regNoArray[i];
			int batchNumber = getBatchNumber(registrationNumber);
			int batchIndex = findBatch(batchNumber);
			
			String numberText = registrationNumber.substring(7);
			int studentNumber = Integer.parseInt(numberText);
			if (studentNumber > lastStudentNumberArray[batchIndex]) {
				lastStudentNumberArray[batchIndex] = studentNumber;
			}
		}
	}
	
	public static String generateRegistrationNo(int batchIndex, char lectureMode) {
		String prefix;
		if (lectureMode == '1') {
			prefix = "PR";
		} else {
			prefix = "OR";
		}
		
		int batchNumber = batchNameArray[batchIndex];
		int nextNumber = lastStudentNumberArray[batchIndex] + 1;
		
		String numberText = String.format("%03d", nextNumber);
		String registrationNumber = prefix + "24" + batchNumber + numberText;
		return registrationNumber;
	}
	
	// 7. Resizing the five student arrays together
	public static void addStudentData(String regNo, String nic, String name) {
		int length = regNoArray.length;
		String[] tempRegNoArray = new String[length + 1];
		String[] tempNICArray = new String[length + 1];
		String[] tempNameArray = new String[length + 1];
		int[] tempPRFArray = new int[length + 1];
		int[] tempDBMSArray = new int[length + 1];
		for (int i = 0; i < length; i++) {
			tempRegNoArray[i] = regNoArray[i];
			tempNICArray[i] = nicArray[i];
			tempNameArray[i] = nameArray[i];
			tempPRFArray[i] = prfArray[i];
			tempDBMSArray[i] = dbmsArray[i];
		}
		
		tempRegNoArray[length] = regNo;
		tempNICArray[length] = nic;
		tempNameArray[length] = name;
		tempPRFArray[length] = -2;
		tempDBMSArray[length] = -2;
		regNoArray = tempRegNoArray;
		nicArray = tempNICArray;
		nameArray = tempNameArray;
		prfArray = tempPRFArray;
		dbmsArray = tempDBMSArray;
	}
	
	public static void removeStudentData(int index) {
		int length = regNoArray.length - 1;
		String[] tempRegNoArray = new String[length];
		String[] tempNICArray = new String[length];
		String[] tempNameArray = new String[length];
		int[] tempPRFArray = new int[length];
		int[] tempDBMSArray = new int[length];
		
		int newIndex = 0;
		for (int i = 0; i < regNoArray.length; i++) {
			if (i == index) {
				continue;
			}
			tempRegNoArray[newIndex] = regNoArray[i];
			tempNICArray[newIndex] = nicArray[i];
			tempNameArray[newIndex] = nameArray[i];
			tempPRFArray[newIndex] = prfArray[i];
			tempDBMSArray[newIndex] = dbmsArray[i];
			newIndex++;
		}
		regNoArray = tempRegNoArray;
		nicArray = tempNICArray;
		nameArray = tempNameArray;
		prfArray = tempPRFArray;
		dbmsArray = tempDBMSArray;
	}
	
	// 8. Convert each subject mark to GPA before averaging.
	public static double moduleGPA(int marks) {
		if (marks >= 90) {
			return 4.25;
		} else if (marks >= 80) {
			return 4.00;
		} else if (marks >= 75) {
			return 3.70;
		} else if (marks >= 70) {
			return 3.30;
		} else if (marks >= 65) {
			return 3.00;
		} else if (marks >= 60) {
			return 2.70;
		} else if (marks >= 55) {
			return 2.30;
		} else if (marks >= 50) {
			return 2.00;
		} else if (marks >= 45) {
			return 1.70;
		} else if (marks >= 40) {
			return 1.30;
		} else if (marks >= 30) {
			return 1.00;
		} else if (marks >= 20) {
			return 0.70;
		} else {
			return 0.0;
		}
	}
	
	public static double calculateGPA(int index) {
		double prfGPA = moduleGPA(prfArray[index]);
		double dbmsGPA = moduleGPA(dbmsArray[index]);
		double gpa = (prfGPA + dbmsGPA) / 2;
		return gpa;
	}
	
	// 9. Reports
	public static void studentRegistrationReport() {
		int[] order = alphabeticalOrder();
		String answer;
		do {
			clearConsole();
			System.out.println("----------------------------------------------------------------------------------------------------");
			System.out.println("|                                   Student Registration Report                                    |");
			System.out.println("----------------------------------------------------------------------------------------------------\n");
			
			printReportHeader();
			for (int i = 0; i < order.length; i++) {
				int studentIndex = order[i];
				printReportRow(i + 1, studentIndex);
			}
			showEmptyReportMessage(order.length);
			System.out.print("\nDo you want to go to the home page (Y/N): ");
			answer = input.nextLine();
			while (!answer.equalsIgnoreCase("Y") && !answer.equalsIgnoreCase("N")) {
				System.out.print("Please enter Y or N: ");
				answer = input.nextLine();
			}
		} while (answer.equalsIgnoreCase("N"));
	}
	
	public static int[] alphabeticalOrder() {
		int[] order = new int[nameArray.length];
		for (int i = 0; i < order.length; i++) {
			order[i] = i;
		}
		
		for (int end = order.length - 1; end > 0; end--) {
			for (int i = 0; i < end; i++) {
				int leftIndex = order[i];
				int rightIndex = order[i + 1];
				String leftName = nameArray[leftIndex];
				String rightName = nameArray[rightIndex];
				
				if (comesAfter(leftName, rightName)) {
					order[i] = rightIndex;
					order[i + 1] = leftIndex;
				}
			}
		}
		return order;
	}
	
	// Comparing names one letter at a time, ignoring capital letters.
	public static boolean comesAfter(String firstName, String secondName) {
		String first = firstName.toUpperCase();
		String second = secondName.toUpperCase();
		
		int i = 0;
		while (i < first.length() && i < second.length()) {
			char firstLetter = first.charAt(i);
			char secondLetter = second.charAt(i);
			
			if (firstLetter > secondLetter) {
				return true;
			}
			if (firstLetter < secondLetter) {
				return false;
			}
			i++;
		}
		
		return first.length() > second.length();
	}
	
	public static void batchReport() {
		String answer;
		do {
			clearConsole();
			System.out.println("-------------------------------------------------------------------------");
			System.out.println("|                       Batch-wise Student Report                       |");
			System.out.println("-------------------------------------------------------------------------\n");
			
			for (int i = 0; i < batchNameArray.length; i++) {
				System.out.println("[" + (i + 1) + "] " + batchNameArray[i] + " Batch\n");
			}
			int exitOption = batchNameArray.length + 1;
			System.out.println("[" + exitOption + "] Exit\n");
			
			System.out.print("Enter an option to continue > ");
			String optionText = input.nextLine();
			while (!isWholeNumber(optionText)) {
				System.out.print("Please enter one whole number: ");
				optionText = input.nextLine();
			}
			int option = Integer.parseInt(optionText);
			if (option == exitOption) {
				return;
			}
			if (option < 1 || option > batchNameArray.length) {
				System.out.print("Invalid option. Press Enter to try again.");
				input.nextLine();
				answer = "Y";
				continue;
			}
			
			int batchNumber = batchNameArray[option - 1];
			clearConsole();
			System.out.println("----------------------------------------------------------------------------------------------------");
			System.out.println("|                                     " + batchNumber + " Batch Student Report                                     |");
			System.out.println("----------------------------------------------------------------------------------------------------\n");
			
			printReportHeader();
			int count = 0;
			for (int i = 0; i < regNoArray.length; i++) {
				int studentBatch = getBatchNumber(regNoArray[i]);
				if (studentBatch == batchNumber) {
					count++;
					printReportRow(count, i);
				}
			}
			showEmptyReportMessage(count);
			
			System.out.print("\nDo you want another batch report (Y/N): ");
			answer = input.nextLine();
			while (!answer.equalsIgnoreCase("Y") && !answer.equalsIgnoreCase("N")) {
				System.out.print("Please enter Y or N: ");
				answer = input.nextLine();
			}
		} while (answer.equalsIgnoreCase("Y"));
	}
	
	public static void industryEligibilityReport() {
		String answer;
		do {
			clearConsole();
			System.out.println("----------------------------------------------------------------------------------------------------");
			System.out.println("|                               Industry Training Eligibility Report                               |");
			System.out.println("----------------------------------------------------------------------------------------------------\n");
			
			printReportHeader();
			int count = 0;
			for (int i = 0; i < regNoArray.length; i++) {
				double gpa = calculateGPA(i);
				if (gpa > 3.25 && prfArray[i] > 50 && dbmsArray[i] > 50) {
					count++;
					printReportRow(count, i);
				}
			}
			showEmptyReportMessage(count);
			System.out.print("\nDo you want to go to the home page (Y/N): ");
			answer = input.nextLine();
			while (!answer.equalsIgnoreCase("Y") && !answer.equalsIgnoreCase("N")) {
				System.out.print("Please enter Y or N: ");
				answer = input.nextLine();
			}
		} while (answer.equalsIgnoreCase("N"));
	}
	
	public static void printReportHeader() {
		System.out.println("----------------------------------------------------------------------------------------------------");
		System.out.printf("%-5s %-16s %-28s %-13s %-7s %-10s %-10s %s\n", "No", "Registration No", "Student Name", "NIC", "Batch", "PRF Marks", "DBMS Marks", "GPA");
		System.out.println("----------------------------------------------------------------------------------------------------");
	}
	
	public static void printReportRow(int rowNumber, int studentIndex) {
		String registrationNumber = regNoArray[studentIndex];
		int batchNumber = getBatchNumber(registrationNumber);
		String name = nameArray[studentIndex];
		String nic = nicArray[studentIndex];
		int prfMarks = prfArray[studentIndex];
		int dbmsMarks = dbmsArray[studentIndex];
		
		double gpa = calculateGPA(studentIndex);
		
		System.out.printf("%-5d %-16s %-28s %-13s %-7d %-10d %-10d %.2f\n", rowNumber, registrationNumber, name, nic, batchNumber, prfMarks, dbmsMarks, gpa);
	}
	
	public static void showEmptyReportMessage(int count) {
		if (count == 0) {
			System.out.println("No students match this report.");
		}
	}
	
	// 10. Display and keyboard input
	public static void printBasicDetails(int index) {
		System.out.println("\n\tRegistration No     : " + regNoArray[index]);
		System.out.println("\tStudent Name        : " + nameArray[index]);
		System.out.println("\tStudent NIC         : " + nicArray[index]);
	}
	
	public static void printProfile(int index) {
		printBasicDetails(index);
		System.out.println("\tStudent PRF Marks   : " + marksText(prfArray[index]));
		System.out.println("\tStudent DBMS Marks  : " + marksText(dbmsArray[index]));
		System.out.println("\tStudent GPA         : " + calculateGPA(index));
	}
	
	public static String marksText(int marks) {
		if (marks == -1) {
			return "Absent";
		}
		if (marks == -2) {
			return "Not conducted";
		}
		return "" + marks;
	}
	
	public static String statusText(int status) {
		if (status == ENROLLMENTOPEN) {
			return "ENROLLMENT OPEN";
		}
		return "ENROLLMENT CLOSED";
	}
	
	public static void studentNotFound() {
		System.out.println("\n\tThis student does not exist in the system.");
	}
	
	public static boolean hasName(String name) {
		for (int i = 0; i < name.length(); i++) {
			char letter = name.charAt(i);
			if (letter != ' ' && letter != '\t') {
				return true;
			}
		}
		return false;
	}
	
	public static boolean isWholeNumber(String text) {
		if (text.length() == 0 || text.length() > 9) {
			return false;
		}
		
		int start = 0;
		if (text.charAt(0) == '-') {
			if (text.length() == 1) {
				return false;
			}
			start = 1;
		}
		
		for (int i = start; i < text.length(); i++) {
			char digit = text.charAt(i);
			if (digit < '0' || digit > '9') {
				return false;
			}
		}
		return true;
	}
	
	public static void exit() {
		clearConsole();
		System.out.println("\n\t\tYou left the program...\n");
		System.exit(0);
	}
	
	public final static void clearConsole() {
		try {
			final String os = System.getProperty("os.name");
			if (os.contains("Windows")) {
				new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
			} else {
				System.out.print("\033[H\033[2J");
				System.out.flush();
			}
		} catch (final Exception e) {
			e.printStackTrace();
		}
	}
}

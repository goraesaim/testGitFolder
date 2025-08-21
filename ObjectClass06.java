package test01;
import java.util.Scanner;

class Grade {
	int sno;
	String name;
	int kor;
	int eng;
	int math;
	double avg;
	int rank = 1;
	
	public Grade() {}
	
	public Grade(int sno, String name, int kor, int eng, int math) {
		this.sno = sno;
		this.name = name;
		this.kor = kor;
		this.eng = eng;
		this.math = math;
	}
	
	public void setAvg() {
		avg = (kor + eng + math) / 3;
	}
	
	public void setRank(Grade g) {
		if(g.avg > this.avg) rank++;
	}
	
	public void display() {
		System.out.printf("%d\t%s\t%d\t%d\t%d\t%.1f\t%d%n",sno,name,kor,eng,math,avg,rank);
	}
}

public class ObjectClass06 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		
		Grade[] grade = new Grade[5];
		
		for (int i =0; i < grade.length; i++) {
			System.out.print("데이터를 입력해주세요. : ");
			String input = scanner.nextLine();
			String[] data = input.split(" ");
			
			int sno = Integer.parseInt(data[0]);
			String name = data[1];
			int kor = Integer.parseInt(data[2]);
			int eng = Integer.parseInt(data[3]);
			int math = Integer.parseInt(data[4]);
			
			grade[i] = new Grade(sno, name, kor, eng, math);
			grade[i].setAvg();
		}
		scanner.close();
		
		for (int i = 0; i < grade.length; i++) {
			for (int j = 0; j < grade.length; j++) {
				grade[i].setRank(grade[j]);
			}
		}
		
		System.out.printf("%S\t%S\t%S\t%S\t%S\t%S\t%S\t\n","sno","name","kor","eng","math","avg","rank");
		for (int i = 0; i < grade.length; i++) {
			grade[i].display();
		}
		
	}
	
}

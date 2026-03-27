package ex01;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;


class Twice{
	private int empNo;
	private String name;
	private LocalDate hireDate;
	private double salary;
	private int deptNo;

// Constructor
public Twice(String data) {
	String[] parts = data.split(",");
	this.empNo = Integer.parseInt(parts[0]);
	this.name = parts[1];
	this.hireDate=LocalDate.parse(parts[2],
			DateTimeFormatter.ofPattern("yyyyMMdd"));
	this.salary = Double.parseDouble(parts[3]);
	this.deptNo = Integer.parseInt(parts[4]);
}

//근무연수
public int getYearsOfService() {
	return(int) ChronoUnit.YEARS.between(hireDate, LocalDate.now());
}

//보너스
public double getBonus() {
	double bonus = getYearsOfService() * salary * 0.005;
	return Math.round(bonus * 100.0) / 100.0;
}

//수령액
public double getTotalPay() {
	double total = salary + getBonus();
	return Math.round(total * 100.0) / 100.0;
}

//부서명

public String getDeptName() {
	switch(deptNo) {
    case 10: return "인사";
    case 20: return "자재";
    case 30: return "총무";
    case 40: return "연구개발";
    case 50: return "생산";
    case 60: return "서비스";
    default: return "미정";
	}
}

//출력
public String getResult() {
	return String.format("%d, %s, %s, %.2f, %.2f, %.2f, %s",
			empNo,name,
			hireDate.format(DateTimeFormatter.ofPattern("yyyyMMdd")),
			salary,
			getBonus(),
			getTotalPay(),
			getDeptName()
			);
}

} // Twice class end

public class Test {

	public static void main(String[] args) {
		
        String[] inputData = {
        		"100,사나,20110101,300.0,10",      
        		"200,모모,20120301,270.0,20",      
        		"300,정연,20091003,250.0,30",      
        		"400,나연,20110105,220.0,40",      
        		"500,미나,20180401,170.0,60",      
        		"600,쯔위,20150801,200.0,50"  
        };

        for(String line : inputData) {
        	Twice emp = new Twice(line);
        	System.out.println(emp.getResult());
        }

	}

}

package day3;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class RoundingOff {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BigDecimal b=new BigDecimal("3.345");
		BigDecimal res = b.setScale(2,RoundingMode.HALF_UP);
		System.out.println(res);
		
		BigDecimal res1 = b.setScale(2,RoundingMode.HALF_EVEN);
		System.out.println(res1);
 
	}

}

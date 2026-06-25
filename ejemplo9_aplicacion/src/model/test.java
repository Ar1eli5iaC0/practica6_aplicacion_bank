package model;

import java.io.IOException;
import java.time.LocalDate;

public class test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		accauntDAO adao=new accauntDAO(new accaunt(
				12345678,100.5,1,0.0,LocalDate.now()));
		try {
			adao.writerAcaunt();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}

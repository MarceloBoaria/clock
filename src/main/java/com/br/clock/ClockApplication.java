package com.br.clock;

import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ClockApplication {

	public static void main(String[] args) {

		Clock brlclock = new BRLClock();
		brlclock.setSecond(0);
		brlclock.setMinute(0);
		brlclock.setHour(18);
		System.out.println("Relógio Brasileiro: " + brlclock.getTime());
		System.out.println("Relógio Americano: " + new USClock().updateTime(brlclock).getTime());

	}

}

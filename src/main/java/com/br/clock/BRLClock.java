package com.br.clock;

public non-sealed class BRLClock extends Clock {

    @Override
    public Clock updateTime(Clock clock) {
        this.setSecond(clock.getSecond());
        this.setMinute(clock.getMinute());
        switch (clock) {
            case USClock usClock -> this.setHour((usClock.getPeriodIndicator().equals("PM")) ?
            usClock.getHour() + 12 : usClock.getHour());
            case BRLClock brlClock -> this.setHour(brlClock.getHour());
        }
        return this;
    }
    
}

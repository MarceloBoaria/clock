package com.br.clock;

public non-sealed class USClock extends Clock {

    public String periodIndicator;

    public String getPeriodIndicator() {
        return periodIndicator;
    }

    public void setAfterMidday() {
        this.periodIndicator = "PM";
    }

    public void setBeforeMidday() {
        this.periodIndicator = "AM";
    }

    @Override
    public void setHour(int hour) {
        setBeforeMidday();
        if (hour >= 12 && hour <= 23) {
            this.hour = hour - 12;
            setAfterMidday();
        } else if (hour >= 24) {
            this.hour = 0;
        } else {
            this.hour = hour;
        }
    }

    @Override
    public Clock updateTime(Clock clock) {
        this.setSecond(clock.getSecond());
        this.setMinute(clock.getMinute());
        switch (clock) {
            case USClock usClock -> {
                this.setHour(usClock.getHour());
                this.periodIndicator = usClock.getPeriodIndicator();
            }
            case BRLClock brlClock -> this.setHour(brlClock.getHour());
        }
        return this;
    }
    
    public String getTime() {
        return String.format("%02d:%02d:%02d %s", hour, minute, second, periodIndicator);
    }

}

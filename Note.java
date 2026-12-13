
class Note implements Cloneable {

    private int pitch, startStep, duration, velocity;

    public Note(int pitch, int startStep, int duration, int velocity) {

        if (pitch < 0 || pitch > 127 ||
            startStep < 0 || startStep >= 16 ||
            duration < 1 || duration > 16 ||
            velocity < 0 || velocity > 127) {

            throw new IllegalArgumentException("Invalid musical note");
        }

        this.pitch = pitch;
        this.startStep = startStep;
        this.duration = duration;
        this.velocity = velocity;
    }

   
    public Note(int pitch, int startStep) {
        this(pitch, startStep, 1, 100);
    }

    public int getPitch() {
return pitch;
}
    public int getStartStep() {
return startStep; 
}
    public int getDuration() { 
return duration; 
}
    public int getVelocity() { 
return velocity; 
}

    
    public void setDuration(int duration) {
        if (duration < 1 || duration > 16)
            throw new IllegalArgumentException("Invalid duration");

        this.duration = duration;
    }

    @Override
    public String toString() {
        return "Note{pitch=" + pitch +
               ", position=" + startStep +
               ", duration=" + duration + "}";
    }

   
    @Override
    public Note clone() {
        return new Note(pitch, startStep, duration, velocity);
    }
}

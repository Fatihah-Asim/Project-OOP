public abstract class Instrument {

    protected String name;
    protected int program;

    public Instrument(String name, int program) {
        this.name = name;
        this.program = program;
    }

    public abstract InstrumentType getType();

    public int getProgram() {
        return program;
    }

    public String getName() {
        return name;
    }

    public final boolean isValidProgram() {
        return program >= 0 && program <= 127;
    }

    @Override
    public String toString() {
        return name;
    }
}

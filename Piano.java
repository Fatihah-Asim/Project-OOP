public class Piano extends Instrument {

    public Piano() {
        super("Piano", 0);
    }

    @Override
    public InstrumentType getType() {
        return InstrumentType.PIANO;
    }
}

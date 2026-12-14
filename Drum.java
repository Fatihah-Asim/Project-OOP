public class Drum extends Instrument {

    public Drum() {
        super("Drums", 0);
    }

    @Override
    public InstrumentType getType() {
        return InstrumentType.DRUM;
    }
}

public class Guitar extends Instrument {

    public Guitar() {
        super("Guitar", 24);
    }

    @Override
    public InstrumentType getType() {
        return InstrumentType.GUITAR;
    }
}

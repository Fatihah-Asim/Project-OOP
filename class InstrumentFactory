class InstrumentFactory {

    public static Instrument create(InstrumentType type) {

        switch (type) {

            case PIANO:
                return new Piano();

            case GUITAR:
                return new Guitar();

            case DRUM:
                return new Drum();

            default:
                throw new IllegalArgumentException("Unknown instrument");
        }
    }
}

class Track {

    private final ArrayList<Note> notes;
    private Instrument instrument;

    public Track(Instrument instrument) {

        this.instrument = instrument;
        notes = new ArrayList<>();
    }

    public void addNote(Note note) {

        notes.add(note);
    }

    
    public void addNote(int pitch, int position) {

        notes.add(new Note(pitch, position));
    }

    public void removeNote(Note note) {

        notes.remove(note);
    }

    public ArrayList<Note> getNotes() {

        return new ArrayList<>(notes);
    }

    public void setInstrument(Instrument instrument) {

        this.instrument = Objects.requireNonNull(instrument);
    }

    public Instrument getInstrument() {

        return instrument;
    }

}

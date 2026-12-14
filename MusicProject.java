class MusicProject
        implements Playable, Previewable, Savable {

    private String projectName;
    private int tempo;
    private final Track track;

    private static int projectCount = 0;

    public MusicProject(String projectName, int tempo) {

        setProjectName(projectName);
        setTempo(tempo);

        track = new Track(new Piano());

        projectCount++;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {

        if (projectName == null || projectName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Project name cannot be empty"
            );
        }

        this.projectName = projectName.trim();
    }

    public int getTempo() {
        return tempo;
    }

    public void setTempo(int tempo) {

        if (tempo < 40 || tempo > 240) {
            throw new IllegalArgumentException(
                "Tempo must be between 40 and 240"
            );
        }

        this.tempo = tempo;
    }

    public Track getTrack() {
        return track;
    }

    public static int getProjectCount() {
        return projectCount;
    }

    @Override
    public String capability() {

        return Playable.super.capability()
            + " and " + Previewable.super.capability();
    }

    @Override
    public void save(Path path) throws IOException {

        FileService.save(this, path);
    }

    @Override
    public String toString() {

        return projectName + " (" + tempo + " BPM)";
    }
}

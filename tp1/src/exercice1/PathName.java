package exercice1;
public class PathName {
	private final PathName directory;
	private final String name;
	public PathName(PathName directory,String name) {
		this.directory=directory;
		this.name=name;
	}
	public PathName getDirectory() {
		return directory;
	}
	public String getLocalName() {
		return name;
	}
	public String getPathName() {
		// Condition d'arrêt : si pas de parent, on retourne juste le nom local
        if (directory == null) {
            return name;
        }
        // Sinon, on fait l'appel récursif
        return directory.getPathName() + "/" + name;
	}
	
	public static PathName valueOf(String path) {
	    if (path == null || path.isEmpty()) return null;
	    
	    // Appel au Singleton
	    String[] parts = FileSystemTokenizer.getInstance().tokenize(path);
	    
	    if (parts[0] == null) return new PathName(null, parts[1]);
	    return new PathName(valueOf(parts[0]), parts[1]);
	}


	
}
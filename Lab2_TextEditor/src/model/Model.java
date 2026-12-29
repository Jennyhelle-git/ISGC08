package model;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Model {

	private String content;
	private String fileName;
	private boolean isSaved;

	// Constructor
	public Model() {
		content = "";
		fileName = null;
		isSaved = true;
		}

	// Create a new document
	public void newDocument() {
		content = "";
		fileName = null;
		isSaved = true;
		}
	
	// Update document content
	public void setContent(String text) {
		content = text;
		isSaved = false;
		}
    
	// Control if document is saved
	public boolean hasUnsavedChanges() {
		return !isSaved;
		}
    
	// Open and read a file
	public String openFile(String fileName) throws IOException {
	    content = Files.readString(Path.of(fileName));
	    this.fileName = fileName;
	    isSaved = true;
	    return content;
	}
	
	// Control file path
	public boolean hasFilePath() {
		return fileName != null;
		}
	
	// Save document to existing file
	public void saveFile() throws IOException {
	    Files.writeString(Path.of(fileName), content);
	    isSaved = true;
	}
	
	// Save document as a new file
	public void saveFileAs(String fileName) throws IOException {
	    Files.writeString(Path.of(fileName), content);
	    this.fileName = fileName;
	    isSaved = true;
	}

	// Discard unsaved changes
	public void discardChanges() {
		isSaved = true;
		}
	
	// Get document content
	public String getContent() {
		return content;
		}
	
	// Cut text from document
	public String cutText() {
	    String text = content;
	    content = "";
	    isSaved = false;
	    return text;
	}
	
	// Copy text from document
	public String copyText() {
	    return content;
	}
	
	// Insert text into document
	public String insertText(String text) {
	    content += text;
	    isSaved = false;
	    return content;
	}
	
}
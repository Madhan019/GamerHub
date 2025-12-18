package sboot.Image;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ImageFile {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
public String filename;
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public String getFilename() {
	return filename;
}
public void setFilename(String filename) {
	this.filename = filename;
}

}

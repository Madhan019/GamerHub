 package sboot.Image;

 import org.springframework.beans.factory.annotation.Autowired;
 import org.springframework.stereotype.Controller;
 import org.springframework.ui.Model;
 import org.springframework.web.bind.annotation.*;
 import org.springframework.web.multipart.MultipartFile;
 import java.io.IOException;
 import java.nio.file.Files;
 import java.nio.file.Path;
 import java.nio.file.Paths;
 import java.nio.file.StandardCopyOption;
 @Controller
 @RequestMapping("/images")
 public class ImageController {
 private final Path uploadDir = Paths.get("uploads");
 @Autowired
 private ImageRepository imageRepository;
 @GetMapping("")
 public String index() {
     return "redirect:/images/upload";
 }

 @GetMapping("/upload")
 public String showUploadForm(Model model) {
 model.addAttribute("image", new ImageFile());
 return "uploadForm";
 }
 @PostMapping("/upload")
 
public String uploadImage(@RequestParam("imageFile") MultipartFile file)
 throws IOException {
        if (file != null && !file.isEmpty()) {
    if (!Files.exists(uploadDir)) Files.createDirectories(uploadDir);
    String filename = System.currentTimeMillis() + "-" +
 file.getOriginalFilename();
 Path target = uploadDir.resolve(filename);
 Files.copy(file.getInputStream(), target,
 StandardCopyOption.REPLACE_EXISTING);
    ImageFile img = new ImageFile();
    img.setFilename(filename);
     imageRepository.save(img);
 }
   return "redirect:/images/gallery";
 }
 @GetMapping("/gallery")
 public String showGallery(Model model) {
 model.addAttribute("images", imageRepository.findAll());
   return "gallery";
 }
 @GetMapping("/delete/{id}")
 public String deleteImage(@PathVariable Long id) throws IOException {
 imageRepository.findById(id).ifPresent(img-> {
 try {
  Files.deleteIfExists(uploadDir.resolve(img.getFilename()));
 } catch (IOException e) {
       e.printStackTrace();
 }
 imageRepository.deleteById(id);
 });
 return "redirect:/images/gallery";
 }
 @GetMapping("/about")
 public String showAboutPage() {
	 return "about";
 }
 }
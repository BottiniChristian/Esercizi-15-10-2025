package service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
public class CloudinaryService {

    private final Cloudinary cloudinary;

    public CloudinaryService(Cloudinary cloudinary) {
        this.cloudinary = cloudinary;
    }

    /**
     * Upload a file and return the secure URL.
     */
    public String upload(MultipartFile file, String folder) throws IOException {
        if (file == null || file.isEmpty()) return null;
        Map<?, ?> options = ObjectUtils.asMap(
                "folder", folder,
                "resource_type", "auto",
                "overwrite", true
        );
        Map uploadResult = cloudinary.uploader().upload(file.getBytes(), options);
        return (String) uploadResult.get("secure_url");
    }
}


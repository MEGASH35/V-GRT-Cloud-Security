
package util;

import java.util.Map;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;

public class CloudinaryService {

    private static Cloudinary cloudinary;

    private static Cloudinary getCloudinary() {

        if (cloudinary == null) {

            String cloudName =
                    System.getenv("CLOUDINARY_CLOUD_NAME");

            String apiKey =
                    System.getenv("CLOUDINARY_API_KEY");

            String apiSecret =
                    System.getenv("CLOUDINARY_API_SECRET");

            if (cloudName == null || apiKey == null
                    || apiSecret == null) {
                throw new IllegalStateException(
                    "Cloudinary environment variables are missing"
                );
            }

            cloudinary = new Cloudinary(
                ObjectUtils.asMap(
                    "cloud_name", cloudName,
                    "api_key", apiKey,
                    "api_secret", apiSecret,
                    "secure", true
                )
            );
        }

        return cloudinary;
    }

    public static String upload(
            byte[] fileData,
            String publicId) throws Exception {

        Map<?, ?> result =
            getCloudinary().uploader().upload(
                fileData,
                ObjectUtils.asMap(
                    "resource_type", "raw",
                    "type", "authenticated",
                    "public_id", publicId,
                    "overwrite", false
                )
            );

        return (String) result.get("public_id");
    }

    public static String getDownloadUrl(
            String publicId) throws Exception {

        return getCloudinary().url()
            .resourceType("raw")
            .type("authenticated")
            .signed(true)
            .generate(publicId);
    }

    public static void delete(String publicId)
            throws Exception {

        getCloudinary().uploader().destroy(
            publicId,
            ObjectUtils.asMap(
                "resource_type", "raw",
                "type", "authenticated"
            )
        );
    }
}

package com.om.Controller;

import com.google.cloud.storage.*;
import java.io.File;
import java.net.URLEncoder;
import java.nio.file.Files;
import java.util.UUID;

public class StorageController {

    //  Correct bucket name
    private static final String BUCKET_NAME = api.BUCKET_NAME;

    public String uploadFile(File file, String uid) {
        try {
            // Initialize Firebase Storage
            Storage storage = StorageOptions.getDefaultInstance().getService();

            // Unique file path in your bucket
            String fileName = "receiverMedicalReports/" + uid + "_" + UUID.randomUUID() + "_" + file.getName();

            // Debug output
            System.out.println("🟡 Uploading file to Firebase Storage:");
            System.out.println("├─ Bucket: " + BUCKET_NAME);
            System.out.println("├─ Path: " + fileName);
            System.out.println("├─ Original file: " + file.getAbsolutePath());

            // Create the blob ID and blob info
            BlobId blobId = BlobId.of(BUCKET_NAME, fileName);
            BlobInfo blobInfo = BlobInfo.newBuilder(blobId)
                    .setContentType(Files.probeContentType(file.toPath()))
                    .build();

            // Upload the file
            storage.create(blobInfo, Files.readAllBytes(file.toPath()));

            System.out.println(" File upload success!");

            // Return the public URL
String downloadUrl = "https://firebasestorage.googleapis.com/v0/b/" + BUCKET_NAME + "/o/" + URLEncoder.encode(fileName, "UTF-8") + "?alt=media";            System.out.println("📎 File accessible at: " + downloadUrl);

            return downloadUrl;

        } catch (Exception e) {
            System.err.println(" Upload failed: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}

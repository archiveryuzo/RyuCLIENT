# RyuClient — MADE BY ARCHIVERYUZO

# Uploading from a tablet

1. Extract `RyuClient-source.zip` on your tablet.
2. In GitHub, create a repository named `RyuClient`.
3. Choose **Add file → Upload files**.
4. Select all files and folders *inside* the extracted `ryuclient` folder, including the hidden `.github` folder. If your file picker hides hidden folders, create `.github/workflows` in GitHub's web editor and add `build.yml` from this project.
5. Commit the upload to the `main` branch.
6. Open **Actions** and select **Build RyuClient**. The build starts automatically after the first push.
7. When the run finishes, download the artifact named `RyuClient-Fabric-1.21.11`.

Do not upload the ZIP itself as the repository's only file: GitHub Actions needs the project files at the repository root.

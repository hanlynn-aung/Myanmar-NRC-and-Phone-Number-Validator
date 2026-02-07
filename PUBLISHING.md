# Publishing Guide

## Option 1: Install Locally (Simplest)

If you only need to use this library on your own machine (checking it out in another project locally):

1. Open a terminal in this project directory.
2. Run:
   ```bash
   mvn clean install
   ```
3. The JAR will be installed to your local `.m2` repository. You can now use the dependency in other local projects.

## Option 2: Publish to a Private Repository (Nexus / Artifactory)

If you have a company Maven repository:

1. Add `distributionManagement` to your `pom.xml`:
   ```xml
   <distributionManagement>
       <repository>
           <id>my-repo</id>
           <url>http://your-repo-url/releases</url>
       </repository>
       <snapshotRepository>
           <id>my-repo-snapshots</id>
           <url>http://your-repo-url/snapshots</url>
       </snapshotRepository>
   </distributionManagement>
   ```
2. Configure authentication in your local `~/.m2/settings.xml` (matching the `<id>` above).
3. Run:
   ```bash
   mvn deploy
   ```

## Option 3: Publish to Maven Central

Publishing to Maven Central is a more involved process requiring a Sonatype account and GPG signing.

1.  **Create a JIRA account** at [issues.sonatype.org](https://issues.sonatype.org/).
2.  **Create a New Issue** to claim your Group ID (e.g., `com.github.yourusername`).
3.  **Generate GPG Keys**:
    ```bash
    gpg --gen-key
    gpg --keyserver keyserver.ubuntu.com --send-keys [YOUR_KEY_ID]
    ```
4.  **Update `pom.xml`**:
    - Add `maven-gpg-plugin`.
    - Add `nexus-staging-maven-plugin`.
    - Add `maven-source-plugin` and `maven-javadoc-plugin` (already added).
    - Add `<licenses>`, `<developers>`, `<scm>` sections.
5.  **Configure `settings.xml`** with your Sonatype credentials.
6.  **Deploy**:
    ```bash
    mvn clean deploy -P release
    ```

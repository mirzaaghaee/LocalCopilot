# OFFLINE-01 · Build during a network outage

Awaiting owner review. This preparatory task leaves the feature backlog open.
The owner reports local inference running. No model or domain access is needed for the build.

## Prepare now

Use a full JDK 21. From the project root run `bash offline.sh prepare` with internet access,
or extract the prepared Maven cache into the root and run `bash offline.sh check`.
Preparation downloads Maven 3.9.11, verifies its SHA-512, builds into an isolated repository,
then repeats clean install offline. Retry prepare after a connection loss.
Success ends with **OFFLINE BUILD PASSED**. Check again with external connectivity disabled.
Preserve the entire .offline directory, including hidden files, on another disk.
Do not commit it. The cache covers the pinned build and test paths only.

## IntelliJ IDEA

Open pom.xml as a Maven project. Choose JDK 21 for the project, Maven importer and runner.
Under Settings → Build Tools → Maven, set Maven home to the absolute path of
`.offline/apache-maven-3.9.11` under this checkout and override the local repository
with the absolute path of `.offline/repository`. Enable offline mode and reload all Maven projects.
Use the terminal command as the definitive check. IntelliJ may request extra plugins or sources.
Check AI Assistant is installed and AI Chat offers Add Custom Agent before disconnecting.
The future ACP agent runs as a separate stdio process. Reserve stdout for protocol messages.

## Development

- `bash offline.sh mvn test` or `bash offline.sh mvn clean package` runs offline.
- `java -jar target/localcopilot-0.1.0-SNAPSHOT.jar` starts the closed loopback scaffold.
  Requests should return 403. Stop with Ctrl+C. H2 data is disposable.
- For local model calls use JDK HttpClient, Jackson and streaming responses.
  Use the model server's tokenizer or usage fields for exact token budgets when available.
  JavaParser, Lucene, Caffeine and pgvector support code selection, search and caching.
- Build web chat and admin pages with Thymeleaf and local CSS and JavaScript.
  Render untrusted output as text or sanitize it. No frontend package manager or CDN is required.
- Spring Security supports direct accounts. For Windows SSO, match a verified domain principal
  to an admin-approved account. Never trust a submitted username as identity.
  Kerberos needs domain infrastructure and a service principal. OIDC is an alternative.
- JDBC, Flyway, PostgreSQL and Micrometer support usage records, quotas and metrics.
  PostgreSQL server, its vector extension, domain services, embedding weights, GPU runtime,
  IDE and JDK are separate installations. Keep the existing inference environment intact.
  Before enabling access, follow SECURITY.md. These features are not implemented yet.

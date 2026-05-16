# Getting Started

Switch to Graavm JDK using JAVA_HOME

Execute the following command

`call "E:\devsoftwares\Microsoft Visual Studio\18\Community\VC\Auxiliary\Build\vcvars64" x64`

`mvnw clean native:compile -Pnative`

It will take some time to create the exe file.

Go to target directory, you will find the exe.

Simply run the exe file in command prompt.

Swagger Link: http://localhost:8080/swagger-ui/index.html


GraalVM download link: https://www.graalvm.org/downloads/#

Prerequisites for Native Image on Windows
=========================================
The following minimum versions are required for Native Image compilation:

Visual Studio: 2022 version 17.6.0 or later
MSVC: Version 14.0 or later
Windows SDK: Windows 11 SDK (or compatible later version)

Install Visual Studio Build Tools and Windows SDK 
Download the Visual Studio Build Tools 2022 or later (C development environment) from visualstudio.microsoft.com.

Start the installation by opening the file you downloaded, and then click Continue:

Select the Desktop development with C++ checkbox in the main window. On the right side under Installation Details, make sure that the two requirements, Windows 11 SDK and MSVC (…) C++ x64/x86 build tools, are selected. Continue by clicking Install.

Checking Existing Visual Studio Installations
=========================
To check the native-image version, run: mvnw native:compile



To build a project using the Native Build Tools Gradle plugin, run:

gradlew.bat nativeCompile

References

https://github.com/oracle/graal/blob/master/docs/getting-started/windows.md

https://www.graalvm.org/latest/getting-started/windows/


Distroless Containers
=====================
Distroless containers are minimal Docker container images that contain:

only your application
only the runtime dependencies required to execute it

and nothing else.

They do NOT include:

shell (bash, sh)
package managers (apt, yum)
debugging tools
compilers
unnecessary Linux utilities

Why “Distroless”?

The term comes from:

Distribution-less

meaning:

No full Linux distribution included

Google popularized Distroless images.

Normal Container vs Distroless
Traditional Container

Example:

FROM ubuntu:22.04

Contains:

Linux OS packages
shell
apt
curl
many libraries
utilities

Image size becomes large.

Distroless Container

Example:

FROM gcr.io/distroless/java21

Contains only:

Java runtime
essential libraries
your app

Nothing else.

Much smaller and more secure.

Benefits
1. Smaller Image Size

Traditional JVM image:

400–800 MB

Distroless:

50–150 MB

Native executable + distroless:

20–60 MB

Faster Deployment

Smaller images:

pull faster
start faster
scale faster in Kubernetes

Perfect Match with GraalVM Native Images

This is where Distroless becomes extremely powerful.

Your native executable already contains:

JVM internals
compiled machine code
dependencies

So container needs almost nothing.

Example:

FROM gcr.io/distroless/base

COPY springboot-graalvm-aot3.exe app

ENTRYPOINT ["./app"]

Very tiny production container.

Distroless for Spring Boot JVM

If NOT using native executable:

FROM gcr.io/distroless/java21

COPY target/app.jar app.jar

ENTRYPOINT ["java","-jar","app.jar"]
Distroless for Native Executable

Best option:

FROM gcr.io/distroless/base

COPY target/native/nativeCompile/app.exe app

ENTRYPOINT ["./app"]

Important Limitation

Distroless containers are harder to debug because they lack:

shell
ping
curl
ps
top

You cannot do:

docker exec -it container bash

because bash does not exist.Important Limitation

Distroless containers are harder to debug because they lack:

shell
ping
curl
ps
top

You cannot do:

docker exec -it container bash

because bash does not exist.

Real Production Trend

Modern cloud-native systems increasingly use:

Spring Boot Native
GraalVM
Distroless containers
Kubernetes

because this combination gives:

ultra-fast startup
low RAM usage
high density deployments
reduced cloud cost
better security posture

How to create Distroless containers with springboot and run in windows?
=========================
From ChatGPT

You can create and run a Distroless container for a Spring Boot application on Windows using Docker Desktop.

There are two approaches:

JVM-based Spring Boot container
GraalVM Native executable container (best option)

Since you already have GraalVM native executable working, the native approach is ideal.

Recommended Architecture
Spring Boot App
    ↓
GraalVM Native EXE
    ↓
Distroless Docker Image
    ↓
Ultra-small Secure Container
Step 1 — Install Docker Desktop

Install:

Docker Desktop for Windows

After installation verify:

docker --version

and:

docker ps
Step 2 — Build Native Executable

Inside your Spring Boot project:

mvnw.cmd clean native:compile -Pnative

Generated executable usually appears here:

target/native/nativeCompile/

Example:

springboot-graalvm-aot3.exe
IMPORTANT WINDOWS NOTE

Linux containers cannot run Windows .exe.

Docker Desktop normally uses Linux containers.

So for Docker containers you must generate a Linux native executable, not Windows .exe.

Step 3 — Generate Linux Native Binary

Use Docker-based native build.

Run:

mvnw.cmd -Pnative spring-boot:build-image

This creates a Linux-native executable inside the container build process.

OR Better: Direct Native Container Build

Add this to pom.xml inside spring-boot-maven-plugin:

<plugin>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-maven-plugin</artifactId>

    <configuration>
        <image>
            <builder>paketobuildpacks/builder-jammy-tiny</builder>
        </image>
    </configuration>
</plugin>

Then run:

mvnw.cmd spring-boot:build-image -Pnative

This automatically creates:

Linux native executable
Distroless-style tiny image
OCI container image

without writing Dockerfile manually.

Step 4 — Verify Docker Image

Run:

docker images

You should see something like:

docker.io/library/springboot-graalvm-aot3
Step 5 — Run Container

Run:

docker run -p 8080:8080 springboot-graalvm-aot3

Then access:

http://localhost:8080
Manual Distroless Dockerfile (Advanced)

If you want a fully manual Distroless container:

Dockerfile
FROM gcr.io/distroless/base

COPY app app

EXPOSE 8080

ENTRYPOINT ["./app"]
But You Need Linux Native Binary

Build Linux binary using containerized GraalVM:

mvnw.cmd native:compile -Pnative -DskipTests

inside Linux environment or WSL.

Easier Option on Windows

Use WSL2.

Install:

Windows Subsystem for Linux

Docker Desktop integrates automatically.

Then native Linux builds become straightforward.

How Distroless Actually Works

Distroless image contains:

✔ Your application
✔ Minimal runtime libs
❌ No bash
❌ No apt
❌ No curl
❌ No package manager

So container becomes:

secure
tiny
fast
Check Image Size

Run:

docker images

Typical sizes:

Type	Size
JVM Ubuntu	500MB+
JVM Alpine	200MB
Native Distroless	40MB or less
Production Recommendation

Best modern stack:

Spring Boot 3.x
GraalVM Native
Distroless containers
Docker
Kubernetes

This gives:

near-instant startup
low memory usage
smaller cloud cost
stronger security



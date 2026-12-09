# Releasing Cloud

## Prepared coordinates

Release `2.0.2` includes the Minecraft 26.4 fixes from upstream PR #175.
The Maven group is exactly **`io.github.makeacake-studios`**, including its case.
Artifact IDs remain `cloud-*`; Java packages and the official Incendo Core
dependency do not change.

This checkout prepares a release; it does not establish that artifacts are
available on Maven Central.

The existing `v2.0.2` tag remains immutable and points to the old coordinates
rejected by Central for their uppercase namespace. The corrected bundle uses
the new `v2.0.2-central.1` tag; the artifact version remains `2.0.2` because no
release was successfully published.

## Prerequisites requiring the maintainer

1. Sign in to [Central Portal](https://central.sonatype.com/) and verify that the
   account has publishing access to the exact namespace
   `io.github.makeacake-studios`, which the maintainer reports as verified.
   This report has not been independently checked here. GitHub organization
   ownership alone is not evidence of Portal namespace verification.
2. Select or create a dedicated production OpenPGP signing key under the
   maintainer's control, with secure offline backup and a passphrase. Record its
   full fingerprint. Publish **only the public key** to a keyserver supported
   by [Central's signing requirements](https://central.sonatype.org/publish/requirements/gpg/).
   Never commit private keys, passwords, or Portal tokens, or paste them in chat.
3. Configure the GitHub environment `central-release`, restrict it to release
   tags, and require a maintainer approval. Add environment secrets
   `PUBLISHING_SIGNING_KEY` (ASCII-armored private key) and
   `PUBLISHING_SIGNING_PASSWORD` (passphrase). The workflow does not create or
   configure this environment.
4. Review the changelog and commit, then approve pushing the commit and the
   new `v2.0.2-central.1` tag on that commit. Do not move or replace `v2.0.2`.
   Neither creating tags, pushing, nor changing GitHub settings is performed by
   preparing these files.

Namespace documentation: <https://central.sonatype.org/register/namespace/>.

## Signed bundle, without uploading to Central

The manually dispatched **Prepare signed release bundle** workflow checks out the selected
tag, checks its version and namespace, builds the project, signs publications,
and uploads the resulting ZIP as a GitHub Actions artifact. It does **not**
publish to Maven Central or create a GitHub Release.

After the reviewed workflow and release tag have been pushed with approval:

1. Open Actions → Prepare signed release bundle → Run workflow.
2. Set `release_tag` to `v2.0.2-central.1` for the corrected bundle. The workflow
   accepts only `v<version>` or `v<version>-central.1`, and also requires the
   exact configured version and lowercase group, a tag pointing to HEAD, and a
   clean checkout. The old `v2.0.2` tag is not the corrected release source.
3. Approve the `central-release` environment only after checking the commit.
4. Download the signed bundle from the run and review it before publication.

For a local, clean, tagged checkout with a production key, set these environment
variables securely without logging their values:

- `ORG_GRADLE_PROJECT_signingKey`: ASCII-armored private key.
- `ORG_GRADLE_PROJECT_signingPassword`: its passphrase.

Then run:

```shell
./gradlew clean build makeReleaseCentralPortalBundle --no-daemon
```

The offline output is `build/centralPortalPublishing/bundles/release.zip`.
The inherited release checks require a clean, tagged checkout. Do **not** use
`gradle/local-publish.init.gradle` for a release: it intentionally disables those
checks and permits unsigned development artifacts.

Before upload, verify the ZIP's exact `io/github/makeacake-studios/` path,
version, all 11 publications, BOM constraints, original MIT metadata, and the
`.asc` signatures of POMs, modules, and artifacts using the selected production
public key. Check that the key fingerprint is the intended production identity,
not a temporary verification key.

## Publishing is a separate, irreversible decision

The inherited `publishReleaseCentralPortalBundle` task performs an HTTP upload
and uses **AUTOMATIC** publishing: it can make the version public after Portal
validation. It is not a dry run or a validation-only command. Generic `publish`
tasks can also trigger upload. The preparation workflow deliberately invokes
neither.

Actual Central publication requires explicit approval after namespace and signing
key verification. If using the inherited upload task, its credentials are
`ORG_GRADLE_PROJECT_sonatypeUsername` and
`ORG_GRADLE_PROJECT_sonatypePassword`, supplied from a Central Portal user token,
not a GitHub token. Do not put these credentials in the bundle-preparation
workflow.

Only after explicit approval and successful Central publication should a GitHub
Release be created and the changelog's “prepared, not published” status updated.
Confirm Central availability and test a separate consumer against the remote
artifacts, not the local Gradle projects, before announcing availability.

## Local signature verification is not a production release

A temporary key can validate the build's signing mechanism offline. Such a key
must never be submitted to a public keyserver or used to release artifacts.
Delete its private material after testing; keep test bundles away from the
normal release output location. A successful local signature test does not
prove namespace ownership, production-key availability, or Portal acceptance.

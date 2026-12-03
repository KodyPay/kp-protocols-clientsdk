# kp-protocols-clientsdk

gRPC protocols for client-sdk.

## Release Process

1. Merge a Pull Request to `main`. Release Drafter (`release.yaml`) publishes the
   next release (`vX.Y.Z`), unless every PR since the last one has the
   `skip-release` label.
2. `release.yaml` then sends a `proto-release` event with the tag to every SDK
   repository. Each one runs its own `release` workflow: it calls
   [`sdk-generate.yaml`](.github/workflows/sdk-generate.yaml) from here with its
   language, which generates only that language with [Buf](https://buf.build)
   (`buf.gen.<language>.yaml`) at that tag, then builds, publishes its package
   and creates its own release.
3. To (re)release one SDK, run its `release` workflow by hand with the tag.

Generate locally: `buf generate --template buf.gen.<language>.yaml` (writes
`gen/<language>/`; `language`: java, kotlin, python, python36, dotnet, php).

### Testing Release
Publish a pre-release tag (e.g. `v1.0.0-alpha.1`), or run an SDK repository's
`release` workflow by hand with one: the SDKs are published as pre-releases.

## Active SDK Repositories
Below is the list of active SDK repositories for different languages, most are public:
- **Java**: [kp-clientsdk-java](https://github.com/KodyPay/kody-clientsdk-java)
- **PHP**: [kody-clientsdk-php](https://github.com/KodyPay/kody-clientsdk-php)
- **Dotnet**: [kp-clientsdk-dotnet](https://github.com/KodyPay/kody-clientsdk-dotnet)
- **Python**: [kody-clientsdk-python](https://github.com/KodyPay/kody-clientsdk-python)
- **Kotlin**: [kp-clientsdk-kotlin](https://github.com/KodyPay/kody-clientsdk-kotlin)
- **JS** (`.proto` files): [kody-clientsdk-js](https://github.com/KodyPay/kody-clientsdk-js)


**Note**: The SDK from [kody-clientsdk-java6](http://github.com/KodyPay/kody-clientsdk-java6) does not follow the same approach. It is fully manual and requires code changes to use the latest protocol.

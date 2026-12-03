# kp-protocols-clientsdk

gRPC protocols for client-sdk.

## Release Process

1. Merge a Pull Request to `main`. Release Drafter (`release.yaml`) publishes the
   next release (`vX.Y.Z`), unless every PR since the last one has the
   `skip-release` label.
2. The published release runs `sdk.yaml`, which generates every SDK with
   [Buf](https://buf.build) (`buf.gen.yaml`, `buf.gen.python36.yaml`) and
   publishes them with the release version:

| SDK | Package | Registry |
|---|---|---|
| Java | `com.kodypay.grpc:kody-clientsdk-java` | Maven Central |
| Kotlin | `com.kodypay.api.grpc:kody-clientsdk-kotlin` | GitHub Packages |
| .NET | `kody-dotnet8-client` | NuGet |
| Python 3.12+ | `kody-clientsdk-python` | PyPI |
| Python 3.6 | `kody_clientsdk_python-X.Y.Z.tar.gz` | this repository's release assets |
| PHP 7 / 8 | `kody-php7-grpc-package.zip`, `kody-php8-grpc-package.zip` | this repository's release assets |
| JS (`.proto` files) | `@kodypay/kody-clientsdk-js` | GitHub Packages |

Every pull request touching the protos or `sdk/` builds and packages all SDKs
without publishing. To rebuild a tag, run `sdk.yaml` by hand with the tag (and
`publish` to push it again).

Generate locally: `buf generate` (writes `gen/<language>/`).

### Testing Release
Publish a pre-release tag (e.g. `v1.0.0-alpha.1`): the SDKs are published as
pre-releases (npm dist-tag `next`).

## Active SDK Repositories
SDK repositories (documentation and samples; the packages are built here):
- **Java**: [kp-clientsdk-java](https://github.com/KodyPay/kody-clientsdk-java)
- **PHP**: [kody-clientsdk-php](https://github.com/KodyPay/kody-clientsdk-php)
- **Dotnet**: [kp-clientsdk-dotnet](https://github.com/KodyPay/kody-clientsdk-dotnet)
- **Python**: [kody-clientsdk-python](https://github.com/KodyPay/kody-clientsdk-python)
- **Kotlin**: [kp-clientsdk-kotlin](https://github.com/KodyPay/kody-clientsdk-kotlin)


**Note**: The SDK from [kody-clientsdk-java6](http://github.com/KodyPay/kody-clientsdk-java6) does not follow the same approach. It is fully manual and requires code changes to use the latest protocol.

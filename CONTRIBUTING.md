# Contributing to meta-ateccgen2

Contributions to meta-ateccgen2 are welcome. This document explains how to get started and what we expect from contributions.

## About This Layer

meta-ateccgen2 is a Yocto/OpenEmbedded layer that provides support for the NI ATE Core Configurations Gen 2 distribution. The distribution supplies an operating system that runs on NI ATE Core Configurations Gen 2 targets (Toradex Apalis iMX8) and provides the flexibility and customization benefits of a Linux system.

To learn about NI ATE Core Configurations, visit [NI ATE Core Configurations].

## Getting Started

This layer is not built on its own. It is checked out together with its dependent layers (openembedded-core, Toradex, Mender community layers, and so on) using the [ateccgen2-manifest] repository. Follow the instructions in that repository to set up a workspace and build the layer.

After the workspace is set up, `buildconf/export` initializes the build environment. On first use, it copies the sample configuration from `buildconf/` into the build directory:

```sh
. layers/meta-ateccgen2/buildconf/export
bitbake ateccgen2-minimal-image
```

The layer is compatible with the Yocto Project **kirkstone** release (see `conf/layer.conf`).

## Repository Layout

| Path | Contents |
| ---- | -------- |
| `buildconf/` | Sample `local.conf`/`bblayers.conf` and the `export` environment setup script |
| `conf/` | Layer and machine configuration |
| `recipes-core/` | Core system recipes and `.bbappend` files (systemd, udev, Mender client, hostname, and so on) |
| `recipes-daemons/` | Daemon configuration (for example, vsftpd) |
| `recipes-images/` | Image recipes and package groups |
| `recipes-kernel/` | Kernel configuration, patches, and device trees/overlays |
| `recipes-mender/` | Mender state scripts |
| `recipes-ni/` | NI proprietary recipes |

## Making Changes

1. Fork the repository (or create a branch if you have write access).
2. Make your changes, following the existing conventions:
   - Prefer `.bbappend` files over copying upstream recipes.
   - Place supporting files in a `files/` directory next to the recipe.
   - Use LF line endings for scripts and configuration files.
   - Keep the layer compatible with `LAYERSERIES_COMPAT` in `conf/layer.conf`.
3. Build the affected image (for example, `bitbake ateccgen2-minimal-image`) and, where possible, verify the change on target hardware.
4. Write clear commit messages with a short imperative summary line (for example, `Add device tree overlay for multirack-1rack`).
5. Open a pull request against `main` that describes the change and how you tested it.

## Code Review

All pull requests are reviewed by the code owners listed in [CODEOWNERS](CODEOWNERS). Merging to `main` triggers the CI pipeline (`stub.yml`), which kicks off the downstream image build.

## Reporting Security Issues

Do not report security vulnerabilities through public GitHub issues. See [SECURITY.md](SECURITY.md) for instructions.

## License

By contributing, you agree that your contributions are licensed under the [MIT License](LICENSE).

## Contact

Email [licensing@ni.com].

[NI ATE Core Configurations]: https://www.ni.com/en-us/shop/electronic-test-instrumentation/what-is-ate-core-configurations.html
[ateccgen2-manifest]: https://www.github.com/ni/ateccgen2-manifest
[licensing@ni.com]: mailto:licensing@ni.com

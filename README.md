# meta-ateccgen2

This layer provides support for the NI ATE Core Configurations Gen 2 distribution. The NI ATE Core Configurations Gen 2 distribution supplies a operating system that runs on NI ATE Core Configurations Gen 2 targets, and provides the flexibility and customization benefits of a Linux system.

About NI ATE Core Configurations
------------------------
To learn about NI ATE Core Configurations, visit [NI ATE Core Configurations].

Building the Layer
-----------

To build the meta-ateccgen2 layer, follow the instructions available on [Github].

### Optional RCU NI TLS runtime packages

An authenticated AArch64 image build can add the NI TLS runtime packages
without changing the RCU service's TLS configuration. Set these variables in
the private build configuration:

| Variables | Value |
| --- | --- |
| `RCU_NITLSCONFIG_VERSION`, `RCU_NITLSCONFIG_URI`, `RCU_NITLSCONFIG_SHA256` | Exact NI export version, HTTPS URL to the release AArch64 `libnitlsconfig.so` binary (not the entire export), and SHA-256 of that binary. |
| `RCU_OPENSSL_NI_VERSION`, `RCU_OPENSSL_NI_URI`, `RCU_OPENSSL_NI_SHA256` | Exact compatible NI export version, HTTPS URL to the release AArch64 `libcrypto-ni.so.3` binary, and SHA-256 of that binary. |

Then enable the package dependency:

```bitbake
PACKAGECONFIG:append:pn-rcu-service = " ni-tls-libs"
```

Configure download credentials outside the layer. Do not commit credentials
or private download endpoints here.

Contact
----
Email [licensing@ni.com]

[NI ATE Core Configurations]:https://www.ni.com/en-us/shop/electronic-test-instrumentation/what-is-ate-core-configurations.html
[Github]:https://www.github.com/ni/ateccgen2-manifest
[licensing@ni.com]:mailto:licensing@ni.com

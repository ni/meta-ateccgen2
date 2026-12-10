SUMMARY = "NI TLS configuration runtime"
LICENSE = "CLOSED"

RCU_NITLSCONFIG_VERSION ?= ""
RCU_NITLSCONFIG_URI ?= ""
RCU_NITLSCONFIG_SHA256 ?= ""
PV = "${RCU_NITLSCONFIG_VERSION}"

COMPATIBLE_MACHINE = "^apalis-imx8$"
COMPATIBLE_HOST = "aarch64.*-linux"

python () {
    import re

    version = d.getVar("RCU_NITLSCONFIG_VERSION")
    if not (version and d.getVar("RCU_NITLSCONFIG_URI") and d.getVar("RCU_NITLSCONFIG_SHA256")):
        raise bb.parse.SkipRecipe("Requires a pinned NI TLS config library URI, version, and SHA-256")

    base = re.fullmatch(r"(\d+\.\d+\.\d+)[dabfr]\d+", version)
    if not base:
        bb.fatal("RCU_NITLSCONFIG_VERSION must be an exact NI export version")
    d.setVar("NITLSCONFIG_LIB", "libnitlsconfig.so." + base.group(1))
}

SRC_URI = "${RCU_NITLSCONFIG_URI};downloadfilename=${BP}.so;subdir=ni-export"
SRC_URI[sha256sum] = "${RCU_NITLSCONFIG_SHA256}"
S = "${WORKDIR}/ni-export"

# Stage the SONAME provider for Yocto's automatic shared-library dependency detection.
DEPENDS += "openssl-ni"

do_configure[noexec] = "1"
do_compile[noexec] = "1"

do_install() {
    install -d ${D}${libdir}
    install -m 0755 ${S}/${BP}.so ${D}${libdir}/${NITLSCONFIG_LIB}
    ln -s ${NITLSCONFIG_LIB} ${D}${libdir}/libnitlsconfig.so.1
}

# The input release library is already stripped.
INSANE_SKIP:${PN} += "already-stripped"

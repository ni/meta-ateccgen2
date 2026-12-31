SUMMARY = "NI OpenSSL crypto runtime"
LICENSE = "CLOSED"

RCU_OPENSSL_NI_VERSION ?= ""
RCU_OPENSSL_NI_URI ?= ""
RCU_OPENSSL_NI_SHA256 ?= ""
PV = "${RCU_OPENSSL_NI_VERSION}"

COMPATIBLE_MACHINE = "^apalis-imx8$"
COMPATIBLE_HOST = "aarch64.*-linux"

python () {
    if not (d.getVar("RCU_OPENSSL_NI_VERSION") and
            d.getVar("RCU_OPENSSL_NI_URI") and d.getVar("RCU_OPENSSL_NI_SHA256")):
        raise bb.parse.SkipRecipe("Requires a pinned NI crypto library URI, version, and SHA-256")
}

SRC_URI = "${RCU_OPENSSL_NI_URI};downloadfilename=${BP}.so;subdir=ni-export"
SRC_URI[sha256sum] = "${RCU_OPENSSL_NI_SHA256}"
S = "${WORKDIR}/ni-export"

do_configure[noexec] = "1"
do_compile[noexec] = "1"

do_install() {
    install -d ${D}${libdir}
    install -m 0755 ${S}/${BP}.so ${D}${libdir}/libcrypto-ni.so.3
}

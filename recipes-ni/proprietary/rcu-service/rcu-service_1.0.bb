SUMMARY = "RCU Service"
DESCRIPTION = "Recipe to install RCU Service into RCU image"

require rcu-service-src.inc
require rcu-service-cpp.inc

RDEPENDS:${PN} += "nitlsconfiglib"
SRC_URI += " \
    file://ni-ate-core.conf.yml \
    file://ni-ate-core.unmanaged.conf.yml \
    file://ni-ate-core.caps.yml \
    file://rcu-prepare-ni-tls \
    file://10-prepare-ni-tls.conf \
"

inherit systemd
SYSTEMD_AUTO_ENABLE = "enable"
SYSTEMD_SERVICE:${PN} = "rcu-service.service"

do_install() {
         install -d ${D}${bindir}
         install -m 0755 rcu-service ${D}${bindir}
         install -d ${D}${systemd_system_unitdir}/rcu-service.service.d
         install -m 0644 ${S}/rcu-service.service ${D}${systemd_system_unitdir}/
         install -m 0644 ${WORKDIR}/10-prepare-ni-tls.conf ${D}${systemd_system_unitdir}/rcu-service.service.d/
         install -d ${D}/${sysconfdir}/ssl/certs
         install -m 0644 ${S}/certs/ni_ate_core_cert.pem ${D}/${sysconfdir}/ssl/certs
         install -d ${D}${sysconfdir}/nitlsconfig ${D}${datadir}/rcu-service ${D}${sbindir}
         install -m 0644 ${WORKDIR}/ni-ate-core.conf.yml ${D}${datadir}/rcu-service/
         install -m 0644 ${WORKDIR}/ni-ate-core.unmanaged.conf.yml ${D}${datadir}/rcu-service/
         install -m 0644 ${WORKDIR}/ni-ate-core.caps.yml ${D}${datadir}/rcu-service/
         install -m 0755 ${WORKDIR}/rcu-prepare-ni-tls ${D}${sbindir}/
         # Keep NI TLS Config's atomic YAML replacements on the persistent mount.
         ln -s /data/rcu-service/config ${D}${sysconfdir}/nitlsconfig/server.d
}

FILES:${PN} += "${datadir}/rcu-service/ ${systemd_system_unitdir}/rcu-service.service.d/"

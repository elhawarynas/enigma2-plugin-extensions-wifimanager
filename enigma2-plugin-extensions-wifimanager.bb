SUMMARY = "Lululla"
MAINTAINER = "Lululla"
SECTION = "base"
PRIORITY = "required"
LICENSE = "proprietary"

require conf/license/license-gplv2.inc

inherit gitpkgv
inherit gitpkgv allarch python3-compileall

SRCREV = "${AUTOREV}"
PV = "1.0+git${SRCPV}"
PKGV = "1.0+git${GITPKGV}"
VER ="1.0"
PR = "r0"

SRC_URI = "git://github.com/elhawarynas/enigma2-plugin-extensions-wifimanager.git;protocol=https;branch=main"

S = "${WORKDIR}/git"

FILES_${PN} = "/usr/*"

do_install() {
    install -d ${D}${sysconfdir}/enigma2/WiFiManager
    install -d ${D}${libdir}/enigma2/python/Plugins/Extensions/WiFiManager
    cp -af --no-preserve=ownership ${S}/usr* /screen/* ${D}/ 
}

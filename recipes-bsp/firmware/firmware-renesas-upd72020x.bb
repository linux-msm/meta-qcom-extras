# Specify location of the Renesas uPD720201/uPD720202 firmware ZIP file
# (USB3-201-202-FW-*.zip) by adding RENESAS_USB_FW_URI = "..." to local.conf.
# Use "file://" if the file is provided locally.

DESCRIPTION = "Firmware for Renesas uPD720201/uPD720202 USB 3.0 xHCI controllers"

LICENSE = "LicenseRef-Renesas-EULA"
LIC_FILES_CHKSUM = "file://Renesas_EULA.txt;md5=d5c93dee37dfcb34e3692eee070ef770"
NO_GENERIC_LICENSE[Renesas-EULA] = "Renesas_EULA.txt"

RENESAS_USB_FW_URI ??= ""

# Possible values are "xz" and "zst".
FIRMWARE_COMPRESSION ?= ""

# The txt file was generated from the PDF. Provide the original.
SRC_URI = " \
    file://Renesas_EULA.txt \
    file://Renesas_EULA.pdf \
    ${@'${RENESAS_USB_FW_URI};subdir=renesas-fw' if d.getVar('RENESAS_USB_FW_URI') else ''} \
"

S = "${UNPACKDIR}"

inherit allarch

do_configure[noexec] = "1"
do_compile[noexec] = "1"

do_install() {
    if [ -z "${RENESAS_USB_FW_URI}" ] ; then
        bbwarn "${PN}: not packaging Renesas USB firmware. Please provide RENESAS_USB_FW_URI"
        return
    fi

    fw=$(find ${UNPACKDIR}/renesas-fw -name 'K20*.mem')
    if [ $(echo "$fw" | grep -c .) -ne 1 ] ; then
        bbfatal "${PN}: expected exactly one K20*.mem file in ${RENESAS_USB_FW_URI}, found: $fw"
    fi

    install -Dm 0644 "$fw" ${D}${nonarch_base_libdir}/firmware/renesas_usb_fw.mem
    case "${FIRMWARE_COMPRESSION}" in
        zst | zstd)
            zstd --compress --rm ${D}${nonarch_base_libdir}/firmware/renesas_usb_fw.mem
            ;;
        xz)
            xz --compress --check=crc32 ${D}${nonarch_base_libdir}/firmware/renesas_usb_fw.mem
            ;;
    esac

    install -d ${D}${datadir}/${BPN}
    install -m 0644 ${UNPACKDIR}/Renesas_EULA.txt ${D}${datadir}/${BPN}
    install -m 0644 ${UNPACKDIR}/Renesas_EULA.pdf ${D}${datadir}/${BPN}
    find ${UNPACKDIR}/renesas-fw -name 'ReleaseNote*.txt' -exec install -m 0644 {} ${D}${datadir}/${BPN} \;
}

PACKAGES = "${PN}-license ${PN}"

FILES:${PN}-license = "${datadir}/${BPN}"
FILES:${PN} = "${nonarch_base_libdir}/firmware/renesas_usb_fw.mem*"
RDEPENDS:${PN} = "${PN}-license"

# Specify location of the corresponding NON-HLOS.bin file by adding
# NHLOS_URI:pn-firmware-qcom-dragonboard-apq8074 = "..."  to local.conf. Use
# "file://" if the file is provided locally.

DESCRIPTION = "QCOM Firmware for Dragonboard APQ8074 board"

require recipes-bsp/common/qualcomm-proprietary.inc

# dragonboard8074 firmware is unsigned, so install into generic location
FW_QCOM_NAME = "apq8074"

FW_QCOM_LIST = "adsp.mbn mba.mbn modem.mbn wcnss.mbn"

require recipes-bsp/firmware/firmware-qcom.inc
require recipes-bsp/firmware/firmware-qcom-nhlos.inc

SPLIT_FIRMWARE_PACKAGES = " \
    linux-firmware-qcom-${FW_QCOM_NAME}-audio \
    linux-firmware-qcom-${FW_QCOM_NAME}-modem \
    linux-firmware-qcom-${FW_QCOM_NAME}-wifi \
    linux-firmware-qcom-venus-1.4 \
"

do_install:prepend() {
    if [ -r "${S}/proprietary/venus.mbn" ] ; then
        install -d ${D}${FW_QCOM_BASE_PATH}/venus-1.4
        install -m 0644 ${S}/proprietary/venus.mbn ${D}${FW_QCOM_BASE_PATH}/venus-1.4/venus.mbn
    fi
}

FILES:linux-firmware-qcom-venus-1.4 = "${FW_QCOM_BASE_PATH}/venus-1.4/*"

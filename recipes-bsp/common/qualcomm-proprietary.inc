LICENSE = "LicenseRef-Qualcomm-Proprietary"
LIC_FILES_CHKSUM = "file://${QCOM_EXTRAS_LICENSE_DIR}/Qualcomm-Proprietary;md5=8ee0e43a1403e6cb127d5b0881effbed"

install_license() {
    install -m 0644 ${QCOM_EXTRAS_LICENSE_DIR}/Qualcomm-Proprietary ${D}${datadir}/${BPN}
}

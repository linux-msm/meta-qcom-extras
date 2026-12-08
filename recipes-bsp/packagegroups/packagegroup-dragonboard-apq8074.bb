SUMMARY = "Packages for the Dragonboard APQ8074 board"

inherit packagegroup

PACKAGES = " \
    ${PN}-firmware \
"

RRECOMMENDS:${PN}-firmware = " \
    ${@bb.utils.contains('DISTRO_FEATURES', 'opengl', 'linux-firmware-qcom-adreno-a3xx', '', d)} \
    ${@bb.utils.contains('DISTRO_FEATURES', 'wifi', 'linux-firmware-ath6k firmware-ath6kl', '', d)} \
    linux-firmware-qcom-apq8074-audio \
    linux-firmware-qcom-apq8074-modem \
    linux-firmware-qcom-apq8074-wifi \
    linux-firmware-qcom-venus-1.4 \
"

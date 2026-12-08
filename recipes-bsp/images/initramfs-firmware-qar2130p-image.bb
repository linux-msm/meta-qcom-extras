DESCRIPTION = "Tiny ramdisk image with QAR2130P devices firmware files"

PACKAGE_INSTALL += " \
    packagegroup-qar2130p-firmware \
"

require recipes-bsp/images/initramfs-firmware-image.inc

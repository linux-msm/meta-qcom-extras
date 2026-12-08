DESCRIPTION = "Tiny ramdisk image with Dragonboard APQ8074 firmware files"

PACKAGE_INSTALL += " \
    packagegroup-dragonboard-apq8074-firmware \
"

require recipes-bsp/images/initramfs-firmware-image.inc

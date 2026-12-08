DESCRIPTION = "Tiny ramdisk image with SM8650 HDK devices firmware files"

PACKAGE_INSTALL += " \
    packagegroup-sm8650-hdk-firmware \
"

require recipes-bsp/images/initramfs-firmware-image.inc

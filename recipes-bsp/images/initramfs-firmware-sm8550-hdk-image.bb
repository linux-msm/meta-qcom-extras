DESCRIPTION = "Tiny ramdisk image with SM8550 HDK devices firmware files"

PACKAGE_INSTALL += " \
    packagegroup-sm8550-hdk-firmware \
"

require recipes-bsp/images/initramfs-firmware-image.inc

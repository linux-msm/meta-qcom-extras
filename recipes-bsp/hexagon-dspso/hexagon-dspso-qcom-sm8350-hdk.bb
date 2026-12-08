# Specify location of the corresponding dspso.bin file by adding
# DSPSO_URI:pn-hexagon-dspso-qcom-sm8350-hdk = "..."  to local.conf. Use "file://"
# if the file is provided locally.

DESCRIPTION = "Hexagon DSP binaries for SM8350 HDK (aka HDK888) board"

DSPSO_SOC = "sm8350"
DSPSO_DEVICE = "SM8350-HDK"
DSPSO_DEVICE_MODEL = "Qualcomm Technologies, Inc. SM8350 HDK"

require recipes-bsp/common/qualcomm-proprietary.inc

require recipes-bsp/hexagon-dspso/hexagon-dspso.inc

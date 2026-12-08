# Specify location of the corresponding dspso.bin file by adding
# DSPSO_URI:pn-hexagon-dspso-qcom-sm8450-hdk = "..."  to local.conf. Use "file://"
# if the file is provided locally.

DESCRIPTION = "Hexagon DSP binaries for SM8450 HDK board"

DSPSO_SOC = "sm8450"
DSPSO_DEVICE = "SM8450-HDK"
DSPSO_DEVICE_MODEL = "Qualcomm Technologies, Inc. SM8450 HDK"

require recipes-bsp/common/qualcomm-proprietary.inc

require recipes-bsp/hexagon-dspso/hexagon-dspso.inc

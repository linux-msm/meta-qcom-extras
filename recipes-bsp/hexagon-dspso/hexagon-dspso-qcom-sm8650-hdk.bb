# Specify location of the corresponding dspso.bin file by adding
# DSPSO_URI:pn-hexagon-dspso-qcom-sm8650-hdk = "..."  to local.conf. Use "file://"
# if the file is provided locally.

DESCRIPTION = "Hexagon DSP binaries for SM8650 HDK board"

DSPSO_SOC = "sm8650"
DSPSO_DEVICE = "SM8650-HDK"
DSPSO_DEVICE_MODEL = "Qualcomm Technologies, Inc. SM8650 HDK"

require recipes-bsp/common/qualcomm-proprietary.inc

require recipes-bsp/hexagon-dspso/hexagon-dspso.inc

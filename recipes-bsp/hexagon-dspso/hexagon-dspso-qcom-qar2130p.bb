# Specify location of the corresponding dspso.bin file by adding
# DSPSO_URI:pn-hexagon-dspso-qcom-qar2130p = "..."  to local.conf. Use "file://"
# if the file is provided locally.

DESCRIPTION = "Hexagon DSP binaries for QAR2130P device"

DSPSO_SOC = "sar2130p"
DSPSO_DEVICE = "QAR2130P"
DSPSO_DEVICE_MODEL = "Qualcomm Snapdragon AR2 Gen1 Smart Viewer Development Kit"

require recipes-bsp/common/qualcomm-proprietary.inc

require recipes-bsp/hexagon-dspso/hexagon-dspso.inc

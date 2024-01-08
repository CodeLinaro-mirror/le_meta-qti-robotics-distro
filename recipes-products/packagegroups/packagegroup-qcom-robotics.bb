SUMMARY = "Robotics programs and scripts"
DESCRIPTION = "Robotics Package group to bring in robotics feature"

LICENSE = "BSD-3-Clause-Clear"

PACKAGE_ARCH = "${TUNE_PKGARCH}"

inherit packagegroup

PROVIDES = "${PACKAGES}"

PACKAGES = ' \
    packagegroup-qcom-robotics \
    packagegroup-robotics-filesystem-utils \
    packagegroup-robotics-support-utils \
    '

RDEPENDS:packagegroup-qcom-robotics = "\
    packagegroup-robotics-support-utils \
    ${@bb.utils.contains('DISTRO_FEATURES', 'ros2-humble', 'packagegroup-qti-ros2-humble', '', d)} \
    modemmanager \
    librealsense2 \
    librealsense2-dev \
    librealsense2-tests \
    ${@bb.utils.contains('DISTRO_FEATURES', 'ros2-humble', 'rplidar-ros2 rplidar-ros2-dev \
    realsense2-camera-msgs realsense2-camera-msgs-dev \
    realsense2-camera realsense2-camera-dev \
    sensor-service sensor-client imu-ros2node \
    nav2-bringup nav2-bringup-dev', '', d)} \
    "

RDEPENDS:packagegroup-robotics-support-utils = "\
    chrony \
    libinput \
    libinput-bin \
    libnl \
    libxml2 \
    "

RDEPENDS:packagegroup-robotics-filesystem-utils = "\
    e2fsprogs \
    e2fsprogs-e2fsck \
    e2fsprogs-mke2fs \
    e2fsprogs-resize2fs \
    e2fsprogs-tune2fs \
    "

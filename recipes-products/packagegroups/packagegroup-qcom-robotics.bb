SUMMARY = "Robotics programs and scripts"
DESCRIPTION = "Robotics Package group to bring in robotics feature"

LICENSE = "BSD-3-Clause-Clear"

PACKAGE_ARCH = "${TUNE_PKGARCH}"

inherit packagegroup

PROVIDES = "${PACKAGES}"

PACKAGES = ' \
    packagegroup-qcom-robotics \
    '

RDEPENDS:packagegroup-qcom-robotics = " \
    librealsense2 \
    librealsense2-dev \
    librealsense2-tests \
    ${@bb.utils.contains('DISTRO_FEATURES', 'ros2-humble', 'rplidar-ros2 rplidar-ros2-dev \
    realsense2-camera-msgs realsense2-camera-msgs-dev \
    realsense2-camera realsense2-camera-dev \
    sensor-service sensor-client qrb-ros-imu \
    nav2-bringup nav2-bringup-dev \
    qrb-ros-camera dmabuf-transport\
    auto-explore follow-me \
    dfs vio \
    ocr-service \
    mono-vslam depth-vslam stereo-vslam voxel-map', '', d)} \
"
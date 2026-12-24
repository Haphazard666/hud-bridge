#!/system/bin/sh
# HUD Bridge probe 3 (2026-12-20). Run parked, Android Auto on, Waze routing on the car screen.
# NO uiautomator. Writes to /sdcard/Download/aa-probe3/ only.
D=/sdcard/Download/aa-probe3
mkdir -p $D
O=$D/probe.txt
{
echo "=== $(date)"
echo "--- 1 surfaceflinger displays"
dumpsys SurfaceFlinger --display-id
echo "--- 2 display manager (names, sizes, owners)"
dumpsys display | grep -E "DisplayDeviceInfo\{" | grep -v "Built-in Screen" | cut -c1-260
echo "--- 3 virtual devices"
dumpsys virtualdevice 2>&1 | head -80
echo "--- 4 waze notifications"
dumpsys notification --noredact | grep -A 40 "pkg=com.waze" | grep -E "pkg=|channel=|android.title|android.text|android.subText|flags=|category=" | head -60
echo "--- 5 gearhead notifications"
dumpsys notification --noredact | grep -A 40 "pkg=com.google.android.projection.gearhead" | grep -E "pkg=|channel=|android.title|android.text" | head -30
echo "--- 6 media projection / screen capture owners"
dumpsys media_projection 2>&1 | head -30
echo "--- 7 captures"
for id in $(dumpsys SurfaceFlinger --display-id | grep -oE "Display [0-9]+" | cut -d' ' -f2); do
  screencap -d $id -p $D/cap-$id.png; ls -l $D/cap-$id.png
done
echo "=== done"
} > $O 2>&1

#!/bin/sh
# Needs: JDK, aapt, dalvik-exchange (dx), zipalign, apksigner, android.jar
set -e
cd "$(dirname "$0")"
JAR=${ANDROID_JAR:-/usr/lib/android-sdk/platforms/android-23/android.jar}
rm -rf out && mkdir -p out/classes
javac -source 8 -target 8 -bootclasspath "$JAR" -g:none -d out/classes src/min/browser/*.java
IN=out/classes
if command -v proguard >/dev/null 2>&1; then
  proguard @rules.pro -injars out/classes -outjars out/p.jar -libraryjars "$JAR" >/dev/null 2>&1 && IN=out/p.jar
fi
dalvik-exchange --dex --positions=none --no-locals --output=out/classes.dex $IN
aapt package -f -M AndroidManifest.xml -I "$JAR" ${ASSETS:+-A $ASSETS} -S res -F out/u.apk
# dex and resources.arsc stay STORED (uncompressed): smaller installed size, and required for targetSdk 30+
(cd out && zip -q -0 u.apk classes.dex)
zipalign -f 4 out/u.apk out/a.apk
[ -f key.jks ] || keytool -genkeypair -keystore key.jks -storepass android -keypass android -alias k -keyalg EC -groupname secp256r1 -validity 10000 -dname CN=mini
apksigner sign --ks key.jks --ks-pass pass:android --min-sdk-version 24 --v1-signing-enabled false --v2-signing-enabled true --out out/MiniBrowser.apk out/a.apk

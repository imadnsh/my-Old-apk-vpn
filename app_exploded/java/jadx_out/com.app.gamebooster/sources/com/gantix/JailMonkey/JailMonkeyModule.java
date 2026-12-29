package com.gantix.JailMonkey;

import android.app.ActivityManager;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Debug;
import android.provider.Settings;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.ironsource.C5126m4;
import com.safedk.android.internal.C5651d;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000.AbstractC1676ZI;
import p000.FJ1;
import p000.V81;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class JailMonkeyModule extends NativeJailMonkeySpec {
    public JailMonkeyModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        AbstractC1676ZI.f19148m = reactApplicationContext;
    }

    @Override // com.gantix.JailMonkey.NativeJailMonkeySpec
    public boolean AdbEnabled() {
        ReactApplicationContext reactApplicationContext = AbstractC1676ZI.f19148m;
        if (reactApplicationContext != null) {
            StringBuilder sb = new StringBuilder("AdbEnabled: ");
            sb.append(Settings.Secure.getInt(reactApplicationContext.getContentResolver(), "adb_enabled", 0) == 1);
            Log.i("AdbEnabled", sb.toString());
            if (Settings.Global.getInt(reactApplicationContext.getContentResolver(), "adb_enabled", 0) == 1) {
                return true;
            }
        }
        return false;
    }

    @Override // com.gantix.JailMonkey.NativeJailMonkeySpec
    public boolean canMockLocation() {
        return AbstractC1676ZI.m8931j();
    }

    @Override // com.gantix.JailMonkey.NativeJailMonkeySpec
    public boolean hookDetected() {
        ReactApplicationContext reactApplicationContext = AbstractC1676ZI.f19148m;
        boolean z = false;
        if (reactApplicationContext == null) {
            return false;
        }
        List<ApplicationInfo> installedApplications = reactApplicationContext.getPackageManager().getInstalledApplications(128);
        String[] strArr = {"de.robv.android.xposed.installer", "com.saurik.substrate", "de.robv.android.xposed", "com.noshufou.android.su.elite", "eu.chainfire.supersu", "com.koushikdutta.superuser", "com.thirdparty.superuser", "com.yellowes.su", "com.koushikdutta.rommanager", "com.koushikdutta.rommanager.license", "com.dimonvideo.luckypatcher", "com.chelpus.lackypatch", "com.ramdroid.appquarantine", "com.ramdroid.appquarantinepro", "de.robv.android.xposed.installer", "com.saurik.substrate", "com.zachspong.temprootremovejb", "com.amphoras.hidemyroot", "com.amphoras.hidemyrootadfree", "com.formyhm.hiderootPremium", "com.formyhm.hideroot", "me.phh.superuser", "eu.chainfire.supersu.pro", "com.kingouser.com", "com.topjohnwu.magisk"};
        if (installedApplications != null) {
            Iterator<ApplicationInfo> it = installedApplications.iterator();
            while (it.hasNext()) {
                if (Arrays.asList(strArr).contains(it.next().packageName)) {
                    return true;
                }
            }
        }
        try {
            throw new Exception();
        } catch (Exception e) {
            int i = 0;
            for (StackTraceElement stackTraceElement : e.getStackTrace()) {
                if (stackTraceElement.getClassName().equals("com.android.internal.os.ZygoteInit") && (i = i + 1) == 2) {
                    return true;
                }
                if (stackTraceElement.getClassName().equals("com.saurik.substrate.MS$2") && stackTraceElement.getMethodName().equals("invoked")) {
                    return true;
                }
                if (stackTraceElement.getClassName().equals("de.robv.android.xposed.XposedBridge") && stackTraceElement.getMethodName().equals(C5126m4.i.f35958c0)) {
                    return true;
                }
                if (stackTraceElement.getClassName().equals("de.robv.android.xposed.XposedBridge") && stackTraceElement.getMethodName().equals("handleHookedMethod")) {
                    return true;
                }
            }
            List<ActivityManager.RunningServiceInfo> runningServices = ((ActivityManager) reactApplicationContext.getSystemService("activity")).getRunningServices(C5651d.f40912a);
            if (runningServices != null) {
                for (int i2 = 0; i2 < runningServices.size(); i2++) {
                    if (runningServices.get(i2).process.contains("fridaserver") || runningServices.get(i2).process.contains("frida-server")) {
                        z = true;
                        break;
                    }
                }
            }
            return z;
        }
    }

    @Override // com.gantix.JailMonkey.NativeJailMonkeySpec
    public void isDebuggedMode(Promise promise) {
        boolean z = true;
        if (!Debug.isDebuggerConnected() && (AbstractC1676ZI.f19148m.getApplicationContext().getApplicationInfo().flags & 2) == 0) {
            z = false;
        }
        promise.resolve(Boolean.valueOf(z));
    }

    @Override // com.gantix.JailMonkey.NativeJailMonkeySpec
    public void isDevelopmentSettingsMode(Promise promise) {
        promise.resolve(Boolean.valueOf(Settings.Global.getInt(AbstractC1676ZI.f19148m.getContentResolver(), "development_settings_enabled", 0) == 1));
    }

    @Override // com.gantix.JailMonkey.NativeJailMonkeySpec
    public boolean isJailBroken() {
        return AbstractC1676ZI.m8907G();
    }

    @Override // com.gantix.JailMonkey.NativeJailMonkeySpec
    public boolean isOnExternalStorage() {
        ReactApplicationContext reactApplicationContext = AbstractC1676ZI.f19148m;
        if (reactApplicationContext != null) {
            try {
                try {
                    if ((reactApplicationContext.getPackageManager().getPackageInfo(reactApplicationContext.getPackageName(), 0).applicationInfo.flags & 262144) == 262144) {
                        return true;
                    }
                } catch (Throwable unused) {
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused2) {
                String absolutePath = reactApplicationContext.getFilesDir().getAbsolutePath();
                if (absolutePath.startsWith("/data/")) {
                    return false;
                }
                if (!absolutePath.contains("/mnt/")) {
                    if (!absolutePath.contains("/sdcard/")) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.gantix.JailMonkey.NativeJailMonkeySpec
    public String jailBrokenMessage() {
        return "null";
    }

    @Override // com.gantix.JailMonkey.NativeJailMonkeySpec
    public WritableMap rootedDetectionMethods() {
        ReactApplicationContext reactApplicationContext = AbstractC1676ZI.f19148m;
        boolean m7579f = new V81(25).m7579f();
        FJ1 fj1 = new FJ1(reactApplicationContext);
        HashMap hashMap = new HashMap();
        hashMap.put("jailMonkey", Boolean.valueOf(m7579f));
        HashMap hashMap2 = new HashMap();
        hashMap2.put("detectRootManagementApps", Boolean.valueOf(fj1.f4143a));
        hashMap2.put("detectPotentiallyDangerousApps", Boolean.valueOf(fj1.f4144b));
        hashMap2.put("checkForSuBinary", Boolean.valueOf(fj1.f4145c));
        hashMap2.put("checkForDangerousProps", Boolean.valueOf(fj1.f4146d));
        hashMap2.put("checkForRWPaths", Boolean.valueOf(fj1.f4147e));
        hashMap2.put("detectTestKeys", Boolean.valueOf(fj1.f4148f));
        hashMap2.put("checkSuExists", Boolean.valueOf(fj1.f4149g));
        hashMap2.put("checkForRootNative", Boolean.valueOf(fj1.f4150h));
        hashMap2.put("checkForMagiskBinary", Boolean.valueOf(fj1.f4151i));
        hashMap.put("rootBeer", hashMap2);
        WritableMap createMap = Arguments.createMap();
        for (Map.Entry entry : hashMap.entrySet()) {
            createMap.putBoolean((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue());
        }
        return createMap;
    }

    @Override // com.gantix.JailMonkey.NativeJailMonkeySpec
    public boolean trustFall() {
        return AbstractC1676ZI.m8907G() || AbstractC1676ZI.m8931j();
    }
}

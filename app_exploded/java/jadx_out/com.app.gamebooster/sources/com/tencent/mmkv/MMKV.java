package com.tencent.mmkv;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import io.sentry.android.core.AbstractC6925S;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p000.EnumC10457cV0;
import p000.EnumC10621dV0;
import p000.O50;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class MMKV implements SharedPreferences, SharedPreferences.Editor {

    /* renamed from: a */
    public static final EnumMap f41340a;

    /* renamed from: b */
    public static final EnumMap f41341b;

    /* renamed from: c */
    public static final EnumC10457cV0[] f41342c;

    /* renamed from: d */
    public static final HashSet f41343d;

    /* renamed from: e */
    public static boolean f41344e;

    /* renamed from: f */
    public static String f41345f;

    /* renamed from: g */
    public static boolean f41346g;

    /* renamed from: h */
    public static final boolean f41347h;
    private final long nativeHandle;

    static {
        EnumMap enumMap = new EnumMap(EnumC10621dV0.class);
        f41340a = enumMap;
        enumMap.put((EnumMap) EnumC10621dV0.f43399a, (EnumC10621dV0) 0);
        enumMap.put((EnumMap) EnumC10621dV0.f43400b, (EnumC10621dV0) 1);
        EnumMap enumMap2 = new EnumMap(EnumC10457cV0.class);
        f41341b = enumMap2;
        EnumC10457cV0 enumC10457cV0 = EnumC10457cV0.f22546a;
        enumMap2.put((EnumMap) enumC10457cV0, (EnumC10457cV0) 0);
        EnumC10457cV0 enumC10457cV02 = EnumC10457cV0.f22547b;
        enumMap2.put((EnumMap) enumC10457cV02, (EnumC10457cV0) 1);
        EnumC10457cV0 enumC10457cV03 = EnumC10457cV0.f22548c;
        enumMap2.put((EnumMap) enumC10457cV03, (EnumC10457cV0) 2);
        EnumC10457cV0 enumC10457cV04 = EnumC10457cV0.f22549d;
        enumMap2.put((EnumMap) enumC10457cV04, (EnumC10457cV0) 3);
        EnumC10457cV0 enumC10457cV05 = EnumC10457cV0.f22550e;
        enumMap2.put((EnumMap) enumC10457cV05, (EnumC10457cV0) 4);
        f41342c = new EnumC10457cV0[]{enumC10457cV0, enumC10457cV02, enumC10457cV03, enumC10457cV04, enumC10457cV05};
        f41343d = new HashSet();
        f41344e = false;
        f41345f = null;
        f41346g = true;
        new HashMap();
        f41347h = false;
    }

    public MMKV(long j) {
        this.nativeHandle = j;
    }

    private native long actualSize(long j);

    private native String[] allKeys(long j, boolean z);

    /* renamed from: b */
    public static void m27102b(Context context, String str) {
        String absolutePath = context.getCacheDir().getAbsolutePath();
        boolean z = f41347h;
        if (!f41344e) {
            System.loadLibrary("c++_shared");
            System.loadLibrary("mmkv");
            f41344e = true;
        }
        jniInitialize(str, absolutePath, 1, z, false, 0L);
        f41345f = str;
        if ((context.getApplicationInfo().flags & 2) == 0) {
            synchronized (f41343d) {
                f41346g = false;
            }
            enableDisableProcessMode(false);
            Log.i("MMKV", "Disable checkProcessMode()");
            return;
        }
        synchronized (f41343d) {
            f41346g = true;
        }
        enableDisableProcessMode(true);
        Log.i("MMKV", "Enable checkProcessMode()");
    }

    public static native long backupAllToDirectory(String str);

    public static native boolean backupOneToDirectory(String str, String str2, String str3);

    /* renamed from: c */
    public static MMKV m27103c() {
        if (f41345f == null) {
            throw new IllegalStateException("You should Call MMKV.initialize() first.");
        }
        Integer num = (Integer) f41340a.get(null);
        long mMKVWithID = getMMKVWithID("global-app-storage", 1, null, null, 0L, false, -1, 0, false, num == null ? -1 : num.intValue(), 0);
        if (mMKVWithID == 0) {
            throw new RuntimeException("Fail to create an MMKV instance [global-app-storage] in JNI");
        }
        if (!f41346g) {
            return new MMKV(mMKVWithID);
        }
        HashSet hashSet = f41343d;
        synchronized (hashSet) {
            try {
                if (!hashSet.contains(Long.valueOf(mMKVWithID))) {
                    if (!checkProcessMode(mMKVWithID)) {
                        throw new IllegalArgumentException("Opening a multi-process MMKV instance [global-app-storage] with SINGLE_PROCESS_MODE!");
                    }
                    hashSet.add(Long.valueOf(mMKVWithID));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return new MMKV(mMKVWithID);
    }

    public static native boolean checkExist(String str, String str2);

    private static native boolean checkProcessMode(long j);

    private native boolean containsKey(long j, String str);

    private native long count(long j, boolean z);

    private static native long createNB(int i);

    /* renamed from: d */
    public static void m27104d(String str) {
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[r0.length - 1];
        Integer num = (Integer) f41341b.get(EnumC10457cV0.f22547b);
        mmkvLogImp(num == null ? 0 : num.intValue(), stackTraceElement.getFileName(), stackTraceElement.getLineNumber(), stackTraceElement.getMethodName(), str);
    }

    private native boolean decodeBool(long j, String str, boolean z);

    private native byte[] decodeBytes(long j, String str);

    private native double decodeDouble(long j, String str, double d);

    private native float decodeFloat(long j, String str, float f);

    private native int decodeInt(long j, String str, int i);

    private native long decodeLong(long j, String str, long j2);

    private native String decodeString(long j, String str, String str2);

    private native String[] decodeStringSet(long j, String str);

    private static native void destroyNB(long j, int i);

    private native void doCheckReSetCryptKey(String str, boolean z);

    private native boolean doReKey(String str, boolean z);

    private static native void enableDisableProcessMode(boolean z);

    private native boolean encodeBool(long j, String str, boolean z);

    private native boolean encodeBool_2(long j, String str, boolean z, int i);

    private native boolean encodeBytes(long j, String str, byte[] bArr);

    private native boolean encodeBytes_2(long j, String str, byte[] bArr, int i);

    private native boolean encodeDouble(long j, String str, double d);

    private native boolean encodeDouble_2(long j, String str, double d, int i);

    private native boolean encodeFloat(long j, String str, float f);

    private native boolean encodeFloat_2(long j, String str, float f, int i);

    private native boolean encodeInt(long j, String str, int i);

    private native boolean encodeInt_2(long j, String str, int i, int i2);

    private native boolean encodeLong(long j, String str, long j2);

    private native boolean encodeLong_2(long j, String str, long j2, int i);

    private native boolean encodeSet(long j, String str, String[] strArr);

    private native boolean encodeSet_2(long j, String str, String[] strArr, int i);

    private native boolean encodeString(long j, String str, String str2);

    private native boolean encodeString_2(long j, String str, String str2, int i);

    private static native long getDefaultMMKV(int i, String str, long j, boolean z, int i2, int i3, boolean z2, int i4, int i5);

    private static native long getMMKVWithAshmemFD(String str, int i, int i2, String str2, boolean z);

    public static native long getMMKVWithID(String str, int i, String str2, String str3, long j, boolean z, int i2, int i3, boolean z2, int i4, int i5);

    private static native boolean getNameSpace(String str);

    private native long importFrom(long j, long j2);

    private native boolean isCompareBeforeSetEnabled();

    @O50
    private native boolean isEncryptionEnabled();

    @O50
    private native boolean isExpirationEnabled();

    public static native boolean isFileValid(String str, String str2);

    private static native void jniInitialize(String str, String str2, int i, boolean z, boolean z2, long j);

    private static void mmkvLogImp(int i, String str, int i2, String str2, String str3) {
        int ordinal = f41342c[i].ordinal();
        if (ordinal == 0) {
            Log.d("MMKV", str3);
            return;
        }
        if (ordinal == 1) {
            Log.i("MMKV", str3);
        } else if (ordinal == 2) {
            AbstractC6925S.m30769z("MMKV", str3);
        } else {
            if (ordinal != 3) {
                return;
            }
            AbstractC6925S.m30751h("MMKV", str3);
        }
    }

    @O50
    private native void nativeEnableCompareBeforeSet();

    private static void onContentChangedByOuterProcess(String str) {
    }

    public static native void onExit();

    private static int onMMKVCRCCheckFail(String str) {
        StringBuilder sb = new StringBuilder("Recover strategic for ");
        sb.append(str);
        sb.append(" is ");
        EnumC10621dV0 enumC10621dV0 = EnumC10621dV0.f43399a;
        sb.append(enumC10621dV0);
        m27104d(sb.toString());
        Integer num = (Integer) f41340a.get(enumC10621dV0);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    private static void onMMKVContentLoadSuccessfully(String str) {
    }

    private static int onMMKVFileLengthError(String str) {
        StringBuilder sb = new StringBuilder("Recover strategic for ");
        sb.append(str);
        sb.append(" is ");
        EnumC10621dV0 enumC10621dV0 = EnumC10621dV0.f43399a;
        sb.append(enumC10621dV0);
        m27104d(sb.toString());
        Integer num = (Integer) f41340a.get(enumC10621dV0);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static native int pageSize();

    public static native boolean removeStorage(String str, String str2);

    private native void removeValueForKey(long j, String str);

    public static native long restoreAllFromDirectory(String str);

    public static native boolean restoreOneMMKVFromDirectory(String str, String str2, String str3);

    private static native void setCallbackHandler(boolean z, boolean z2, long j);

    private static native void setLogLevel(int i);

    private static native void setWantsContentChangeNotify(boolean z);

    private native void sync(boolean z);

    private native long totalSize(long j);

    private native int valueSize(long j, String str, boolean z);

    public static native String version();

    private native int writeValueToNB(long j, String str, long j2, int i);

    /* renamed from: a */
    public final void m27105a(String str, String str2) {
        encodeString(this.nativeHandle, str, str2);
    }

    @Override // android.content.SharedPreferences.Editor
    public final void apply() {
        sync(false);
    }

    public native int ashmemFD();

    public native int ashmemMetaFD();

    public native void checkContentChangedByOuterProcess();

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor clear() {
        clearAll();
        return this;
    }

    public native void clearAll();

    public native void clearAllWithKeepingSpace();

    public native void clearMemoryCache();

    public native void close();

    @Override // android.content.SharedPreferences.Editor
    public final boolean commit() {
        sync(true);
        return true;
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        return containsKey(this.nativeHandle, str);
    }

    public native String cryptKey();

    public native boolean disableAutoKeyExpire();

    public native void disableCompareBeforeSet();

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        return this;
    }

    public native boolean enableAutoKeyExpire(int i);

    @Override // android.content.SharedPreferences
    public final Map getAll() {
        throw new UnsupportedOperationException("Intentionally Not Supported. Use allKeys() instead, getAll() not implement because type-erasure inside mmkv");
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z) {
        return decodeBool(this.nativeHandle, str, z);
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f) {
        return decodeFloat(this.nativeHandle, str, f);
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i) {
        return decodeInt(this.nativeHandle, str, i);
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j) {
        return decodeLong(this.nativeHandle, str, j);
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        return decodeString(this.nativeHandle, str, str2);
    }

    @Override // android.content.SharedPreferences
    public final Set getStringSet(String str, Set set) {
        String[] decodeStringSet = decodeStringSet(this.nativeHandle, str);
        if (decodeStringSet != null) {
            try {
                Set set2 = (Set) HashSet.class.newInstance();
                set2.addAll(Arrays.asList(decodeStringSet));
                return set2;
            } catch (IllegalAccessException | InstantiationException unused) {
            }
        }
        return set;
    }

    public native boolean isMultiProcess();

    public native boolean isReadOnly();

    public native void lock();

    public native String mmapID();

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putBoolean(String str, boolean z) {
        encodeBool(this.nativeHandle, str, z);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putFloat(String str, float f) {
        encodeFloat(this.nativeHandle, str, f);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putInt(String str, int i) {
        encodeInt(this.nativeHandle, str, i);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putLong(String str, long j) {
        encodeLong(this.nativeHandle, str, j);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putString(String str, String str2) {
        encodeString(this.nativeHandle, str, str2);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putStringSet(String str, Set set) {
        encodeSet(this.nativeHandle, str, set == null ? null : (String[]) set.toArray(new String[0]));
        return this;
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException("Intentionally Not implement in MMKV");
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor remove(String str) {
        removeValueForKey(this.nativeHandle, str);
        return this;
    }

    public native void removeValuesForKeys(String[] strArr);

    public native void trim();

    public native boolean tryLock();

    public native void unlock();

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException("Intentionally Not implement in MMKV");
    }
}

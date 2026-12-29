package com.unity3d.coherence;

import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.PowerManager;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import com.adapty.internal.utils.HashingHelper;
import com.ironsource.C3335Cc;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.properties.MadeWithUnityDetector;
import io.sentry.config.AbstractC7152a;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.UUID;
import org.apache.commons.net.ftp.FTPReply;
import org.apache.commons.net.imap.IMAP;
import org.apache.commons.p027io.FilenameUtils;
import org.apache.commons.p027io.IOUtils;
import p000.AbstractC0804Lz;
import p000.C7578kz;
import p000.C7646lz;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class Coherence {
    private static final String BLOB_SUBDIR = "unity_coherence_blobs";
    private static final int BLOB_TIER_CACHE = 0;
    private static final int BLOB_TIER_DURABLE = 1;
    private static final Map<String, Object> CLASS_CACHE;
    static final int MAX_EXPR_BYTES = 4096;
    static final int MAX_LETS = 16;
    static final int MAX_LISTING_BYTES = 32768;
    static final int MAX_PATH_SEGMENTS = 32;
    private static final Map<C7646lz, Object> MEMBER_CACHE;
    private static final Object NEG;
    private static final int RESOLUTION_CACHE_MAX = 512;
    private static final Set<String> SETTINGS_GETTERS;
    private static final Set<String> SETTINGS_ROOTS;
    private static volatile String sGpuModel;
    static volatile boolean sResolutionCacheEnabled;
    private final ApplicationInfo applicationInfo;
    private volatile Intent batteryIntent;
    private final Object blobLock = new Object();
    private final Context context;
    private final String installerPackage;
    private final PackageInfo packageInfo;
    private final SharedPreferences prefs;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("android.provider.Settings$Global");
        hashSet.add("android.provider.Settings$Secure");
        hashSet.add("android.provider.Settings$System");
        SETTINGS_ROOTS = Collections.unmodifiableSet(hashSet);
        HashSet hashSet2 = new HashSet();
        hashSet2.addAll(Arrays.asList("getInt", "getString", "getFloat", "getLong"));
        SETTINGS_GETTERS = Collections.unmodifiableSet(hashSet2);
        NEG = new Object();
        sResolutionCacheEnabled = true;
        CLASS_CACHE = boundedLru(512);
        MEMBER_CACHE = boundedLru(512);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:15:0x003a
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1179)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public Coherence(android.content.Context r7, android.content.SharedPreferences r8) {
        /*
            r6 = this;
            r6.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r6.blobLock = r0
            r6.context = r7
            r6.prefs = r8
            r8 = 0
            android.content.pm.PackageManager r0 = r7.getPackageManager()     // Catch: java.lang.Exception -> L38
            java.lang.String r1 = r7.getPackageName()     // Catch: java.lang.Exception -> L38
            r2 = 0
            android.content.pm.PackageInfo r3 = r0.getPackageInfo(r1, r2)     // Catch: java.lang.Exception -> L38
            android.content.pm.ApplicationInfo r2 = r0.getApplicationInfo(r1, r2)     // Catch: java.lang.Exception -> L36
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L3a
            r5 = 30
            if (r4 < r5) goto L31
            android.content.pm.InstallSourceInfo r0 = p000.AbstractC13726wX1.m35416e(r0, r1)     // Catch: java.lang.Exception -> L3a
            if (r0 == 0) goto L3a
            java.lang.String r0 = p000.AbstractC13726wX1.m35436y(r0)     // Catch: java.lang.Exception -> L3a
            goto L3b
        L31:
            java.lang.String r0 = r0.getInstallerPackageName(r1)     // Catch: java.lang.Exception -> L3a
            goto L3b
        L36:
            r2 = r8
            goto L3a
        L38:
            r2 = r8
            r3 = r2
        L3a:
            r0 = r8
        L3b:
            r6.packageInfo = r3
            r6.applicationInfo = r2
            r6.installerPackage = r0
            com.unity3d.coherence.a r0 = new com.unity3d.coherence.a     // Catch: java.lang.Exception -> L51
            r0.<init>(r6)     // Catch: java.lang.Exception -> L51
            android.content.IntentFilter r1 = new android.content.IntentFilter     // Catch: java.lang.Exception -> L51
            java.lang.String r2 = "android.intent.action.BATTERY_CHANGED"
            r1.<init>(r2)     // Catch: java.lang.Exception -> L51
            android.content.Intent r8 = r7.registerReceiver(r0, r1)     // Catch: java.lang.Exception -> L51
        L51:
            r6.batteryIntent = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.coherence.Coherence.<init>(android.content.Context, android.content.SharedPreferences):void");
    }

    private static void appendVarint(ByteArrayOutputStream byteArrayOutputStream, long j) {
        while (((-128) & j) != 0) {
            byteArrayOutputStream.write((int) ((j & 127) | 128));
            j >>>= 7;
        }
        byteArrayOutputStream.write((int) (j & 127));
    }

    private static int assignabilityScore(Class<?> cls, Object obj) {
        if (obj == null) {
            return cls.isPrimitive() ? -1 : 1;
        }
        if (obj instanceof String) {
            if (cls == String.class) {
                return 100;
            }
            if (cls == CharSequence.class) {
                return 60;
            }
            return cls == Object.class ? 40 : -1;
        }
        if (!(obj instanceof Long)) {
            if (!(obj instanceof Boolean)) {
                if (cls.isInstance(obj)) {
                    return cls == obj.getClass() ? 100 : 50;
                }
                return -1;
            }
            if (cls == Boolean.TYPE || cls == Boolean.class) {
                return 100;
            }
            return cls == Object.class ? 40 : -1;
        }
        long longValue = ((Long) obj).longValue();
        if (cls == Long.TYPE || cls == Long.class) {
            return 100;
        }
        if (cls == Integer.TYPE || cls == Integer.class) {
            return (longValue < -2147483648L || longValue > 2147483647L) ? -1 : 90;
        }
        if (cls == Short.TYPE || cls == Short.class) {
            return (longValue < -32768 || longValue > 32767) ? -1 : 80;
        }
        if (cls == Byte.TYPE || cls == Byte.class) {
            return (longValue < -128 || longValue > 127) ? -1 : 70;
        }
        if (cls == Double.TYPE || cls == Double.class) {
            return 60;
        }
        if (cls == Float.TYPE || cls == Float.class) {
            return 55;
        }
        if (cls == Number.class) {
            return 50;
        }
        return cls == Object.class ? 40 : -1;
    }

    private static boolean atomicReplace(File file, File file2) {
        try {
            Files.move(file.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            return true;
        } catch (IOException | UnsupportedOperationException unused) {
            if (file.renameTo(file2)) {
                return true;
            }
            if (file2.exists() && file2.delete()) {
                return file.renameTo(file2);
            }
            return false;
        }
    }

    private File blobBaseDir(int i) {
        File cacheDir;
        if (i == 0) {
            cacheDir = this.context.getCacheDir();
        } else {
            if (i != 1) {
                return null;
            }
            cacheDir = this.context.getFilesDir();
        }
        if (cacheDir == null) {
            return null;
        }
        File file = new File(cacheDir, BLOB_SUBDIR);
        if (file.isDirectory() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    private File blobFile(int i, String str) {
        File blobBaseDir = blobBaseDir(i);
        if (blobBaseDir == null || str == null || str.isEmpty()) {
            return null;
        }
        return new File(blobBaseDir, blobFilenameForKey(str));
    }

    private static String blobFilenameForKey(String str) {
        try {
            byte[] digest = MessageDigest.getInstance(HashingHelper.SHA_256).digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder(digest.length * 2);
            for (byte b : digest) {
                sb.append(String.format("%02x", Integer.valueOf(b & 255)));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 unavailable", e);
        }
    }

    private static <K, V> Map<K, V> boundedLru(int i) {
        return Collections.synchronizedMap(new C7578kz(i));
    }

    private static Class<?> cachedForName(String str) {
        Class<?> cls = null;
        if (!sResolutionCacheEnabled) {
            try {
                return Class.forName(str, false, Coherence.class.getClassLoader());
            } catch (ClassNotFoundException unused) {
                return null;
            }
        }
        Object obj = CLASS_CACHE.get(str);
        if (obj != null) {
            if (obj == NEG) {
                return null;
            }
            return (Class) obj;
        }
        try {
            cls = Class.forName(str, false, Coherence.class.getClassLoader());
        } catch (ClassNotFoundException unused2) {
        }
        CLASS_CACHE.put(str, cls == null ? NEG : cls);
        return cls;
    }

    public static void clearResolutionCachesForTest() {
        CLASS_CACHE.clear();
        MEMBER_CACHE.clear();
    }

    private static Object[] coerceArgs(Class<?>[] clsArr, List<Object> list) {
        Object[] objArr = new Object[clsArr.length];
        for (int i = 0; i < clsArr.length; i++) {
            Object obj = list.get(i);
            Class<?> cls = clsArr[i];
            if (obj == null) {
                if (cls.isPrimitive()) {
                    return null;
                }
                objArr[i] = null;
            } else if (obj instanceof Long) {
                long longValue = ((Long) obj).longValue();
                if (cls == Integer.TYPE || cls == Integer.class) {
                    objArr[i] = Integer.valueOf((int) longValue);
                } else if (cls == Short.TYPE || cls == Short.class) {
                    objArr[i] = Short.valueOf((short) longValue);
                } else if (cls == Byte.TYPE || cls == Byte.class) {
                    objArr[i] = Byte.valueOf((byte) longValue);
                } else if (cls == Float.TYPE || cls == Float.class) {
                    objArr[i] = Float.valueOf(longValue);
                } else if (cls == Double.TYPE || cls == Double.class) {
                    objArr[i] = Double.valueOf(longValue);
                } else {
                    objArr[i] = obj;
                }
            } else {
                objArr[i] = obj;
            }
        }
        return objArr;
    }

    private Object dispatchSegment(Object obj, String str) {
        int indexOf = str.indexOf(40);
        if (indexOf == -1) {
            return resolveFieldOrZeroArgMethod(obj, str);
        }
        String substring = str.substring(0, indexOf);
        String extractStringArg = extractStringArg(str);
        if (extractStringArg == null) {
            return null;
        }
        return resolveMethodWithStringArg(obj, substring, extractStringArg);
    }

    private Object dispatchSegmentV2(Object obj, String str, Map<String, Object> map) {
        List<Object> parseAndEvalArgs;
        int indexOf = str.indexOf(40);
        if (indexOf == -1) {
            return resolveFieldOrZeroArgMethod(obj, str);
        }
        String substring = str.substring(0, indexOf);
        int lastIndexOf = str.lastIndexOf(41);
        if (lastIndexOf >= indexOf && (parseAndEvalArgs = parseAndEvalArgs(str.substring(indexOf + 1, lastIndexOf), map)) != null) {
            return resolveMethodWithArgs(obj, substring, parseAndEvalArgs);
        }
        return null;
    }

    private static byte[] encodeRepeatedInt32(int i, List<Integer> list) {
        if (list.isEmpty()) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            appendVarint(byteArrayOutputStream, it.next().intValue() & 4294967295L);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (byteArray.length == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        appendVarint(byteArrayOutputStream2, (i << 3) | 2);
        appendVarint(byteArrayOutputStream2, byteArray.length);
        byteArrayOutputStream2.write(byteArray, 0, byteArray.length);
        return byteArrayOutputStream2.toByteArray();
    }

    private static byte[] encodeRepeatedString(int i, List<String> list) {
        if (list.isEmpty()) {
            return null;
        }
        long j = (i << 3) | 2;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            byte[] bytes = it.next().getBytes(StandardCharsets.UTF_8);
            appendVarint(byteArrayOutputStream, j);
            appendVarint(byteArrayOutputStream, bytes.length);
            byteArrayOutputStream.write(bytes, 0, bytes.length);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (byteArray.length > 0) {
            return byteArray;
        }
        return null;
    }

    private Object evalSingleArgInside(String str, Map<String, Object> map) {
        int indexOf = str.indexOf(40);
        int lastIndexOf = str.lastIndexOf(41);
        if (indexOf == -1 || lastIndexOf < indexOf) {
            return null;
        }
        return evaluateExpr(str.substring(indexOf + 1, lastIndexOf), map);
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x00dc, code lost:
    
        if (r1 == null) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x010e, code lost:
    
        if (r2 != false) goto L83;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.Object evaluateExpr(java.lang.String r9, java.util.Map<java.lang.String, java.lang.Object> r10) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.coherence.Coherence.evaluateExpr(java.lang.String, java.util.Map):java.lang.Object");
    }

    public static String extractStringArg(String str) {
        int i;
        char charAt;
        int indexOf = str.indexOf(40);
        int lastIndexOf = str.lastIndexOf(41);
        if (indexOf != -1 && lastIndexOf != -1 && lastIndexOf >= indexOf) {
            String trim = str.substring(indexOf + 1, lastIndexOf).trim();
            if (trim.length() >= 2 && trim.startsWith("\"") && trim.endsWith("\"")) {
                String substring = trim.substring(1, trim.length() - 1);
                StringBuilder sb = new StringBuilder(substring.length());
                int i2 = 0;
                while (i2 < substring.length()) {
                    char charAt2 = substring.charAt(i2);
                    if (charAt2 == '\\' && (i = i2 + 1) < substring.length() && ((charAt = substring.charAt(i)) == '\"' || charAt == '\\')) {
                        sb.append(charAt);
                        i2 = i;
                    } else {
                        sb.append(charAt2);
                    }
                    i2++;
                }
                return sb.toString();
            }
        }
        return null;
    }

    /* JADX WARN: Finally extract failed */
    private HttpResult httpExecute(String str, String str2, String str3, byte[] bArr) {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str2).openConnection();
            try {
                httpURLConnection.setRequestMethod(str);
                httpURLConnection.setConnectTimeout(30000);
                httpURLConnection.setReadTimeout(30000);
                if (str3 != null) {
                    for (String str4 : str3.split("\r\n")) {
                        int indexOf = str4.indexOf(58);
                        if (indexOf > 0) {
                            httpURLConnection.setRequestProperty(str4.substring(0, indexOf).trim(), str4.substring(indexOf + 1).trim());
                        }
                    }
                }
                if (bArr != null && bArr.length > 0) {
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    try {
                        outputStream.write(bArr);
                        outputStream.close();
                    } catch (Throwable th) {
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                }
                HttpResult httpResult = new HttpResult();
                int responseCode = httpURLConnection.getResponseCode();
                httpResult.status = responseCode;
                InputStream errorStream = responseCode >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                if (errorStream != null) {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            byte[] bArr2 = new byte[4096];
                            while (true) {
                                int read = errorStream.read(bArr2);
                                if (read == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr2, 0, read);
                            }
                            httpResult.body = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                        } catch (Throwable th3) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    } finally {
                        errorStream.close();
                    }
                }
                httpURLConnection.disconnect();
                return httpResult;
            } catch (IOException unused) {
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return null;
            } catch (Throwable th5) {
                th = th5;
                httpURLConnection2 = httpURLConnection;
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                throw th;
            }
        } catch (IOException unused2) {
            httpURLConnection = null;
        } catch (Throwable th6) {
            th = th6;
        }
    }

    private static Object invokeBestOverload(Class<?> cls, String str, List<Object> list, Object obj) {
        int matchSpecificity;
        int i = Integer.MIN_VALUE;
        Method method = null;
        boolean z = false;
        for (Method method2 : cls.getMethods()) {
            if (method2.getName().equals(str)) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                if (parameterTypes.length == list.size() && (matchSpecificity = matchSpecificity(parameterTypes, list)) >= 0) {
                    if (matchSpecificity > i) {
                        z = false;
                        method = method2;
                        i = matchSpecificity;
                    } else if (matchSpecificity == i) {
                        z = true;
                    }
                }
            }
        }
        if (method != null && !z) {
            try {
                Object[] coerceArgs = coerceArgs(method.getParameterTypes(), list);
                if (coerceArgs == null) {
                    return null;
                }
                return method.invoke(obj, coerceArgs);
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
        return null;
    }

    private static boolean isBalancedOuterParen(String str) {
        if (str.length() < 2) {
            return false;
        }
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (z) {
                z = false;
            } else if (z2) {
                if (charAt == '\\') {
                    z = true;
                } else if (charAt == '\"') {
                    z2 = false;
                }
            } else if (charAt == '\"') {
                z2 = true;
            } else if (charAt == '(') {
                i++;
            } else if (charAt == ')' && i - 1 == 0 && i2 < str.length() - 1) {
                return false;
            }
        }
        return i == 0;
    }

    private static boolean isValidIdent(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        char charAt = str.charAt(0);
        if (!Character.isLetter(charAt) && charAt != '_') {
            return false;
        }
        for (int i = 1; i < str.length(); i++) {
            char charAt2 = str.charAt(i);
            if (!Character.isLetterOrDigit(charAt2) && charAt2 != '_' && charAt2 != '$') {
                return false;
            }
        }
        return true;
    }

    private static String join(List<String> list, int i, int i2) {
        StringBuilder sb = new StringBuilder();
        for (int i3 = i; i3 < i2; i3++) {
            if (i3 > i) {
                sb.append(FilenameUtils.EXTENSION_SEPARATOR);
            }
            sb.append(list.get(i3));
        }
        return sb.toString();
    }

    private static boolean looksLikeInt(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        int i = str.charAt(0) == '-' ? 1 : 0;
        if (i >= str.length()) {
            return false;
        }
        while (i < str.length()) {
            if (!Character.isDigit(str.charAt(i))) {
                return false;
            }
            i++;
        }
        return true;
    }

    private static Object lookupFieldOrZeroArgMethod(Class<?> cls, String str) {
        try {
            return cls.getField(str);
        } catch (NoSuchFieldException unused) {
            try {
                return cls.getMethod(str, null);
            } catch (NoSuchMethodException unused2) {
                return NEG;
            }
        }
    }

    private static int matchSpecificity(Class<?>[] clsArr, List<Object> list) {
        int i = 0;
        for (int i2 = 0; i2 < clsArr.length; i2++) {
            int assignabilityScore = assignabilityScore(clsArr[i2], list.get(i2));
            if (assignabilityScore < 0) {
                return -1;
            }
            i += assignabilityScore;
        }
        return i;
    }

    private static String methodDescriptor(Method method) {
        StringBuilder sb = new StringBuilder();
        sb.append(method.getName());
        sb.append('(');
        Class<?>[] parameterTypes = method.getParameterTypes();
        for (int i = 0; i < parameterTypes.length; i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(parameterTypes[i].getName());
        }
        sb.append("):");
        sb.append(method.getReturnType().getName());
        return sb.toString();
    }

    private List<Object> parseAndEvalArgs(String str, Map<String, Object> map) {
        String trim = str.trim();
        if (trim.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        List<String> splitOnTopLevel = splitOnTopLevel(',', trim, false);
        ArrayList arrayList = new ArrayList(splitOnTopLevel.size());
        Iterator<String> it = splitOnTopLevel.iterator();
        while (it.hasNext()) {
            String trim2 = it.next().trim();
            int i = topLevelLabelColonIdx(trim2);
            if (i > 0 && isValidIdent(trim2.substring(0, i).trim())) {
                trim2 = trim2.substring(i + 1).trim();
            }
            arrayList.add(evaluateExpr(trim2, map));
        }
        return arrayList;
    }

    public static String parseStringLiteral(String str) {
        int i;
        StringBuilder sb = new StringBuilder(str.length() - 2);
        int length = str.length() - 1;
        int i2 = 1;
        while (i2 < length) {
            char charAt = str.charAt(i2);
            if (charAt == '\\' && (i = i2 + 1) < length) {
                char charAt2 = str.charAt(i);
                if (charAt2 == '\"') {
                    sb.append('\"');
                } else if (charAt2 == '0') {
                    sb.append((char) 0);
                } else if (charAt2 == '\\') {
                    sb.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                } else if (charAt2 == 'n') {
                    sb.append('\n');
                } else if (charAt2 == 'r') {
                    sb.append('\r');
                } else if (charAt2 == 't') {
                    sb.append('\t');
                }
                i2 = i;
                i2++;
            }
            sb.append(charAt);
            i2++;
        }
        return sb.toString();
    }

    /* JADX WARN: Finally extract failed */
    private static String queryGlRenderer() {
        EGLContext eglGetCurrentContext = EGL14.eglGetCurrentContext();
        EGLDisplay eglGetCurrentDisplay = EGL14.eglGetCurrentDisplay();
        EGLSurface eglGetCurrentSurface = EGL14.eglGetCurrentSurface(12377);
        EGLSurface eglGetCurrentSurface2 = EGL14.eglGetCurrentSurface(12378);
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        if (eglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            return "";
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eglGetDisplay, iArr, 0, iArr, 1)) {
            return "";
        }
        try {
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            int[] iArr2 = new int[1];
            if (EGL14.eglChooseConfig(eglGetDisplay, new int[]{12352, 4, 12339, 1, 12344}, 0, eGLConfigArr, 0, 1, iArr2, 0) && iArr2[0] != 0) {
                EGLContext eglCreateContext = EGL14.eglCreateContext(eglGetDisplay, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
                if (eglCreateContext == EGL14.EGL_NO_CONTEXT) {
                    return "";
                }
                try {
                    EGLSurface eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eglGetDisplay, eGLConfigArr[0], new int[]{12375, 1, 12374, 1, 12344}, 0);
                    if (eglCreatePbufferSurface == EGL14.EGL_NO_SURFACE) {
                        EGL14.eglDestroyContext(eglGetDisplay, eglCreateContext);
                        return "";
                    }
                    try {
                        EGL14.eglMakeCurrent(eglGetDisplay, eglCreatePbufferSurface, eglCreatePbufferSurface, eglCreateContext);
                        String glGetString = GLES20.glGetString(7937);
                        String str = glGetString != null ? glGetString : "";
                        if (eglGetCurrentContext == EGL14.EGL_NO_CONTEXT || eglGetCurrentDisplay == EGL14.EGL_NO_DISPLAY) {
                            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                            EGL14.eglMakeCurrent(eglGetDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
                        } else {
                            EGL14.eglMakeCurrent(eglGetCurrentDisplay, eglGetCurrentSurface, eglGetCurrentSurface2, eglGetCurrentContext);
                        }
                        EGL14.eglDestroySurface(eglGetDisplay, eglCreatePbufferSurface);
                        EGL14.eglDestroyContext(eglGetDisplay, eglCreateContext);
                        return str;
                    } catch (Throwable th) {
                        if (eglGetCurrentContext == EGL14.EGL_NO_CONTEXT || eglGetCurrentDisplay == EGL14.EGL_NO_DISPLAY) {
                            EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
                            EGL14.eglMakeCurrent(eglGetDisplay, eGLSurface2, eGLSurface2, EGL14.EGL_NO_CONTEXT);
                        } else {
                            EGL14.eglMakeCurrent(eglGetCurrentDisplay, eglGetCurrentSurface, eglGetCurrentSurface2, eglGetCurrentContext);
                        }
                        EGL14.eglDestroySurface(eglGetDisplay, eglCreatePbufferSurface);
                        throw th;
                    }
                } catch (Throwable th2) {
                    EGL14.eglDestroyContext(eglGetDisplay, eglCreateContext);
                    throw th2;
                }
            }
            return "";
        } finally {
            EGL14.eglTerminate(eglGetDisplay);
        }
    }

    public static Object resolveFieldOrZeroArgMethod(Object obj, String str) {
        Object obj2;
        boolean z = obj instanceof Class;
        Class<?> cls = z ? (Class) obj : obj.getClass();
        if (z) {
            obj = null;
        }
        if (AbstractC5804g.m27286a(cls, str)) {
            return null;
        }
        if (sResolutionCacheEnabled) {
            C7646lz c7646lz = new C7646lz(cls, str);
            Map<C7646lz, Object> map = MEMBER_CACHE;
            Object obj3 = map.get(c7646lz);
            if (obj3 == null) {
                obj2 = lookupFieldOrZeroArgMethod(cls, str);
                map.put(c7646lz, obj2);
            } else {
                obj2 = obj3;
            }
        } else {
            obj2 = lookupFieldOrZeroArgMethod(cls, str);
        }
        if (obj2 == NEG) {
            return null;
        }
        try {
            return obj2 instanceof Field ? ((Field) obj2).get(obj) : ((Method) obj2).invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    private Object resolveMethodWithArgs(Object obj, String str, List<Object> list) {
        boolean z = obj instanceof Class;
        Class<?> cls = z ? (Class) obj : obj.getClass();
        if (z) {
            obj = null;
        }
        if (AbstractC5804g.m27286a(cls, str)) {
            return null;
        }
        if (obj == null && SETTINGS_ROOTS.contains(cls.getName()) && SETTINGS_GETTERS.contains(str) && (list.isEmpty() || !(list.get(0) instanceof ContentResolver))) {
            ArrayList arrayList = new ArrayList(list.size() + 1);
            arrayList.add(this.context.getContentResolver());
            arrayList.addAll(list);
            Object invokeBestOverload = invokeBestOverload(cls, str, arrayList, null);
            if (invokeBestOverload != null) {
                return invokeBestOverload;
            }
        }
        return invokeBestOverload(cls, str, list, obj);
    }

    private Object resolveMethodWithStringArg(Object obj, String str, String str2) {
        Object obj2;
        boolean z = obj instanceof Class;
        Class<?> cls = z ? (Class) obj : obj.getClass();
        if (z) {
            obj = null;
        }
        if (AbstractC5804g.m27286a(cls, str)) {
            return null;
        }
        if (obj == null && SETTINGS_ROOTS.contains(cls.getName()) && SETTINGS_GETTERS.contains(str)) {
            try {
                return cls.getMethod(str, ContentResolver.class, String.class).invoke(null, this.context.getContentResolver(), str2);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }
        if (sResolutionCacheEnabled) {
            C7646lz c7646lz = new C7646lz(cls, AbstractC0804Lz.m4593j(str, "/(String)"));
            Object obj3 = MEMBER_CACHE.get(c7646lz);
            if (obj3 == null) {
                try {
                    obj2 = cls.getMethod(str, String.class);
                } catch (NoSuchMethodException unused2) {
                    obj2 = NEG;
                }
                MEMBER_CACHE.put(c7646lz, obj2);
            } else {
                obj2 = obj3;
            }
        } else {
            try {
                obj2 = cls.getMethod(str, String.class);
            } catch (NoSuchMethodException unused3) {
                obj2 = NEG;
            }
        }
        if (obj2 == NEG) {
            return null;
        }
        try {
            return ((Method) obj2).invoke(obj, str2);
        } catch (IllegalAccessException | InvocationTargetException unused4) {
            return null;
        }
    }

    public static List<String> splitOnTopLevel(char c, String str, boolean z) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        boolean z2 = false;
        boolean z3 = false;
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (z2) {
                sb.append(charAt);
                z2 = false;
            } else if (z3) {
                if (charAt == '\\') {
                    z2 = true;
                } else if (charAt == '\"') {
                    z3 = false;
                }
                sb.append(charAt);
            } else if (charAt == '\"') {
                sb.append(charAt);
                z3 = true;
            } else if (charAt == '(') {
                i++;
                sb.append(charAt);
            } else if (charAt == ')') {
                if (i > 0) {
                    i--;
                }
                sb.append(charAt);
            } else if (charAt == c && i == 0) {
                if (z || sb.length() > 0) {
                    arrayList.add(sb.toString());
                }
                sb.setLength(0);
            } else {
                sb.append(charAt);
            }
        }
        if (!z && sb.length() <= 0) {
            return arrayList;
        }
        arrayList.add(sb.toString());
        return arrayList;
    }

    public static List<String> tokenize(String str) {
        return splitOnTopLevel(FilenameUtils.EXTENSION_SEPARATOR, str, false);
    }

    private static int topLevelEqualsIdx(String str) {
        boolean z = false;
        boolean z2 = false;
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (z) {
                z = false;
            } else if (z2) {
                if (charAt == '\\') {
                    z = true;
                } else if (charAt == '\"') {
                    z2 = false;
                }
            } else if (charAt == '\"') {
                z2 = true;
            } else if (charAt == '(') {
                i++;
            } else if (charAt == ')') {
                if (i > 0) {
                    i--;
                }
            } else if (charAt == '=' && i == 0) {
                return i2;
            }
        }
        return -1;
    }

    private static int topLevelLabelColonIdx(String str) {
        boolean z = false;
        boolean z2 = false;
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (z) {
                z = false;
            } else if (z2) {
                if (charAt == '\\') {
                    z = true;
                } else if (charAt == '\"') {
                    z2 = false;
                }
            } else if (charAt == '\"') {
                z2 = true;
            } else if (charAt == '(') {
                i++;
            } else if (charAt == ')') {
                if (i > 0) {
                    i--;
                }
            } else if (i != 0) {
                continue;
            } else {
                if (charAt == ':') {
                    return i2;
                }
                if (charAt == '.' || charAt == ',') {
                    return -1;
                }
            }
        }
        return -1;
    }

    public static void writeQueryRecord(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr) {
        byteArrayOutputStream.write(bArr != null ? 1 : 0);
        int length = bArr != null ? bArr.length : 0;
        byteArrayOutputStream.write(length & 255);
        byteArrayOutputStream.write((length >>> 8) & 255);
        byteArrayOutputStream.write((length >>> 16) & 255);
        byteArrayOutputStream.write((length >>> 24) & 255);
        if (bArr != null) {
            byteArrayOutputStream.write(bArr, 0, bArr.length);
        }
    }

    public boolean blobDelete(int i, String str) {
        File blobFile = blobFile(i, str);
        if (blobFile == null) {
            return false;
        }
        if (blobFile.delete()) {
            return true;
        }
        return !blobFile.exists();
    }

    public byte[] blobGet(int i, String str) {
        File blobFile = blobFile(i, str);
        if (blobFile != null && blobFile.exists()) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(blobFile, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ);
                try {
                    long length = randomAccessFile.length();
                    if (length > 2147483647L) {
                        randomAccessFile.close();
                        return null;
                    }
                    byte[] bArr = new byte[(int) length];
                    randomAccessFile.readFully(bArr);
                    randomAccessFile.close();
                    return bArr;
                } finally {
                }
            } catch (IOException unused) {
            }
        }
        return null;
    }

    public boolean blobSet(int i, String str, byte[] bArr) {
        File blobFile = blobFile(i, str);
        if (blobFile != null) {
            if (bArr == null) {
                bArr = new byte[0];
            }
            File file = new File(blobFile.getParentFile(), blobFile.getName() + ".tmp");
            synchronized (this.blobLock) {
                try {
                    try {
                        FileOutputStream m31041k = AbstractC7152a.m31041k(new FileOutputStream(file), file);
                        try {
                            if (bArr.length > 0) {
                                m31041k.write(bArr);
                            }
                            m31041k.getFD().sync();
                            m31041k.close();
                            if (atomicReplace(file, blobFile)) {
                                return true;
                            }
                            file.delete();
                            return false;
                        } finally {
                            try {
                                m31041k.close();
                            } catch (Throwable th) {
                                th.addSuppressed(th);
                            }
                        }
                    } catch (IOException unused) {
                        file.delete();
                    }
                } finally {
                }
            }
        }
        return false;
    }

    public Object evaluateJvmExpression(String str) {
        if (str == null || str.isEmpty() || str.length() > 4096) {
            return null;
        }
        try {
            List<String> splitOnTopLevel = splitOnTopLevel(';', str, true);
            if (!splitOnTopLevel.isEmpty() && splitOnTopLevel.size() <= 17) {
                HashMap hashMap = new HashMap();
                Iterator<String> it = splitOnTopLevel.iterator();
                Object obj = null;
                while (it.hasNext()) {
                    String trim = it.next().trim();
                    if (!trim.isEmpty()) {
                        if (!trim.startsWith("let ") && !trim.startsWith("let\t")) {
                            obj = evaluateExpr(trim, hashMap);
                        }
                        int i = topLevelEqualsIdx(trim);
                        if (i < 0) {
                            return null;
                        }
                        String trim2 = trim.substring(3, i).trim();
                        if (!isValidIdent(trim2)) {
                            return null;
                        }
                        hashMap.put(trim2, evaluateExpr(trim.substring(i + 1).trim(), hashMap));
                    }
                }
                return obj;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public String generateUuid() {
        return UUID.randomUUID().toString();
    }

    /* JADX WARN: Finally extract failed */
    public int httpDownloadToBlob(String str, String str2, int i, String str3) {
        HttpURLConnection httpURLConnection;
        File blobFile = blobFile(i, str3);
        if (blobFile != null) {
            File file = new File(blobFile.getParentFile(), blobFile.getName() + ".tmp");
            HttpURLConnection httpURLConnection2 = null;
            try {
                try {
                    httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException unused) {
            }
            try {
                httpURLConnection.setRequestMethod(C3335Cc.f28222a);
                httpURLConnection.setConnectTimeout(30000);
                httpURLConnection.setReadTimeout(30000);
                if (str2 != null) {
                    for (String str4 : str2.split("\r\n")) {
                        int indexOf = str4.indexOf(58);
                        if (indexOf > 0) {
                            httpURLConnection.setRequestProperty(str4.substring(0, indexOf).trim(), str4.substring(indexOf + 1).trim());
                        }
                    }
                }
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode >= 200 && responseCode < 300) {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    if (inputStream == null) {
                        httpURLConnection.disconnect();
                        return -1;
                    }
                    synchronized (this.blobLock) {
                        try {
                            FileOutputStream m31041k = AbstractC7152a.m31041k(new FileOutputStream(file), file);
                            try {
                                byte[] bArr = new byte[8192];
                                while (true) {
                                    int read = inputStream.read(bArr);
                                    if (read == -1) {
                                        break;
                                    }
                                    m31041k.write(bArr, 0, read);
                                }
                                m31041k.getFD().sync();
                                m31041k.close();
                                inputStream.close();
                                if (atomicReplace(file, blobFile)) {
                                    httpURLConnection.disconnect();
                                    return responseCode;
                                }
                                file.delete();
                                httpURLConnection.disconnect();
                                return -1;
                            } catch (Throwable th2) {
                                try {
                                    m31041k.close();
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                }
                                throw th2;
                            }
                        } catch (Throwable th4) {
                            inputStream.close();
                            throw th4;
                        }
                    }
                }
                InputStream errorStream = httpURLConnection.getErrorStream();
                if (errorStream != null) {
                    try {
                        do {
                        } while (errorStream.read(new byte[4096]) != -1);
                        errorStream.close();
                    } catch (Throwable th5) {
                        errorStream.close();
                        throw th5;
                    }
                }
                httpURLConnection.disconnect();
                return responseCode;
            } catch (IOException unused2) {
                httpURLConnection2 = httpURLConnection;
                file.delete();
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                return -1;
            } catch (Throwable th6) {
                th = th6;
                httpURLConnection2 = httpURLConnection;
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                throw th;
            }
        }
        return -1;
    }

    public HttpResult httpGet(String str, String str2) {
        return httpExecute(C3335Cc.f28222a, str, str2, null);
    }

    public HttpResult httpPost(String str, String str2, byte[] bArr) {
        return httpExecute("POST", str, str2, bArr);
    }

    public String kvGet(String str) {
        return this.prefs.getString(str, null);
    }

    public boolean kvSet(String str, String str2) {
        this.prefs.edit().putString(str, str2).apply();
        return true;
    }

    public byte[] platformQueryBytes(int i) {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        int i2 = 0;
        try {
            if (i == 107) {
                ConnectivityManager connectivityManager = (ConnectivityManager) this.context.getSystemService("connectivity");
                if (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                while (i2 <= 6) {
                    try {
                        if (networkCapabilities.hasTransport(i2)) {
                            arrayList.add(Integer.valueOf(i2));
                        }
                    } catch (Exception unused) {
                    }
                    i2++;
                }
                return encodeRepeatedInt32(63, arrayList);
            }
            if (i != 111) {
                if (i != 112) {
                    return null;
                }
                LocaleList locales = this.context.getResources().getConfiguration().getLocales();
                ArrayList arrayList2 = new ArrayList(locales.size());
                while (i2 < locales.size()) {
                    arrayList2.add(locales.get(i2).toString());
                    i2++;
                }
                return encodeRepeatedString(87, arrayList2);
            }
            InputMethodManager inputMethodManager = (InputMethodManager) this.context.getSystemService("input_method");
            if (inputMethodManager == null) {
                return null;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<InputMethodInfo> it = inputMethodManager.getInputMethodList().iterator();
            while (it.hasNext()) {
                Iterator<InputMethodSubtype> it2 = inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true).iterator();
                while (it2.hasNext()) {
                    String locale = it2.next().getLocale();
                    if (!locale.isEmpty()) {
                        linkedHashSet.add(locale);
                    }
                }
            }
            return encodeRepeatedString(86, new ArrayList(linkedHashSet));
        } catch (Exception unused2) {
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public Long platformQueryInt(int i) {
        long longVersionCode;
        long j;
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        switch (i) {
            case 100:
                ApplicationInfo applicationInfo = this.applicationInfo;
                if (applicationInfo == null) {
                    return null;
                }
                return Long.valueOf((applicationInfo.flags & 2) != 0 ? 1L : 0L);
            case 101:
                Class.forName(MadeWithUnityDetector.UNITY_PLAYER_CLASS_NAME);
                return 1L;
            case 102:
            case 112:
            case 113:
            case INVALID_INDEX_URL_VALUE:
            case 120:
            case 140:
            case 141:
            case 142:
            case 149:
            default:
                return null;
            case 103:
                PackageInfo packageInfo = this.packageInfo;
                if (packageInfo == null) {
                    return null;
                }
                if (Build.VERSION.SDK_INT < 28) {
                    return Long.valueOf(packageInfo.versionCode);
                }
                longVersionCode = packageInfo.getLongVersionCode();
                return Long.valueOf(longVersionCode);
            case 104:
                return Long.valueOf(Build.VERSION.SDK_INT);
            case 105:
                return Long.valueOf(Runtime.getRuntime().availableProcessors());
            case INVALID_REQUEST_BUILDER_ERROR_VALUE:
                return Long.valueOf(((TelephonyManager) this.context.getSystemService("phone")) != null ? r1.getPhoneType() : 0L);
            case 107:
                String str = System.getenv(AndroidStaticDeviceInfoDataSource.ENVIRONMENT_VARIABLE_PATH);
                if (str != null) {
                    for (String str2 : str.split(":")) {
                        if (new File(str2, AndroidStaticDeviceInfoDataSource.BINARY_SU).exists()) {
                            return 1L;
                        }
                    }
                }
                return 0L;
            case 108:
                return Long.valueOf(Settings.Global.getInt(this.context.getContentResolver(), "adb_enabled", 0));
            case 109:
                Intent intent = this.batteryIntent;
                if (intent == null) {
                    return 0L;
                }
                return Long.valueOf(intent.getIntExtra("plugged", -1) == 2 ? 1L : 0L);
            case 110:
                return Long.valueOf(Settings.Global.getInt(this.context.getContentResolver(), "stay_on_while_plugged_in", 0) != 0 ? 1L : 0L);
            case 111:
                String externalStorageState = Environment.getExternalStorageState();
                if (!"mounted".equals(externalStorageState) && !"mounted_ro".equals(externalStorageState)) {
                    j = 0;
                    return Long.valueOf(j);
                }
                j = 1;
                return Long.valueOf(j);
            case ASSET_WRITE_ERROR_VALUE:
                return 0L;
            case GZIP_ENCODE_ERROR_VALUE:
                return Long.valueOf(this.context.getResources().getDisplayMetrics().densityDpi);
            case ASSET_FAILED_STATUS_CODE_VALUE:
                return Long.valueOf(this.context.getResources().getDisplayMetrics().widthPixels);
            case PROTOBUF_SERIALIZATION_ERROR_VALUE:
                return Long.valueOf(this.context.getResources().getDisplayMetrics().heightPixels);
            case 119:
                return Long.valueOf(this.context.getResources().getConfiguration().uiMode);
            case TPAT_ERROR_VALUE:
                ConnectivityManager connectivityManager = (ConnectivityManager) this.context.getSystemService("connectivity");
                if (connectivityManager == null) {
                    return 0L;
                }
                return Long.valueOf(connectivityManager.getActiveNetwork() != null ? 1L : 0L);
            case INVALID_ADS_ENDPOINT_VALUE:
                ConnectivityManager connectivityManager2 = (ConnectivityManager) this.context.getSystemService("connectivity");
                if (connectivityManager2 != null && (activeNetwork = connectivityManager2.getActiveNetwork()) != null && (networkCapabilities = connectivityManager2.getNetworkCapabilities(activeNetwork)) != null) {
                    if (networkCapabilities.hasTransport(1)) {
                        return 1L;
                    }
                    networkCapabilities.hasTransport(0);
                    return 0L;
                }
                return 0L;
            case 123:
                ConnectivityManager connectivityManager3 = (ConnectivityManager) this.context.getSystemService("connectivity");
                if (connectivityManager3 == null) {
                    return 0L;
                }
                return Long.valueOf(connectivityManager3.isActiveNetworkMetered() ? 1L : 0L);
            case INVALID_LOG_ERROR_ENDPOINT_VALUE:
                return Long.valueOf(Settings.Global.getInt(this.context.getContentResolver(), "airplane_mode_on", 0));
            case 125:
                return Long.valueOf(new StatFs(Environment.getDataDirectory().getPath()).getTotalBytes());
            case 126:
                return Long.valueOf(new StatFs(Environment.getDataDirectory().getPath()).getAvailableBytes());
            case 127:
                ActivityManager activityManager = (ActivityManager) this.context.getSystemService("activity");
                if (activityManager == null) {
                    return null;
                }
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                return Long.valueOf(memoryInfo.totalMem);
            case 128:
                ActivityManager activityManager2 = (ActivityManager) this.context.getSystemService("activity");
                if (activityManager2 == null) {
                    return null;
                }
                ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
                activityManager2.getMemoryInfo(memoryInfo2);
                return Long.valueOf(memoryInfo2.availMem);
            case EMPTY_TPAT_ERROR_VALUE:
                return Long.valueOf(Runtime.getRuntime().freeMemory());
            case MRAID_DOWNLOAD_JS_ERROR_VALUE:
                return Long.valueOf(Runtime.getRuntime().totalMemory());
            case MRAID_JS_WRITE_FAILED_VALUE:
                return Long.valueOf(SystemClock.uptimeMillis());
            case OMSDK_DOWNLOAD_JS_ERROR_VALUE:
                return Long.valueOf(SystemClock.elapsedRealtime());
            case OMSDK_JS_WRITE_FAILED_VALUE:
                AudioManager audioManager = (AudioManager) this.context.getSystemService("audio");
                if (audioManager == null) {
                    return null;
                }
                int streamVolume = audioManager.getStreamVolume(3);
                int streamMaxVolume = audioManager.getStreamMaxVolume(3);
                return Long.valueOf(streamMaxVolume > 0 ? (streamVolume * 100) / streamMaxVolume : 0L);
            case STORE_REGION_CODE_ERROR_VALUE:
                if (this.batteryIntent == null) {
                    return null;
                }
                return Long.valueOf(r1.getIntExtra("status", -1));
            case INVALID_CONFIG_RESPONSE_VALUE:
                PowerManager powerManager = (PowerManager) this.context.getSystemService("power");
                return Long.valueOf((powerManager == null || !powerManager.isPowerSaveMode()) ? 0L : 1L);
            case PRIVACY_URL_ERROR_VALUE:
                if (this.batteryIntent == null) {
                    return null;
                }
                return Long.valueOf(r1.getIntExtra("plugged", -1));
            case TPAT_RETRY_FAILED_VALUE:
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                ActivityManager.getMyMemoryState(runningAppProcessInfo);
                return Long.valueOf(runningAppProcessInfo.importance <= 100 ? 1L : 0L);
            case CONFIG_REFRESH_FAILED_VALUE:
                AudioManager audioManager2 = (AudioManager) this.context.getSystemService("audio");
                return Long.valueOf((audioManager2 == null || !audioManager2.isWiredHeadsetOn()) ? 0L : 1L);
            case 139:
                return Long.valueOf(TimeZone.getDefault().getOffset(System.currentTimeMillis()) / 1000);
            case IMAP.DEFAULT_PORT /* 143 */:
                return Long.valueOf(Settings.Secure.getInt(this.context.getContentResolver(), AndroidDynamicDeviceInfoDataSource.SETTING_ACCESSIBILITY_DISPLAY_INVERSION_ENABLED, 0));
            case 144:
                return Long.valueOf((long) (this.context.getResources().getConfiguration().fontScale * 1000.0f));
            case 145:
                try {
                    return Long.valueOf((long) (Settings.Global.getFloat(this.context.getContentResolver(), "animator_duration_scale", 1.0f) * 1000.0f));
                } catch (Exception unused) {
                    return 1000L;
                }
            case 146:
                DisplayMetrics displayMetrics = this.context.getResources().getDisplayMetrics();
                float f = displayMetrics.xdpi;
                if (f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    float f2 = displayMetrics.ydpi;
                    if (f2 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        double d = displayMetrics.widthPixels / f;
                        double d2 = displayMetrics.heightPixels / f2;
                        return Long.valueOf((long) (Math.sqrt((d2 * d2) + (d * d)) * 1000.0d));
                    }
                }
                return null;
            case 147:
                int i2 = Settings.System.getInt(this.context.getContentResolver(), "screen_brightness", -1);
                if (i2 < 0) {
                    return null;
                }
                return Long.valueOf((i2 * 1000) / 255);
            case 148:
                Intent intent2 = this.batteryIntent;
                if (intent2 != null) {
                    int intExtra = intent2.getIntExtra("level", -1);
                    int intExtra2 = intent2.getIntExtra("scale", -1);
                    if (intExtra >= 0 && intExtra2 > 0) {
                        return Long.valueOf((intExtra * 1000) / intExtra2);
                    }
                }
                return null;
            case FTPReply.FILE_STATUS_OK /* 150 */:
                if (Build.VERSION.SDK_INT >= 30) {
                    return Long.valueOf(((Number) Class.forName("android.os.ext.SdkExtensions").getMethod("getExtensionVersion", Integer.TYPE).invoke(null, 30)).longValue());
                }
                return 0L;
            case 151:
                return Long.valueOf(Runtime.getRuntime().maxMemory());
            case 152:
                return Long.valueOf(Settings.Secure.getInt(this.context.getContentResolver(), AndroidDynamicDeviceInfoDataSource.SETTING_ACCESSIBILITY_DISPLAY_DALTONIZER_ENABLED, 0) != 0 ? 1L : 0L);
        }
    }

    public byte[] platformQueryIntBatch(int[] iArr) {
        ByteBuffer order = ByteBuffer.allocate(iArr.length * 9).order(ByteOrder.LITTLE_ENDIAN);
        for (int i : iArr) {
            Long platformQueryInt = platformQueryInt(i);
            order.put((byte) (platformQueryInt != null ? 1 : 0));
            order.putLong(platformQueryInt != null ? platformQueryInt.longValue() : 0L);
        }
        return order.array();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0111 A[ADDED_TO_REGION, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String platformQueryString(int r5) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.coherence.Coherence.platformQueryString(int):java.lang.String");
    }

    public byte[] platformQueryStringBatch(int[] iArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i : iArr) {
            String platformQueryString = platformQueryString(i);
            writeQueryRecord(byteArrayOutputStream, platformQueryString != null ? platformQueryString.getBytes(StandardCharsets.UTF_8) : platformQueryBytes(i));
        }
        return byteArrayOutputStream.toByteArray();
    }

    public Boolean reflectBool(String str) {
        Object resolvePath = resolvePath(str);
        if (resolvePath instanceof Boolean) {
            return (Boolean) resolvePath;
        }
        return null;
    }

    public Double reflectDouble(String str) {
        Object resolvePath = resolvePath(str);
        if (resolvePath instanceof Number) {
            return Double.valueOf(((Number) resolvePath).doubleValue());
        }
        return null;
    }

    public Boolean reflectEvalBool(String str) {
        Object evaluateJvmExpression = evaluateJvmExpression(str);
        if (evaluateJvmExpression instanceof Boolean) {
            return (Boolean) evaluateJvmExpression;
        }
        return null;
    }

    public Long reflectEvalInt(String str) {
        Object evaluateJvmExpression = evaluateJvmExpression(str);
        if (evaluateJvmExpression instanceof Number) {
            return Long.valueOf(((Number) evaluateJvmExpression).longValue());
        }
        return null;
    }

    public String reflectEvalString(String str) {
        Object evaluateJvmExpression = evaluateJvmExpression(str);
        if (evaluateJvmExpression instanceof String) {
            return (String) evaluateJvmExpression;
        }
        return null;
    }

    public Long reflectInt(String str) {
        Object resolvePath = resolvePath(str);
        if (resolvePath instanceof Number) {
            return Long.valueOf(((Number) resolvePath).longValue());
        }
        return null;
    }

    public String reflectListJvm(String str) {
        boolean z;
        boolean z2;
        Object evaluateJvmExpression = evaluateJvmExpression(str);
        if (evaluateJvmExpression == null) {
            return null;
        }
        Class<?> cls = evaluateJvmExpression instanceof Class ? (Class) evaluateJvmExpression : evaluateJvmExpression.getClass();
        if (AbstractC5804g.m27286a(cls, null)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Field[] fields = cls.getFields();
        int length = fields.length;
        int i = 0;
        while (true) {
            z = true;
            if (i >= length) {
                z2 = false;
                break;
            }
            String str2 = "F\t" + fields[i].getName() + IOUtils.LINE_SEPARATOR_UNIX;
            if (str2.length() + sb.length() > MAX_LISTING_BYTES) {
                z2 = true;
                break;
            }
            sb.append(str2);
            i++;
        }
        if (!z2) {
            for (Method method : cls.getMethods()) {
                String m4595l = AbstractC0804Lz.m4595l(methodDescriptor(method), IOUtils.LINE_SEPARATOR_UNIX, new StringBuilder("M\t"));
                if (m4595l.length() + sb.length() > MAX_LISTING_BYTES) {
                    break;
                }
                sb.append(m4595l);
            }
        }
        z = z2;
        if (z) {
            sb.append("...\n");
        }
        return sb.toString();
    }

    public String reflectString(String str) {
        Object resolvePath = resolvePath(str);
        if (resolvePath instanceof String) {
            return (String) resolvePath;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004c, code lost:
    
        if (r1 == null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0080, code lost:
    
        if (r2 != false) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object resolvePath(java.lang.String r9) {
        /*
            r8 = this;
            r0 = 0
            if (r9 == 0) goto L9a
            boolean r1 = r9.isEmpty()
            if (r1 == 0) goto Lb
            goto L9a
        Lb:
            java.util.List r9 = tokenize(r9)
            boolean r1 = r9.isEmpty()
            if (r1 != 0) goto L9a
            int r1 = r9.size()
            r2 = 32
            if (r1 <= r2) goto L1f
            goto L9a
        L1f:
            r1 = 0
            java.lang.Object r2 = r9.get(r1)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = "context"
            boolean r3 = r3.equals(r2)
            r4 = 1
            if (r3 == 0) goto L32
            android.content.Context r1 = r8.context
            goto L83
        L32:
            java.lang.String r3 = "stickyIntent("
            boolean r3 = r2.startsWith(r3)
            if (r3 == 0) goto L4f
            java.lang.String r1 = extractStringArg(r2)
            if (r1 != 0) goto L41
            return r0
        L41:
            android.content.Context r2 = r8.context     // Catch: java.lang.Throwable -> L4e
            android.content.IntentFilter r3 = new android.content.IntentFilter     // Catch: java.lang.Throwable -> L4e
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L4e
            android.content.Intent r1 = r2.registerReceiver(r0, r3)     // Catch: java.lang.Throwable -> L4e
            if (r1 != 0) goto L83
        L4e:
            return r0
        L4f:
            int r2 = r9.size()
            r3 = r0
        L54:
            r5 = -1
            if (r2 < r4) goto L78
            int r6 = r2 + (-1)
            java.lang.Object r6 = r9.get(r6)
            java.lang.String r6 = (java.lang.String) r6
            r7 = 40
            int r6 = r6.indexOf(r7)
            if (r6 == r5) goto L68
            goto L75
        L68:
            java.lang.String r3 = join(r9, r1, r2)
            java.lang.Class r3 = cachedForName(r3)
            if (r3 == 0) goto L75
            r4 = r2
        L73:
            r1 = r3
            goto L7a
        L75:
            int r2 = r2 + (-1)
            goto L54
        L78:
            r4 = r5
            goto L73
        L7a:
            if (r1 == 0) goto L9a
            boolean r2 = com.unity3d.coherence.AbstractC5804g.m27286a(r1, r0)
            if (r2 == 0) goto L83
            goto L9a
        L83:
            int r2 = r9.size()
            if (r4 >= r2) goto L99
            if (r1 != 0) goto L8c
            return r0
        L8c:
            java.lang.Object r2 = r9.get(r4)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r8.dispatchSegment(r1, r2)
            int r4 = r4 + 1
            goto L83
        L99:
            return r1
        L9a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.coherence.Coherence.resolvePath(java.lang.String):java.lang.Object");
    }
}

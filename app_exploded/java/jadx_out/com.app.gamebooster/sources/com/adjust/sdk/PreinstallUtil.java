package com.adjust.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.util.Base64;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.File;
import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import p000.AbstractC8323vk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class PreinstallUtil {
    private static final long ALL_LOCATION_BITMASK = 511;
    private static final long CONTENT_PROVIDER_BITMASK = 16;
    private static final long CONTENT_PROVIDER_INTENT_ACTION_BITMASK = 32;
    private static final long CONTENT_PROVIDER_MAPS_BITMASK = 256;
    private static final long CONTENT_PROVIDER_NO_PERMISSION_BITMASK = 128;
    private static final long FILE_SYSTEM_BITMASK = 64;
    private static final long SYSTEM_PROPERTY_BITMASK = 1;
    private static final long SYSTEM_PROPERTY_PATH_BITMASK = 4;
    private static final long SYSTEM_PROPERTY_PATH_REFLECTION_BITMASK = 8;
    private static final long SYSTEM_PROPERTY_REFLECTION_BITMASK = 2;

    public static String getPayloadFromContentProviderDefault(Context context, String str, ILogger iLogger) {
        if (Util.resolveContentProvider(context, Constants.ADJUST_PREINSTALL_CONTENT_URI_AUTHORITY)) {
            return readContentProvider(context, Util.formatString("content://%s/%s", Constants.ADJUST_PREINSTALL_CONTENT_URI_AUTHORITY, Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH), str, iLogger);
        }
        return null;
    }

    public static String getPayloadFromContentProviderSamsungMaps(Context context, String str, ILogger iLogger) {
        JSONObject samsungMapsAppTrackingInfo;
        if (!Util.resolveContentProvider(context, Constants.SAMSUNG_PREINSTALL_CONTENT_URI_AUTHORITY) || (samsungMapsAppTrackingInfo = getSamsungMapsAppTrackingInfo(context, str, iLogger)) == null || samsungMapsAppTrackingInfo.length() <= 0 || !Boolean.parseBoolean(samsungMapsAppTrackingInfo.optString("RESULT", "false"))) {
            return null;
        }
        try {
            String encodeToString = Base64.encodeToString(samsungMapsAppTrackingInfo.toString().getBytes(StandardCharsets.UTF_8), 2);
            if (encodeToString != null && !encodeToString.isEmpty()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(IronSourceConstants.EVENTS_PROVIDER, Constants.SAMSUNG_PREINSTALL_PAYLOAD_PROVIDER);
                jSONObject.put(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, encodeToString);
                return jSONObject.toString();
            }
            return null;
        } catch (Exception e) {
            iLogger.error("Samsung MAPS Exception during payload json object creation from content provider Samsung maps [%s]", e.getMessage());
            return null;
        }
    }

    public static String getPayloadFromFileSystem(String str, String str2, ILogger iLogger) {
        String readFileContent = readFileContent(Constants.ADJUST_PREINSTALL_FILE_SYSTEM_PATH, iLogger);
        if (readFileContent == null || readFileContent.isEmpty()) {
            if (str2 != null && !str2.isEmpty()) {
                readFileContent = readFileContent(str2, iLogger);
            }
            if (readFileContent == null || readFileContent.isEmpty()) {
                return null;
            }
        }
        return readPayloadFromJsonString(readFileContent, str, iLogger);
    }

    public static String getPayloadFromSystemProperty(String str, ILogger iLogger) {
        return readSystemProperty(AbstractC8323vk.m35202m(Constants.ADJUST_PREINSTALL_SYSTEM_PROPERTY_PREFIX, str), iLogger);
    }

    public static String getPayloadFromSystemPropertyFilePath(String str, ILogger iLogger) {
        String readFileContent;
        String readSystemProperty = readSystemProperty(Constants.ADJUST_PREINSTALL_SYSTEM_PROPERTY_PATH, iLogger);
        if (readSystemProperty == null || readSystemProperty.isEmpty() || (readFileContent = readFileContent(readSystemProperty, iLogger)) == null || readFileContent.isEmpty()) {
            return null;
        }
        return readPayloadFromJsonString(readFileContent, str, iLogger);
    }

    public static String getPayloadFromSystemPropertyFilePathReflection(String str, ILogger iLogger) {
        String readFileContent;
        String readSystemPropertyReflection = readSystemPropertyReflection(Constants.ADJUST_PREINSTALL_SYSTEM_PROPERTY_PATH, iLogger);
        if (readSystemPropertyReflection == null || readSystemPropertyReflection.isEmpty() || (readFileContent = readFileContent(readSystemPropertyReflection, iLogger)) == null || readFileContent.isEmpty()) {
            return null;
        }
        return readPayloadFromJsonString(readFileContent, str, iLogger);
    }

    public static String getPayloadFromSystemPropertyReflection(String str, ILogger iLogger) {
        return readSystemPropertyReflection(AbstractC8323vk.m35202m(Constants.ADJUST_PREINSTALL_SYSTEM_PROPERTY_PREFIX, str), iLogger);
    }

    public static List<String> getPayloadsFromContentProviderIntentAction(Context context, String str, ILogger iLogger) {
        return readContentProviderIntentAction(context, str, "android.permission.INSTALL_PACKAGES", iLogger);
    }

    public static List<String> getPayloadsFromContentProviderNoPermission(Context context, String str, ILogger iLogger) {
        return readContentProviderIntentAction(context, str, null, iLogger);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static org.json.JSONObject getSamsungMapsAppTrackingInfo(android.content.Context r8, java.lang.String r9, com.adjust.sdk.ILogger r10) {
        /*
            r1 = 0
            java.lang.String r0 = "content://%s/%s"
            java.lang.String r2 = "com.samsung.android.mapsagent.providers.apptracking"
            java.lang.String r3 = "info"
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L6e
            java.lang.String r0 = com.adjust.sdk.Util.formatString(r0, r2)     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L6e
            android.net.Uri r3 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L6e
            android.content.ContentResolver r2 = r8.getContentResolver()     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L6e
            java.lang.String r8 = "ADJUSTSS0001"
            java.lang.String[] r6 = new java.lang.String[]{r8}     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L6e
            r7 = 0
            r4 = 0
            r5 = r9
            android.database.Cursor r8 = r2.query(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L6e
            if (r8 != 0) goto L2c
            if (r8 == 0) goto L2b
            r8.close()
        L2b:
            return r1
        L2c:
            boolean r9 = r8.moveToFirst()     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3d
            if (r9 != 0) goto L40
            r8.close()     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3d
            r8.close()
            return r1
        L39:
            r0 = move-exception
            r9 = r0
            r1 = r8
            goto L84
        L3d:
            r0 = move-exception
            r9 = r0
            goto L71
        L40:
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3d
            r9.<init>()     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3d
            r0 = 0
        L46:
            int r2 = r8.getColumnCount()     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3d
            if (r0 >= r2) goto L5a
            java.lang.String r2 = r8.getColumnName(r0)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3d
            java.lang.String r3 = r8.getString(r0)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3d
            r9.put(r2, r3)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3d
            int r0 = r0 + 1
            goto L46
        L5a:
            r8.close()     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3d
            int r10 = r9.length()     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3d
            if (r10 > 0) goto L67
            r8.close()
            return r1
        L67:
            r8.close()
            return r9
        L6b:
            r0 = move-exception
            r9 = r0
            goto L84
        L6e:
            r0 = move-exception
            r9 = r0
            r8 = r1
        L71:
            java.lang.String r0 = "Samsung MAPS Exception read content provider error [%s]"
            java.lang.String r9 = r9.getMessage()     // Catch: java.lang.Throwable -> L39
            java.lang.Object[] r9 = new java.lang.Object[]{r9}     // Catch: java.lang.Throwable -> L39
            r10.error(r0, r9)     // Catch: java.lang.Throwable -> L39
            if (r8 == 0) goto L83
            r8.close()
        L83:
            return r1
        L84:
            if (r1 == 0) goto L89
            r1.close()
        L89:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adjust.sdk.PreinstallUtil.getSamsungMapsAppTrackingInfo(android.content.Context, java.lang.String, com.adjust.sdk.ILogger):org.json.JSONObject");
    }

    public static boolean hasAllLocationsBeenRead(long j) {
        return (j & ALL_LOCATION_BITMASK) == ALL_LOCATION_BITMASK;
    }

    public static boolean hasNotBeenRead(String str, long j) {
        str.getClass();
        switch (str) {
            case "content_provider_intent_action":
                return (j & CONTENT_PROVIDER_INTENT_ACTION_BITMASK) != CONTENT_PROVIDER_INTENT_ACTION_BITMASK;
            case "system_properties_path_reflection":
                return (j & SYSTEM_PROPERTY_PATH_REFLECTION_BITMASK) != SYSTEM_PROPERTY_PATH_REFLECTION_BITMASK;
            case "content_provider":
                return (j & CONTENT_PROVIDER_BITMASK) != CONTENT_PROVIDER_BITMASK;
            case "system_properties_path":
                return (j & SYSTEM_PROPERTY_PATH_BITMASK) != SYSTEM_PROPERTY_PATH_BITMASK;
            case "system_properties_reflection":
                return (j & SYSTEM_PROPERTY_REFLECTION_BITMASK) != SYSTEM_PROPERTY_REFLECTION_BITMASK;
            case "system_properties":
                return (j & SYSTEM_PROPERTY_BITMASK) != SYSTEM_PROPERTY_BITMASK;
            case "content_provider_samsung_maps":
                return (j & CONTENT_PROVIDER_MAPS_BITMASK) != CONTENT_PROVIDER_MAPS_BITMASK;
            case "file_system":
                return (j & FILE_SYSTEM_BITMASK) != FILE_SYSTEM_BITMASK;
            case "content_provider_no_permission":
                return (j & CONTENT_PROVIDER_NO_PERMISSION_BITMASK) != CONTENT_PROVIDER_NO_PERMISSION_BITMASK;
            default:
                return false;
        }
    }

    public static long markAsRead(String str, long j) {
        long j2;
        str.getClass();
        switch (str) {
            case "content_provider_intent_action":
                j2 = CONTENT_PROVIDER_INTENT_ACTION_BITMASK;
                break;
            case "system_properties_path_reflection":
                j2 = SYSTEM_PROPERTY_PATH_REFLECTION_BITMASK;
                break;
            case "content_provider":
                j2 = CONTENT_PROVIDER_BITMASK;
                break;
            case "system_properties_path":
                j2 = SYSTEM_PROPERTY_PATH_BITMASK;
                break;
            case "system_properties_reflection":
                j2 = SYSTEM_PROPERTY_REFLECTION_BITMASK;
                break;
            case "system_properties":
                j2 = SYSTEM_PROPERTY_BITMASK;
                break;
            case "content_provider_samsung_maps":
                j2 = CONTENT_PROVIDER_MAPS_BITMASK;
                break;
            case "file_system":
                j2 = FILE_SYSTEM_BITMASK;
                break;
            case "content_provider_no_permission":
                j2 = CONTENT_PROVIDER_NO_PERMISSION_BITMASK;
                break;
            default:
                return j;
        }
        return j | j2;
    }

    private static String readContentProvider(Context context, String str, String str2, ILogger iLogger) {
        try {
            Cursor query = context.getContentResolver().query(Uri.parse(str), new String[]{"encrypted_data"}, "package_name=?", new String[]{str2}, null);
            if (query == null) {
                iLogger.debug("Read content provider cursor null content uri [%s]", str);
                return null;
            }
            if (query.moveToFirst()) {
                String string = query.getString(0);
                query.close();
                return string;
            }
            iLogger.debug("Read content provider cursor empty content uri [%s]", str);
            query.close();
            return null;
        } catch (Exception e) {
            iLogger.error("Exception read content provider uri [%s] error [%s]", str, e.getMessage());
            return null;
        }
    }

    private static List<String> readContentProviderIntentAction(Context context, String str, String str2, ILogger iLogger) {
        List<ResolveInfo> queryIntentContentProviders;
        String readContentProvider;
        PackageManager.ResolveInfoFlags of;
        if (Build.VERSION.SDK_INT >= 33) {
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent(Constants.ADJUST_PREINSTALL_CONTENT_PROVIDER_INTENT_ACTION);
            of = PackageManager.ResolveInfoFlags.of(0L);
            queryIntentContentProviders = packageManager.queryIntentContentProviders(intent, of);
        } else {
            queryIntentContentProviders = context.getPackageManager().queryIntentContentProviders(new Intent(Constants.ADJUST_PREINSTALL_CONTENT_PROVIDER_INTENT_ACTION), 0);
        }
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo resolveInfo : queryIntentContentProviders) {
            if (str2 == null || context.getPackageManager().checkPermission(str2, resolveInfo.providerInfo.packageName) == 0) {
                String str3 = resolveInfo.providerInfo.authority;
                if (str3 != null && !str3.isEmpty() && (readContentProvider = readContentProvider(context, Util.formatString("content://%s/%s", str3, Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH), str, iLogger)) != null && !readContentProvider.isEmpty()) {
                    arrayList.add(readContentProvider);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    private static String readFileContent(String str, ILogger iLogger) {
        File file = new File(str);
        if (file.exists() && file.isFile() && file.canRead()) {
            try {
                int length = (int) file.length();
                if (length <= 0) {
                    iLogger.debug("Read file content empty file", new Object[0]);
                    return null;
                }
                byte[] bArr = new byte[length];
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    try {
                        fileInputStream.read(bArr);
                        fileInputStream.close();
                        return new String(bArr);
                    } catch (Exception e) {
                        iLogger.error("Exception read file input stream error [%s]", e.getMessage());
                        return null;
                    }
                } finally {
                    fileInputStream.close();
                }
            } catch (Exception e2) {
                iLogger.error("Exception read file content error [%s]", e2.getMessage());
            }
        }
        return null;
    }

    private static String readPayloadFromJsonString(String str, String str2, ILogger iLogger) {
        try {
            return new JSONObject(str.trim()).optString(str2);
        } catch (Exception e) {
            iLogger.error("Exception read payload from json string error [%s]", e.getMessage());
            return null;
        }
    }

    private static String readSystemProperty(String str, ILogger iLogger) {
        try {
            return System.getProperty(str);
        } catch (Exception e) {
            iLogger.error("Exception read system property key [%s] error [%s]", str, e.getMessage());
            return null;
        }
    }

    private static String readSystemPropertyReflection(String str, ILogger iLogger) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getDeclaredMethod("get", String.class).invoke(cls, str);
        } catch (Exception e) {
            iLogger.error("Exception read system property using reflection key [%s] error [%s]", str, e.getMessage());
            return null;
        }
    }
}

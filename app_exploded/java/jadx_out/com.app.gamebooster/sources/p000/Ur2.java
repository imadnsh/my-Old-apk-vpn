package p000;

import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import android.os.SystemClock;
import android.webkit.WebView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Room.AppDatabase;
import java.io.IOException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class Ur2 {
    /* renamed from: a */
    public static Location m7432a(Context context) {
        Dy2 m29960i;
        try {
            Context applicationContext = context.getApplicationContext();
            String m6831P = Sw2.m6831P(applicationContext);
            if (m6831P == null || (m29960i = AppDatabase.m27046d(applicationContext).mo27048e().m29960i(m6831P)) == null) {
                return null;
            }
            Location m7433b = m7433b(m29960i.f3045b);
            if (m7433b != null && m7433b.getProvider().toUpperCase().contentEquals("IGNORE")) {
                return null;
            }
            if (m7433b != null) {
                m7433b.setTime(System.currentTimeMillis());
                m7433b.setElapsedRealtimeNanos(0L);
            }
            return m7433b;
        } catch (Exception e) {
            EDebug.m27040l(e);
            return null;
        }
    }

    /* renamed from: b */
    public static Location m7433b(String str) {
        if (str == null || str.isEmpty()) {
            EDebug.m27038l("LocationUtils::convertJson2Location:: jsonStr == null");
            return null;
        }
        Location location = new Location("NONE");
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("Provider")) {
                location.setProvider(jSONObject.getString("Provider"));
            }
            if (jSONObject.has("Time")) {
                location.setTime(jSONObject.getLong("Time"));
            }
            if (jSONObject.has("Latitude")) {
                location.setLatitude(jSONObject.getDouble("Latitude"));
            }
            if (jSONObject.has("Longitude")) {
                location.setLongitude(jSONObject.getDouble("Longitude"));
            }
            if (jSONObject.has("Accuracy")) {
                location.setAccuracy((float) jSONObject.getDouble("Accuracy"));
            }
            if (jSONObject.has("Speed")) {
                location.setSpeed((float) jSONObject.getDouble("Speed"));
            }
            if (jSONObject.has("SpeedAccMps")) {
                location.setSpeedAccuracyMetersPerSecond((float) jSONObject.getDouble("SpeedAccMps"));
            }
            if (jSONObject.has("ElapsedRealtimeNanos")) {
                location.setElapsedRealtimeNanos(jSONObject.getLong("ElapsedRealtimeNanos"));
            }
            return location;
        } catch (Exception e) {
            EDebug.m27040l(e);
            return location;
        }
    }

    /* renamed from: c */
    public static String m7434c(Context context, Location location) {
        String str = null;
        if (location != null) {
            try {
                List<Address> fromLocation = new Geocoder(context, Locale.US).getFromLocation(location.getLatitude(), location.getLongitude(), 1);
                if (fromLocation != null && !fromLocation.isEmpty()) {
                    str = fromLocation.get(0).getLocality();
                    return (str == null || str.isEmpty()) ? str : Sw2.m6842g(str);
                }
            } catch (IOException e) {
                EDebug.m27038l("@ LocationUtils:getCityName: Can't get cityName (Geocoder): " + e.getMessage());
            } catch (NullPointerException e2) {
                EDebug.m27038l("@ LocationUtils:getCityName: Can't get cityName (Geocoder): " + e2.getMessage());
            }
        }
        return str;
    }

    /* renamed from: d */
    public static JSONObject m7435d(Location location, long j) {
        if (location == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Time", location.getTime());
            jSONObject.put("Latitude", Sw2.m6836a(5, location.getLatitude()));
            jSONObject.put("Longitude", Sw2.m6836a(5, location.getLongitude()));
            jSONObject.put("Accuracy", Sw2.m6836a(2, location.getAccuracy()));
            jSONObject.put("Provider", location.getProvider());
            jSONObject.put("Speed", Sw2.m6836a(4, location.getSpeed()));
            if (location.hasAltitude() && location.getAltitude() != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                jSONObject.put("Altitude", Sw2.m6836a(2, location.getAltitude()));
            }
            jSONObject.put("ElapsedRealtimeNanos", location.getElapsedRealtimeNanos());
            jSONObject.put("LocationSeconds", j);
            jSONObject.put("SpeedAccMps", Sw2.m6836a(4, location.getSpeedAccuracyMetersPerSecond()));
            return jSONObject;
        } catch (Exception e) {
            EDebug.m27040l(e);
            return jSONObject;
        }
    }

    /* renamed from: e */
    public static boolean m7436e(Location location, int i, long j) {
        if (location == null) {
            return false;
        }
        return location.getAccuracy() < ((float) i) && ((location.getElapsedRealtimeNanos() > 0L ? 1 : (location.getElapsedRealtimeNanos() == 0L ? 0 : -1)) != 0 ? TimeUnit.MILLISECONDS.convert(SystemClock.elapsedRealtimeNanos() - location.getElapsedRealtimeNanos(), TimeUnit.NANOSECONDS) : System.currentTimeMillis() - location.getTime()) < j;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x00a2 A[Catch: all -> 0x0072, TryCatch #0 {all -> 0x0072, blocks: (B:13:0x000b, B:15:0x0030, B:17:0x0036, B:27:0x0062, B:31:0x0079, B:34:0x008d, B:5:0x00a2, B:7:0x00af, B:8:0x00b8), top: B:2:0x0009 }] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m7437f(android.content.Context r11, android.location.Location r12) {
        /*
            java.lang.String r1 = "LocationUtils::getCountryCode(): TelephonyManager countryCode -> "
            java.lang.String r2 = "@ LocationUtils::getCountryCode(): Can't get countryCode (Geocoder): "
            java.lang.String r0 = "LocationUtils::getCountryCode(): Geocoder countryCode -> "
            java.lang.String r3 = "LocationUtils::getCountryCode(): Location -> "
            r4 = 0
            if (r12 == 0) goto La0
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L75 java.lang.NullPointerException -> L77
            r5.<init>(r3)     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L75 java.lang.NullPointerException -> L77
            r5.append(r12)     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L75 java.lang.NullPointerException -> L77
            java.lang.String r3 = r5.toString()     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L75 java.lang.NullPointerException -> L77
            com.speedchecker.android.sdk.Public.EDebug.m27038l(r3)     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L75 java.lang.NullPointerException -> L77
            android.location.Geocoder r5 = new android.location.Geocoder     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L75 java.lang.NullPointerException -> L77
            java.util.Locale r3 = java.util.Locale.US     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L75 java.lang.NullPointerException -> L77
            r5.<init>(r11, r3)     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L75 java.lang.NullPointerException -> L77
            double r6 = r12.getLatitude()     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L75 java.lang.NullPointerException -> L77
            double r8 = r12.getLongitude()     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L75 java.lang.NullPointerException -> L77
            r10 = 1
            java.util.List r12 = r5.getFromLocation(r6, r8, r10)     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L75 java.lang.NullPointerException -> L77
            if (r12 == 0) goto La0
            boolean r3 = r12.isEmpty()     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L75 java.lang.NullPointerException -> L77
            if (r3 != 0) goto La0
            r3 = 0
            java.lang.Object r12 = r12.get(r3)     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L75 java.lang.NullPointerException -> L77
            android.location.Address r12 = (android.location.Address) r12     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L75 java.lang.NullPointerException -> L77
            java.lang.String r12 = r12.getCountryCode()     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L75 java.lang.NullPointerException -> L77
            boolean r3 = r12.isEmpty()     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5c java.lang.NullPointerException -> L5f
            if (r3 != 0) goto L62
            int r3 = r12.length()     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5c java.lang.NullPointerException -> L5f
            r5 = 2
            if (r3 > r5) goto L62
            boolean r3 = android.text.TextUtils.isDigitsOnly(r12)     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5c java.lang.NullPointerException -> L5f
            if (r3 == 0) goto L55
            goto L62
        L55:
            r4 = r12
            goto L62
        L57:
            r0 = move-exception
            r11 = r0
            r4 = r12
            goto Lc8
        L5c:
            r0 = move-exception
            r4 = r12
            goto L79
        L5f:
            r0 = move-exception
            r4 = r12
            goto L8d
        L62:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L75 java.lang.NullPointerException -> L77
            r12.<init>(r0)     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L75 java.lang.NullPointerException -> L77
            r12.append(r4)     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L75 java.lang.NullPointerException -> L77
            java.lang.String r12 = r12.toString()     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L75 java.lang.NullPointerException -> L77
            com.speedchecker.android.sdk.Public.EDebug.m27038l(r12)     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L75 java.lang.NullPointerException -> L77
            goto La0
        L72:
            r0 = move-exception
            r11 = r0
            goto Lc8
        L75:
            r0 = move-exception
            goto L79
        L77:
            r0 = move-exception
            goto L8d
        L79:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L72
            r12.<init>(r2)     // Catch: java.lang.Throwable -> L72
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L72
            r12.append(r0)     // Catch: java.lang.Throwable -> L72
            java.lang.String r12 = r12.toString()     // Catch: java.lang.Throwable -> L72
            com.speedchecker.android.sdk.Public.EDebug.m27038l(r12)     // Catch: java.lang.Throwable -> L72
            goto La0
        L8d:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L72
            r12.<init>(r2)     // Catch: java.lang.Throwable -> L72
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L72
            r12.append(r0)     // Catch: java.lang.Throwable -> L72
            java.lang.String r12 = r12.toString()     // Catch: java.lang.Throwable -> L72
            com.speedchecker.android.sdk.Public.EDebug.m27038l(r12)     // Catch: java.lang.Throwable -> L72
        La0:
            if (r4 != 0) goto Lcb
            bz2 r12 = p000.C10381bz2.m10882t()     // Catch: java.lang.Throwable -> L72
            r12.getClass()     // Catch: java.lang.Throwable -> L72
            android.telephony.TelephonyManager r11 = p000.C10381bz2.m10886x(r11)     // Catch: java.lang.Throwable -> L72
            if (r11 == 0) goto Lb8
            java.lang.String r11 = r11.getNetworkCountryIso()     // Catch: java.lang.Throwable -> L72
            java.lang.String r11 = r11.toUpperCase()     // Catch: java.lang.Throwable -> L72
            r4 = r11
        Lb8:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L72
            r11.<init>(r1)     // Catch: java.lang.Throwable -> L72
            r11.append(r4)     // Catch: java.lang.Throwable -> L72
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> L72
            com.speedchecker.android.sdk.Public.EDebug.m27038l(r11)     // Catch: java.lang.Throwable -> L72
            goto Lcb
        Lc8:
            com.speedchecker.android.sdk.Public.EDebug.m27040l(r11)
        Lcb:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Ur2.m7437f(android.content.Context, android.location.Location):java.lang.String");
    }

    /* renamed from: g */
    public static JSONObject m7438g(Location location) {
        if (location == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Time", location.getTime());
            jSONObject.put("Latitude", Sw2.m6836a(5, location.getLatitude()));
            jSONObject.put("Longitude", Sw2.m6836a(5, location.getLongitude()));
            jSONObject.put("Accuracy", Sw2.m6836a(2, location.getAccuracy()));
            jSONObject.put("Provider", location.getProvider());
            jSONObject.put("Speed", Sw2.m6836a(4, location.getSpeed()));
            if (location.hasAltitude() && location.getAltitude() != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                jSONObject.put("Altitude", Sw2.m6836a(2, location.getAltitude()));
            }
            jSONObject.put("ElapsedRealtimeNanos", location.getElapsedRealtimeNanos());
            jSONObject.put("LocationSeconds", Sx2.m6879a(location));
            jSONObject.put("SpeedAccMps", Sw2.m6836a(4, location.getSpeedAccuracyMetersPerSecond()));
            return jSONObject;
        } catch (Exception e) {
            EDebug.m27040l(e);
            return jSONObject;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009d A[Catch: Exception -> 0x0110, TryCatch #0 {Exception -> 0x0110, blocks: (B:5:0x000c, B:7:0x0021, B:10:0x0027, B:14:0x002e, B:17:0x003e, B:19:0x0047, B:21:0x0055, B:23:0x005b, B:25:0x0063, B:30:0x0096, B:32:0x009d, B:33:0x00b9, B:36:0x00e6, B:40:0x0106, B:41:0x0109, B:42:0x00a6, B:44:0x00b2, B:45:0x008f, B:49:0x010a, B:35:0x00dc), top: B:2:0x0006, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a6 A[Catch: Exception -> 0x0110, TryCatch #0 {Exception -> 0x0110, blocks: (B:5:0x000c, B:7:0x0021, B:10:0x0027, B:14:0x002e, B:17:0x003e, B:19:0x0047, B:21:0x0055, B:23:0x005b, B:25:0x0063, B:30:0x0096, B:32:0x009d, B:33:0x00b9, B:36:0x00e6, B:40:0x0106, B:41:0x0109, B:42:0x00a6, B:44:0x00b2, B:45:0x008f, B:49:0x010a, B:35:0x00dc), top: B:2:0x0006, inners: #1 }] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m7439h(android.content.Context r17, android.location.Location r18) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Ur2.m7439h(android.content.Context, android.location.Location):void");
    }

    /* renamed from: i */
    public static boolean m7440i(Context context) {
        boolean z;
        boolean z2;
        LocationManager locationManager = (LocationManager) context.getSystemService(FirebaseAnalytics.Param.LOCATION);
        try {
            z = locationManager.isProviderEnabled("gps");
        } catch (Exception unused) {
            z = false;
        }
        try {
            z2 = locationManager.isProviderEnabled("network");
        } catch (Exception unused2) {
            z2 = false;
        }
        return z || z2;
    }

    /* renamed from: j */
    public static boolean m7441j(Context context) {
        return AbstractC6490eM.m29076n(context, "android.permission.ACCESS_FINE_LOCATION") == 0 && AbstractC6490eM.m29076n(context, "android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    /* renamed from: k */
    public static InvocationHandler m7442k() {
        ClassLoader classLoader;
        if (Build.VERSION.SDK_INT >= 28) {
            classLoader = WebView.getWebViewClassLoader();
        } else {
            try {
                Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", null);
                declaredMethod.setAccessible(true);
                classLoader = declaredMethod.invoke(null, null).getClass().getClassLoader();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        }
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, classLoader).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }
}

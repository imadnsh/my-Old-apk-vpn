package com.ironsource;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.media.AudioManager;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.webkit.WebSettings;
import androidx.media3.common.C1848C;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.tasks.OnSuccessListener;
import com.ironsource.C5126m4;
import com.ironsource.InterfaceC3363E4;
import com.ironsource.InterfaceC3528N7;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.File;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;

/* renamed from: com.ironsource.o5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C5212o5 implements InterfaceC3528N7, InterfaceC3528N7.a {

    /* renamed from: A */
    private static final String f36864A = "browser_user_agent";

    /* renamed from: B */
    private static final String f36865B = "browser_user_agent_time";

    /* renamed from: C */
    private static final String f36866C = "IABTCF_gdprApplies";

    /* renamed from: D */
    private static final String f36867D = "IABTCF_TCString";

    /* renamed from: E */
    private static final String f36868E = "IABTCF_AddtlConsent";

    /* renamed from: j */
    private static final String f36869j = "android";

    /* renamed from: k */
    private static final String f36870k = "com.google.android.gms.permission.AD_ID";

    /* renamed from: l */
    private static final String f36871l = "com.google.android.gms.ads.identifier.AdvertisingIdClient";

    /* renamed from: m */
    private static final String f36872m = "com.google.android.gms.appset.AppSet";

    /* renamed from: n */
    private static final String f36873n = "com.google.android.gms.tasks.OnSuccessListener";

    /* renamed from: o */
    private static final String f36874o = "getAdvertisingIdInfo";

    /* renamed from: p */
    private static final String f36875p = "getClient";

    /* renamed from: q */
    private static final String f36876q = "getAppSetIdInfo";

    /* renamed from: r */
    private static final String f36877r = "addOnSuccessListener";

    /* renamed from: s */
    private static final String f36878s = "getId";

    /* renamed from: t */
    private static final String f36879t = "isLimitAdTrackingEnabled";

    /* renamed from: u */
    private static final String f36880u = "Mediation_Shared_Preferences";

    /* renamed from: v */
    private static final String f36881v = "supersonic_shared_preferen";

    /* renamed from: w */
    private static final String f36882w = "cachedUUID";

    /* renamed from: x */
    private static final String f36883x = "auid";

    /* renamed from: y */
    private static final String f36884y = "unityads-installinfo";

    /* renamed from: z */
    private static final String f36885z = "unityads-idfi";

    /* renamed from: b */
    private String f36886b = null;

    /* renamed from: c */
    private String f36887c = null;

    /* renamed from: d */
    private String f36888d = null;

    /* renamed from: e */
    private String f36889e = "";

    /* renamed from: f */
    private boolean f36890f = false;

    /* renamed from: g */
    private String f36891g = "";

    /* renamed from: h */
    private volatile String f36892h;

    /* renamed from: i */
    private volatile String f36893i;

    /* renamed from: com.ironsource.o5$a */
    public class a implements InvocationHandler {
        public a() {
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            Object obj2;
            if (objArr != null) {
                try {
                    if (objArr.length > 0 && (obj2 = objArr[0]) != null) {
                        String obj3 = obj2.getClass().getMethod(C5212o5.f36878s, null).invoke(objArr[0], null).toString();
                        if (!TextUtils.isEmpty(obj3)) {
                            C5212o5.this.f36891g = obj3;
                            return null;
                        }
                    }
                } catch (Exception e) {
                    C3327C4.m17884d().m17887a(e);
                }
            }
            return null;
        }
    }

    /* renamed from: N */
    private String m23202N(Context context) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Object m23204P = m23204P(context);
        return m23204P.getClass().getMethod(f36878s, null).invoke(m23204P, null).toString();
    }

    /* renamed from: O */
    private void m23203O(Context context) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Object invoke = AppSet.class.getMethod(f36875p, Context.class).invoke(AppSet.class, context);
        Object invoke2 = invoke.getClass().getMethod(f36876q, null).invoke(invoke, null);
        invoke2.getClass().getMethod(f36877r, OnSuccessListener.class).invoke(invoke2, Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{OnSuccessListener.class}, new a()));
    }

    /* renamed from: P */
    private Object m23204P(Context context) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        return AdvertisingIdClient.class.getMethod(f36874o, Context.class).invoke(AdvertisingIdClient.class, context);
    }

    /* renamed from: Q */
    private String m23205Q(Context context) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Object m23204P = m23204P(context);
        return String.valueOf(((Boolean) m23204P.getClass().getMethod("isLimitAdTrackingEnabled", null).invoke(m23204P, null)).booleanValue());
    }

    /* renamed from: R */
    private String m23206R(Context context) {
        try {
            return C5423xa.m24689a(context, "Mediation_Shared_Preferences", f36864A, "");
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return "";
        }
    }

    /* renamed from: S */
    private long m23207S(Context context) {
        try {
            return Long.parseLong(C5423xa.m24689a(context, "Mediation_Shared_Preferences", f36865B, String.valueOf(-1L)));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return -1L;
        }
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: A */
    public int mo19111A(Context context) {
        return context.getResources().getConfiguration().orientation;
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: B */
    public String mo19112B(Context context) {
        return context.getResources().getConfiguration().locale.getCountry();
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: C */
    public File mo19113C(Context context) {
        return context.getCacheDir();
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: D */
    public boolean mo19114D(Context context) {
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int intExtra = registerReceiver != null ? registerReceiver.getIntExtra("status", -1) : -1;
        return intExtra == 2 || intExtra == 5;
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: E */
    public int mo19115E(Context context) {
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver != null) {
            return registerReceiver.getIntExtra("plugged", -1);
        }
        return -1;
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: F */
    public float mo19116F(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        try {
            return audioManager.getStreamVolume(3) / audioManager.getStreamMaxVolume(3);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return -1.0f;
        }
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: G */
    public String mo19117G(Context context) {
        try {
            return C5423xa.m24688a(context, f36868E, (String) null);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return null;
        }
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: H */
    public String mo19118H(Context context) {
        TelephonyManager telephonyManager;
        return (context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) ? "" : telephonyManager.getNetworkCountryIso();
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: I */
    public String mo19119I(Context context) {
        C5105l5 c5105l5 = C5105l5.f35448a;
        if (c5105l5.m22244b()) {
            try {
                if (!c5105l5.m22242a()) {
                    return m23202N(context);
                }
                if (this.f36893i != null) {
                    return this.f36893i;
                }
                String m23202N = m23202N(context);
                if (TextUtils.isEmpty(m23202N)) {
                    return m23202N;
                }
                this.f36893i = m23202N;
                return m23202N;
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
            }
        }
        return null;
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: J */
    public boolean mo19120J(Context context) {
        try {
            return ((PowerManager) context.getSystemService("power")).isPowerSaveMode();
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return false;
        }
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: K */
    public int mo19121K(Context context) {
        return ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: L */
    public String mo19122L(Context context) {
        try {
            ResolveInfo resolveActivity = context.getPackageManager().resolveActivity(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME"), C1848C.DEFAULT_BUFFER_SEGMENT_SIZE);
            if (resolveActivity != null) {
                return resolveActivity.activityInfo.packageName;
            }
            return null;
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            return null;
        }
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: M */
    public int mo19123M(Context context) {
        if (context instanceof Activity) {
            return ((Activity) context).getRequestedOrientation();
        }
        return -1;
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: b */
    public boolean mo19131b(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            if (displayMetrics.widthPixels / displayMetrics.density >= 600.0f) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: c */
    public Long mo19133c(ActivityManager.MemoryInfo memoryInfo) {
        if (memoryInfo == null) {
            return null;
        }
        return Long.valueOf(memoryInfo.availMem);
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: d */
    public String mo19135d() {
        String id = TimeZone.getDefault().getID();
        return id != null ? id : "";
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: e */
    public int mo19137e() {
        return Build.VERSION.SDK_INT;
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: f */
    public boolean mo19140f(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return false;
        }
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: g */
    public File mo19142g(Context context) {
        return context.getExternalFilesDir(null);
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: h */
    public long mo19143h() {
        return m23208a(Environment.getDataDirectory());
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: i */
    public boolean mo19146i(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "stay_on_while_plugged_in", 0) != 0;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return false;
        }
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: j */
    public boolean mo19148j() {
        try {
            if ("mounted".equals(Environment.getExternalStorageState())) {
                if (Environment.isExternalStorageRemovable()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return false;
        }
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: k */
    public int mo19149k() {
        return Resources.getSystem().getDisplayMetrics().widthPixels;
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: l */
    public String mo19152l() {
        return Build.MODEL;
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: m */
    public int mo19153m() {
        return -(TimeZone.getDefault().getOffset(mo19124a()) / 60000);
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: n */
    public String mo19155n(Context context) {
        if (context == null) {
            return "";
        }
        int mo19123M = mo19123M(context);
        if (mo19123M == 0) {
            return C5126m4.i.f35922F;
        }
        if (mo19123M == 1) {
            return C5126m4.i.f35924G;
        }
        if (mo19123M == 11) {
            return C5126m4.i.f35922F;
        }
        if (mo19123M == 12) {
            return C5126m4.i.f35924G;
        }
        switch (mo19123M) {
            case 6:
            case 8:
                return C5126m4.i.f35922F;
            case 7:
            case 9:
                return C5126m4.i.f35924G;
            default:
                return "none";
        }
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: o */
    public ActivityManager.MemoryInfo mo19158o(Context context) {
        if (context == null || !C4957dc.m21521o0().mo20259h().mo18082d()) {
            return null;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        if (activityManager == null) {
            return null;
        }
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo;
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: p */
    public boolean mo19160p() {
        return m23212b(AndroidStaticDeviceInfoDataSource.BINARY_SU);
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: q */
    public String mo19161q() {
        return Build.MANUFACTURER;
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: r */
    public long mo19164r(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        if (activityManager == null) {
            return -1L;
        }
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: s */
    public String mo19166s(Context context) {
        return mo19131b(context) ? "Tablet" : "Phone";
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: t */
    public String mo19168t() {
        try {
            return System.getProperty("os.arch");
        } catch (SecurityException e) {
            IronLog.INTERNAL.error(e.getMessage());
            return null;
        }
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: u */
    public int mo19169u(Context context) {
        if (context != null) {
            return Settings.System.getInt(context.getContentResolver(), "screen_brightness", -1);
        }
        return -1;
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: v */
    public String mo19170v(Context context) {
        TelephonyManager telephonyManager;
        return (context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) ? "" : telephonyManager.getNetworkOperatorName();
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: w */
    public String mo19171w(Context context) {
        try {
            return C5423xa.m24688a(context, "IABTCF_TCString", (String) null);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return null;
        }
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: x */
    public boolean mo19172x(Context context) {
        return Settings.System.getInt(context.getContentResolver(), "accelerometer_rotation", 0) != 1;
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: y */
    public String mo19173y(Context context) {
        return Locale.getDefault().toString();
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: z */
    public String mo19174z(Context context) {
        if (!C5105l5.f35448a.m22246c()) {
            return "";
        }
        try {
            m23203O(context);
            return !TextUtils.isEmpty(this.f36891g) ? this.f36891g : "";
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return "";
        }
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: a */
    public long mo19124a() {
        return Calendar.getInstance(TimeZone.getDefault()).getTime().getTime();
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: c */
    public int mo19132c() {
        return Resources.getSystem().getDisplayMetrics().heightPixels;
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: e */
    public synchronized String mo19138e(Context context) {
        if (!TextUtils.isEmpty(this.f36887c)) {
            return this.f36887c;
        }
        if (context == null) {
            return "";
        }
        String m24689a = C5423xa.m24689a(context, "supersonic_shared_preferen", "auid", "");
        this.f36887c = m24689a;
        if (TextUtils.isEmpty(m24689a)) {
            String uuid = UUID.randomUUID().toString();
            this.f36887c = uuid;
            C5423xa.m24691b(context, "supersonic_shared_preferen", "auid", uuid);
        }
        return this.f36887c;
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: g */
    public long mo19141g() {
        if (mo19148j()) {
            return m23208a(Environment.getExternalStorageDirectory());
        }
        return 0L;
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: l */
    public int mo19151l(Context context) {
        try {
            Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int intExtra = registerReceiver != null ? registerReceiver.getIntExtra("level", -1) : 0;
            int intExtra2 = registerReceiver != null ? registerReceiver.getIntExtra("scale", -1) : 0;
            if (intExtra != -1 && intExtra2 != -1) {
                return (int) ((intExtra / intExtra2) * 100.0f);
            }
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        return -1;
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: m */
    public File mo19154m(Context context) {
        return context.getExternalCacheDir();
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: p */
    public int mo19159p(Context context) {
        int mo19121K = mo19121K(context);
        int mo19111A = mo19111A(context);
        return (((mo19121K == 0 || mo19121K == 2) && mo19111A == 2) || ((mo19121K == 1 || mo19121K == 3) && mo19111A == 1)) ? 2 : 1;
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: q */
    public boolean mo19162q(Context context) {
        return context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: d */
    public String mo19136d(Context context) {
        return context.getResources().getConfiguration().locale.getLanguage();
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: h */
    public boolean mo19144h(Context context) {
        try {
            for (String str : context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions) {
                if (str.equalsIgnoreCase(f36870k)) {
                    return true;
                }
            }
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
        }
        return false;
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: k */
    public File mo19150k(Context context) {
        return context.getFilesDir();
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: t */
    public int mo19167t(Context context) {
        try {
            return C5423xa.m24685a(context, f36866C, -1);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return -1;
        }
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: c */
    public String mo19134c(Context context) {
        try {
            if (C5105l5.f35448a.m22242a()) {
                if (this.f36892h == null) {
                    String m23205Q = m23205Q(context);
                    if (TextUtils.isEmpty(m23205Q)) {
                        return m23205Q;
                    }
                    this.f36892h = m23205Q;
                    return m23205Q;
                }
                return this.f36892h;
            }
            return m23205Q(context);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return null;
        }
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: f */
    public String mo19139f() {
        return "android";
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: s */
    public String mo19165s() {
        try {
            if (this.f36889e.isEmpty()) {
                return m23206R(ContextProvider.getInstance().getApplicationContext());
            }
            return this.f36889e;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return "";
        }
    }

    /* renamed from: a */
    private long m23208a(File file) {
        StatFs statFs = new StatFs(file.getPath());
        return (statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong()) / 1048576;
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: b */
    public Boolean mo19130b(ActivityManager.MemoryInfo memoryInfo) {
        if (memoryInfo == null) {
            return null;
        }
        return Boolean.valueOf(memoryInfo.lowMemory);
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: i */
    public String mo19145i() {
        return Build.VERSION.RELEASE;
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: o */
    public int mo19157o() {
        return mo19149k();
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: r */
    public float mo19163r() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    /* renamed from: b */
    private boolean m23212b(String str) {
        try {
            String[] strArr = {"/sbin/", "/system/bin/", "/system/xbin/", "/data/local/xbin/", "/data/local/bin/", "/system/sd/xbin/", "/system/bin/failsafe/", "/data/local/"};
            for (int i = 0; i < 8; i++) {
                if (new File(strArr[i] + str).exists()) {
                    return true;
                }
            }
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
        }
        return false;
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: j */
    public String mo19147j(Context context) {
        if (!TextUtils.isEmpty(this.f36888d)) {
            return this.f36888d;
        }
        if (context == null) {
            return null;
        }
        String m24689a = C5423xa.m24689a(context, "unityads-installinfo", "unityads-idfi", (String) null);
        this.f36888d = m24689a;
        return m24689a;
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: n */
    public boolean mo19156n() {
        return this.f36890f;
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: a */
    public Long mo19126a(ActivityManager.MemoryInfo memoryInfo) {
        if (memoryInfo == null) {
            return null;
        }
        return Long.valueOf(memoryInfo.threshold);
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: a */
    public long mo19125a(String str) {
        return m23208a(new File(str));
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: a */
    public boolean mo19128a(Activity activity) {
        int systemUiVisibility = activity.getWindow().getDecorView().getSystemUiVisibility();
        return (systemUiVisibility | 4096) == systemUiVisibility || (systemUiVisibility | 2048) == systemUiVisibility;
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: a */
    public synchronized String mo19127a(Context context) {
        if (!TextUtils.isEmpty(this.f36886b)) {
            return this.f36886b;
        }
        if (C5423xa.m24690a(context, "Mediation_Shared_Preferences", InterfaceC3528N7.f29016a, true)) {
            String m24689a = C5423xa.m24689a(context, "Mediation_Shared_Preferences", f36882w, "");
            if (TextUtils.isEmpty(m24689a)) {
                String uuid = UUID.randomUUID().toString();
                this.f36886b = uuid;
                C5423xa.m24691b(context, "Mediation_Shared_Preferences", f36882w, uuid);
            } else {
                this.f36886b = m24689a;
            }
        }
        return this.f36886b;
    }

    @Override // com.ironsource.InterfaceC3528N7
    /* renamed from: b */
    public int mo19129b() {
        return mo19132c();
    }

    /* renamed from: b */
    private void m23211b(Context context, long j) {
        try {
            C5423xa.m24691b(context, "Mediation_Shared_Preferences", f36865B, String.valueOf(j));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    @Override // com.ironsource.InterfaceC3528N7.a
    /* renamed from: a */
    public void mo19175a(Context context, long j) {
        if (context != null) {
            if (!new C3501Lg(new InterfaceC3363E4.a()).m18975a(m23207S(context), j)) {
                this.f36889e = m23206R(context);
                this.f36890f = !r0.isEmpty();
            }
            if (this.f36889e.isEmpty()) {
                try {
                    String defaultUserAgent = WebSettings.getDefaultUserAgent(context);
                    this.f36889e = defaultUserAgent;
                    m23209a(context, defaultUserAgent);
                    if (j > 0) {
                        m23211b(context, System.currentTimeMillis());
                    }
                } catch (Exception e) {
                    C3327C4.m17884d().m17887a(e);
                    IronLog.INTERNAL.error(e.toString());
                }
            }
        }
    }

    /* renamed from: a */
    private void m23209a(Context context, String str) {
        try {
            C5423xa.m24691b(context, "Mediation_Shared_Preferences", f36864A, str);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }
}

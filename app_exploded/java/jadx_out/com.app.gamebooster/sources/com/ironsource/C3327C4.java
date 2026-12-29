package com.ironsource;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.C5126m4;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.logger.IronLog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.lang.Thread;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.commons.p027io.IOUtils;
import org.json.JSONObject;

/* renamed from: com.ironsource.C4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3327C4 {

    /* renamed from: k */
    private static final String f28192k = "1.0.6";

    /* renamed from: l */
    public static String f28193l = "";

    /* renamed from: a */
    private final InterfaceC3528N7 f28194a;

    /* renamed from: b */
    private String f28195b;

    /* renamed from: c */
    private String f28196c;

    /* renamed from: d */
    private String f28197d;

    /* renamed from: e */
    private String f28198e;

    /* renamed from: f */
    private ContextProvider f28199f;

    /* renamed from: g */
    public Thread.UncaughtExceptionHandler f28200g;

    /* renamed from: h */
    public String f28201h;

    /* renamed from: i */
    private String f28202i;

    /* renamed from: j */
    private boolean f28203j;

    /* renamed from: com.ironsource.C4$a */
    public class a implements InterfaceC4906b {
        public a() {
        }

        @Override // com.ironsource.InterfaceC4906b
        /* renamed from: a */
        public void mo17891a() {
            Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
            StringBuilder sb = new StringBuilder(128);
            for (Thread thread : allStackTraces.keySet()) {
                StackTraceElement[] stackTrace = thread.getStackTrace();
                if (stackTrace != null && stackTrace.length > 0) {
                    sb.append("*** Thread Name ");
                    sb.append(thread.getName());
                    sb.append(" Thread ID ");
                    sb.append(thread.getId());
                    sb.append(" (");
                    sb.append(thread.getState().toString());
                    sb.append(") ***\n");
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        sb.append(stackTraceElement.toString());
                        sb.append(" ");
                        sb.append(thread.getState().toString());
                        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                    }
                }
            }
            C3327C4.f28193l = sb.toString();
        }

        @Override // com.ironsource.InterfaceC4906b
        /* renamed from: b */
        public void mo17892b() {
        }
    }

    /* renamed from: com.ironsource.C4$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f28205a;

        /* renamed from: b */
        final /* synthetic */ String f28206b;

        public b(Context context, String str) {
            this.f28205a = context;
            this.f28206b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String mo19119I = C3327C4.this.f28194a.mo19119I(this.f28205a);
                if (!TextUtils.isEmpty(mo19119I)) {
                    C3327C4.this.f28196c = mo19119I;
                }
                String mo19134c = C3327C4.this.f28194a.mo19134c(this.f28205a);
                if (!TextUtils.isEmpty(mo19134c)) {
                    C3327C4.this.f28198e = mo19134c;
                }
                SharedPreferences.Editor edit = this.f28205a.getSharedPreferences("CRep", 0).edit();
                edit.putString("String1", C3327C4.this.f28196c);
                edit.putString("sId", this.f28206b);
                edit.apply();
            } catch (Exception e) {
                IronLog.INTERNAL.error(e.toString());
            }
        }
    }

    /* renamed from: com.ironsource.C4$c */
    public class c extends RunnableC3345D4 {
        public c(JSONObject jSONObject) {
            super(jSONObject);
        }
    }

    @SuppressLint({"StaticFieldLeak"})
    /* renamed from: com.ironsource.C4$d */
    public static class d {

        /* renamed from: a */
        static volatile C3327C4 f28209a = new C3327C4(0);

        private d() {
        }
    }

    public /* synthetic */ C3327C4(int i) {
        this();
    }

    /* renamed from: e */
    public String m17890e() {
        return this.f28202i;
    }

    private C3327C4() {
        this.f28203j = false;
        this.f28194a = C4957dc.m21521o0().mo20255a();
        this.f28199f = ContextProvider.getInstance();
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        this.f28200g = defaultUncaughtExceptionHandler;
        this.f28202i = " ";
        this.f28201h = "https://o-crash.mediation.unity3d.com/reporter";
        Thread.setDefaultUncaughtExceptionHandler(new C3291A4(defaultUncaughtExceptionHandler));
    }

    /* renamed from: c */
    public static List<C3760a6> m17882c() {
        return null;
    }

    /* renamed from: d */
    public static C3327C4 m17884d() {
        return d.f28209a;
    }

    /* renamed from: a */
    public void m17888a(HashSet<String> hashSet, String str, String str2, boolean z, String str3, int i, boolean z2) {
        Context applicationContext = this.f28199f.getApplicationContext();
        if (applicationContext != null) {
            Log.d("automation_log", "init ISCrashReporter");
            if (!TextUtils.isEmpty(str2)) {
                this.f28202i = str2;
            }
            if (!TextUtils.isEmpty(str)) {
                this.f28201h = str;
            }
            this.f28197d = str3;
            if (z) {
                new C3753a(i).m20399a(z2).m20402b(true).m20397a(new a()).start();
            }
            m17880a(applicationContext, hashSet);
            new Thread(new b(applicationContext, str3)).start();
        }
        this.f28203j = true;
        IronLog.INTERNAL.verbose("initialized");
    }

    /* renamed from: b */
    public String m17889b() {
        return f28192k;
    }

    /* renamed from: a */
    public void m17887a(Throwable th) {
        IronLog.INTERNAL.verbose("isInitialized=" + this.f28203j);
        if (!this.f28203j || th == null) {
            return;
        }
        new C3760a6(new C3309B4(th).m17798b(), "" + System.currentTimeMillis(), "Caught_IS_Crash").m20415a();
    }

    /* renamed from: a */
    private void m17880a(Context context, HashSet<String> hashSet) {
        String m17879a = m17879a(m17886a());
        if (m17879a.equals("none")) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("CRep", 0);
        String string = sharedPreferences.getString("String1", this.f28196c);
        String string2 = sharedPreferences.getString("sId", this.f28197d);
        List<C3760a6> m19659b = C3632T4.m19659b();
        IronLog.INTERNAL.verbose("reportList size " + m19659b.size());
        for (C3760a6 c3760a6 : m19659b) {
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
            String m20416b = c3760a6.m20416b();
            String m20419e = c3760a6.m20419e();
            String m20418d = c3760a6.m20418d();
            String packageName = context.getPackageName();
            JSONObject jsonObjectInit2 = IronSourceNetworkBridge.jsonObjectInit();
            try {
                ActivityManager.MemoryInfo mo19158o = this.f28194a.mo19158o(context);
                if (mo19158o != null) {
                    jsonObjectInit2.put("availRam", this.f28194a.mo19133c(mo19158o));
                    jsonObjectInit2.put(C4933c7.f34744x, this.f28194a.mo19130b(mo19158o));
                    jsonObjectInit2.put("mThreshold", this.f28194a.mo19126a(mo19158o));
                }
                String mo19168t = this.f28194a.mo19168t();
                if (mo19168t != null) {
                    jsonObjectInit2.put(C4933c7.f34750z, mo19168t);
                }
                jsonObjectInit2.put("crashDate", m20416b);
                jsonObjectInit2.put("stacktraceCrash", m20419e);
                jsonObjectInit2.put("crashType", m20418d);
                jsonObjectInit2.put("CrashReporterVersion", f28192k);
                jsonObjectInit2.put(C5126m4.j.f36063q, "9.8.0");
                jsonObjectInit2.put(C5126m4.j.f36072x, this.f28194a.mo19136d(context));
                jsonObjectInit2.put("appVersion", C3647U1.m19832b(context, packageName));
                jsonObjectInit2.put(C5126m4.j.f36057n, this.f28194a.mo19145i());
                jsonObjectInit2.put("network", m17879a);
                jsonObjectInit2.put(C5126m4.j.f36061p, this.f28194a.mo19137e());
                jsonObjectInit2.put("deviceModel", this.f28194a.mo19152l());
                jsonObjectInit2.put("totalRam", this.f28194a.mo19164r(context));
                jsonObjectInit2.put(C5199nb.f36730o, this.f28194a.mo19139f());
                jsonObjectInit2.put("advertisingId", string);
                jsonObjectInit2.put("deviceOEM", this.f28194a.mo19161q());
                jsonObjectInit2.put("systemProperties", System.getProperties());
                jsonObjectInit2.put("bundleId", packageName);
                jsonObjectInit2.put("sId", string2);
                if (!TextUtils.isEmpty(this.f28198e)) {
                    jsonObjectInit2.put(C5126m4.j.f36018M, Boolean.parseBoolean(this.f28198e));
                }
                if (hashSet == null || hashSet.isEmpty()) {
                    jsonObjectInit = jsonObjectInit2;
                } else {
                    Iterator<String> it = hashSet.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        try {
                            if (jsonObjectInit2.has(next)) {
                                jsonObjectInit.put(next, jsonObjectInit2.opt(next));
                            }
                        } catch (Exception e) {
                            IronLog.INTERNAL.error(e.toString());
                        }
                    }
                }
            } catch (Exception unused) {
            }
            if (jsonObjectInit.length() == 0) {
                Log.d("ISCrashReport", " Is Empty");
            } else {
                new Thread(new c(jsonObjectInit)).start();
            }
        }
        C3632T4.m19656a();
    }

    /* renamed from: a */
    public Context m17886a() {
        return this.f28199f.getApplicationContext();
    }

    /* renamed from: a */
    private String m17879a(Context context) {
        ConnectivityManager connectivityManager;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return "none";
        }
        try {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities == null) {
                return "none";
            }
            if (networkCapabilities.hasTransport(1)) {
                return C5047i4.f35225b;
            }
            return networkCapabilities.hasTransport(0) ? C5047i4.f35230g : "none";
        } catch (Exception e) {
            IronLog.INTERNAL.error(e.toString());
            return "none";
        }
    }
}

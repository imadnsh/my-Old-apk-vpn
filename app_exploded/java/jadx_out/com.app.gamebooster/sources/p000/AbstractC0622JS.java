package p000;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.react.bridge.DefaultJSExceptionHandler;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.JavascriptException;
import com.facebook.react.devsupport.HMRClient;
import com.facebook.react.modules.core.RCTNativeAppEventEmitter;
import com.facebook.react.runtime.ReactHostImpl;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Set;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;

/* renamed from: JS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0622JS implements InterfaceC0096BS {

    /* renamed from: a */
    public final Context f7141a;

    /* renamed from: b */
    public final C9893Wz1 f7142b;

    /* renamed from: c */
    public final String f7143c;

    /* renamed from: d */
    public final C0495HS f7144d;

    /* renamed from: e */
    public final C10251bA2 f7145e;

    /* renamed from: f */
    public ReactContext f7146f;

    /* renamed from: g */
    public final SharedPreferencesOnSharedPreferenceChangeListenerC7806oS f7147g;

    /* renamed from: h */
    public final C8438xS f7148h;

    /* renamed from: i */
    public String f7149i;

    /* renamed from: j */
    public C12425oZ1[] f7150j;

    /* renamed from: k */
    public U10 f7151k;

    /* renamed from: l */
    public final C14041yS1 f7152l;

    /* renamed from: m */
    public final C7623lf f7153m;

    /* renamed from: n */
    public final LinkedHashMap f7154n;

    /* renamed from: o */
    public final File f7155o;

    /* renamed from: p */
    public final DefaultJSExceptionHandler f7156p;

    /* renamed from: q */
    public C1320Ts f7157q;

    /* renamed from: r */
    public AlertDialog f7158r;

    /* renamed from: s */
    public C0495HS f7159s;

    /* renamed from: t */
    public boolean f7160t;

    /* renamed from: u */
    public boolean f7161u;

    /* renamed from: v */
    public boolean f7162v;

    /* renamed from: w */
    public boolean f7163w;

    /* renamed from: x */
    public final ArrayList f7164x;

    public AbstractC0622JS(Context context, C9893Wz1 c9893Wz1, String str) {
        this.f7141a = context;
        this.f7142b = c9893Wz1;
        this.f7143c = str;
        this.f7144d = null;
        this.f7145e = null;
        C7983qq c7983qq = (C7983qq) this;
        SharedPreferencesOnSharedPreferenceChangeListenerC7806oS sharedPreferencesOnSharedPreferenceChangeListenerC7806oS = new SharedPreferencesOnSharedPreferenceChangeListenerC7806oS(context, new Ow2(c7983qq));
        this.f7147g = sharedPreferencesOnSharedPreferenceChangeListenerC7806oS;
        this.f7148h = new C8438xS(sharedPreferencesOnSharedPreferenceChangeListenerC7806oS, context, sharedPreferencesOnSharedPreferenceChangeListenerC7806oS.f53998c);
        this.f7152l = new C14041yS1(new C0162CS(c7983qq));
        this.f7153m = new C7623lf(c7983qq, 3);
        this.f7154n = new LinkedHashMap();
        this.f7156p = new DefaultJSExceptionHandler();
        this.f7164x = new ArrayList();
        this.f7155o = new File(context.getFilesDir(), "BridgelessReactNativeDevBundle.js");
        String lowerCase = "Bridgeless".toLowerCase(Locale.ROOT);
        AbstractC10379bz0.m10864p(lowerCase, "toLowerCase(...)");
        AbstractC10379bz0.m10864p(context.getDir(lowerCase.concat("_dev_js_split_bundles"), 0), "getDir(...)");
        mo611j(true);
        this.f7144d = new C0495HS(c9893Wz1, false);
        C0162CS c0162cs = new C0162CS(c7983qq);
        C10251bA2 c10251bA2 = new C10251bA2();
        c10251bA2.f21691a = c0162cs;
        this.f7145e = c10251bA2;
    }

    @Override // p000.InterfaceC0096BS
    /* renamed from: A */
    public final void mo600A() {
        ReactContext reactContext = this.f7146f;
        String string = this.f7141a.getString(2131951751);
        C8438xS c8438xS = this.f7148h;
        c8438xS.getClass();
        c8438xS.f60380d.newCall(new Request.Builder().url(String.format(Locale.US, "http://%s/open-debugger?device=%s", Arrays.copyOf(new Object[]{c8438xS.f60379c.m7123Y(), Uri.encode(c8438xS.m35751b())}, 2))).method("POST", RequestBody.INSTANCE.create((MediaType) null, "")).build()).enqueue(new C10251bA2(reactContext, string));
    }

    @Override // p000.InterfaceC0096BS
    /* renamed from: B */
    public final void mo601B(InterfaceC10988fk1 interfaceC10988fk1) {
        C8438xS c8438xS = this.f7148h;
        c8438xS.getClass();
        C11151gk1 c11151gk1 = c8438xS.f60382f;
        String m7123Y = c8438xS.f60379c.m7123Y();
        c11151gk1.getClass();
        c11151gk1.f45795a.newCall(new Request.Builder().url(String.format(Locale.US, "http://%s/status", Arrays.copyOf(new Object[]{m7123Y}, 1))).build()).enqueue(new C13893xZ1(interfaceC10988fk1, 23));
    }

    /* renamed from: C */
    public final void m3797C() {
        UiThreadUtil.assertOnUiThread();
        boolean z = this.f7163w;
        C8438xS c8438xS = this.f7148h;
        C0495HS c0495hs = this.f7144d;
        C7623lf c7623lf = this.f7153m;
        C14041yS1 c14041yS1 = this.f7152l;
        Context context = this.f7141a;
        boolean z2 = false;
        if (!z) {
            C0495HS c0495hs2 = this.f7159s;
            if (c0495hs2 != null) {
                UiThreadUtil.runOnUiThread(new RunnableC7710n(z2, c0495hs2, 2));
            }
            if (this.f7162v) {
                SensorManager sensorManager = c14041yS1.f61156e;
                if (sensorManager != null) {
                    sensorManager.unregisterListener(c14041yS1);
                }
                c14041yS1.f61156e = null;
                this.f7162v = false;
            }
            if (this.f7161u) {
                context.unregisterReceiver(c7623lf);
                this.f7161u = false;
            }
            mo608g();
            AlertDialog alertDialog = this.f7158r;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
            this.f7158r = null;
            if (c0495hs != null) {
                UiThreadUtil.runOnUiThread(new RunnableC7512k5(c0495hs, 25));
            }
            c8438xS.getClass();
            new AsyncTaskC8237uS(c8438xS, 1).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            return;
        }
        C0495HS c0495hs3 = this.f7159s;
        if (c0495hs3 != null) {
            UiThreadUtil.runOnUiThread(new RunnableC7710n(this.f7147g.f53997b.getBoolean("fps_debug", false), c0495hs3, 2));
        }
        if (!this.f7162v) {
            Object systemService = context.getSystemService("sensor");
            AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
            SensorManager sensorManager2 = (SensorManager) systemService;
            c14041yS1.getClass();
            Sensor defaultSensor = sensorManager2.getDefaultSensor(1);
            if (defaultSensor != null) {
                c14041yS1.f61156e = sensorManager2;
                c14041yS1.f61157f = -1L;
                sensorManager2.registerListener(c14041yS1, defaultSensor, 2);
                c14041yS1.f61159h = 0L;
                c14041yS1.f61158g = 0;
                c14041yS1.f61153b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                c14041yS1.f61154c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                c14041yS1.f61155d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
            this.f7162v = true;
        }
        if (!this.f7161u) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(context.getPackageName() + ".RELOAD_APP_ACTION");
            if (Build.VERSION.SDK_INT < 34 || context.getApplicationInfo().targetSdkVersion < 34) {
                context.registerReceiver(c7623lf, intentFilter);
            } else {
                context.registerReceiver(c7623lf, intentFilter, 2);
            }
            this.f7161u = true;
        }
        if (this.f7160t && c0495hs != null) {
            UiThreadUtil.runOnUiThread(new RunnableC7579l(29, c0495hs, "Reloading..."));
        }
        String simpleName = getClass().getSimpleName();
        C13316ty2 c13316ty2 = new C13316ty2(this);
        c8438xS.getClass();
        if (c8438xS.f60384h != null) {
            AbstractC13498v50.m35073s("ReactNative", "Packager connection already open, nooping.");
        } else {
            new AsyncTaskC8369wS(c13316ty2, simpleName, c8438xS).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    /* renamed from: D */
    public final void m3798D() {
        if (UiThreadUtil.isOnUiThread()) {
            m3797C();
        } else {
            UiThreadUtil.runOnUiThread(new RunnableC0292ES(this, 1));
        }
    }

    /* renamed from: E */
    public final void m3799E(ReactApplicationContext reactApplicationContext) {
        if (this.f7146f == reactApplicationContext) {
            return;
        }
        this.f7146f = reactApplicationContext;
        C0495HS c0495hs = this.f7159s;
        if (c0495hs != null) {
            UiThreadUtil.runOnUiThread(new RunnableC7710n(false, (Object) c0495hs, 2));
        }
        if (reactApplicationContext != null) {
            AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
            C0495HS c0495hs2 = new C0495HS();
            c0495hs2.f5793a = reactApplicationContext;
            Object systemService = reactApplicationContext.getSystemService("window");
            AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            c0495hs2.f5794b = (WindowManager) systemService;
            this.f7159s = c0495hs2;
        }
        if (reactApplicationContext != null) {
            try {
                URL url = new URL(mo613l());
                String path = url.getPath();
                if (path != null) {
                    path = path.substring(1);
                    AbstractC10379bz0.m10864p(path, "substring(...)");
                }
                ((HMRClient) reactApplicationContext.getJSModule(HMRClient.class)).setup("android", path, url.getHost(), url.getPort() != -1 ? url.getPort() : url.getDefaultPort(), this.f7147g.f53997b.getBoolean("hot_module_replacement", true), url.getProtocol());
            } catch (MalformedURLException e) {
                m3800F(e.getMessage(), e);
            }
        }
        m3798D();
    }

    /* renamed from: F */
    public final void m3800F(String str, Exception exc) {
        AbstractC10379bz0.m10865q(exc, "e");
        AbstractC13498v50.m35063i("ReactNative", "Exception in native call", exc);
        int i = AbstractC12589pZ1.f54910a;
        StackTraceElement[] stackTrace = exc.getStackTrace();
        int length = stackTrace.length;
        C12425oZ1[] c12425oZ1Arr = new C12425oZ1[length];
        for (int i2 = 0; i2 < length; i2++) {
            String className = stackTrace[i2].getClassName();
            String fileName = stackTrace[i2].getFileName();
            String methodName = stackTrace[i2].getMethodName();
            AbstractC10379bz0.m10864p(methodName, "getMethodName(...)");
            c12425oZ1Arr[i2] = new C12425oZ1(className, fileName, methodName, stackTrace[i2].getLineNumber());
        }
        UiThreadUtil.runOnUiThread(new RunnableC1397V5(this, str, c12425oZ1Arr, U10.f15143c, 4));
    }

    @Override // p000.InterfaceC0096BS
    /* renamed from: a */
    public final String mo602a() {
        String absolutePath = this.f7155o.getAbsolutePath();
        AbstractC10379bz0.m10864p(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    @Override // p000.InterfaceC0096BS
    /* renamed from: b */
    public final String mo603b() {
        return this.f7149i;
    }

    @Override // p000.InterfaceC0096BS
    /* renamed from: c */
    public final void mo604c() {
        C8438xS c8438xS = this.f7148h;
        c8438xS.getClass();
        new AsyncTaskC8237uS(c8438xS, 0).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    @Override // p000.InterfaceC0096BS
    /* renamed from: d */
    public final boolean mo605d() {
        return this.f7163w;
    }

    @Override // p000.InterfaceC0096BS
    /* renamed from: e */
    public final void mo606e(String str, InterfaceC8102sS interfaceC8102sS) {
        AbstractC10379bz0.m10865q(interfaceC8102sS, "optionHandler");
        this.f7154n.put(str, interfaceC8102sS);
    }

    @Override // p000.InterfaceC0096BS
    /* renamed from: f */
    public final void mo607f(boolean z) {
        if (this.f7163w) {
            UiThreadUtil.runOnUiThread(new RunnableC0229DS(this, z, 0));
        }
    }

    @Override // p000.InterfaceC0096BS
    /* renamed from: g */
    public final void mo608g() {
        C1320Ts c1320Ts = this.f7157q;
        if (c1320Ts != null) {
            c1320Ts.mo435N();
        }
    }

    @Override // p000.InterfaceC0096BS
    public final Activity getCurrentActivity() {
        return this.f7142b.m8097a();
    }

    @Override // p000.InterfaceC0096BS
    /* renamed from: h */
    public final void mo609h() {
    }

    @Override // com.facebook.react.bridge.JSExceptionHandler
    public final void handleException(Exception exc) {
        AbstractC10379bz0.m10865q(exc, "e");
        if (!this.f7163w) {
            this.f7156p.handleException(exc);
            return;
        }
        String message = exc.getMessage();
        if (message == null) {
            message = "Exception in native call from JS";
        }
        StringBuilder sb = new StringBuilder(message);
        for (Throwable cause = exc.getCause(); cause != null; cause = cause.getCause()) {
            sb.append("\n\n");
            sb.append(cause.getMessage());
        }
        if (!(exc instanceof JavascriptException)) {
            m3800F(sb.toString(), exc);
        } else {
            AbstractC13498v50.m35063i("ReactNative", "Exception in native call from JS", exc);
            UiThreadUtil.runOnUiThread(new RunnableC1397V5(this, exc.getMessage(), new C12425oZ1[0], U10.f15142b, 4));
        }
    }

    @Override // p000.InterfaceC0096BS
    /* renamed from: i */
    public final Pair mo610i(Pair pair) {
        Iterator it = this.f7164x.iterator();
        if (it.hasNext()) {
            throw GD0.m2522d(it);
        }
        return pair;
    }

    @Override // p000.InterfaceC0096BS
    /* renamed from: j */
    public final void mo611j(boolean z) {
        this.f7163w = z;
        m3798D();
    }

    @Override // p000.InterfaceC0096BS
    /* renamed from: k */
    public final U10 mo612k() {
        return this.f7151k;
    }

    @Override // p000.InterfaceC0096BS
    /* renamed from: l */
    public final String mo613l() {
        String str = this.f7143c;
        if (str == null) {
            return "";
        }
        C8438xS c8438xS = this.f7148h;
        c8438xS.getClass();
        EnumC8172tS[] enumC8172tSArr = EnumC8172tS.f57701a;
        String m35750a = C8438xS.m35750a(c8438xS, str, null, 28);
        return m35750a == null ? "" : m35750a;
    }

    @Override // p000.InterfaceC0096BS
    /* renamed from: m */
    public final void mo614m(View view) {
    }

    @Override // p000.InterfaceC0096BS
    /* renamed from: n */
    public final void mo615n() {
        C10251bA2 c10251bA2 = this.f7145e;
        if (c10251bA2 != null) {
            UiThreadUtil.runOnUiThread(new RunnableC12416oV0(c10251bA2, 18));
        }
    }

    @Override // p000.InterfaceC0096BS
    /* renamed from: o */
    public final View mo616o() {
        boolean z;
        C9893Wz1 c9893Wz1 = this.f7142b;
        Activity m8097a = c9893Wz1.m8097a();
        if (m8097a == null) {
            return null;
        }
        ReactHostImpl reactHostImpl = c9893Wz1.f17344a;
        synchronized (reactHostImpl.f26812j) {
            try {
                HashSet hashSet = reactHostImpl.f26812j;
                z = false;
                if (hashSet == null || !hashSet.isEmpty()) {
                    Iterator it = hashSet.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (AbstractC10379bz0.m10859k(((C11887lC1) it.next()).f51402a.getModuleName(), "LogBox")) {
                            z = true;
                            break;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            return null;
        }
        C11887lC1 c11887lC1 = new C11887lC1(m8097a, "LogBox", new Bundle());
        c11887lC1.m32160b(new C12050mC1(m8097a, c11887lC1));
        c11887lC1.m32159a(c9893Wz1.f17344a);
        c11887lC1.m32162d();
        return (ViewGroup) c11887lC1.f51404c.get();
    }

    @Override // p000.InterfaceC0096BS
    /* renamed from: p */
    public final void mo617p() {
        if (this.f7163w) {
            UiThreadUtil.runOnUiThread(new RunnableC0292ES(this, 0));
        }
    }

    @Override // p000.InterfaceC0096BS
    /* renamed from: q */
    public final void mo618q() {
        if (this.f7163w) {
            C8438xS c8438xS = this.f7148h;
            if (c8438xS.f60385i != null) {
                AbstractC13498v50.m35073s("ReactNative", "Inspector connection already open, nooping.");
            } else {
                new AsyncTaskC8237uS(c8438xS, 2).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            }
        }
    }

    @Override // p000.InterfaceC0096BS
    /* renamed from: r */
    public final C12425oZ1[] mo619r() {
        return this.f7150j;
    }

    @Override // p000.InterfaceC0096BS
    /* renamed from: s */
    public final ReactContext mo620s() {
        return this.f7146f;
    }

    @Override // p000.InterfaceC0096BS
    /* renamed from: t */
    public final void mo621t(String str, InterfaceC0030AS interfaceC0030AS) {
        C10251bA2 c10251bA2 = this.f7145e;
        if (c10251bA2 != null) {
            UiThreadUtil.runOnUiThread(new RunnableC0400G7(c10251bA2, str, interfaceC0030AS, 28));
        }
    }

    @Override // p000.InterfaceC0096BS
    /* renamed from: v */
    public final void mo623v(boolean z) {
        if (this.f7163w) {
            UiThreadUtil.runOnUiThread(new RunnableC0229DS(this, z, 1));
        }
    }

    @Override // p000.InterfaceC0096BS
    /* renamed from: w */
    public final boolean mo624w() {
        Context context = this.f7141a;
        if (this.f7163w) {
            File file = this.f7155o;
            if (file.exists()) {
                try {
                    String packageName = context.getPackageName();
                    PackageManager packageManager = context.getPackageManager();
                    if (packageManager != null) {
                        if (file.lastModified() > packageManager.getPackageInfo(packageName, 0).lastUpdateTime) {
                            File file2 = new File(String.format(Locale.US, "/data/local/tmp/exopackage/%s//secondary-dex", Arrays.copyOf(new Object[]{packageName}, 1)));
                            if (file2.exists()) {
                                if (file.lastModified() > file2.lastModified()) {
                                }
                            }
                            return true;
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    AbstractC13498v50.m35062h("ReactNative", "DevSupport is unable to get current app info");
                }
            }
        }
        return false;
    }

    @Override // p000.InterfaceC0096BS
    /* renamed from: x */
    public final void mo625x() {
        RCTNativeAppEventEmitter rCTNativeAppEventEmitter;
        if (this.f7158r == null && this.f7163w && !ActivityManager.isUserAMonkey()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            HashSet hashSet = new HashSet();
            Context context = this.f7141a;
            linkedHashMap.put(context.getString(2131951754), new C0358FS(this, 0));
            SharedPreferencesOnSharedPreferenceChangeListenerC7806oS sharedPreferencesOnSharedPreferenceChangeListenerC7806oS = this.f7147g;
            sharedPreferencesOnSharedPreferenceChangeListenerC7806oS.getClass();
            SharedPreferences sharedPreferences = sharedPreferencesOnSharedPreferenceChangeListenerC7806oS.f53997b;
            linkedHashMap.put(context.getString(2131951730), new C0358FS(this, 1));
            linkedHashMap.put(context.getString(2131951749), new C0358FS(this, 2));
            String string = sharedPreferences.getBoolean("hot_module_replacement", true) ? context.getString(2131951748) : context.getString(2131951745);
            AbstractC10379bz0.m10862n(string);
            linkedHashMap.put(string, new C0358FS(this, 3));
            String string2 = sharedPreferences.getBoolean("fps_debug", false) ? context.getString(2131951753) : context.getString(2131951752);
            AbstractC10379bz0.m10862n(string2);
            linkedHashMap.put(string2, new C0358FS(this, 4));
            linkedHashMap.put(context.getString(2131951759), new C0358FS(this, 5));
            LinkedHashMap linkedHashMap2 = this.f7154n;
            if (!linkedHashMap2.isEmpty()) {
                linkedHashMap.putAll(linkedHashMap2);
            }
            Collection values = linkedHashMap.values();
            AbstractC10379bz0.m10864p(values, "<get-values>(...)");
            InterfaceC8102sS[] interfaceC8102sSArr = (InterfaceC8102sS[]) values.toArray(new InterfaceC8102sS[0]);
            Activity m8097a = this.f7142b.m8097a();
            if (m8097a == null || m8097a.isFinishing()) {
                AbstractC13498v50.m35062h("ReactNative", "Unable to launch dev options menu because react activity isn't available");
                return;
            }
            LinearLayout linearLayout = new LinearLayout(m8097a);
            linearLayout.setOrientation(1);
            TextView textView = new TextView(m8097a);
            textView.setText(m8097a.getString(2131951741, "Bridgeless"));
            textView.setPadding(0, 50, 0, 0);
            textView.setGravity(17);
            textView.setTextSize(16.0f);
            textView.setTypeface(textView.getTypeface(), 1);
            linearLayout.addView(textView);
            try {
                throw new IllegalStateException("Not implemented for bridgeless mode");
            } catch (IllegalStateException unused) {
                Set keySet = linkedHashMap.keySet();
                AbstractC10379bz0.m10864p(keySet, "<get-keys>(...)");
                AlertDialog create = new AlertDialog.Builder(m8097a).setCustomTitle(linearLayout).setAdapter(new C0558IS(m8097a, hashSet, (String[]) keySet.toArray(new String[0])), new DialogInterfaceOnClickListenerC0421GS(0, interfaceC8102sSArr, this)).setOnCancelListener(new DialogInterfaceOnCancelListenerC6543f7(this, 1)).create();
                this.f7158r = create;
                if (create != null) {
                    create.show();
                }
                ReactContext reactContext = this.f7146f;
                if (reactContext == null || (rCTNativeAppEventEmitter = (RCTNativeAppEventEmitter) reactContext.getJSModule(RCTNativeAppEventEmitter.class)) == null) {
                    return;
                }
                rCTNativeAppEventEmitter.emit("RCTDevMenuShown", null);
            }
        }
    }

    @Override // p000.InterfaceC0096BS
    /* renamed from: y */
    public final void mo626y(ReactApplicationContext reactApplicationContext) {
        m3799E(reactApplicationContext);
    }

    @Override // p000.InterfaceC0096BS
    /* renamed from: z */
    public final void mo627z(ReactContext reactContext) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        if (reactContext == this.f7146f) {
            m3799E(null);
        }
        System.gc();
    }
}

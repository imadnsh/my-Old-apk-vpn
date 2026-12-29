package p000;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.app.gamebooster.MainApplication;
import com.facebook.react.ReactActivity;
import com.facebook.react.bridge.BridgeReactContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.modules.appearance.AppearanceModule;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import java.util.Objects;
import java.util.WeakHashMap;

/* renamed from: zy1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C14291zy1 {

    /* renamed from: a */
    public final Activity f62142a;

    /* renamed from: b */
    public final String f62143b;

    /* renamed from: c */
    public InterfaceC10671dn1 f62144c;

    /* renamed from: d */
    public C13967xy1 f62145d;

    /* renamed from: e */
    public C11359hz1 f62146e;

    @Deprecated
    public C14291zy1(Activity activity, String str) {
        this.f62142a = activity;
        this.f62143b = str;
    }

    public Bundle composeLaunchOptions() {
        return getLaunchOptions();
    }

    public EB1 createRootView() {
        return null;
    }

    public Context getContext() {
        Activity activity = this.f62142a;
        R81.m6236m(activity);
        return activity;
    }

    public ReactContext getCurrentReactContext() {
        C11359hz1 c11359hz1 = this.f62146e;
        Objects.requireNonNull(c11359hz1);
        if (!AbstractC1676ZI.m8939r()) {
            return c11359hz1.m30155c().m32602e();
        }
        InterfaceC9029Gz1 interfaceC9029Gz1 = c11359hz1.f46745f;
        if (interfaceC9029Gz1 != null) {
            return ((ReactHostImpl) interfaceC9029Gz1).m16219b();
        }
        return null;
    }

    public Bundle getLaunchOptions() {
        return null;
    }

    public String getMainComponentName() {
        return this.f62143b;
    }

    public Activity getPlainActivity() {
        return (Activity) getContext();
    }

    public ReactActivity getReactActivity() {
        return (ReactActivity) getContext();
    }

    public C11359hz1 getReactDelegate() {
        return this.f62146e;
    }

    public InterfaceC9029Gz1 getReactHost() {
        return ((MainApplication) ((InterfaceC9675Sy1) getPlainActivity().getApplication())).m16020a();
    }

    public C12207nA1 getReactInstanceManager() {
        C11359hz1 c11359hz1 = this.f62146e;
        Objects.requireNonNull(c11359hz1);
        return c11359hz1.m30155c();
    }

    @Deprecated
    public UA1 getReactNativeHost() {
        return ((MainApplication) ((InterfaceC9675Sy1) getPlainActivity().getApplication())).f26607d;
    }

    public boolean isFabricEnabled() {
        return AbstractC1676ZI.m8941t();
    }

    public boolean isWideColorGamutEnabled() {
        return false;
    }

    public void loadApp(String str) {
        EB1 eb1;
        C11359hz1 c11359hz1 = this.f62146e;
        Objects.requireNonNull(c11359hz1);
        Objects.requireNonNull(str);
        c11359hz1.m30156d(str);
        Activity plainActivity = getPlainActivity();
        C11359hz1 c11359hz12 = this.f62146e;
        c11359hz12.getClass();
        if (AbstractC1676ZI.m8939r()) {
            InterfaceC11724kC1 interfaceC11724kC1 = c11359hz12.f46746g;
            eb1 = interfaceC11724kC1 != null ? (EB1) ((ViewGroup) ((C11887lC1) interfaceC11724kC1).f51404c.get()) : null;
        } else {
            eb1 = c11359hz12.f46741b;
        }
        plainActivity.setContentView(eb1);
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        C12207nA1 m7287a;
        ReactContext m32602e;
        InterfaceC9029Gz1 interfaceC9029Gz1;
        C11359hz1 c11359hz1 = this.f62146e;
        Objects.requireNonNull(c11359hz1);
        UA1 ua1 = c11359hz1.f46744e;
        Activity activity = c11359hz1.f46740a;
        if (!AbstractC1676ZI.m8939r() || (interfaceC9029Gz1 = c11359hz1.f46745f) == null) {
            if (ua1 == null || !ua1.m7291e() || (m7287a = ua1.m7287a()) == null || (m32602e = m7287a.m32602e()) == null) {
                return;
            }
            m32602e.onActivityResult(activity, i, i2, intent);
            return;
        }
        ReactHostImpl reactHostImpl = (ReactHostImpl) interfaceC9029Gz1;
        AbstractC10379bz0.m10865q(activity, "activity");
        StringBuilder sb = new StringBuilder("onActivityResult(activity = \"");
        sb.append(activity);
        sb.append("\", requestCode = \"");
        AbstractC0804Lz.m4601r(i, i2, "\", resultCode = \"", "\", data = \"", sb);
        sb.append(intent);
        sb.append("\")");
        String sb2 = sb.toString();
        ReactContext m16219b = reactHostImpl.m16219b();
        if (m16219b != null) {
            m16219b.onActivityResult(activity, i, i2, intent);
        } else {
            reactHostImpl.m16226i(sb2, "Tried to access onActivityResult while context is not ready", null);
        }
    }

    public boolean onBackPressed() {
        C12207nA1 m7287a;
        InterfaceC9029Gz1 interfaceC9029Gz1;
        C11359hz1 c11359hz1 = this.f62146e;
        Objects.requireNonNull(c11359hz1);
        if (!AbstractC1676ZI.m8939r() || (interfaceC9029Gz1 = c11359hz1.f46745f) == null) {
            UA1 ua1 = c11359hz1.f46744e;
            if (ua1 == null || !ua1.m7291e()) {
                return false;
            }
            UA1 ua12 = c11359hz1.f46744e;
            if (ua12 != null && (m7287a = ua12.m7287a()) != null) {
                UiThreadUtil.assertOnUiThread();
                BridgeReactContext bridgeReactContext = m7287a.f52983m;
                if (bridgeReactContext == null) {
                    AbstractC13498v50.m35073s(C12207nA1.f52970A, "Instance detached from instance manager");
                    m7287a.m32605h();
                    return true;
                }
                DeviceEventManagerModule deviceEventManagerModule = (DeviceEventManagerModule) bridgeReactContext.getNativeModule(DeviceEventManagerModule.class);
                if (deviceEventManagerModule != null) {
                    deviceEventManagerModule.emitHardwareBackPressed();
                }
            }
        } else {
            UiThreadUtil.assertOnUiThread();
            ReactInstance reactInstance = ((ReactHostImpl) interfaceC9029Gz1).f26814l;
            if (reactInstance != null) {
                InterfaceC13840xA1 interfaceC13840xA1 = (InterfaceC13840xA1) DeviceEventManagerModule.class.getAnnotation(InterfaceC13840xA1.class);
                DeviceEventManagerModule deviceEventManagerModule2 = (DeviceEventManagerModule) (interfaceC13840xA1 != null ? reactInstance.m16237e(interfaceC13840xA1.name()) : null);
                if (deviceEventManagerModule2 != null) {
                    deviceEventManagerModule2.emitHardwareBackPressed();
                    return true;
                }
            }
        }
        return true;
    }

    public void onConfigurationChanged(Configuration configuration) {
        AppearanceModule appearanceModule;
        InterfaceC9029Gz1 interfaceC9029Gz1;
        C11359hz1 c11359hz1 = this.f62146e;
        Objects.requireNonNull(c11359hz1);
        Activity activity = c11359hz1.f46740a;
        if (AbstractC1676ZI.m8939r() && (interfaceC9029Gz1 = c11359hz1.f46745f) != null) {
            if (activity == null) {
                throw new IllegalStateException("Required value was null.");
            }
            ReactContext m16219b = ((ReactHostImpl) interfaceC9029Gz1).m16219b();
            if (m16219b != null) {
                if (((JA1) AbstractC1676ZI.f19141f).enableFontScaleChangesUpdatingLayout()) {
                    AbstractC1676ZI.m8904D(m16219b);
                }
                AppearanceModule appearanceModule2 = (AppearanceModule) m16219b.getNativeModule(AppearanceModule.class);
                if (appearanceModule2 != null) {
                    appearanceModule2.onConfigurationChanged(activity);
                    return;
                }
                return;
            }
            return;
        }
        UA1 ua1 = c11359hz1.f46744e;
        if (ua1 == null || !ua1.m7291e()) {
            return;
        }
        C12207nA1 m30155c = c11359hz1.m30155c();
        if (activity == null) {
            throw new IllegalStateException("Required value was null.");
        }
        UiThreadUtil.assertOnUiThread();
        ReactContext m32602e = m30155c.m32602e();
        if (m32602e == null || (appearanceModule = (AppearanceModule) m32602e.getNativeModule(AppearanceModule.class)) == null) {
            return;
        }
        appearanceModule.onConfigurationChanged(activity);
    }

    public void onCreate(Bundle bundle) {
        RunnableC12416oV0 runnableC12416oV0 = new RunnableC12416oV0(this, 28);
        AbstractC13263th0.m34717h("ReactActivityDelegate.onCreate::init");
        try {
            runnableC12416oV0.run();
        } finally {
            Trace.endSection();
        }
    }

    public void onDestroy() {
        BridgeReactContext bridgeReactContext;
        UA1 ua1;
        C12207nA1 m7287a;
        InterfaceC9029Gz1 interfaceC9029Gz1;
        C11359hz1 c11359hz1 = this.f62146e;
        Objects.requireNonNull(c11359hz1);
        int i = 1;
        int i2 = 0;
        if (AbstractC1676ZI.m8939r()) {
            InterfaceC11724kC1 interfaceC11724kC1 = c11359hz1.f46746g;
            if (interfaceC11724kC1 != null) {
                C11887lC1 c11887lC1 = (C11887lC1) interfaceC11724kC1;
                ReactHostImpl m32161c = c11887lC1.m32161c();
                if (m32161c == null) {
                    C12851r62 c12851r62 = C12851r62.f55951g;
                    C10084a91.m9221i(new IllegalStateException("Trying to call ReactSurface.stop(), but no ReactHost is attached."));
                } else {
                    String str = "stopSurface(surfaceId = " + c11887lC1.f51402a.getSurfaceId() + ")";
                    m32161c.m16225h(str, "Schedule");
                    m32161c.m16224g("detachSurface(surfaceId = " + c11887lC1.f51402a.getSurfaceId() + ")");
                    synchronized (m32161c.f26812j) {
                        m32161c.f26812j.remove(c11887lC1);
                    }
                    ((C12851r62) m32161c.f26813k.m33083a()).m33767g(new C9407Nz1(m32161c, str, new C9353Mz1(m32161c, str, c11887lC1, i), i2), m32161c.f26806d).m33762b(new C9569Qz1(i), U51.f15182d);
                }
            }
            c11359hz1.f46746g = null;
        } else {
            EB1 eb1 = c11359hz1.f46741b;
            if (eb1 != null) {
                eb1.getClass();
                UiThreadUtil.assertOnUiThread();
                C12207nA1 c12207nA1 = eb1.f3200a;
                if (c12207nA1 != null && eb1.f3205f) {
                    UiThreadUtil.assertOnUiThread();
                    if (c12207nA1.f52971a.remove(eb1) && (bridgeReactContext = c12207nA1.f52983m) != null && bridgeReactContext.hasActiveReactInstance()) {
                        C12207nA1.m32597d(eb1, bridgeReactContext);
                    }
                    eb1.f3205f = false;
                }
                eb1.f3200a = null;
                eb1.f3206g = false;
                c11359hz1.f46741b = null;
            }
        }
        if (AbstractC1676ZI.m8939r() && (interfaceC9029Gz1 = c11359hz1.f46745f) != null) {
            Activity activity = c11359hz1.f46740a;
            ReactHostImpl reactHostImpl = (ReactHostImpl) interfaceC9029Gz1;
            reactHostImpl.m16224g("onHostDestroy(activity)");
            if (((Activity) reactHostImpl.f26816n.get()) == activity) {
                if (reactHostImpl.f26809g) {
                    reactHostImpl.f26810h.mo611j(false);
                }
                reactHostImpl.f26819q.m10603O(reactHostImpl.m16219b());
                reactHostImpl.m16229l(null);
                return;
            }
            return;
        }
        UA1 ua12 = c11359hz1.f46744e;
        if (ua12 == null || !ua12.m7291e() || (ua1 = c11359hz1.f46744e) == null || (m7287a = ua1.m7287a()) == null || c11359hz1.f46740a != m7287a.f52986p) {
            return;
        }
        UiThreadUtil.assertOnUiThread();
        if (m7287a.f52980j) {
            m7287a.f52979i.mo611j(false);
        }
        synchronized (m7287a) {
            try {
                ReactContext m32602e = m7287a.m32602e();
                if (m32602e != null) {
                    if (m7287a.f52972b == LifecycleState.f26755c) {
                        m32602e.onHostPause();
                        m7287a.f52972b = LifecycleState.f26754b;
                    }
                    if (m7287a.f52972b == LifecycleState.f26754b) {
                        m32602e.onHostDestroy(false);
                    }
                }
                m7287a.f52972b = LifecycleState.f26753a;
            } catch (Throwable th) {
                throw th;
            }
        }
        m7287a.f52986p = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r4 != null ? ((com.facebook.react.runtime.ReactHostImpl) r4).f26810h : null) == null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onKeyDown(int r4, android.view.KeyEvent r5) {
        /*
            r3 = this;
            hz1 r0 = r3.f62146e
            java.util.Objects.requireNonNull(r0)
            UA1 r1 = r0.f46744e
            java.lang.String r2 = "event"
            p000.AbstractC10379bz0.m10865q(r5, r2)
            r2 = 90
            if (r4 != r2) goto L35
            boolean r4 = p000.AbstractC1676ZI.m8939r()
            r2 = 1
            if (r4 == 0) goto L23
            Gz1 r4 = r0.f46745f
            if (r4 == 0) goto L20
            com.facebook.react.runtime.ReactHostImpl r4 = (com.facebook.react.runtime.ReactHostImpl) r4
            BS r4 = r4.f26810h
            goto L21
        L20:
            r4 = 0
        L21:
            if (r4 != 0) goto L31
        L23:
            if (r1 == 0) goto L35
            boolean r4 = r1.m7291e()
            if (r4 != r2) goto L35
            boolean r4 = r1.mo7290d()
            if (r4 != r2) goto L35
        L31:
            r5.startTracking()
            return r2
        L35:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C14291zy1.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        InterfaceC9029Gz1 interfaceC9029Gz1;
        C11359hz1 c11359hz1 = this.f62146e;
        Objects.requireNonNull(c11359hz1);
        UA1 ua1 = c11359hz1.f46744e;
        if (i != 90) {
            return false;
        }
        if (AbstractC1676ZI.m8939r() && (interfaceC9029Gz1 = c11359hz1.f46745f) != null) {
            InterfaceC0096BS interfaceC0096BS = ((ReactHostImpl) interfaceC9029Gz1).f26810h;
            if (interfaceC0096BS == null || (interfaceC0096BS instanceof C13040sG1)) {
                return false;
            }
            interfaceC0096BS.mo625x();
            return true;
        }
        if (ua1 == null || !ua1.m7291e() || !ua1.mo7290d()) {
            return false;
        }
        C12207nA1 m7287a = ua1.m7287a();
        if (m7287a != null) {
            UiThreadUtil.assertOnUiThread();
            m7287a.f52979i.mo625x();
        }
        return true;
    }

    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        C11359hz1 c11359hz1 = this.f62146e;
        Objects.requireNonNull(c11359hz1);
        InterfaceC0096BS m30154b = c11359hz1.m30154b();
        if (m30154b == null || (m30154b instanceof C13040sG1)) {
            return false;
        }
        if (i == 82) {
            m30154b.mo625x();
            return true;
        }
        CU1 cu1 = c11359hz1.f46743d;
        if (!AbstractC10379bz0.m10859k(cu1 != null ? Boolean.valueOf(cu1.m1211e(i, c11359hz1.f46740a.getCurrentFocus())) : null, Boolean.TRUE)) {
            return false;
        }
        m30154b.mo622u();
        return true;
    }

    public boolean onNewIntent(Intent intent) {
        DeviceEventManagerModule deviceEventManagerModule;
        InterfaceC9029Gz1 interfaceC9029Gz1;
        DeviceEventManagerModule deviceEventManagerModule2;
        C11359hz1 c11359hz1 = this.f62146e;
        Objects.requireNonNull(c11359hz1);
        Objects.requireNonNull(intent);
        UA1 ua1 = c11359hz1.f46744e;
        if (AbstractC1676ZI.m8939r() && (interfaceC9029Gz1 = c11359hz1.f46745f) != null) {
            ReactHostImpl reactHostImpl = (ReactHostImpl) interfaceC9029Gz1;
            ReactContext m16219b = reactHostImpl.m16219b();
            if (m16219b == null) {
                reactHostImpl.m16226i("onNewIntent(intent = \"" + intent + "\")", "Tried to access onNewIntent while context is not ready", null);
                return true;
            }
            String action = intent.getAction();
            Uri data = intent.getData();
            if (data != null && (("android.intent.action.VIEW".equals(action) || "android.nfc.action.NDEF_DISCOVERED".equals(action)) && (deviceEventManagerModule2 = (DeviceEventManagerModule) m16219b.getNativeModule(DeviceEventManagerModule.class)) != null)) {
                deviceEventManagerModule2.emitNewIntentReceived(data);
            }
            m16219b.onNewIntent((Activity) reactHostImpl.f26816n.get(), intent);
            return true;
        }
        if (ua1 == null || !ua1.m7291e()) {
            return false;
        }
        C12207nA1 m7287a = ua1.m7287a();
        if (m7287a != null) {
            UiThreadUtil.assertOnUiThread();
            ReactContext m32602e = m7287a.m32602e();
            if (m32602e == null) {
                AbstractC13498v50.m35073s(C12207nA1.f52970A, "Instance detached from instance manager");
                return true;
            }
            String action2 = intent.getAction();
            Uri data2 = intent.getData();
            if (data2 != null && (("android.intent.action.VIEW".equals(action2) || "android.nfc.action.NDEF_DISCOVERED".equals(action2)) && (deviceEventManagerModule = (DeviceEventManagerModule) m32602e.getNativeModule(DeviceEventManagerModule.class)) != null)) {
                deviceEventManagerModule.emitNewIntentReceived(data2);
            }
            m32602e.onNewIntent(m7287a.f52986p, intent);
        }
        return true;
    }

    public void onPause() {
        UA1 ua1;
        C12207nA1 m7287a;
        InterfaceC9029Gz1 interfaceC9029Gz1;
        C11359hz1 c11359hz1 = this.f62146e;
        Objects.requireNonNull(c11359hz1);
        if (AbstractC1676ZI.m8939r() && (interfaceC9029Gz1 = c11359hz1.f46745f) != null) {
            Activity activity = c11359hz1.f46740a;
            ReactHostImpl reactHostImpl = (ReactHostImpl) interfaceC9029Gz1;
            reactHostImpl.m16224g("onHostPause(activity)");
            Activity activity2 = (Activity) reactHostImpl.f26816n.get();
            if (activity2 != null) {
                R81.m6235l(activity == activity2, "Pausing an activity that is not the current activity, this is incorrect! Current activity: " + activity2.getClass().getSimpleName() + " Paused activity: " + (activity == null ? "null" : activity.getClass().getSimpleName()));
            }
            if (reactHostImpl.f26809g) {
                reactHostImpl.f26810h.mo611j(false);
            }
            reactHostImpl.f26822t = null;
            C10251bA2 c10251bA2 = reactHostImpl.f26819q;
            ReactContext m16219b = reactHostImpl.m16219b();
            Ow2 ow2 = (Ow2) c10251bA2.f21691a;
            if (m16219b != null) {
                int ordinal = ((LifecycleState) c10251bA2.f21692b).ordinal();
                if (ordinal == 0) {
                    ow2.m5462m("ReactContext.onHostResume()");
                    m16219b.onHostResume(activity2);
                    ow2.m5462m("ReactContext.onHostPause()");
                    m16219b.onHostPause();
                } else if (ordinal == 2) {
                    ow2.m5462m("ReactContext.onHostPause()");
                    m16219b.onHostPause();
                }
            }
            c10251bA2.f21692b = LifecycleState.f26754b;
            return;
        }
        UA1 ua12 = c11359hz1.f46744e;
        if (ua12 == null || !ua12.m7291e() || (ua1 = c11359hz1.f46744e) == null || (m7287a = ua1.m7287a()) == null) {
            return;
        }
        Activity activity3 = c11359hz1.f46740a;
        if (m7287a.f52981k) {
            if (m7287a.f52986p == null) {
                AbstractC13498v50.m35062h(C12207nA1.f52970A, "ReactInstanceManager.onHostPause called with null activity");
                for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                    AbstractC13498v50.m35062h(C12207nA1.f52970A, stackTraceElement.toString());
                }
            }
            R81.m6234k(m7287a.f52986p != null);
        }
        Activity activity4 = m7287a.f52986p;
        if (activity4 != null) {
            R81.m6235l(activity3 == activity4, "Pausing an activity that is not the current activity, this is incorrect! Current activity: " + m7287a.f52986p.getClass().getSimpleName() + " Paused activity: " + activity3.getClass().getSimpleName());
        }
        UiThreadUtil.assertOnUiThread();
        m7287a.f52985o = null;
        if (m7287a.f52980j) {
            m7287a.f52979i.mo611j(false);
        }
        synchronized (m7287a) {
            try {
                ReactContext m32602e = m7287a.m32602e();
                if (m32602e != null) {
                    if (m7287a.f52972b == LifecycleState.f26753a) {
                        m32602e.onHostResume(m7287a.f52986p);
                        m32602e.onHostPause();
                    } else if (m7287a.f52972b == LifecycleState.f26755c) {
                        m32602e.onHostPause();
                    }
                }
                m7287a.f52972b = LifecycleState.f26754b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        LifecycleState lifecycleState;
        C13967xy1 c13967xy1 = new C13967xy1(this, i, strArr, iArr);
        if (isFabricEnabled()) {
            InterfaceC9029Gz1 reactHost = getReactHost();
            lifecycleState = reactHost != null ? (LifecycleState) ((ReactHostImpl) reactHost).f26819q.f21692b : LifecycleState.f26753a;
        } else {
            UA1 reactNativeHost = getReactNativeHost();
            lifecycleState = !reactNativeHost.m7291e() ? LifecycleState.f26753a : reactNativeHost.m7287a().f52972b;
        }
        if (lifecycleState == LifecycleState.f26755c) {
            c13967xy1.invoke(new Object[0]);
        } else {
            this.f62145d = c13967xy1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResume() {
        C12207nA1 m7287a;
        InterfaceC9029Gz1 interfaceC9029Gz1;
        C11359hz1 c11359hz1 = this.f62146e;
        Objects.requireNonNull(c11359hz1);
        UA1 ua1 = c11359hz1.f46744e;
        Activity activity = c11359hz1.f46740a;
        if (!(activity instanceof InterfaceC7955qO)) {
            throw new ClassCastException(AbstractC8323vk.m35203n("Host Activity `", activity.getClass().getSimpleName(), "` does not implement DefaultHardwareBackBtnHandler"));
        }
        if (AbstractC1676ZI.m8939r() && (interfaceC9029Gz1 = c11359hz1.f46745f) != null) {
            AbstractC10379bz0.m10863o(activity, "null cannot be cast to non-null type com.facebook.react.modules.core.DefaultHardwareBackBtnHandler");
            ReactHostImpl reactHostImpl = (ReactHostImpl) interfaceC9029Gz1;
            reactHostImpl.f26822t = (InterfaceC7955qO) activity;
            reactHostImpl.m16224g("onHostResume(activity)");
            reactHostImpl.m16229l(activity);
            if (reactHostImpl.f26809g) {
                reactHostImpl.f26810h.mo611j(true);
            }
            C10251bA2 c10251bA2 = reactHostImpl.f26819q;
            ReactContext m16219b = reactHostImpl.m16219b();
            LifecycleState lifecycleState = (LifecycleState) c10251bA2.f21692b;
            LifecycleState lifecycleState2 = LifecycleState.f26755c;
            if (lifecycleState != lifecycleState2) {
                if (m16219b != null) {
                    ((Ow2) c10251bA2.f21691a).m5462m("ReactContext.onHostResume()");
                    m16219b.onHostResume(activity);
                }
                c10251bA2.f21692b = lifecycleState2;
            }
        } else if (ua1 != null && ua1.m7291e() && (m7287a = ua1.m7287a()) != null) {
            AbstractC10379bz0.m10863o(activity, "null cannot be cast to non-null type com.facebook.react.modules.core.DefaultHardwareBackBtnHandler");
            UiThreadUtil.assertOnUiThread();
            m7287a.f52985o = (InterfaceC7955qO) activity;
            InterfaceC0096BS interfaceC0096BS = m7287a.f52979i;
            UiThreadUtil.assertOnUiThread();
            m7287a.f52986p = activity;
            if (m7287a.f52980j) {
                View decorView = activity.getWindow().getDecorView();
                WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                if (decorView.isAttachedToWindow()) {
                    interfaceC0096BS.mo611j(true);
                } else {
                    decorView.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC11881lA1(m7287a, decorView));
                }
            }
            m7287a.m32606i(false);
        }
        C13967xy1 c13967xy1 = this.f62145d;
        if (c13967xy1 != null) {
            c13967xy1.invoke(new Object[0]);
            this.f62145d = null;
        }
    }

    public void onUserLeaveHint() {
        C12207nA1 m7287a;
        Activity activity;
        InterfaceC9029Gz1 interfaceC9029Gz1;
        C11359hz1 c11359hz1 = this.f62146e;
        Objects.requireNonNull(c11359hz1);
        UA1 ua1 = c11359hz1.f46744e;
        Activity activity2 = c11359hz1.f46740a;
        if (AbstractC1676ZI.m8939r() && (interfaceC9029Gz1 = c11359hz1.f46745f) != null) {
            ReactHostImpl reactHostImpl = (ReactHostImpl) interfaceC9029Gz1;
            reactHostImpl.m16224g("onUserLeaveHint(activity)");
            ReactContext m16219b = reactHostImpl.m16219b();
            if (m16219b != null) {
                m16219b.onUserLeaveHint(activity2);
                return;
            }
            return;
        }
        if (ua1 == null || !ua1.m7291e() || (m7287a = ua1.m7287a()) == null || (activity = m7287a.f52986p) == null || activity2 != activity) {
            return;
        }
        UiThreadUtil.assertOnUiThread();
        ReactContext m32602e = m7287a.m32602e();
        if (m32602e != null) {
            m32602e.onUserLeaveHint(activity2);
        }
    }

    public void onWindowFocusChanged(boolean z) {
        C12207nA1 m7287a;
        InterfaceC9029Gz1 interfaceC9029Gz1;
        C11359hz1 c11359hz1 = this.f62146e;
        Objects.requireNonNull(c11359hz1);
        UA1 ua1 = c11359hz1.f46744e;
        if (!AbstractC1676ZI.m8939r() || (interfaceC9029Gz1 = c11359hz1.f46745f) == null) {
            if (ua1 == null || !ua1.m7291e() || (m7287a = ua1.m7287a()) == null) {
                return;
            }
            UiThreadUtil.assertOnUiThread();
            ReactContext m32602e = m7287a.m32602e();
            if (m32602e != null) {
                m32602e.onWindowFocusChange(z);
                return;
            }
            return;
        }
        ReactHostImpl reactHostImpl = (ReactHostImpl) interfaceC9029Gz1;
        ReactContext m16219b = reactHostImpl.m16219b();
        if (m16219b != null) {
            m16219b.onWindowFocusChange(z);
            return;
        }
        reactHostImpl.m16226i("onWindowFocusChange(hasFocus = \"" + z + "\")", "Tried to access onWindowFocusChange while context is not ready", null);
    }

    public void requestPermissions(String[] strArr, int i, InterfaceC10671dn1 interfaceC10671dn1) {
        this.f62144c = interfaceC10671dn1;
        getPlainActivity().requestPermissions(strArr, i);
    }

    public void setReactRootView(EB1 eb1) {
        C11359hz1 c11359hz1 = this.f62146e;
        Objects.requireNonNull(c11359hz1);
        c11359hz1.f46741b = eb1;
    }

    public void setReactSurface(InterfaceC11724kC1 interfaceC11724kC1) {
        C11359hz1 c11359hz1 = this.f62146e;
        Objects.requireNonNull(c11359hz1);
        c11359hz1.f46746g = interfaceC11724kC1;
    }

    public C14291zy1(ReactActivity reactActivity, String str) {
        this.f62142a = reactActivity;
        this.f62143b = str;
    }
}

package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.MenuItem;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.browser.customtabs.CustomTabsIntent;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.adjust.sdk.AdjustPurchaseVerificationResult;
import com.adjust.sdk.OnPurchaseVerificationFinishedListener;
import com.facebook.animated.gif.GifImage;
import com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.uimanager.ComponentNameResolver;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.gson.JsonIOException;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Workers.AkamaiWorker;
import com.unity3d.services.UnityAdsConstants;
import expo.modules.webbrowser.PackageManagerNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.inject.Provider;
import kotlin.jvm.functions.Function1;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import okio.BufferedSource;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class Ow2 implements OnPurchaseVerificationFinishedListener, Hx2, InterfaceC10519cr0, InterfaceC1433Vf, InterfaceC9469Pc1, InterfaceC0111Bh, InterfaceC7739nS, C50, InterfaceC6424dJ, InterfaceC12259nZ0, ComponentNameResolver, Callback, W01 {

    /* renamed from: b */
    public static Ow2 f11274b;

    /* renamed from: c */
    public static final Object f11275c = new Object();

    /* renamed from: d */
    public static Ow2 f11276d;

    /* renamed from: e */
    public static int f11277e;

    /* renamed from: a */
    public Object f11278a;

    public /* synthetic */ Ow2(Object obj) {
        this.f11278a = obj;
    }

    /* renamed from: u */
    public static Ow2 m5452u() {
        synchronized (f11275c) {
            try {
                Ow2 ow2 = f11276d;
                if (ow2 == null) {
                    return new Ow2();
                }
                f11276d = (Ow2) ow2.f11278a;
                ow2.f11278a = null;
                f11277e--;
                return ow2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: v */
    public static Ow2 m5453v(int i, int i2, int i3, int i4, boolean z) {
        return new Ow2(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, false, z));
    }

    @Override // p000.W01
    /* renamed from: G */
    public V01 mo8G(C1320Ts c1320Ts) {
        return new C8587zi((Resources) this.f11278a, c1320Ts.m7115Q(Uri.class, InputStream.class));
    }

    @Override // p000.Hx2
    /* renamed from: a */
    public void mo1237a(boolean z) {
        EDebug.m27038l("AkamaiWorker::Exit callback fired | isError = " + z);
        AkamaiWorker akamaiWorker = (AkamaiWorker) this.f11278a;
        akamaiWorker.f41305a = z;
        akamaiWorker.f41306b = !z;
    }

    @Override // p000.InterfaceC7739nS
    /* renamed from: b */
    public void mo5455b() {
        ((C7983qq) this.f11278a).m3798D();
    }

    @Override // p000.InterfaceC0111Bh
    /* renamed from: c */
    public Object mo714c(FN1 fn1, Float f, Float f2, Function1 function1, FW1 fw1) {
        Object m4141a = KW1.m4141a(fn1, f.floatValue(), LV1.m4371a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2.floatValue(), 28), (C7529kM) this.f11278a, function1, fw1);
        return m4141a == EnumC1281TG.f14601a ? m4141a : (C6576fd) m4141a;
    }

    @Override // p000.InterfaceC10519cr0
    /* renamed from: d */
    public InterfaceC1458Vy mo3201d(F00 f00, int i, InterfaceC9345Mv1 interfaceC9345Mv1, C10192ar0 c10192ar0) {
        AnimatedFactoryV2Impl animatedFactoryV2Impl = (AnimatedFactoryV2Impl) this.f11278a;
        if (animatedFactoryV2Impl.f26670e == null) {
            animatedFactoryV2Impl.f26670e = new C0106Bc(new C0941O5(animatedFactoryV2Impl, 5), animatedFactoryV2Impl.f26666a, animatedFactoryV2Impl.f26676k);
        }
        C0106Bc c0106Bc = animatedFactoryV2Impl.f26670e;
        Bitmap.Config config = c10192ar0.f21547b;
        c0106Bc.getClass();
        if (C0106Bc.f1172a == null) {
            throw new UnsupportedOperationException("To encode animated gif please add the dependency to the animated-gif module");
        }
        C0025AN m163g = C0025AN.m163g(f00.f3893a);
        m163g.getClass();
        try {
            C11607jZ0 c11607jZ0 = (C11607jZ0) m163g.m169p();
            C1326Ty m694a = C0106Bc.m694a(f00.f3903k, c10192ar0, c11607jZ0.m31620e() != null ? GifImage.m16097a(c11607jZ0.m31620e(), c10192ar0) : GifImage.m16098b(c11607jZ0.m31621g(), c11607jZ0.m31624p(), c10192ar0));
            m163g.close();
            return m694a;
        } catch (Throwable th) {
            m163g.close();
            throw th;
        }
    }

    @Override // p000.InterfaceC1433Vf
    /* renamed from: e */
    public void mo5456e(int i, float f) {
    }

    @Override // p000.InterfaceC1433Vf
    /* renamed from: f */
    public void mo5457f(int i) {
    }

    /* renamed from: g */
    public void m5458g() {
        ((ArrayList) this.f11278a).add(C13116sm1.f57209c);
    }

    @Override // javax.inject.Provider
    public Object get() {
        String packageName = ((Context) ((Provider) this.f11278a).get()).getPackageName();
        if (packageName != null) {
            return packageName;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // com.facebook.react.uimanager.ComponentNameResolver
    public String[] getComponentNames() {
        HashSet hashSet = (HashSet) ((ReactInstance) this.f11278a).f26833d.mo7148x();
        if (!hashSet.isEmpty()) {
            return (String[]) hashSet.toArray(new String[0]);
        }
        C11066gA1 c11066gA1 = ReactInstance.f26829h;
        AbstractC13498v50.m35062h("ReactInstance", "No ViewManager names found");
        return new String[0];
    }

    @Override // p000.InterfaceC12259nZ0
    /* renamed from: h */
    public void mo1244h(MenuC12588pZ0 menuC12588pZ0) {
    }

    @Override // p000.InterfaceC12259nZ0
    /* renamed from: i */
    public boolean mo1245i(MenuC12588pZ0 menuC12588pZ0, MenuItem menuItem) {
        InterfaceC12035m71 interfaceC12035m71 = ((C0858Mp) this.f11278a).f53767e;
        if (interfaceC12035m71 == null) {
            return false;
        }
        ViewOnLayoutChangeListenerC11541j52.m31437a((ViewOnLayoutChangeListenerC11541j52) ((WX0) interfaceC12035m71).f17003b, menuItem);
        return false;
    }

    /* renamed from: j */
    public void m5459j() {
        ((AbstractC0340FC) this.f11278a).getClass();
    }

    /* renamed from: k */
    public void m5460k(float f, float f2, float f3, float f4, float f5, float f6) {
        ((ArrayList) this.f11278a).add(new C8733Bm1(f, f2, f3, f4, f5, f6));
    }

    /* renamed from: l */
    public void m5461l(float f, boolean z, boolean z2) {
        DM1 dm1 = (DM1) this.f11278a;
        float m29585q = C10987fk0.m29585q(f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        short s = (short) (m29585q == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 1 : m29585q == 1.0f ? 2 : 3);
        EventDispatcher reactEventDispatcher = dm1.getReactEventDispatcher();
        if (reactEventDispatcher != null) {
            reactEventDispatcher.mo85g(new C11747kN1(LV1.m4350F(dm1), dm1.getId(), m29585q, z, z2, s));
        }
    }

    /* renamed from: m */
    public void m5462m(String str) {
        AbstractC10379bz0.m10865q(str, "state");
        AbstractC13498v50.m35073s("BridgelessReact", str);
    }

    /* renamed from: n */
    public ArrayList m5463n() {
        CustomTabsIntent m5191a = new C0954OI().m5191a();
        m5191a.intent.setData(Uri.parse("https://expo.dev"));
        PackageManager packageManager = ((C6709hg) this.f11278a).m30096c().getPackageManager();
        if (packageManager == null) {
            throw new PackageManagerNotFoundException();
        }
        List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(m5191a.intent, 0);
        AbstractC10379bz0.m10864p(queryIntentActivities, "queryIntentActivities(...)");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<ResolveInfo> it = queryIntentActivities.iterator();
        while (it.hasNext()) {
            String str = it.next().activityInfo.packageName;
            AbstractC10379bz0.m10864p(str, "packageName");
            linkedHashSet.add(str);
        }
        return new ArrayList(linkedHashSet);
    }

    @Override // p000.InterfaceC6424dJ
    /* renamed from: o */
    public Iterable mo5464o(Object obj) {
        TC0 tc0 = (TC0) this.f11278a;
        Collection mo1042b = ((InterfaceC6464dx) obj).mo2811o().mo1042b();
        AbstractC10379bz0.m10864p(mo1042b, "getSupertypes(...)");
        ArrayList arrayList = new ArrayList();
        Iterator it = mo1042b.iterator();
        while (it.hasNext()) {
            InterfaceC8602zx mo1043c = ((AbstractC13206tI0) it.next()).mo362r0().mo1043c();
            UK0 uk0 = null;
            InterfaceC8602zx mo191a = mo1043c != null ? mo1043c.mo191a() : null;
            InterfaceC6464dx interfaceC6464dx = mo191a instanceof InterfaceC6464dx ? (InterfaceC6464dx) mo191a : null;
            if (interfaceC6464dx != null && (uk0 = tc0.m6965b(interfaceC6464dx)) == null) {
                uk0 = interfaceC6464dx;
            }
            if (uk0 != null) {
                arrayList.add(uk0);
            }
        }
        return arrayList;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        C13523vD1.m35098a((C13523vD1) this.f11278a);
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        C13523vD1 c13523vD1 = (C13523vD1) this.f11278a;
        if (!response.isSuccessful()) {
            new IOException(response.message());
            C13523vD1.m35098a(c13523vD1);
            return;
        }
        BufferedSource source = response.body().getSource();
        O02 o02 = new O02();
        o02.f10597e = c13523vD1;
        o02.f10593a = Pattern.compile("^[\\d]+$");
        o02.f10595c = new StringBuilder();
        o02.f10596d = "message";
        o02.f10594b = source;
        c13523vD1.f58919e = o02;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        BufferedSource bufferedSource = (BufferedSource) o02.f10594b;
        if (bufferedSource != null) {
            bufferedSource.timeout().timeout(0L, timeUnit);
        }
        c13523vD1.f58915a.getClass();
        EDebug.m27038l("SSE: onOpen(): " + response.toString());
        while (true) {
            Call call2 = c13523vD1.f58918d;
            if (call2 == null || call2.getCanceled()) {
                return;
            }
            O02 o022 = c13523vD1.f58919e;
            o022.getClass();
            try {
                o022.m5100i(((BufferedSource) o022.f10594b).readUtf8LineStrict());
            } catch (IOException unused) {
                C13523vD1.m35098a((C13523vD1) o022.f10597e);
                return;
            }
        }
    }

    @Override // com.adjust.sdk.OnPurchaseVerificationFinishedListener
    public void onVerificationFinished(AdjustPurchaseVerificationResult adjustPurchaseVerificationResult) {
        com.facebook.react.bridge.Callback callback = (com.facebook.react.bridge.Callback) this.f11278a;
        if (callback != null) {
            WritableMap createMap = Arguments.createMap();
            if (adjustPurchaseVerificationResult == null) {
                callback.invoke(createMap);
                return;
            }
            createMap.putString("verificationStatus", adjustPurchaseVerificationResult.getVerificationStatus() != null ? adjustPurchaseVerificationResult.getVerificationStatus() : "");
            createMap.putString(BackendInternalErrorDeserializer.CODE, String.valueOf(adjustPurchaseVerificationResult.getCode()));
            createMap.putString("message", adjustPurchaseVerificationResult.getMessage() != null ? adjustPurchaseVerificationResult.getMessage() : "");
            callback.invoke(createMap);
        }
    }

    /* renamed from: p */
    public InterfaceC10548d02 m5465p() {
        C0972OZ m5261a = C0972OZ.m5261a();
        if (m5261a.m5264c() == 1) {
            return new C10685ds0(true);
        }
        C9433Ol1 m31648I = AbstractC11621je0.m31648I(Boolean.FALSE);
        m5261a.m5268h(new C0417GO(m31648I, this));
        return m31648I;
    }

    /* renamed from: q */
    public void m5466q(float f) {
        ((ArrayList) this.f11278a).add(new C8787Cm1(f));
    }

    /* renamed from: r */
    public void m5467r(float f, float f2) {
        ((ArrayList) this.f11278a).add(new C13605vm1(f, f2));
    }

    /* renamed from: s */
    public void m5468s(float f, float f2) {
        ((ArrayList) this.f11278a).add(new C8841Dm1(f, f2));
    }

    /* renamed from: t */
    public void m5469t(float f, float f2) {
        ((ArrayList) this.f11278a).add(new C13768wm1(f, f2));
    }

    @Override // p000.InterfaceC9469Pc1
    /* renamed from: w */
    public Object mo5470w() {
        throw new JsonIOException((String) this.f11278a);
    }

    /* renamed from: x */
    public void m5471x() {
        synchronized (f11275c) {
            try {
                int i = f11277e;
                if (i < 5) {
                    f11277e = i + 1;
                    Ow2 ow2 = f11276d;
                    if (ow2 != null) {
                        this.f11278a = ow2;
                    }
                    f11276d = this;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: y */
    public void m5472y(float f) {
        ((ArrayList) this.f11278a).add(new C9111Im1(f));
    }

    public Ow2(int i) {
        switch (i) {
            case 8:
                this.f11278a = Collections.synchronizedList(new ArrayList());
                break;
            case 19:
                this.f11278a = null;
                break;
            case 24:
                this.f11278a = new ArrayList(32);
                break;
            default:
                this.f11278a = new CopyOnWriteArrayList();
                break;
        }
    }

    @Override // p000.InterfaceC1433Vf
    /* renamed from: a */
    public void mo5454a(int i) {
    }
}

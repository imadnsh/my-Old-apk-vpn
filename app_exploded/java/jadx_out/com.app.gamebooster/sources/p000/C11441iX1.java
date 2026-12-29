package p000;

import android.graphics.drawable.Drawable;
import android.view.autofill.AutofillValue;
import android.webkit.WebView;
import com.app.gamebooster.turbomodule.webview.WebViewActivity;
import com.ironsource.C3463Je;
import com.ironsource.C3565P8;
import com.ironsource.C3696We;
import com.ironsource.C5085k4;
import com.ironsource.C5090k9;
import com.ironsource.sdk.controller.C5328v;
import com.unity3d.ads.core.data.repository.DiagnosticEventRepository;
import com.unity3d.mediation.impression.LevelPlayImpressionDataListener;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.p020di.UnityAdsModule;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: iX1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class C11441iX1 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f47162a;

    /* renamed from: b */
    public final /* synthetic */ Object f47163b;

    public /* synthetic */ C11441iX1(C11441iX1 c11441iX1, C1391V c1391v) {
        this.f47162a = 5;
        this.f47163b = c11441iX1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String m4465a;
        Ti2 publicApiJob$lambda$1$lambda$0;
        Ti2 m20110b;
        boolean m22162a;
        boolean m22194a;
        Object m23987d;
        boolean z = false;
        switch (this.f47162a) {
            case 0:
                P31 p31 = (P31) this.f47163b;
                if (obj instanceof AbstractC12670q02) {
                    ((AbstractC12670q02) obj).m33465g(4);
                }
                p31.m5519a(obj);
                return Ti2.f14964a;
            case 1:
                C12256nX1 c12256nX1 = (C12256nX1) this.f47163b;
                synchronized (c12256nX1.f53290g) {
                    C12093mX1 c12093mX1 = c12256nX1.f53292i;
                    AbstractC10379bz0.m10862n(c12093mX1);
                    Object obj2 = c12093mX1.f52539b;
                    AbstractC10379bz0.m10862n(obj2);
                    int i = c12093mX1.f52541d;
                    A31 a31 = c12093mX1.f52540c;
                    if (a31 == null) {
                        a31 = new A31();
                        c12093mX1.f52540c = a31;
                        c12093mX1.f52543f.m5141m(obj2, a31);
                    }
                    c12093mX1.m32494b(obj, i, obj2, a31);
                }
                return Ti2.f14964a;
            case 2:
                C6706hd c6706hd = (C6706hd) obj;
                ((Function2) this.f47163b).invoke(c6706hd.f46409e.getValue(), AbstractC13100sh0.f57139b.f53375b.invoke(c6706hd.f46410f));
                return Ti2.f14964a;
            case 3:
                Drawable drawable = (Drawable) this.f47163b;
                InterfaceC0562IW interfaceC0562IW = (InterfaceC0562IW) obj;
                InterfaceC8202tu m3155B = interfaceC0562IW.mo3594h0().m3155B();
                drawable.setBounds(0, 0, (int) Float.intBitsToFloat((int) (interfaceC0562IW.mo3592b() >> 32)), (int) Float.intBitsToFloat((int) (interfaceC0562IW.mo3592b() & 4294967295L)));
                drawable.draw(AbstractC6476e8.m29000a(m3155B));
                return Ti2.f14964a;
            case 4:
                ((Function1) obj).invoke((Z62) this.f47163b);
                return Ti2.f14964a;
            case 5:
                C11441iX1 c11441iX1 = (C11441iX1) this.f47163b;
                InterfaceC14232ze2 interfaceC14232ze2 = (InterfaceC14232ze2) obj;
                if (!(interfaceC14232ze2 instanceof C6672h6)) {
                    throw new IllegalStateException("TextContextMenuDataNode.TraverseKey key must only be attached to instances of TextContextMenuDataNode.");
                }
                c11441iX1.invoke(((C6672h6) interfaceC14232ze2).f46039a);
                return Boolean.TRUE;
            case 6:
                C10735e82 c10735e82 = (C10735e82) this.f47163b;
                float floatValue = ((Float) obj).floatValue();
                C9217Kl1 c9217Kl1 = c10735e82.f43847a;
                float m4181h = c9217Kl1.m4181h() + floatValue;
                C9217Kl1 c9217Kl12 = c10735e82.f43848b;
                if (m4181h > c9217Kl12.m4181h()) {
                    floatValue = c9217Kl12.m4181h() - c9217Kl1.m4181h();
                } else if (m4181h < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    floatValue = -c9217Kl1.m4181h();
                }
                c9217Kl1.m4182i(c9217Kl1.m4181h() + floatValue);
                return Float.valueOf(floatValue);
            case 7:
                YP1 yp1 = (YP1) this.f47163b;
                AutofillValue autofillValue = ((C8483y9) obj).f60947a;
                Boolean valueOf = autofillValue.isToggle() ? Boolean.valueOf(autofillValue.getToggleValue()) : null;
                if (valueOf != null) {
                    EnumC11780kc2 enumC11780kc2 = valueOf.booleanValue() ? EnumC11780kc2.f51024a : EnumC11780kc2.f51025b;
                    InterfaceC12711qF0[] interfaceC12711qF0Arr = WP1.f16935a;
                    XP1 xp1 = UP1.f15402J;
                    InterfaceC12711qF0 interfaceC12711qF0 = WP1.f16935a[25];
                    yp1.mo100a(xp1, enumC11780kc2);
                    z = true;
                }
                return Boolean.valueOf(z);
            case 8:
                return new C0747L8((C10645de2) this.f47163b, 10);
            case 9:
                Ve2 ve2 = (Ve2) this.f47163b;
                C8070rx c8070rx = (C8070rx) obj;
                AbstractC10379bz0.m10865q(c8070rx, "$this$buildClassSerialDescriptor");
                C8070rx.m34027a(c8070rx, "first", ve2.f16390a.getDescriptor());
                C8070rx.m34027a(c8070rx, "second", ve2.f16391b.getDescriptor());
                C8070rx.m34027a(c8070rx, "third", ve2.f16392c.getDescriptor());
                return Ti2.f14964a;
            case 10:
                Lg2 lg2 = (Lg2) this.f47163b;
                GF0 gf0 = (GF0) obj;
                AbstractC10379bz0.m10865q(gf0, "it");
                lg2.getClass();
                IF0 if0 = gf0.f4864a;
                InterfaceC14176zF0 interfaceC14176zF0 = gf0.f4865b;
                if (if0 == null) {
                    return "*";
                }
                Lg2 lg22 = interfaceC14176zF0 instanceof Lg2 ? (Lg2) interfaceC14176zF0 : null;
                String valueOf2 = (lg22 == null || (m4465a = lg22.m4465a(true)) == null) ? String.valueOf(interfaceC14176zF0) : m4465a;
                int i2 = Kg2.f8110a[if0.ordinal()];
                if (i2 == 1) {
                    return valueOf2;
                }
                if (i2 == 2) {
                    return "in ".concat(valueOf2);
                }
                if (i2 == 3) {
                    return "out ".concat(valueOf2);
                }
                throw new NoWhenBranchMatchedException();
            case 11:
                publicApiJob$lambda$1$lambda$0 = UnityAdsModule.publicApiJob$lambda$1$lambda$0((DiagnosticEventRepository) this.f47163b, (Throwable) obj);
                return publicApiJob$lambda$1$lambda$0;
            case 12:
                m20110b = C3696We.m20110b((C3696We) this.f47163b, (C3463Je) obj);
                return m20110b;
            case 13:
                WebViewActivity webViewActivity = (WebViewActivity) this.f47163b;
                int i3 = WebViewActivity.f26645o;
                AbstractC10379bz0.m10865q((AbstractC9309Md1) obj, "$this$addCallback");
                C11665js2 c11665js2 = webViewActivity.f26647c;
                if (c11665js2 == null) {
                    AbstractC10379bz0.m10851d0("options");
                    throw null;
                }
                if (c11665js2.f50437n) {
                    WebView webView = webViewActivity.f26650f;
                    if (webView == null) {
                        AbstractC10379bz0.m10851d0("webView");
                        throw null;
                    }
                    if (webView.canGoBack()) {
                        WebView webView2 = webViewActivity.f26650f;
                        if (webView2 != null) {
                            webView2.goBack();
                            return Ti2.f14964a;
                        }
                        AbstractC10379bz0.m10851d0("webView");
                        throw null;
                    }
                }
                WebView webView3 = webViewActivity.f26650f;
                if (webView3 == null) {
                    AbstractC10379bz0.m10851d0("webView");
                    throw null;
                }
                String url = webView3.getUrl();
                if (url == null) {
                    url = "";
                }
                webViewActivity.m16087g("backPressed", url, "");
                return Ti2.f14964a;
            case 14:
                m22162a = C5085k4.m22162a((ConcurrentHashMap) this.f47163b, (String) obj);
                return Boolean.valueOf(m22162a);
            case 15:
                m22194a = C5090k9.m22194a((LevelPlayImpressionDataListener) this.f47163b, (Pair) obj);
                return Boolean.valueOf(m22194a);
            default:
                m23987d = ((C5328v) this.f47163b).m23987d((C3565P8) obj);
                return m23987d;
        }
    }

    public /* synthetic */ C11441iX1(Object obj, int i) {
        this.f47162a = i;
        this.f47163b = obj;
    }
}

package p000;

import android.view.ViewGroup;
import android.webkit.WebView;
import kotlin.jvm.functions.Function2;

/* renamed from: Ct0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8800Ct0 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C13136st0 f2264f;

    /* renamed from: g */
    public final /* synthetic */ int f2265g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8800Ct0(C13136st0 c13136st0, int i, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f2264f = c13136st0;
        this.f2265g = i;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C8800Ct0(this.f2264f, this.f2265g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C8800Ct0 c8800Ct0 = (C8800Ct0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c8800Ct0.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        C13136st0 c13136st0 = this.f2264f;
        WebView webView = c13136st0.f57294a;
        Ti2 ti2 = Ti2.f14964a;
        if (webView == null) {
            PS0.m5640g("WebView height update skipped, new height will be used once it is displayed.", null);
            return ti2;
        }
        ViewGroup.LayoutParams layoutParams = webView.getLayoutParams();
        if (layoutParams == null) {
            PS0.m5640g("WebView height update skipped because of null layoutParams, new height will be used once it is displayed.", null);
            return ti2;
        }
        int i = this.f2265g;
        layoutParams.height = i;
        WebView webView2 = c13136st0.f57294a;
        AbstractC10379bz0.m10862n(webView2);
        webView2.setLayoutParams(layoutParams);
        C0034AW c0034aw = c13136st0.f57311r;
        if (c0034aw != null) {
            c0034aw.setParams(c13136st0.m34455c(i, c13136st0.f57305l, c13136st0.f57296c));
        }
        return ti2;
    }
}

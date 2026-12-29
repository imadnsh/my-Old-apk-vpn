package com.ironsource;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.ironsource.C5126m4;
import com.ironsource.C5376v1;
import com.ironsource.InterfaceC4935c9;
import com.ironsource.InterfaceC5284s1;
import com.ironsource.mediationsdk.IronSource;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C1442Vl;
import p000.RunnableC14295zz2;

/* renamed from: com.ironsource.g3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C5008g3 implements InterfaceC3702X2 {

    /* renamed from: a */
    private final C4955da f35088a;

    /* renamed from: b */
    private final C5402w8 f35089b;

    /* renamed from: c */
    private final C5209o2 f35090c;

    /* renamed from: d */
    private final InterfaceC5450z1 f35091d;

    /* renamed from: e */
    private final InterfaceC3407Gc f35092e;

    /* renamed from: f */
    private final InterfaceC5447yg f35093f;

    /* renamed from: g */
    private final InterfaceC4935c9 f35094g;

    /* renamed from: h */
    private final InterfaceC4935c9.a f35095h;

    /* renamed from: i */
    private final boolean f35096i;

    /* renamed from: j */
    private C1442Vl f35097j;

    /* renamed from: k */
    private WeakReference<InterfaceC5027h3> f35098k;

    /* renamed from: l */
    private View.OnAttachStateChangeListener f35099l;

    /* renamed from: m */
    private WeakReference<FrameLayout> f35100m;

    /* renamed from: com.ironsource.g3$a */
    public static final class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            AbstractC10379bz0.m10865q(view, "v");
            C5364u8 size = C5008g3.this.m21783d().getSize();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(size.m24372c(), size.m24370a(), 17);
            if (C5008g3.this.f35096i) {
                ViewParent parent = C5008g3.this.m21783d().getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(C5008g3.this.m21783d());
                }
            }
            ((FrameLayout) view).addView(C5008g3.this.m21783d(), 0, layoutParams);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            AbstractC10379bz0.m10865q(view, "v");
            ((FrameLayout) view).removeAllViews();
        }
    }

    public C5008g3(C4955da c4955da, C5402w8 c5402w8, C5209o2 c5209o2, InterfaceC5450z1 interfaceC5450z1, InterfaceC3407Gc interfaceC3407Gc, InterfaceC5447yg interfaceC5447yg, InterfaceC4935c9 interfaceC4935c9, InterfaceC4935c9.a aVar, InterfaceC3564P7 interfaceC3564P7) {
        AbstractC10379bz0.m10865q(c4955da, C5126m4.i.f35990s0);
        AbstractC10379bz0.m10865q(c5402w8, "container");
        AbstractC10379bz0.m10865q(c5209o2, "auctionDataReporter");
        AbstractC10379bz0.m10865q(interfaceC5450z1, "analytics");
        AbstractC10379bz0.m10865q(interfaceC3407Gc, "networkDestroyAPI");
        AbstractC10379bz0.m10865q(interfaceC5447yg, "threadManager");
        AbstractC10379bz0.m10865q(interfaceC4935c9, "sessionDepthService");
        AbstractC10379bz0.m10865q(aVar, "sessionDepthServiceEditor");
        AbstractC10379bz0.m10865q(interfaceC3564P7, "epService");
        this.f35088a = c4955da;
        this.f35089b = c5402w8;
        this.f35090c = c5209o2;
        this.f35091d = interfaceC5450z1;
        this.f35092e = interfaceC3407Gc;
        this.f35093f = interfaceC5447yg;
        this.f35094g = interfaceC4935c9;
        this.f35095h = aVar;
        this.f35096i = interfaceC3564P7.mo18093o();
        String m21450f = c4955da.m21450f();
        AbstractC10379bz0.m10864p(m21450f, "getInstanceId(...)");
        String m21449e = c4955da.m21449e();
        AbstractC10379bz0.m10864p(m21449e, "getId(...)");
        this.f35097j = new C1442Vl(m21450f, m21449e);
        this.f35098k = new WeakReference<>(null);
        this.f35100m = new WeakReference<>(null);
        C4999fd c4999fd = new C4999fd();
        c4955da.m21444a(c4999fd);
        c4999fd.m21744a(this);
    }

    /* renamed from: b */
    public final void m21781b(WeakReference<FrameLayout> weakReference) {
        FrameLayout frameLayout;
        AbstractC10379bz0.m10865q(weakReference, "value");
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f35099l;
        if (onAttachStateChangeListener != null && (frameLayout = this.f35100m.get()) != null) {
            frameLayout.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        }
        this.f35100m = weakReference;
        a m21770a = m21770a();
        this.f35099l = m21770a;
        FrameLayout frameLayout2 = weakReference.get();
        if (frameLayout2 != null) {
            frameLayout2.addOnAttachStateChangeListener(m21770a);
        }
    }

    /* renamed from: c */
    public final C1442Vl m21782c() {
        return this.f35097j;
    }

    /* renamed from: d */
    public final C5402w8 m21783d() {
        return this.f35089b;
    }

    public final void finalize() {
        m21780b();
    }

    @Override // com.ironsource.InterfaceC3702X2
    public void onBannerClick() {
        InterfaceC5284s1.a.f37195a.m23615a().mo23605a(this.f35091d);
        this.f35093f.mo21886a(new RunnableC14295zz2(this, 2));
    }

    @Override // com.ironsource.InterfaceC3702X2
    public void onBannerShowSuccess() {
        InterfaceC4935c9 interfaceC4935c9 = this.f35094g;
        IronSource.EnumC5137a enumC5137a = IronSource.EnumC5137a.BANNER;
        InterfaceC5284s1.a.f37195a.m23623f(new C5376v1.w(interfaceC4935c9.mo21297a(enumC5137a))).mo23605a(this.f35091d);
        this.f35095h.mo21299b(enumC5137a);
        this.f35090c.mo23199b("onBannerShowSuccess");
        this.f35093f.mo21886a(new RunnableC14295zz2(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final void m21773c(C5008g3 c5008g3) {
        InterfaceC5027h3 interfaceC5027h3 = c5008g3.f35098k.get();
        if (interfaceC5027h3 != null) {
            interfaceC5027h3.onBannerAdClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final void m21774d(C5008g3 c5008g3) {
        InterfaceC5027h3 interfaceC5027h3 = c5008g3.f35098k.get();
        if (interfaceC5027h3 != null) {
            interfaceC5027h3.onBannerAdShown();
        }
    }

    /* renamed from: a */
    public final void m21778a(C1442Vl c1442Vl) {
        AbstractC10379bz0.m10865q(c1442Vl, "<set-?>");
        this.f35097j = c1442Vl;
    }

    /* renamed from: e */
    public final WeakReference<InterfaceC5027h3> m21784e() {
        return this.f35098k;
    }

    /* renamed from: f */
    public final WeakReference<FrameLayout> m21785f() {
        return this.f35100m;
    }

    /* renamed from: a */
    public final void m21779a(WeakReference<InterfaceC5027h3> weakReference) {
        AbstractC10379bz0.m10865q(weakReference, "<set-?>");
        this.f35098k = weakReference;
    }

    /* renamed from: a */
    private final a m21770a() {
        return new a();
    }

    /* renamed from: b */
    public final void m21780b() {
        InterfaceC5447yg.m24860a(this.f35093f, new RunnableC14295zz2(this, 1), 0L, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m21772b(C5008g3 c5008g3) {
        InterfaceC5284s1.d.f37218a.m23653b().mo23605a(c5008g3.f35091d);
        c5008g3.f35092e.mo18435a(c5008g3.f35088a);
    }

    public /* synthetic */ C5008g3(C4955da c4955da, C5402w8 c5402w8, C5209o2 c5209o2, InterfaceC5450z1 interfaceC5450z1, InterfaceC3407Gc interfaceC3407Gc, InterfaceC5447yg interfaceC5447yg, InterfaceC4935c9 interfaceC4935c9, InterfaceC4935c9.a aVar, InterfaceC3564P7 interfaceC3564P7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c4955da, c5402w8, c5209o2, interfaceC5450z1, (i & 16) != 0 ? new C3425Hc() : interfaceC3407Gc, (i & 32) != 0 ? C5032h8.f35160a : interfaceC5447yg, (i & 64) != 0 ? C4957dc.f34873x.m21537d().mo20265s() : interfaceC4935c9, (i & 128) != 0 ? C4957dc.f34873x.m21535a().mo20166i() : aVar, (i & 256) != 0 ? C4957dc.f34873x.m21537d().mo20259h() : interfaceC3564P7);
    }
}

package com.iab.omid.library.applovin.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.applovin.adsession.C3152a;
import com.iab.omid.library.applovin.devicevolume.C3167b;
import com.iab.omid.library.applovin.devicevolume.C3169d;
import com.iab.omid.library.applovin.devicevolume.C3170e;
import com.iab.omid.library.applovin.devicevolume.InterfaceC3168c;
import com.iab.omid.library.applovin.internal.C3174d;
import com.iab.omid.library.applovin.walking.TreeWalker;
import com.unity3d.services.UnityAdsConstants;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.applovin.internal.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C3179i implements C3174d.a, InterfaceC3168c {

    /* renamed from: f */
    private static C3179i f27678f;

    /* renamed from: a */
    private float f27679a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;

    /* renamed from: b */
    private final C3170e f27680b;

    /* renamed from: c */
    private final C3167b f27681c;

    /* renamed from: d */
    private C3169d f27682d;

    /* renamed from: e */
    private C3173c f27683e;

    public C3179i(C3170e c3170e, C3167b c3167b) {
        this.f27680b = c3170e;
        this.f27681c = c3167b;
    }

    /* renamed from: a */
    private C3173c m16968a() {
        if (this.f27683e == null) {
            this.f27683e = C3173c.m16920c();
        }
        return this.f27683e;
    }

    /* renamed from: c */
    public static C3179i m16969c() {
        if (f27678f == null) {
            f27678f = new C3179i(new C3170e(), new C3167b());
        }
        return f27678f;
    }

    /* renamed from: b */
    public float m16971b() {
        return this.f27679a;
    }

    /* renamed from: d */
    public void m16972d() {
        C3172b.m16917g().m16930a(this);
        C3172b.m16917g().m16933e();
        TreeWalker.getInstance().m17114h();
        this.f27682d.m16908b();
    }

    /* renamed from: e */
    public void m16973e() {
        TreeWalker.getInstance().m17115j();
        C3172b.m16917g().m16934f();
        this.f27682d.m16909c();
    }

    @Override // com.iab.omid.library.applovin.devicevolume.InterfaceC3168c
    /* renamed from: a */
    public void mo16900a(float f) {
        this.f27679a = f;
        Iterator<C3152a> it = m16968a().m16921a().iterator();
        while (it.hasNext()) {
            it.next().m16851d().m17000a(f);
        }
    }

    /* renamed from: a */
    public void m16970a(Context context) {
        this.f27682d = this.f27680b.m16910a(new Handler(), context, this.f27681c.m16899a(), this);
    }

    @Override // com.iab.omid.library.applovin.internal.C3174d.a
    /* renamed from: a */
    public void mo16914a(boolean z) {
        if (z) {
            TreeWalker.getInstance().m17114h();
        } else {
            TreeWalker.getInstance().m17113g();
        }
    }
}

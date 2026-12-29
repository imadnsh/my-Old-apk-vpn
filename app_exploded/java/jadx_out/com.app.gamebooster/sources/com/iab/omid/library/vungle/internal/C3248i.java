package com.iab.omid.library.vungle.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.vungle.adsession.C3220a;
import com.iab.omid.library.vungle.devicevolume.C3236b;
import com.iab.omid.library.vungle.devicevolume.C3238d;
import com.iab.omid.library.vungle.devicevolume.C3239e;
import com.iab.omid.library.vungle.devicevolume.InterfaceC3237c;
import com.iab.omid.library.vungle.internal.C3243d;
import com.iab.omid.library.vungle.walking.TreeWalker;
import com.unity3d.services.UnityAdsConstants;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.vungle.internal.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3248i implements C3243d.a, InterfaceC3237c {

    /* renamed from: f */
    private static C3248i f27846f;

    /* renamed from: a */
    private float f27847a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;

    /* renamed from: b */
    private final C3239e f27848b;

    /* renamed from: c */
    private final C3236b f27849c;

    /* renamed from: d */
    private C3238d f27850d;

    /* renamed from: e */
    private C3242c f27851e;

    public C3248i(C3239e c3239e, C3236b c3236b) {
        this.f27848b = c3239e;
        this.f27849c = c3236b;
    }

    /* renamed from: a */
    private C3242c m17282a() {
        if (this.f27851e == null) {
            this.f27851e = C3242c.m17233c();
        }
        return this.f27851e;
    }

    /* renamed from: c */
    public static C3248i m17283c() {
        if (f27846f == null) {
            f27846f = new C3248i(new C3239e(), new C3236b());
        }
        return f27846f;
    }

    /* renamed from: b */
    public float m17285b() {
        return this.f27847a;
    }

    /* renamed from: d */
    public void m17286d() {
        C3241b.m17230h().m17246e();
    }

    /* renamed from: e */
    public void m17287e() {
        C3241b.m17230h().m17243a(this);
        C3241b.m17230h().m17247f();
        TreeWalker.getInstance().m17439h();
        this.f27850d.m17221b();
    }

    /* renamed from: f */
    public void m17288f() {
        TreeWalker.getInstance().m17440j();
        C3241b.m17230h().m17248g();
        this.f27850d.m17222c();
    }

    @Override // com.iab.omid.library.vungle.devicevolume.InterfaceC3237c
    /* renamed from: a */
    public void mo17213a(float f) {
        this.f27847a = f;
        Iterator<C3220a> it = m17282a().m17234a().iterator();
        while (it.hasNext()) {
            it.next().m17163d().m17316a(f);
        }
    }

    /* renamed from: a */
    public void m17284a(Context context) {
        this.f27850d = this.f27848b.m17223a(new Handler(), context, this.f27849c.m17212a(), this);
    }

    @Override // com.iab.omid.library.vungle.internal.C3243d.a
    /* renamed from: a */
    public void mo17227a(boolean z) {
        if (z) {
            TreeWalker.getInstance().m17439h();
        } else {
            TreeWalker.getInstance().m17438g();
        }
    }
}

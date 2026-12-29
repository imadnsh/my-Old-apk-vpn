package com.iab.omid.library.applovin.internal;

import android.annotation.SuppressLint;
import android.view.View;
import com.iab.omid.library.applovin.adsession.C3152a;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.applovin.internal.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C3172b extends C3174d {

    /* renamed from: d */
    @SuppressLint({"StaticFieldLeak"})
    private static C3172b f27659d = new C3172b();

    private C3172b() {
    }

    /* renamed from: g */
    public static C3172b m16917g() {
        return f27659d;
    }

    @Override // com.iab.omid.library.applovin.internal.C3174d
    /* renamed from: b */
    public void mo16918b(boolean z) {
        Iterator<C3152a> it = C3173c.m16920c().m16923b().iterator();
        while (it.hasNext()) {
            it.next().m16851d().m17012a(z);
        }
    }

    @Override // com.iab.omid.library.applovin.internal.C3174d
    /* renamed from: d */
    public boolean mo16919d() {
        Iterator<C3152a> it = C3173c.m16920c().m16921a().iterator();
        while (it.hasNext()) {
            View m16852e = it.next().m16852e();
            if (m16852e != null && m16852e.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}

package com.iab.omid.library.vungle.internal;

import android.annotation.SuppressLint;
import android.view.View;
import com.iab.omid.library.vungle.adsession.C3220a;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.vungle.internal.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3241b extends C3243d {

    /* renamed from: d */
    @SuppressLint({"StaticFieldLeak"})
    private static C3241b f27827d = new C3241b();

    private C3241b() {
    }

    /* renamed from: h */
    public static C3241b m17230h() {
        return f27827d;
    }

    @Override // com.iab.omid.library.vungle.internal.C3243d
    /* renamed from: b */
    public void mo17231b(boolean z) {
        Iterator<C3220a> it = C3242c.m17233c().m17236b().iterator();
        while (it.hasNext()) {
            it.next().m17163d().m17328a(z);
        }
    }

    @Override // com.iab.omid.library.vungle.internal.C3243d
    /* renamed from: d */
    public boolean mo17232d() {
        Iterator<C3220a> it = C3242c.m17233c().m17234a().iterator();
        while (it.hasNext()) {
            View m17164e = it.next().m17164e();
            if (m17164e != null && m17164e.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}

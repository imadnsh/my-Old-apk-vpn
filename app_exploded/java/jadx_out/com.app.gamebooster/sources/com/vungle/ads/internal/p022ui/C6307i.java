package com.vungle.ads.internal.p022ui;

import android.view.MotionEvent;
import com.vungle.ads.internal.p022ui.view.InterfaceC6328h;
import com.vungle.ads.internal.presenter.C6235u;

/* renamed from: com.vungle.ads.internal.ui.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6307i implements InterfaceC6328h {

    /* renamed from: a */
    public final /* synthetic */ AbstractActivityC6310l f42639a;

    public C6307i(AbstractActivityC6310l abstractActivityC6310l) {
        this.f42639a = abstractActivityC6310l;
    }

    @Override // com.vungle.ads.internal.p022ui.view.InterfaceC6328h
    public final boolean onTouch(MotionEvent motionEvent) {
        C6235u c6235u = this.f42639a.f42644a;
        if (c6235u == null) {
            return false;
        }
        c6235u.m28262a(motionEvent);
        return false;
    }
}

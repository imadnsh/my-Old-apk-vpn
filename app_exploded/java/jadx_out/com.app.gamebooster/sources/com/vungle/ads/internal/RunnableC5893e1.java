package com.vungle.ads.internal;

import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.e1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC5893e1 implements Runnable {

    /* renamed from: a */
    public final ArrayList f41691a = new ArrayList();

    /* renamed from: b */
    public final ArrayList f41692b = new ArrayList();

    /* renamed from: c */
    public final /* synthetic */ C5943f1 f41693c;

    public RunnableC5893e1(C5943f1 c5943f1) {
        this.f41693c = c5943f1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Map map;
        Map map2;
        Map map3;
        InterfaceC5864c1 m27641b;
        Map map4;
        InterfaceC5864c1 m27641b2;
        this.f41693c.f41813f = false;
        map = this.f41693c.f41808a;
        for (Map.Entry entry : map.entrySet()) {
            View view = (View) entry.getKey();
            if (C5943f1.m27788a(this.f41693c, view, ((C5868d1) entry.getValue()).m27642c())) {
                this.f41691a.add(view);
            } else {
                this.f41692b.add(view);
            }
        }
        Iterator it = this.f41691a.iterator();
        while (it.hasNext()) {
            View view2 = (View) it.next();
            map4 = this.f41693c.f41808a;
            C5868d1 c5868d1 = (C5868d1) map4.get(view2);
            if (c5868d1 != null && (m27641b2 = c5868d1.m27641b()) != null) {
                m27641b2.onImpression(view2);
            }
            C5943f1 c5943f1 = this.f41693c;
            AbstractC10379bz0.m10864p(view2, AdaptyUiEventListener.VIEW);
            c5943f1.m27794a(view2);
        }
        this.f41691a.clear();
        Iterator it2 = this.f41692b.iterator();
        while (it2.hasNext()) {
            View view3 = (View) it2.next();
            map3 = this.f41693c.f41808a;
            C5868d1 c5868d12 = (C5868d1) map3.get(view3);
            if (c5868d12 != null && (m27641b = c5868d12.m27641b()) != null) {
                m27641b.onViewInvisible(view3);
            }
        }
        this.f41692b.clear();
        map2 = this.f41693c.f41808a;
        if (map2.isEmpty()) {
            return;
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            View view4 = (View) entry2.getKey();
            if (((C5868d1) entry2.getValue()).m27643d() == null && view4.isAttachedToWindow()) {
                C5943f1.m27789b(this.f41693c);
                return;
            }
        }
    }
}

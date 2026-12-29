package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import com.applovin.impl.sdk.C2782l;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.Zn2;

/* renamed from: com.applovin.impl.e1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2564e1 extends AbstractViewOnClickListenerC2841w2 {

    /* renamed from: e */
    private C2782l f23972e;

    /* renamed from: f */
    private List f23973f;

    /* renamed from: g */
    private final AtomicBoolean f23974g;

    /* renamed from: h */
    private List f23975h;

    /* renamed from: com.applovin.impl.e1$a */
    public enum a {
        RECENT_ADS,
        COUNT
    }

    public C2564e1(Context context) {
        super(context);
        this.f23974g = new AtomicBoolean();
        this.f23975h = new ArrayList();
    }

    /* renamed from: a */
    public void m12127a(List list, C2782l c2782l) {
        Activity m14714w0;
        this.f23972e = c2782l;
        this.f23973f = list;
        if (!(this.f26248a instanceof Activity) && (m14714w0 = c2782l.m14714w0()) != null) {
            this.f26248a = m14714w0;
        }
        if (list != null && this.f23974g.compareAndSet(false, true)) {
            this.f23975h = m12126a(this.f23973f);
        }
        AppLovinSdkUtils.runOnUiThread(new Zn2(this, 17));
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
    /* renamed from: b */
    public int mo12001b() {
        return a.COUNT.ordinal();
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
    /* renamed from: c */
    public List mo12002c(int i) {
        return this.f23975h;
    }

    /* renamed from: d */
    public List m12128d() {
        return this.f23973f;
    }

    /* renamed from: e */
    public C2782l m12129e() {
        return this.f23972e;
    }

    /* renamed from: f */
    public boolean m12130f() {
        return this.f23975h.size() == 0;
    }

    /* renamed from: g */
    public void m12131g() {
        this.f23974g.compareAndSet(true, false);
    }

    public String toString() {
        return "CreativeDebuggerListAdapter{isInitialized=" + this.f23974g.get() + "}";
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
    /* renamed from: d */
    public int mo12003d(int i) {
        return this.f23975h.size();
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
    /* renamed from: e */
    public C2832v2 mo12004e(int i) {
        return new C2502a5("RECENT ADS");
    }

    /* renamed from: a */
    private List m12126a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C2728q1((C2738r1) it.next(), this.f26248a));
        }
        return arrayList;
    }
}

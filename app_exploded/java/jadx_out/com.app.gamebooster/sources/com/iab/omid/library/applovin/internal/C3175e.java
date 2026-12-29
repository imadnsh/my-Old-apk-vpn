package com.iab.omid.library.applovin.internal;

import android.view.View;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.applovin.weakreference.C3212a;

/* renamed from: com.iab.omid.library.applovin.internal.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C3175e {

    /* renamed from: a */
    private final C3212a f27666a;

    /* renamed from: b */
    private final String f27667b;

    /* renamed from: c */
    private final FriendlyObstructionPurpose f27668c;

    /* renamed from: d */
    private final String f27669d;

    public C3175e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        this.f27666a = new C3212a(view);
        this.f27667b = view.getClass().getCanonicalName();
        this.f27668c = friendlyObstructionPurpose;
        this.f27669d = str;
    }

    /* renamed from: a */
    public String m16935a() {
        return this.f27669d;
    }

    /* renamed from: b */
    public FriendlyObstructionPurpose m16936b() {
        return this.f27668c;
    }

    /* renamed from: c */
    public C3212a m16937c() {
        return this.f27666a;
    }

    /* renamed from: d */
    public String m16938d() {
        return this.f27667b;
    }
}

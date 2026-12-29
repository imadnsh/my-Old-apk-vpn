package com.iab.omid.library.vungle.internal;

import android.view.View;
import com.iab.omid.library.vungle.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.vungle.weakreference.C3282a;

/* renamed from: com.iab.omid.library.vungle.internal.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3244e {

    /* renamed from: a */
    private final C3282a f27834a;

    /* renamed from: b */
    private final String f27835b;

    /* renamed from: c */
    private final FriendlyObstructionPurpose f27836c;

    /* renamed from: d */
    private final String f27837d;

    public C3244e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        this.f27834a = new C3282a(view);
        this.f27835b = view.getClass().getCanonicalName();
        this.f27836c = friendlyObstructionPurpose;
        this.f27837d = str;
    }

    /* renamed from: a */
    public String m17249a() {
        return this.f27837d;
    }

    /* renamed from: b */
    public FriendlyObstructionPurpose m17250b() {
        return this.f27836c;
    }

    /* renamed from: c */
    public C3282a m17251c() {
        return this.f27834a;
    }

    /* renamed from: d */
    public String m17252d() {
        return this.f27835b;
    }
}

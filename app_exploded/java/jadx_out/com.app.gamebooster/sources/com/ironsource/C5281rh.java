package com.ironsource;

import android.app.Activity;
import android.content.Context;
import p000.IF1;
import p000.InterfaceC11564jD1;
import p000.InterfaceC12711qF0;
import p000.L31;

/* renamed from: com.ironsource.rh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5281rh implements InterfaceC5249q4 {

    /* renamed from: c */
    static final /* synthetic */ InterfaceC12711qF0[] f37187c = {IF1.f6249a.mo3772f(new L31(C5281rh.class, "activity", "getActivity()Landroid/app/Activity;", 0))};

    /* renamed from: a */
    private Context f37188a;

    /* renamed from: b */
    private final InterfaceC11564jD1 f37189b;

    public C5281rh(Activity activity, Context context) {
        this.f37188a = context;
        this.f37189b = C5252q7.m23454a(activity);
    }

    @Override // com.ironsource.InterfaceC5249q4
    /* renamed from: a */
    public void mo19813a(Context context) {
        this.f37188a = context;
    }

    @Override // com.ironsource.InterfaceC5249q4
    /* renamed from: b */
    public Context mo19814b() {
        return this.f37188a;
    }

    @Override // com.ironsource.InterfaceC5249q4
    /* renamed from: a */
    public Activity mo19811a() {
        return (Activity) this.f37189b.getValue(this, f37187c[0]);
    }

    @Override // com.ironsource.InterfaceC5249q4
    /* renamed from: a */
    public void mo19812a(Activity activity) {
        this.f37189b.setValue(this, f37187c[0], activity);
    }
}

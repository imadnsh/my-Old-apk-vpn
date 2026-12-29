package com.vungle.ads.internal;

import android.content.Context;
import com.vungle.ads.internal.model.C6124w3;
import com.vungle.ads.internal.presenter.InterfaceC6213e0;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.t1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6275t1 extends AbstractC5848a1 implements InterfaceC6213e0 {

    /* renamed from: r */
    public String f42577r;

    /* renamed from: s */
    public String f42578s;

    /* renamed from: t */
    public String f42579t;

    /* renamed from: u */
    public String f42580u;

    /* renamed from: v */
    public String f42581v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6275t1(Context context) {
        super(context);
        AbstractC10379bz0.m10865q(context, "context");
    }

    /* renamed from: a */
    public final void m28360a(String str) {
        this.f42578s = str;
    }

    /* renamed from: b */
    public final void m28361b(String str) {
        this.f42579t = str;
    }

    /* renamed from: c */
    public final void m28362c(String str) {
        this.f42580u = str;
    }

    /* renamed from: d */
    public final void m28363d(String str) {
        this.f42577r = str;
    }

    /* renamed from: e */
    public final void m28364e(String str) {
        this.f42581v = str;
    }

    @Override // com.vungle.ads.internal.AbstractC5848a1
    /* renamed from: k */
    public final InterfaceC6213e0 mo27625k() {
        return this;
    }

    /* renamed from: l */
    public final String m28365l() {
        return this.f42578s;
    }

    /* renamed from: m */
    public final String m28366m() {
        return this.f42579t;
    }

    /* renamed from: n */
    public final String m28367n() {
        return this.f42580u;
    }

    /* renamed from: o */
    public final String m28368o() {
        return this.f42577r;
    }

    /* renamed from: p */
    public final String m28369p() {
        return this.f42581v;
    }

    @Override // com.vungle.ads.internal.AbstractC6295u
    /* renamed from: a */
    public final boolean mo27796a(C6124w3 c6124w3) {
        AbstractC10379bz0.m10865q(c6124w3, "placement");
        return c6124w3.m28055j();
    }
}

package p000;

import android.graphics.drawable.Animatable;

/* renamed from: vr0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13619vr0 extends C7630lm {

    /* renamed from: b */
    public final C1746aM f59372b;

    /* renamed from: c */
    public long f59373c = -1;

    public C13619vr0(C1746aM c1746aM) {
        this.f59372b = c1746aM;
    }

    @Override // p000.C7630lm, p000.InterfaceC0545IF
    /* renamed from: j */
    public final void mo700j(String str, Object obj, Animatable animatable) {
        AbstractC10379bz0.m10865q(str, "id");
        long currentTimeMillis = System.currentTimeMillis() - this.f59373c;
        C1746aM c1746aM = this.f59372b;
        c1746aM.f19988s = currentTimeMillis;
        c1746aM.invalidateSelf();
    }

    @Override // p000.C7630lm, p000.InterfaceC0545IF
    /* renamed from: l */
    public final void mo701l(Object obj, String str) {
        AbstractC10379bz0.m10865q(str, "id");
        this.f59373c = System.currentTimeMillis();
    }
}

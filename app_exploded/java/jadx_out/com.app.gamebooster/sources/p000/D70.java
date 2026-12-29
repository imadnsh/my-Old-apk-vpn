package p000;

import java.io.FileOutputStream;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class D70 extends AbstractC0017AF {

    /* renamed from: f */
    public FileOutputStream f2442f;

    /* renamed from: g */
    public FileOutputStream f2443g;

    /* renamed from: h */
    public /* synthetic */ Object f2444h;

    /* renamed from: i */
    public final /* synthetic */ E70 f2445i;

    /* renamed from: j */
    public int f2446j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D70(E70 e70, AbstractC0017AF abstractC0017AF) {
        super(abstractC0017AF);
        this.f2445i = e70;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f2444h = obj;
        this.f2446j |= Integer.MIN_VALUE;
        return this.f2445i.m1783b(null, this);
    }
}

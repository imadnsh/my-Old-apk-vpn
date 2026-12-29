package p000;

import kotlinx.coroutines.sync.Mutex;

/* renamed from: pK1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12559pK1 extends AbstractC0017AF {

    /* renamed from: f */
    public C1320Ts f54729f;

    /* renamed from: g */
    public Mutex f54730g;

    /* renamed from: h */
    public /* synthetic */ Object f54731h;

    /* renamed from: i */
    public final /* synthetic */ C1320Ts f54732i;

    /* renamed from: j */
    public int f54733j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12559pK1(C1320Ts c1320Ts, AbstractC0017AF abstractC0017AF) {
        super(abstractC0017AF);
        this.f54732i = c1320Ts;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f54731h = obj;
        this.f54733j |= Integer.MIN_VALUE;
        return this.f54732i.m7137h0(this);
    }
}

package p000;

import java.util.List;

/* renamed from: Jo0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9168Jo0 extends AbstractC0017AF {

    /* renamed from: f */
    public List f7426f;

    /* renamed from: g */
    public /* synthetic */ Object f7427g;

    /* renamed from: h */
    public final /* synthetic */ C9492Po0 f7428h;

    /* renamed from: i */
    public int f7429i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9168Jo0(C9492Po0 c9492Po0, AbstractC0017AF abstractC0017AF) {
        super(abstractC0017AF);
        this.f7428h = c9492Po0;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f7427g = obj;
        this.f7429i |= Integer.MIN_VALUE;
        return this.f7428h.m5704a(null, this);
    }
}

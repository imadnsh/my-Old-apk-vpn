package p000;

import javax.crypto.spec.GCMParameterSpec;

/* renamed from: o */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7776o extends AbstractC0017AF {

    /* renamed from: f */
    public String f53687f;

    /* renamed from: g */
    public GCMParameterSpec f53688g;

    /* renamed from: h */
    public /* synthetic */ Object f53689h;

    /* renamed from: i */
    public final /* synthetic */ C14046yV0 f53690i;

    /* renamed from: j */
    public int f53691j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7776o(C14046yV0 c14046yV0, AbstractC0017AF abstractC0017AF) {
        super(abstractC0017AF);
        this.f53690i = c14046yV0;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f53689h = obj;
        this.f53691j |= Integer.MIN_VALUE;
        return this.f53690i.m36107h(null, null, false, null, null, this);
    }
}

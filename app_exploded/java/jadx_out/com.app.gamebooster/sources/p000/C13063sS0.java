package p000;

import kotlinx.coroutines.sync.Mutex;

/* renamed from: sS0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13063sS0 extends AbstractC0017AF {

    /* renamed from: f */
    public C12410oS0 f56996f;

    /* renamed from: g */
    public Mutex f56997g;

    /* renamed from: h */
    public /* synthetic */ Object f56998h;

    /* renamed from: i */
    public final /* synthetic */ C12410oS0 f56999i;

    /* renamed from: j */
    public int f57000j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13063sS0(C12410oS0 c12410oS0, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f56999i = c12410oS0;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f56998h = obj;
        this.f57000j |= Integer.MIN_VALUE;
        int i = C12410oS0.f53999m;
        return this.f56999i.m32996d(this);
    }
}

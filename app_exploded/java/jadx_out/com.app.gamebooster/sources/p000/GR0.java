package p000;

import kotlinx.coroutines.sync.Mutex;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class GR0 extends AbstractC0017AF {

    /* renamed from: f */
    public Object f4974f;

    /* renamed from: g */
    public Mutex f4975g;

    /* renamed from: h */
    public C11537j41 f4976h;

    /* renamed from: i */
    public /* synthetic */ Object f4977i;

    /* renamed from: j */
    public final /* synthetic */ FR0 f4978j;

    /* renamed from: k */
    public int f4979k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GR0(FR0 fr0, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f4978j = fr0;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f4977i = obj;
        this.f4979k |= Integer.MIN_VALUE;
        return this.f4978j.m2282a(this);
    }
}

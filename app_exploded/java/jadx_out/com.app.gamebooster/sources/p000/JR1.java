package p000;

import androidx.glance.session.SessionWorker;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class JR1 extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f7138f;

    /* renamed from: g */
    public final /* synthetic */ SessionWorker f7139g;

    /* renamed from: h */
    public int f7140h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JR1(SessionWorker sessionWorker, AbstractC0017AF abstractC0017AF) {
        super(abstractC0017AF);
        this.f7139g = sessionWorker;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f7138f = obj;
        this.f7140h |= Integer.MIN_VALUE;
        return this.f7139g.doWork(this);
    }
}

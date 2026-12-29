package p000;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.runtime.ReactHostImpl;

/* renamed from: Qj0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9536Qj0 implements InterfaceC11555jA1 {

    /* renamed from: a */
    public final /* synthetic */ int f12630a;

    /* renamed from: b */
    public final /* synthetic */ AbstractServiceC9590Rj0 f12631b;

    /* renamed from: c */
    public final /* synthetic */ C9320Mj0 f12632c;

    /* renamed from: d */
    public final /* synthetic */ Object f12633d;

    public /* synthetic */ C9536Qj0(AbstractServiceC9590Rj0 abstractServiceC9590Rj0, C9320Mj0 c9320Mj0, Object obj, int i) {
        this.f12630a = i;
        this.f12631b = abstractServiceC9590Rj0;
        this.f12632c = c9320Mj0;
        this.f12633d = obj;
    }

    @Override // p000.InterfaceC11555jA1
    /* renamed from: a */
    public final void mo2044a(ReactApplicationContext reactApplicationContext) {
        switch (this.f12630a) {
            case 0:
                this.f12631b.m6469d(reactApplicationContext, this.f12632c);
                ((ReactHostImpl) this.f12633d).m16228k(this);
                break;
            default:
                this.f12631b.m6469d(reactApplicationContext, this.f12632c);
                ((C12207nA1) this.f12633d).f52988r.remove(this);
                break;
        }
    }
}

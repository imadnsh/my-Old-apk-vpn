package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: mu */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C7704mu implements InterfaceC9040He0 {

    /* renamed from: a */
    public final /* synthetic */ int f52809a;

    /* renamed from: b */
    public final /* synthetic */ Function1 f52810b;

    public /* synthetic */ C7704mu(Function1 function1, int i) {
        this.f52809a = i;
        this.f52810b = function1;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f52809a) {
            case 0:
                this.f52810b.invoke((Throwable) obj);
                break;
            default:
                this.f52810b.invoke(new C13089sd1(((C9765Up1) obj2).f15746c));
                break;
        }
        return Ti2.f14964a;
    }
}

package p000;

import java.lang.reflect.Type;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AF0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f126a;

    /* renamed from: b */
    public final BF0 f127b;

    public /* synthetic */ AF0(BF0 bf0, int i) {
        this.f126a = i;
        this.f127b = bf0;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f126a) {
            case 0:
                BF0 bf0 = this.f127b;
                return bf0.m490a(bf0.f928a);
            default:
                HF1 hf1 = this.f127b.f929b;
                Type type = hf1 != null ? (Type) hf1.invoke() : null;
                AbstractC10379bz0.m10862n(type);
                return AbstractC10426cF1.m11013c(type);
        }
    }
}

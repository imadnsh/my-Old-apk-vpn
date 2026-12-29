package p000;

import java.util.List;

/* renamed from: Nb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0909Nb extends AbstractC0000A {

    /* renamed from: c */
    public final /* synthetic */ int f10275c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0909Nb(List list, int i) {
        super(list, 3);
        this.f10275c = i;
    }

    @Override // p000.InterfaceC1429Vb
    /* renamed from: l0 */
    public final AbstractC8458xm mo5012l0() {
        switch (this.f10275c) {
            case 0:
                return new C0326Ez((List) this.f1b, 0);
            case 1:
                return new C11307hi0((List) this.f1b, 0);
            case 2:
                return new C0326Ez((List) this.f1b, 1);
            case 3:
                return new C11307hi0((List) this.f1b, 1);
            case 4:
                return new C11307hi0((List) this.f1b, 2);
            case 5:
                return new OS1((List) this.f1b);
            default:
                return new C0326Ez((List) this.f1b, 2);
        }
    }
}

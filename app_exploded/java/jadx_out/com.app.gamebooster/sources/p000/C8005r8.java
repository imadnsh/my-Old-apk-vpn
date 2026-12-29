package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: r8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8005r8 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f55972i;

    /* renamed from: j */
    public final /* synthetic */ YE1 f55973j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8005r8(YE1 ye1, int i) {
        super(1);
        this.f55972i = i;
        this.f55973j = ye1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        switch (this.f55972i) {
            case 0:
                this.f55973j.f18428a = (C11612jb0) obj;
                return Boolean.TRUE;
            case 1:
                AbstractC11316hl0 abstractC11316hl0 = (AbstractC11316hl0) obj;
                YE1 ye1 = this.f55973j;
                Object obj2 = ye1.f18428a;
                if (obj2 == null && abstractC11316hl0.f46577c) {
                    ye1.f18428a = abstractC11316hl0;
                } else if (obj2 != null) {
                    abstractC11316hl0.getClass();
                }
                return Boolean.TRUE;
            default:
                InterfaceC0620JQ interfaceC0620JQ = (InterfaceC14232ze2) obj;
                if (((AbstractC11039g11) interfaceC0620JQ).getNode().isAttached()) {
                    this.f55973j.f18428a = interfaceC0620JQ;
                    z = false;
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}

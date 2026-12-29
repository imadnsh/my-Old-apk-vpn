package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: MV */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0838MV extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f9375i = 0;

    /* renamed from: j */
    public final /* synthetic */ TE1 f9376j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0838MV(TE1 te1) {
        super(1);
        this.f9376j = te1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f9375i) {
            case 0:
                C0902NV c0902nv = (C0902NV) obj;
                if (!c0902nv.isAttached()) {
                    break;
                } else {
                    if (c0902nv.f10194b != null) {
                        AbstractC13145sw0.m34491b("DragAndDropTarget self reference must be null at the start of a drag and drop session");
                    }
                    c0902nv.f10194b = null;
                    TE1 te1 = this.f9376j;
                    te1.f14597a = te1.f14597a;
                    break;
                }
            default:
                if (!((AbstractC11316hl0) obj).f46577c) {
                    break;
                } else {
                    this.f9376j.f14597a = false;
                    break;
                }
        }
        return EnumC14070ye2.f61311a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0838MV(Ow2 ow2, C0902NV c0902nv, TE1 te1) {
        super(1);
        this.f9376j = te1;
    }
}

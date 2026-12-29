package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: n40, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C12188n40 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f52909a;

    /* renamed from: b */
    public final /* synthetic */ Function1 f52910b;

    public /* synthetic */ C12188n40(Function1 function1, int i) {
        this.f52909a = i;
        this.f52910b = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f52909a) {
            case 0:
                this.f52910b.invoke(new C8941Fi1(((Boolean) obj).booleanValue()));
                return Ti2.f14964a;
            case 1:
                this.f52910b.invoke(new C9265Li1(((Integer) obj).intValue()));
                return Ti2.f14964a;
            case 2:
                this.f52910b.invoke(new C9481Pi1(((Integer) obj).intValue()));
                return Ti2.f14964a;
            case 3:
                Function1 function1 = this.f52910b;
                C10537cx0 c10537cx0 = (C10537cx0) obj;
                c10537cx0.f42949a = "offset";
                c10537cx0.f42951c.m33063c(function1, "offset");
                return Ti2.f14964a;
            case 4:
                Function1 function12 = this.f52910b;
                AbstractC10379bz0.m10865q((C1033PU) obj, "$this$DisposableEffect");
                return new C0747L8(function12, 9);
            case 5:
                OW1 ow1 = (OW1) this.f52910b.invoke((TW1) obj);
                synchronized (VW1.f16303c) {
                    VW1.f16304d = VW1.f16304d.m7013j(ow1.mo5219g());
                }
                return ow1;
            default:
                Function1 function13 = this.f52910b;
                Long l = (Long) obj;
                l.longValue();
                return function13.invoke(l);
        }
    }
}

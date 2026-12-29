package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: jn */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C7492jn implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f50362a;

    /* renamed from: b */
    public final /* synthetic */ C11716k92 f50363b;

    /* renamed from: c */
    public final /* synthetic */ Function1 f50364c;

    public /* synthetic */ C7492jn(C11716k92 c11716k92, Function1 function1, int i) {
        this.f50362a = i;
        this.f50363b = c11716k92;
        this.f50364c = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f50362a) {
            case 0:
                C10738e92 c10738e92 = (C10738e92) obj;
                C11716k92 c11716k92 = this.f50363b;
                if (c11716k92 != null) {
                    c11716k92.f50665a.setValue(c10738e92);
                }
                Function1 function1 = this.f50364c;
                if (function1 != null) {
                    function1.invoke(c10738e92);
                }
                return Ti2.f14964a;
            default:
                C11716k92 c11716k922 = this.f50363b;
                C11930lX1 c11930lX1 = c11716k922.f50667c;
                Function1 function12 = this.f50364c;
                c11930lX1.add(function12);
                return new C0814M8(5, c11716k922, function12);
        }
    }
}

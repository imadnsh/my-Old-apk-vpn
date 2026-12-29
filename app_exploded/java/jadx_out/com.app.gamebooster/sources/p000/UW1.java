package p000;

import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class UW1 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f15471a;

    /* renamed from: b */
    public final /* synthetic */ Function1 f15472b;

    /* renamed from: c */
    public final /* synthetic */ Function1 f15473c;

    public /* synthetic */ UW1(Function1 function1, Function1 function12, int i) {
        this.f15471a = i;
        this.f15472b = function1;
        this.f15473c = function12;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f15471a) {
            case 0:
                this.f15472b.invoke(obj);
                this.f15473c.invoke(obj);
                break;
            default:
                this.f15472b.invoke(obj);
                this.f15473c.invoke(obj);
                break;
        }
        return Ti2.f14964a;
    }
}

package p000;

import android.content.Context;
import java.io.File;

/* renamed from: bK0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10272bK0 implements InterfaceC12611ph0 {

    /* renamed from: b */
    public static final C10272bK0 f21751b = new C10272bK0(0);

    /* renamed from: c */
    public static final C10272bK0 f21752c = new C10272bK0(1);

    /* renamed from: a */
    public final /* synthetic */ int f21753a;

    public /* synthetic */ C10272bK0(int i) {
        this.f21753a = i;
    }

    @Override // p000.InterfaceC12611ph0
    /* renamed from: a */
    public final File mo10636a(Context context, String str) {
        switch (this.f21753a) {
            case 0:
                return AbstractC12586pY0.m33285m(context, str);
            default:
                return Uv2.m7493a0(context, str);
        }
    }

    @Override // p000.InterfaceC12611ph0
    /* renamed from: b */
    public final Object mo10637b(Context context, String str) {
        switch (this.f21753a) {
            case 0:
                return W81.m7856k(UJ0.f15319a, null, null, null, new C10109aK0(context, str, 0), 14);
            default:
                C10109aK0 c10109aK0 = new C10109aK0(context, str, 1);
                C0027AP c0027ap = AbstractC0624JU.f7176a;
                C8224uF m8923b = AbstractC1676ZI.m8923b(ExecutorC0554IO.f6345b.plus(AbstractC1609YI.m8520b()));
                return new C9875Wq1(new C9875Wq1(new C0022AK(new C12689q70(TA1.f14525g, new C7684ma((InterfaceC13254te0) c10109aK0, 22)), Uv2.m7483R(new C0153CJ(C12994s00.f56619a, null)), new C10381bz2(29), m8923b)));
        }
    }
}

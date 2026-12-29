package p000;

import com.ironsource.C5192n4;
import kotlin.jvm.functions.Function1;

/* renamed from: g40, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C11047g40 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f45366a;

    /* renamed from: b */
    public final /* synthetic */ V31 f45367b;

    /* renamed from: c */
    public final /* synthetic */ V31 f45368c;

    public /* synthetic */ C11047g40(V31 v31, V31 v312, int i) {
        this.f45366a = i;
        this.f45367b = v31;
        this.f45368c = v312;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f45366a) {
            case 0:
                YI0 yi0 = (YI0) obj;
                AbstractC10379bz0.m10865q(yi0, C5192n4.f36678f);
                YI0 mo8550T = yi0.mo8550T();
                long mo8557x = mo8550T != null ? mo8550T.mo8557x(yi0, 0L) : 0L;
                this.f45367b.setValue(new C14125yx0((((int) Float.intBitsToFloat((int) (mo8557x & 4294967295L))) & 4294967295L) | (((int) Float.intBitsToFloat((int) (mo8557x >> 32))) << 32)));
                this.f45368c.setValue(new C9024Gx0(yi0.mo8555o()));
                break;
            default:
                String str = (String) obj;
                AbstractC10379bz0.m10865q(str, "error");
                AbstractC13019s81.m34092e(this.f45367b, false);
                this.f45368c.setValue(str);
                break;
        }
        return Ti2.f14964a;
    }
}

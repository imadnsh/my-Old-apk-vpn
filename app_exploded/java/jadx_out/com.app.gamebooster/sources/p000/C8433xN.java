package p000;

import java.util.function.IntUnaryOperator;

/* renamed from: xN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C8433xN implements IntUnaryOperator {

    /* renamed from: a */
    public final /* synthetic */ int f60326a;

    public /* synthetic */ C8433xN(int i) {
        this.f60326a = i;
    }

    @Override // java.util.function.IntUnaryOperator
    public final int applyAsInt(int i) {
        switch (this.f60326a) {
            case 0:
                return C8497yN.f61087c.m5168u(i);
            default:
                int i2 = i - 1;
                if (i2 < 0) {
                    return 0;
                }
                return i2;
        }
    }
}

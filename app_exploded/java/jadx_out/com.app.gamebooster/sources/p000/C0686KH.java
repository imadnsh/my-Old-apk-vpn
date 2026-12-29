package p000;

import expo.modules.crypto.C6532b;
import expo.modules.crypto.DigestAlgorithm;
import expo.modules.crypto.DigestOptions;
import java.security.SecureRandom;
import kotlin.jvm.functions.Function1;

/* renamed from: KH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0686KH implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f7806a;

    /* renamed from: b */
    public final /* synthetic */ C6532b f7807b;

    public /* synthetic */ C0686KH(C6532b c6532b, int i) {
        this.f7806a = i;
        this.f7807b = c6532b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f7806a) {
            case 0:
                Object[] objArr = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr, "<destruct>");
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                DigestOptions digestOptions = (DigestOptions) objArr[2];
                DigestAlgorithm digestAlgorithm = (DigestAlgorithm) obj2;
                return C6532b.m29223d(this.f7807b, digestAlgorithm, (String) obj3, digestOptions);
            case 1:
                Object[] objArr2 = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr2, "<destruct>");
                return C6532b.m29224e(this.f7807b, ((Number) objArr2[0]).intValue());
            case 2:
                Object[] objArr3 = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr3, "<destruct>");
                Object obj4 = objArr3[0];
                Object obj5 = objArr3[1];
                DigestOptions digestOptions2 = (DigestOptions) objArr3[2];
                DigestAlgorithm digestAlgorithm2 = (DigestAlgorithm) obj4;
                return C6532b.m29223d(this.f7807b, digestAlgorithm2, (String) obj5, digestOptions2);
            case 3:
                Object[] objArr4 = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr4, "<destruct>");
                return C6532b.m29224e(this.f7807b, ((Number) objArr4[0]).intValue());
            default:
                Object[] objArr5 = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr5, "<destruct>");
                Yg2 yg2 = (Yg2) objArr5[0];
                byte[] bArr = new byte[yg2.mo272d()];
                ((SecureRandom) this.f7807b.f44500c.getValue()).nextBytes(bArr);
                yg2.write(bArr, yg2.mo270a(), yg2.mo272d());
                return Ti2.f14964a;
        }
    }
}

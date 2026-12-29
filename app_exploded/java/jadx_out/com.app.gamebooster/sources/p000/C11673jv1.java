package p000;

import com.applovin.sdk.AppLovinEventParameters;
import java.math.BigDecimal;

/* renamed from: jv1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11673jv1 extends Q01 {
    public C11673jv1() {
        super(null, null, 3, null);
    }

    public final BigDecimal getAmount() {
        return Q01.m5821e(this, "amount");
    }

    public final String getIso() {
        return m5839s("iso", null);
    }

    public final String getSku() {
        return m5839s(AppLovinEventParameters.PRODUCT_IDENTIFIER, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C11673jv1(String str, String str2, BigDecimal bigDecimal) {
        this();
        AbstractC10379bz0.m10865q(str, AppLovinEventParameters.PRODUCT_IDENTIFIER);
        AbstractC10379bz0.m10865q(str2, "iso");
        AbstractC10379bz0.m10865q(bigDecimal, "amount");
        Q01.m5820J(this, AppLovinEventParameters.PRODUCT_IDENTIFIER, str, 12);
        Q01.m5820J(this, "iso", str2, 12);
        Q01.m5826x(this, "amount", bigDecimal);
    }
}

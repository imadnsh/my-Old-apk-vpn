package expo.modules.kotlin.jni;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.EnumC6422dH;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, m32050d2 = {"Lexpo/modules/kotlin/jni/SingleType;", "", "", "getCppType", "()I", "Lexpo/modules/kotlin/jni/ExpectedType;", "getFirstParameterType", "()Lexpo/modules/kotlin/jni/ExpectedType;", "getSecondParameterType", "expo-modules-core_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class SingleType {

    /* renamed from: a */
    public final EnumC6422dH f44524a;

    /* renamed from: b */
    public final ExpectedType[] f44525b;

    public SingleType(EnumC6422dH enumC6422dH, ExpectedType[] expectedTypeArr) {
        AbstractC10379bz0.m10865q(enumC6422dH, "expectedCppType");
        this.f44524a = enumC6422dH;
        this.f44525b = expectedTypeArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!SingleType.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type expo.modules.kotlin.jni.SingleType");
        SingleType singleType = (SingleType) obj;
        return this.f44524a == singleType.f44524a && Arrays.equals(this.f44525b, singleType.f44525b);
    }

    public final int getCppType() {
        return this.f44524a.f43297b;
    }

    public final ExpectedType getFirstParameterType() {
        ExpectedType[] expectedTypeArr = this.f44525b;
        if (expectedTypeArr != null) {
            return expectedTypeArr[0];
        }
        return null;
    }

    public final ExpectedType getSecondParameterType() {
        ExpectedType[] expectedTypeArr = this.f44525b;
        if (expectedTypeArr != null) {
            return expectedTypeArr[1];
        }
        return null;
    }

    public final int hashCode() {
        int hashCode = this.f44524a.hashCode() * 31;
        ExpectedType[] expectedTypeArr = this.f44525b;
        return hashCode + (expectedTypeArr != null ? Arrays.hashCode(expectedTypeArr) : 0);
    }
}

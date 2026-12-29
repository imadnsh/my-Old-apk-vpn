package expo.modules.kotlin.jni;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC7626li;
import p000.EnumC6422dH;

@Metadata(m32049d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000bJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, m32050d2 = {"Lexpo/modules/kotlin/jni/ExpectedType;", "", "", "getCombinedTypes", "()I", "", "Lexpo/modules/kotlin/jni/SingleType;", "getPossibleTypes", "()[Lexpo/modules/kotlin/jni/SingleType;", "getFirstType", "()Lexpo/modules/kotlin/jni/SingleType;", "fk0", "expo-modules-core_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ExpectedType {

    /* renamed from: a */
    public final SingleType[] f44513a;

    /* renamed from: b */
    public final int f44514b;

    public ExpectedType(SingleType... singleTypeArr) {
        AbstractC10379bz0.m10865q(singleTypeArr, "innerPossibleTypes");
        this.f44513a = singleTypeArr;
        int i = 0;
        for (SingleType singleType : singleTypeArr) {
            i |= singleType.getCppType();
        }
        this.f44514b = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ExpectedType)) {
            return false;
        }
        SingleType[] singleTypeArr = this.f44513a;
        ExpectedType expectedType = (ExpectedType) obj;
        if (singleTypeArr.length != expectedType.f44513a.length) {
            return false;
        }
        int length = singleTypeArr.length;
        for (int i = 0; i < length; i++) {
            SingleType singleType = singleTypeArr[i];
            EnumC6422dH enumC6422dH = singleType.f44524a;
            SingleType singleType2 = expectedType.f44513a[i];
            if (enumC6422dH != singleType2.f44524a || !AbstractC10379bz0.m10859k(singleType, singleType2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: getCombinedTypes, reason: from getter */
    public final int getF44514b() {
        return this.f44514b;
    }

    public final SingleType getFirstType() {
        return (SingleType) AbstractC7626li.m32303v0(this.f44513a);
    }

    /* renamed from: getPossibleTypes, reason: from getter */
    public final SingleType[] getF44513a() {
        return this.f44513a;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f44513a) + (this.f44514b * 31);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ExpectedType(p000.EnumC6422dH... r8) {
        /*
            r7 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r8.length
            r0.<init>(r1)
            int r1 = r8.length
            r2 = 0
            r3 = r2
        L9:
            if (r3 >= r1) goto L19
            r4 = r8[r3]
            expo.modules.kotlin.jni.SingleType r5 = new expo.modules.kotlin.jni.SingleType
            r6 = 0
            r5.<init>(r4, r6)
            r0.add(r5)
            int r3 = r3 + 1
            goto L9
        L19:
            expo.modules.kotlin.jni.SingleType[] r8 = new expo.modules.kotlin.jni.SingleType[r2]
            java.lang.Object[] r8 = r0.toArray(r8)
            expo.modules.kotlin.jni.SingleType[] r8 = (expo.modules.kotlin.jni.SingleType[]) r8
            int r0 = r8.length
            java.lang.Object[] r8 = java.util.Arrays.copyOf(r8, r0)
            expo.modules.kotlin.jni.SingleType[] r8 = (expo.modules.kotlin.jni.SingleType[]) r8
            r7.<init>(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.kotlin.jni.ExpectedType.<init>(dH[]):void");
    }
}

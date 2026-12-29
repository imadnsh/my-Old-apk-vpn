package com.vungle.ads.fpd;

import com.ironsource.C5366ua;
import com.vungle.ads.internal.executor.FutureC5932b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.C8754Bx0;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, m32050d2 = {"Lcom/vungle/ads/fpd/AgeRange;", "", "", "a", "I", "getId", "()I", "id", "LBx0;", FutureC5932b.f41786b, "LBx0;", "getRange", "()LBx0;", "range", "Companion", "AGE_18_20", "AGE_21_30", "AGE_31_40", "AGE_41_50", "AGE_51_60", "AGE_61_70", "AGE_71_75", "OTHERS", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public enum AgeRange {
    AGE_18_20(1, new C8754Bx0(18, 20, 1)),
    AGE_21_30(2, new C8754Bx0(21, 30, 1)),
    AGE_31_40(3, new C8754Bx0(31, 40, 1)),
    AGE_41_50(4, new C8754Bx0(41, 50, 1)),
    AGE_51_60(5, new C8754Bx0(51, 60, 1)),
    AGE_61_70(6, new C8754Bx0(61, 70, 1)),
    AGE_71_75(7, new C8754Bx0(71, 75, 1)),
    OTHERS(0, new C8754Bx0(Integer.MIN_VALUE, Integer.MAX_VALUE, 1));


    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final int id;

    /* renamed from: b, reason: from kotlin metadata */
    public final C8754Bx0 range;

    @Metadata(m32048bv = {}, m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m32050d2 = {"Lcom/vungle/ads/fpd/AgeRange$Companion;", "", "", C5366ua.f37982m, "Lcom/vungle/ads/fpd/AgeRange;", "fromAge$vungle_ads_release", "(I)Lcom/vungle/ads/fpd/AgeRange;", "fromAge", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AgeRange fromAge$vungle_ads_release(int age) {
            AgeRange ageRange;
            AgeRange[] values = AgeRange.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    ageRange = null;
                    break;
                }
                ageRange = values[i];
                C8754Bx0 range = ageRange.getRange();
                int i2 = range.f62137a;
                if (age <= range.f62138b && i2 <= age) {
                    break;
                }
                i++;
            }
            return ageRange == null ? AgeRange.OTHERS : ageRange;
        }

        public Companion() {
        }
    }

    AgeRange(int i, C8754Bx0 c8754Bx0) {
        this.id = i;
        this.range = c8754Bx0;
    }

    public final int getId() {
        return this.id;
    }

    public final C8754Bx0 getRange() {
        return this.range;
    }
}

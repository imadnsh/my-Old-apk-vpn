package com.vungle.ads.fpd;

import com.ironsource.C3378F1;
import com.ironsource.C5366ua;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AQ1;
import p000.AbstractC10379bz0;
import p000.C8916Ex0;
import p000.GQ1;
import p000.HQ1;
import p000.InterfaceC14014yF0;
import p000.InterfaceC7592lC;
import p000.InterfaceC7607lR;

@GQ1
@Metadata(m32049d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002 \u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B3\b\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0002\u0010\nJ(\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eHÇ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001a\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001c\u0010\u0018J\u0017\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001e\u0010\u0018¨\u0006!"}, m32050d2 = {"Lcom/vungle/ads/fpd/Demographic;", "", "<init>", "()V", "", "seen1", "ageRange", "gender", "LHQ1;", "serializationConstructorMarker", "(ILjava/lang/Integer;Ljava/lang/Integer;LHQ1;)V", C3378F1.f28376o, "LlC;", "output", "LAQ1;", "serialDesc", "LTi2;", "write$Self", "(Lcom/vungle/ads/fpd/Demographic;LlC;LAQ1;)V", "Lcom/vungle/ads/fpd/LiftoffGender;", "setGender", "(Lcom/vungle/ads/fpd/LiftoffGender;)Lcom/vungle/ads/fpd/Demographic;", C5366ua.f37982m, "setAgeRange", "(I)Lcom/vungle/ads/fpd/Demographic;", "lengthOfResidence", "setLengthOfResidence", "homeValue", "setMedianHomeValueUSD", "housingCost", "setMonthlyHousingCosts", "Companion", "$serializer", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Demographic {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a */
    public Integer f41576a;

    /* renamed from: b */
    public Integer f41577b;

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m32050d2 = {"Lcom/vungle/ads/fpd/Demographic$Companion;", "", "LyF0;", "Lcom/vungle/ads/fpd/Demographic;", "serializer", "()LyF0;", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final InterfaceC14014yF0 serializer() {
            return Demographic$$serializer.INSTANCE;
        }

        public Companion() {
        }
    }

    public Demographic() {
    }

    public static final void write$Self(Demographic self, InterfaceC7592lC output, AQ1 serialDesc) {
        AbstractC10379bz0.m10865q(self, C3378F1.f28376o);
        AbstractC10379bz0.m10865q(output, "output");
        AbstractC10379bz0.m10865q(serialDesc, "serialDesc");
        if (output.mo3509e(serialDesc) || self.f41576a != null) {
            output.mo3517q(serialDesc, 0, C8916Ex0.f3867a, self.f41576a);
        }
        if (!output.mo3509e(serialDesc) && self.f41577b == null) {
            return;
        }
        output.mo3517q(serialDesc, 1, C8916Ex0.f3867a, self.f41577b);
    }

    public final Demographic setAgeRange(int age) {
        this.f41576a = Integer.valueOf(AgeRange.INSTANCE.fromAge$vungle_ads_release(age).getId());
        return this;
    }

    public final Demographic setGender(LiftoffGender gender) {
        AbstractC10379bz0.m10865q(gender, "gender");
        this.f41577b = Integer.valueOf(gender.getValue());
        return this;
    }

    @InterfaceC7607lR
    public final Demographic setLengthOfResidence(int lengthOfResidence) {
        return this;
    }

    @InterfaceC7607lR
    public final Demographic setMedianHomeValueUSD(int homeValue) {
        return this;
    }

    @InterfaceC7607lR
    public final Demographic setMonthlyHousingCosts(int housingCost) {
        return this;
    }

    @InterfaceC7607lR
    public /* synthetic */ Demographic(int i, Integer num, Integer num2, HQ1 hq1) {
        if ((i & 1) == 0) {
            this.f41576a = null;
        } else {
            this.f41576a = num;
        }
        if ((i & 2) == 0) {
            this.f41577b = null;
        } else {
            this.f41577b = num2;
        }
    }
}

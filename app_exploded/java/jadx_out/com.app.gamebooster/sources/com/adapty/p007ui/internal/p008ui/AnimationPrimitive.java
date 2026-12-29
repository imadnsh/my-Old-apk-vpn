package com.adapty.p007ui.internal.p008ui;

import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC9327Mm1;
import p000.GD0;
import p000.InterfaceC0905NY;

@Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0080\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B1\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00028\u0000HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JH\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0011J\u001a\u0010\u001f\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010\u0013R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b\u000b\u0010\u0017¨\u0006*"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/AnimationPrimitive;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "to", "", "durationMillis", "", "delayMillis", "LNY;", "easing", "", "isSnap", "<init>", "(Ljava/lang/Object;IJLNY;Z)V", "component1", "()Ljava/lang/Object;", "component2", "()I", "component3", "()J", "component4", "()LNY;", "component5", "()Z", "copy", "(Ljava/lang/Object;IJLNY;Z)Lcom/adapty/ui/internal/ui/AnimationPrimitive;", "", "toString", "()Ljava/lang/String;", "hashCode", C5266r2.f37146d, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "getTo", "I", "getDurationMillis", "J", "getDelayMillis", "LNY;", "getEasing", "Z", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* data */ class AnimationPrimitive<T> {
    private final long delayMillis;
    private final int durationMillis;
    private final InterfaceC0905NY easing;
    private final boolean isSnap;
    private final T to;

    public AnimationPrimitive(T t, int i, long j, InterfaceC0905NY interfaceC0905NY, boolean z) {
        AbstractC10379bz0.m10865q(interfaceC0905NY, "easing");
        this.to = t;
        this.durationMillis = i;
        this.delayMillis = j;
        this.easing = interfaceC0905NY;
        this.isSnap = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AnimationPrimitive copy$default(AnimationPrimitive animationPrimitive, Object obj, int i, long j, InterfaceC0905NY interfaceC0905NY, boolean z, int i2, Object obj2) {
        T t = obj;
        if ((i2 & 1) != 0) {
            t = animationPrimitive.to;
        }
        if ((i2 & 2) != 0) {
            i = animationPrimitive.durationMillis;
        }
        if ((i2 & 4) != 0) {
            j = animationPrimitive.delayMillis;
        }
        if ((i2 & 8) != 0) {
            interfaceC0905NY = animationPrimitive.easing;
        }
        if ((i2 & 16) != 0) {
            z = animationPrimitive.isSnap;
        }
        long j2 = j;
        return animationPrimitive.copy(t, i, j2, interfaceC0905NY, z);
    }

    public final T component1() {
        return this.to;
    }

    /* renamed from: component2, reason: from getter */
    public final int getDurationMillis() {
        return this.durationMillis;
    }

    /* renamed from: component3, reason: from getter */
    public final long getDelayMillis() {
        return this.delayMillis;
    }

    /* renamed from: component4, reason: from getter */
    public final InterfaceC0905NY getEasing() {
        return this.easing;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsSnap() {
        return this.isSnap;
    }

    public final AnimationPrimitive<T> copy(T to, int durationMillis, long delayMillis, InterfaceC0905NY easing, boolean isSnap) {
        AbstractC10379bz0.m10865q(easing, "easing");
        return new AnimationPrimitive<>(to, durationMillis, delayMillis, easing, isSnap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnimationPrimitive)) {
            return false;
        }
        AnimationPrimitive animationPrimitive = (AnimationPrimitive) other;
        return AbstractC10379bz0.m10859k(this.to, animationPrimitive.to) && this.durationMillis == animationPrimitive.durationMillis && this.delayMillis == animationPrimitive.delayMillis && AbstractC10379bz0.m10859k(this.easing, animationPrimitive.easing) && this.isSnap == animationPrimitive.isSnap;
    }

    public final long getDelayMillis() {
        return this.delayMillis;
    }

    public final int getDurationMillis() {
        return this.durationMillis;
    }

    public final InterfaceC0905NY getEasing() {
        return this.easing;
    }

    public final T getTo() {
        return this.to;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        T t = this.to;
        int hashCode = (this.easing.hashCode() + AbstractC9327Mm1.m4799f(GD0.m2519a(this.durationMillis, (t == null ? 0 : t.hashCode()) * 31, 31), 31, this.delayMillis)) * 31;
        boolean z = this.isSnap;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return hashCode + i;
    }

    public final boolean isSnap() {
        return this.isSnap;
    }

    public String toString() {
        return "AnimationPrimitive(to=" + this.to + ", durationMillis=" + this.durationMillis + ", delayMillis=" + this.delayMillis + ", easing=" + this.easing + ", isSnap=" + this.isSnap + ")";
    }

    public /* synthetic */ AnimationPrimitive(Object obj, int i, long j, InterfaceC0905NY interfaceC0905NY, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, i, j, interfaceC0905NY, (i2 & 16) != 0 ? false : z);
    }
}

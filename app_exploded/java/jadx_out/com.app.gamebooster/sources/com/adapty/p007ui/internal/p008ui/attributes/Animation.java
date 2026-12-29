package com.adapty.p007ui.internal.p008ui.attributes;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.GD0;

@Metadata(m32049d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u000256BY\b\u0000\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J\u000e\u0010\"\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010#\u001a\u00020\u0010HÆ\u0003J\u000e\u0010$\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\u000e\u0010)\u001a\u00020\u000bHÀ\u0003¢\u0006\u0002\b*J\u000b\u0010+\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010,\u001a\u00020\u0006HÆ\u0003Jz\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u00102\u001a\u00020\u0006HÖ\u0001J\t\u00103\u001a\u000204HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\n\u001a\u00020\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0003\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b \u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0013¨\u00067"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/Animation;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "start", "end", "durationMillis", "", "startDelayMillis", "repeatDelayMillis", "pingPongDelayMillis", "interpolator", "Lcom/adapty/ui/internal/ui/attributes/Interpolator;", "repeatMode", "Lcom/adapty/ui/internal/ui/attributes/Animation$RepeatMode;", "repeatMaxCount", "role", "Lcom/adapty/ui/internal/ui/attributes/Animation$Role;", "(Ljava/lang/Object;Ljava/lang/Object;IIIILcom/adapty/ui/internal/ui/attributes/Interpolator;Lcom/adapty/ui/internal/ui/attributes/Animation$RepeatMode;ILcom/adapty/ui/internal/ui/attributes/Animation$Role;)V", "getDurationMillis", "()I", "getEnd", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getInterpolator$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/Interpolator;", "getPingPongDelayMillis", "getRepeatDelayMillis", "getRepeatMaxCount", "getRepeatMode", "()Lcom/adapty/ui/internal/ui/attributes/Animation$RepeatMode;", "getRole", "()Lcom/adapty/ui/internal/ui/attributes/Animation$Role;", "getStart", "getStartDelayMillis", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component7$adapty_ui_release", "component8", "component9", "copy", "(Ljava/lang/Object;Ljava/lang/Object;IIIILcom/adapty/ui/internal/ui/attributes/Interpolator;Lcom/adapty/ui/internal/ui/attributes/Animation$RepeatMode;ILcom/adapty/ui/internal/ui/attributes/Animation$Role;)Lcom/adapty/ui/internal/ui/attributes/Animation;", "equals", "", C5266r2.f37146d, "hashCode", "toString", "", "RepeatMode", "Role", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* data */ class Animation<T> {
    public static final int $stable = 0;
    private final int durationMillis;
    private final T end;
    private final Interpolator interpolator;
    private final int pingPongDelayMillis;
    private final int repeatDelayMillis;
    private final int repeatMaxCount;
    private final RepeatMode repeatMode;
    private final Role role;
    private final T start;
    private final int startDelayMillis;

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/Animation$RepeatMode;", "", "(Ljava/lang/String;I)V", ReactProgressBarViewManager.DEFAULT_STYLE, "PingPong", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public enum RepeatMode {
        Normal,
        PingPong
    }

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/Animation$Role;", "", "(Ljava/lang/String;I)V", "Offset", "Scale", "Rotation", "Opacity", "Background", "Border", "Box", "Shadow", "InnerShadow", "Blur", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public enum Role {
        Offset,
        Scale,
        Rotation,
        Opacity,
        Background,
        Border,
        Box,
        Shadow,
        InnerShadow,
        Blur
    }

    public Animation(T t, T t2, int i, int i2, int i3, int i4, Interpolator interpolator, RepeatMode repeatMode, int i5, Role role) {
        AbstractC10379bz0.m10865q(interpolator, "interpolator");
        AbstractC10379bz0.m10865q(role, "role");
        this.start = t;
        this.end = t2;
        this.durationMillis = i;
        this.startDelayMillis = i2;
        this.repeatDelayMillis = i3;
        this.pingPongDelayMillis = i4;
        this.interpolator = interpolator;
        this.repeatMode = repeatMode;
        this.repeatMaxCount = i5;
        this.role = role;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Animation copy$default(Animation animation, Object obj, Object obj2, int i, int i2, int i3, int i4, Interpolator interpolator, RepeatMode repeatMode, int i5, Role role, int i6, Object obj3) {
        T t = obj;
        if ((i6 & 1) != 0) {
            t = animation.start;
        }
        T t2 = obj2;
        if ((i6 & 2) != 0) {
            t2 = animation.end;
        }
        if ((i6 & 4) != 0) {
            i = animation.durationMillis;
        }
        if ((i6 & 8) != 0) {
            i2 = animation.startDelayMillis;
        }
        if ((i6 & 16) != 0) {
            i3 = animation.repeatDelayMillis;
        }
        if ((i6 & 32) != 0) {
            i4 = animation.pingPongDelayMillis;
        }
        if ((i6 & 64) != 0) {
            interpolator = animation.interpolator;
        }
        if ((i6 & 128) != 0) {
            repeatMode = animation.repeatMode;
        }
        if ((i6 & 256) != 0) {
            i5 = animation.repeatMaxCount;
        }
        if ((i6 & 512) != 0) {
            role = animation.role;
        }
        int i7 = i5;
        Role role2 = role;
        Interpolator interpolator2 = interpolator;
        RepeatMode repeatMode2 = repeatMode;
        int i8 = i3;
        int i9 = i4;
        return animation.copy(t, t2, i, i2, i8, i9, interpolator2, repeatMode2, i7, role2);
    }

    public final T component1() {
        return this.start;
    }

    /* renamed from: component10, reason: from getter */
    public final Role getRole() {
        return this.role;
    }

    public final T component2() {
        return this.end;
    }

    /* renamed from: component3, reason: from getter */
    public final int getDurationMillis() {
        return this.durationMillis;
    }

    /* renamed from: component4, reason: from getter */
    public final int getStartDelayMillis() {
        return this.startDelayMillis;
    }

    /* renamed from: component5, reason: from getter */
    public final int getRepeatDelayMillis() {
        return this.repeatDelayMillis;
    }

    /* renamed from: component6, reason: from getter */
    public final int getPingPongDelayMillis() {
        return this.pingPongDelayMillis;
    }

    /* renamed from: component7$adapty_ui_release, reason: from getter */
    public final Interpolator getInterpolator() {
        return this.interpolator;
    }

    /* renamed from: component8, reason: from getter */
    public final RepeatMode getRepeatMode() {
        return this.repeatMode;
    }

    /* renamed from: component9, reason: from getter */
    public final int getRepeatMaxCount() {
        return this.repeatMaxCount;
    }

    public final Animation<T> copy(T start, T end, int durationMillis, int startDelayMillis, int repeatDelayMillis, int pingPongDelayMillis, Interpolator interpolator, RepeatMode repeatMode, int repeatMaxCount, Role role) {
        AbstractC10379bz0.m10865q(interpolator, "interpolator");
        AbstractC10379bz0.m10865q(role, "role");
        return new Animation<>(start, end, durationMillis, startDelayMillis, repeatDelayMillis, pingPongDelayMillis, interpolator, repeatMode, repeatMaxCount, role);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Animation)) {
            return false;
        }
        Animation animation = (Animation) other;
        return AbstractC10379bz0.m10859k(this.start, animation.start) && AbstractC10379bz0.m10859k(this.end, animation.end) && this.durationMillis == animation.durationMillis && this.startDelayMillis == animation.startDelayMillis && this.repeatDelayMillis == animation.repeatDelayMillis && this.pingPongDelayMillis == animation.pingPongDelayMillis && AbstractC10379bz0.m10859k(this.interpolator, animation.interpolator) && this.repeatMode == animation.repeatMode && this.repeatMaxCount == animation.repeatMaxCount && this.role == animation.role;
    }

    public final int getDurationMillis() {
        return this.durationMillis;
    }

    public final T getEnd() {
        return this.end;
    }

    public final Interpolator getInterpolator$adapty_ui_release() {
        return this.interpolator;
    }

    public final int getPingPongDelayMillis() {
        return this.pingPongDelayMillis;
    }

    public final int getRepeatDelayMillis() {
        return this.repeatDelayMillis;
    }

    public final int getRepeatMaxCount() {
        return this.repeatMaxCount;
    }

    public final RepeatMode getRepeatMode() {
        return this.repeatMode;
    }

    public final Role getRole() {
        return this.role;
    }

    public final T getStart() {
        return this.start;
    }

    public final int getStartDelayMillis() {
        return this.startDelayMillis;
    }

    public int hashCode() {
        T t = this.start;
        int hashCode = (t == null ? 0 : t.hashCode()) * 31;
        T t2 = this.end;
        int hashCode2 = (this.interpolator.hashCode() + GD0.m2519a(this.pingPongDelayMillis, GD0.m2519a(this.repeatDelayMillis, GD0.m2519a(this.startDelayMillis, GD0.m2519a(this.durationMillis, (hashCode + (t2 == null ? 0 : t2.hashCode())) * 31, 31), 31), 31), 31)) * 31;
        RepeatMode repeatMode = this.repeatMode;
        return this.role.hashCode() + GD0.m2519a(this.repeatMaxCount, (hashCode2 + (repeatMode != null ? repeatMode.hashCode() : 0)) * 31, 31);
    }

    public String toString() {
        T t = this.start;
        T t2 = this.end;
        int i = this.durationMillis;
        int i2 = this.startDelayMillis;
        int i3 = this.repeatDelayMillis;
        int i4 = this.pingPongDelayMillis;
        Interpolator interpolator = this.interpolator;
        RepeatMode repeatMode = this.repeatMode;
        int i5 = this.repeatMaxCount;
        Role role = this.role;
        StringBuilder sb = new StringBuilder("Animation(start=");
        sb.append(t);
        sb.append(", end=");
        sb.append(t2);
        sb.append(", durationMillis=");
        AbstractC0804Lz.m4601r(i, i2, ", startDelayMillis=", ", repeatDelayMillis=", sb);
        AbstractC0804Lz.m4601r(i3, i4, ", pingPongDelayMillis=", ", interpolator=", sb);
        sb.append(interpolator);
        sb.append(", repeatMode=");
        sb.append(repeatMode);
        sb.append(", repeatMaxCount=");
        sb.append(i5);
        sb.append(", role=");
        sb.append(role);
        sb.append(")");
        return sb.toString();
    }
}

package com.adapty.utils;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.google.firebase.messaging.Constants;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C1624YX;
import p000.C1691ZX;
import p000.EnumC6439dY;
import p000.Y51;

@Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0018B\u0014\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012R)\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\u0003\u0010\u0013\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0019"}, m32050d2 = {"Lcom/adapty/utils/TimeInterval;", "", "LZX;", "duration", "<init>", "(J)V", "", C5266r2.f37146d, "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "compareTo", "(Lcom/adapty/utils/TimeInterval;)I", "J", "getDuration-UwyO8pc", "()J", "getDuration-UwyO8pc$annotations", "()V", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class TimeInterval implements Comparable<TimeInterval> {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final TimeInterval INFINITE;
    private final long duration;

    @Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\u0007J\u001b\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/utils/TimeInterval$Companion;", "", "<init>", "()V", "", "days", "Lcom/adapty/utils/TimeInterval;", "(I)Lcom/adapty/utils/TimeInterval;", "hours", "minutes", "seconds", "millis", "LZX;", "duration", "from-LRDsOJo", "(J)Lcom/adapty/utils/TimeInterval;", Constants.MessagePayloadKeys.FROM, "INFINITE", "Lcom/adapty/utils/TimeInterval;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TimeInterval days(int days) {
            if (days >= Integer.MAX_VALUE) {
                return TimeInterval.INFINITE;
            }
            C1624YX c1624yx = C1691ZX.f19391b;
            return new TimeInterval(Y51.m8413T(days, EnumC6439dY.f43425h), null);
        }

        /* renamed from: from-LRDsOJo, reason: not valid java name */
        public final /* synthetic */ TimeInterval m36638fromLRDsOJo(long duration) {
            return new TimeInterval(duration, null);
        }

        public final TimeInterval hours(int hours) {
            if (hours >= Integer.MAX_VALUE) {
                return TimeInterval.INFINITE;
            }
            C1624YX c1624yx = C1691ZX.f19391b;
            return new TimeInterval(Y51.m8413T(hours, EnumC6439dY.f43424g), null);
        }

        public final TimeInterval millis(int millis) {
            if (millis >= Integer.MAX_VALUE) {
                return TimeInterval.INFINITE;
            }
            C1624YX c1624yx = C1691ZX.f19391b;
            return new TimeInterval(Y51.m8413T(millis, EnumC6439dY.f43421d), null);
        }

        public final TimeInterval minutes(int minutes) {
            if (minutes >= Integer.MAX_VALUE) {
                return TimeInterval.INFINITE;
            }
            C1624YX c1624yx = C1691ZX.f19391b;
            return new TimeInterval(Y51.m8413T(minutes, EnumC6439dY.f43423f), null);
        }

        public final TimeInterval seconds(int seconds) {
            if (seconds >= Integer.MAX_VALUE) {
                return TimeInterval.INFINITE;
            }
            C1624YX c1624yx = C1691ZX.f19391b;
            return new TimeInterval(Y51.m8413T(seconds, EnumC6439dY.f43422e), null);
        }

        private Companion() {
        }
    }

    static {
        C1624YX c1624yx = C1691ZX.f19391b;
        INFINITE = new TimeInterval(C1691ZX.f19392c);
    }

    public /* synthetic */ TimeInterval(long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(j);
    }

    public static final TimeInterval days(int i) {
        return INSTANCE.days(i);
    }

    @InternalAdaptyApi
    /* renamed from: getDuration-UwyO8pc$annotations, reason: not valid java name */
    public static /* synthetic */ void m36636getDurationUwyO8pc$annotations() {
    }

    public static final TimeInterval hours(int i) {
        return INSTANCE.hours(i);
    }

    public static final TimeInterval millis(int i) {
        return INSTANCE.millis(i);
    }

    public static final TimeInterval minutes(int i) {
        return INSTANCE.minutes(i);
    }

    public static final TimeInterval seconds(int i) {
        return INSTANCE.seconds(i);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!TimeInterval.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.utils.TimeInterval");
        return C1691ZX.m8999e(this.duration, ((TimeInterval) other).duration);
    }

    /* renamed from: getDuration-UwyO8pc, reason: not valid java name and from getter */
    public final /* synthetic */ long getDuration() {
        return this.duration;
    }

    public int hashCode() {
        long j = this.duration;
        C1624YX c1624yx = C1691ZX.f19391b;
        return Long.hashCode(j);
    }

    public String toString() {
        return C1691ZX.m9006l(this.duration);
    }

    private TimeInterval(long j) {
        this.duration = j;
    }

    @Override // java.lang.Comparable
    public int compareTo(TimeInterval other) {
        AbstractC10379bz0.m10865q(other, C5266r2.f37146d);
        return C1691ZX.m8998d(this.duration, other.duration);
    }
}

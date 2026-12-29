package p000;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: Zd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1698Zd {

    /* renamed from: a */
    public final long f19437a;

    /* renamed from: b */
    public final long f19438b;

    /* renamed from: c */
    public final long f19439c;

    /* renamed from: d */
    public final long f19440d;

    /* renamed from: e */
    public final long f19441e;

    /* renamed from: f */
    public final L11 f19442f;

    /* renamed from: g */
    public final AtomicLong f19443g;

    /* renamed from: h */
    public final AtomicLong f19444h;

    /* renamed from: i */
    public final AtomicLong f19445i;

    /* renamed from: j */
    public final AtomicBoolean f19446j;

    /* renamed from: Zd$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        new a(null);
    }

    public C1698Zd(long j, long j2, long j3, long j4, long j5, L11 l11) {
        AbstractC10379bz0.m10865q(l11, "clock");
        this.f19437a = j;
        this.f19438b = j2;
        this.f19439c = j3;
        this.f19440d = j4;
        this.f19441e = j5;
        this.f19442f = l11;
        int i = C1211S9.f13701k;
        this.f19443g = new AtomicLong(SystemClock.uptimeMillis());
        this.f19444h = new AtomicLong(0L);
        this.f19445i = new AtomicLong(0L);
        this.f19446j = new AtomicBoolean(false);
    }

    /* renamed from: a */
    public final InterfaceC6642ge m9017a(long j, AtomicLong atomicLong, boolean z) {
        int i = C1211S9.f13701k;
        long uptimeMillis = SystemClock.uptimeMillis();
        long j2 = atomicLong.get();
        if (j2 != 0) {
            long j3 = uptimeMillis - j2;
            if (j3 <= this.f19441e) {
                return new C2031ce(j, j3, z);
            }
        }
        atomicLong.set(uptimeMillis);
        return z ? new C6446de(j) : new C1965be(j);
    }
}

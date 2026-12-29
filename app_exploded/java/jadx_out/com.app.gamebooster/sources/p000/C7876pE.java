package p000;

import com.ironsource.C5266r2;
import java.util.Set;

/* renamed from: pE */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7876pE {

    /* renamed from: i */
    public static final C7876pE f54646i = new C7876pE(1, false, false, false, false, -1, -1, C13972y00.f60869a);

    /* renamed from: a */
    public final int f54647a;

    /* renamed from: b */
    public final boolean f54648b;

    /* renamed from: c */
    public final boolean f54649c;

    /* renamed from: d */
    public final boolean f54650d;

    /* renamed from: e */
    public final boolean f54651e;

    /* renamed from: f */
    public final long f54652f;

    /* renamed from: g */
    public final long f54653g;

    /* renamed from: h */
    public final Set f54654h;

    public C7876pE(int i, boolean z, boolean z2, boolean z3, boolean z4, long j, long j2, Set set) {
        AbstractC8432xM.m35732r(i, "requiredNetworkType");
        AbstractC10379bz0.m10865q(set, "contentUriTriggers");
        this.f54647a = i;
        this.f54648b = z;
        this.f54649c = z2;
        this.f54650d = z3;
        this.f54651e = z4;
        this.f54652f = j;
        this.f54653g = j2;
        this.f54654h = set;
    }

    /* renamed from: a */
    public final boolean m33189a() {
        return !this.f54654h.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C7876pE.class.equals(obj.getClass())) {
            return false;
        }
        C7876pE c7876pE = (C7876pE) obj;
        if (this.f54648b == c7876pE.f54648b && this.f54649c == c7876pE.f54649c && this.f54650d == c7876pE.f54650d && this.f54651e == c7876pE.f54651e && this.f54652f == c7876pE.f54652f && this.f54653g == c7876pE.f54653g && this.f54647a == c7876pE.f54647a) {
            return AbstractC10379bz0.m10859k(this.f54654h, c7876pE.f54654h);
        }
        return false;
    }

    public final int hashCode() {
        int m4582A = ((((((((AbstractC0804Lz.m4582A(this.f54647a) * 31) + (this.f54648b ? 1 : 0)) * 31) + (this.f54649c ? 1 : 0)) * 31) + (this.f54650d ? 1 : 0)) * 31) + (this.f54651e ? 1 : 0)) * 31;
        long j = this.f54652f;
        int i = (m4582A + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.f54653g;
        return this.f54654h.hashCode() + ((i + ((int) (j2 ^ (j2 >>> 32)))) * 31);
    }

    public final String toString() {
        return "Constraints{requiredNetworkType=" + GD0.m2543y(this.f54647a) + ", requiresCharging=" + this.f54648b + ", requiresDeviceIdle=" + this.f54649c + ", requiresBatteryNotLow=" + this.f54650d + ", requiresStorageNotLow=" + this.f54651e + ", contentTriggerUpdateDelayMillis=" + this.f54652f + ", contentTriggerMaxDelayMillis=" + this.f54653g + ", contentUriTriggers=" + this.f54654h + ", }";
    }

    public C7876pE(C7876pE c7876pE) {
        AbstractC10379bz0.m10865q(c7876pE, C5266r2.f37146d);
        this.f54648b = c7876pE.f54648b;
        this.f54649c = c7876pE.f54649c;
        this.f54647a = c7876pE.f54647a;
        this.f54650d = c7876pE.f54650d;
        this.f54651e = c7876pE.f54651e;
        this.f54654h = c7876pE.f54654h;
        this.f54652f = c7876pE.f54652f;
        this.f54653g = c7876pE.f54653g;
    }
}

package p000;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: oY0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12422oY0 {

    /* renamed from: a */
    public final C12912rY0 f54043a;

    /* renamed from: b */
    public final long f54044b;

    /* renamed from: c */
    public final long f54045c;

    /* renamed from: d */
    public final long f54046d;

    /* renamed from: e */
    public final long f54047e;

    /* renamed from: f */
    public final boolean f54048f;

    /* renamed from: g */
    public final boolean f54049g;

    /* renamed from: h */
    public final boolean f54050h;

    /* renamed from: i */
    public final boolean f54051i;

    public C12422oY0(C12912rY0 c12912rY0, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = true;
        Assertions.checkArgument(!z4 || z2);
        Assertions.checkArgument(!z3 || z2);
        if (z && (z2 || z3 || z4)) {
            z5 = false;
        }
        Assertions.checkArgument(z5);
        this.f54043a = c12912rY0;
        this.f54044b = j;
        this.f54045c = j2;
        this.f54046d = j3;
        this.f54047e = j4;
        this.f54048f = z;
        this.f54049g = z2;
        this.f54050h = z3;
        this.f54051i = z4;
    }

    /* renamed from: a */
    public final C12422oY0 m33014a(long j) {
        if (j == this.f54045c) {
            return this;
        }
        return new C12422oY0(this.f54043a, this.f54044b, j, this.f54046d, this.f54047e, this.f54048f, this.f54049g, this.f54050h, this.f54051i);
    }

    /* renamed from: b */
    public final C12422oY0 m33015b(long j) {
        if (j == this.f54044b) {
            return this;
        }
        return new C12422oY0(this.f54043a, j, this.f54045c, this.f54046d, this.f54047e, this.f54048f, this.f54049g, this.f54050h, this.f54051i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C12422oY0.class == obj.getClass()) {
            C12422oY0 c12422oY0 = (C12422oY0) obj;
            if (this.f54044b == c12422oY0.f54044b && this.f54045c == c12422oY0.f54045c && this.f54046d == c12422oY0.f54046d && this.f54047e == c12422oY0.f54047e && this.f54048f == c12422oY0.f54048f && this.f54049g == c12422oY0.f54049g && this.f54050h == c12422oY0.f54050h && this.f54051i == c12422oY0.f54051i && Util.areEqual(this.f54043a, c12422oY0.f54043a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((((this.f54043a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + ((int) this.f54044b)) * 31) + ((int) this.f54045c)) * 31) + ((int) this.f54046d)) * 31) + ((int) this.f54047e)) * 31) + (this.f54048f ? 1 : 0)) * 31) + (this.f54049g ? 1 : 0)) * 31) + (this.f54050h ? 1 : 0)) * 31) + (this.f54051i ? 1 : 0);
    }
}

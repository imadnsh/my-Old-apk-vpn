package com.ironsource;

import android.os.Debug;
import p000.AbstractC0804Lz;
import p000.GD0;

/* renamed from: com.ironsource.fc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4998fc {

    /* renamed from: a */
    private final int f35062a;

    /* renamed from: b */
    private final int f35063b;

    /* renamed from: c */
    private final int f35064c;

    /* renamed from: com.ironsource.fc$a */
    public interface a {

        /* renamed from: com.ironsource.fc$a$a, reason: collision with other inner class name */
        public static final class C8631a implements a {
            @Override // com.ironsource.C4998fc.a
            public C4998fc get() {
                Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
                Debug.getMemoryInfo(memoryInfo);
                int i = memoryInfo.dalvikPss;
                int i2 = memoryInfo.nativePss;
                return new C4998fc(i, i2, Math.max(0, (memoryInfo.getTotalPss() - i2) - i));
            }
        }

        C4998fc get();
    }

    public C4998fc(int i, int i2, int i3) {
        this.f35062a = i;
        this.f35063b = i2;
        this.f35064c = i3;
    }

    /* renamed from: a */
    public final int m21736a() {
        return this.f35062a;
    }

    /* renamed from: b */
    public final int m21738b() {
        return this.f35063b;
    }

    /* renamed from: c */
    public final int m21739c() {
        return this.f35064c;
    }

    /* renamed from: d */
    public final int m21740d() {
        return this.f35062a;
    }

    /* renamed from: e */
    public final int m21741e() {
        return this.f35063b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4998fc)) {
            return false;
        }
        C4998fc c4998fc = (C4998fc) obj;
        return this.f35062a == c4998fc.f35062a && this.f35063b == c4998fc.f35063b && this.f35064c == c4998fc.f35064c;
    }

    /* renamed from: f */
    public final int m21742f() {
        return this.f35064c;
    }

    public int hashCode() {
        return Integer.hashCode(this.f35064c) + GD0.m2519a(this.f35063b, Integer.hashCode(this.f35062a) * 31, 31);
    }

    public String toString() {
        return AbstractC0804Lz.m4590g(this.f35064c, ")", GD0.m2533o(this.f35062a, "MemoryInfo(javaHeapKb=", this.f35063b, ", nativeHeapKb=", ", sharedOtherKb="));
    }

    /* renamed from: a */
    public final C4998fc m21737a(int i, int i2, int i3) {
        return new C4998fc(i, i2, i3);
    }

    /* renamed from: a */
    public static /* synthetic */ C4998fc m21735a(C4998fc c4998fc, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = c4998fc.f35062a;
        }
        if ((i4 & 2) != 0) {
            i2 = c4998fc.f35063b;
        }
        if ((i4 & 4) != 0) {
            i3 = c4998fc.f35064c;
        }
        return c4998fc.m21737a(i, i2, i3);
    }
}

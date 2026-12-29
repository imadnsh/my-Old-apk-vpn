package p000;

import android.content.Context;

/* renamed from: kU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7538kU {

    /* renamed from: a */
    public final int f50864a;

    /* renamed from: b */
    public final String f50865b;

    /* renamed from: c */
    public final C6762iU f50866c;

    /* renamed from: d */
    public final long f50867d;

    /* renamed from: e */
    public final long f50868e;

    /* renamed from: f */
    public final long f50869f;

    /* renamed from: g */
    public final W81 f50870g;

    /* renamed from: h */
    public final U81 f50871h;

    /* renamed from: i */
    public final V81 f50872i;

    /* renamed from: j */
    public final Context f50873j;

    public C7538kU(C7473jU c7473jU) {
        U81 u81;
        V81 v81;
        Context context = (Context) c7473jU.f50022d;
        this.f50873j = context;
        C6762iU c6762iU = (C6762iU) c7473jU.f50020b;
        if (!((c6762iU == null && context == null) ? false : true)) {
            throw new IllegalStateException("Either a non-null context or a base directory path or supplier must be provided.");
        }
        if (c6762iU == null && context != null) {
            c7473jU.f50020b = new C6762iU(this, 0);
        }
        this.f50864a = 1;
        this.f50865b = "image_cache";
        C6762iU c6762iU2 = (C6762iU) c7473jU.f50020b;
        c6762iU2.getClass();
        this.f50866c = c6762iU2;
        this.f50867d = 41943040L;
        this.f50868e = 10485760L;
        this.f50869f = 2097152L;
        this.f50870g = (W81) c7473jU.f50021c;
        synchronized (U81.class) {
            try {
                if (U81.f15232b == null) {
                    U81.f15232b = new U81(0);
                }
                u81 = U81.f15232b;
            } finally {
            }
        }
        this.f50871h = u81;
        synchronized (V81.class) {
            try {
                if (V81.f16061b == null) {
                    V81.f16061b = new V81(0);
                }
                v81 = V81.f16061b;
            } finally {
            }
        }
        this.f50872i = v81;
        synchronized (W81.class) {
            if (W81.f16750b == null) {
                W81.f16750b = new W81(0);
            }
        }
    }
}

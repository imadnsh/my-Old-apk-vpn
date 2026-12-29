package p000;

import android.util.SparseArray;

/* renamed from: ej0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10821ej0 {

    /* renamed from: a */
    public final Yc2 f44339a;

    /* renamed from: b */
    public final boolean f44340b;

    /* renamed from: c */
    public final boolean f44341c;

    /* renamed from: f */
    public final C1583Xu f44344f;

    /* renamed from: g */
    public byte[] f44345g;

    /* renamed from: h */
    public int f44346h;

    /* renamed from: i */
    public int f44347i;

    /* renamed from: j */
    public long f44348j;

    /* renamed from: l */
    public long f44350l;

    /* renamed from: p */
    public long f44354p;

    /* renamed from: q */
    public long f44355q;

    /* renamed from: r */
    public boolean f44356r;

    /* renamed from: s */
    public boolean f44357s;

    /* renamed from: d */
    public final SparseArray f44342d = new SparseArray();

    /* renamed from: e */
    public final SparseArray f44343e = new SparseArray();

    /* renamed from: m */
    public C10658dj0 f44351m = new C10658dj0();

    /* renamed from: n */
    public C10658dj0 f44352n = new C10658dj0();

    /* renamed from: k */
    public boolean f44349k = false;

    /* renamed from: o */
    public boolean f44353o = false;

    public C10821ej0(Yc2 yc2, boolean z, boolean z2) {
        this.f44339a = yc2;
        this.f44340b = z;
        this.f44341c = z2;
        byte[] bArr = new byte[128];
        this.f44345g = bArr;
        this.f44344f = new C1583Xu(bArr, 0, 0);
        C10658dj0 c10658dj0 = this.f44352n;
        c10658dj0.f43549b = false;
        c10658dj0.f43548a = false;
    }

    /* renamed from: a */
    public final void m29182a() {
        boolean z;
        int i;
        boolean z2 = false;
        if (this.f44340b) {
            C10658dj0 c10658dj0 = this.f44352n;
            z = c10658dj0.f43549b && ((i = c10658dj0.f43552e) == 7 || i == 2);
        } else {
            z = this.f44357s;
        }
        boolean z3 = this.f44356r;
        int i2 = this.f44347i;
        if (i2 == 5 || (z && i2 == 1)) {
            z2 = true;
        }
        this.f44356r = z3 | z2;
    }
}

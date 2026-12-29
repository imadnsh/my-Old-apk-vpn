package p000;

import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;

/* renamed from: cz */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC6401cz {

    /* renamed from: a */
    public int f42958a;

    /* renamed from: b */
    public Object f42959b;

    /* renamed from: a */
    public abstract void mo9622a(int i);

    /* renamed from: b */
    public abstract int mo9623b();

    /* renamed from: c */
    public abstract boolean mo9624c();

    /* renamed from: d */
    public abstract void mo9625d(int i);

    /* renamed from: e */
    public abstract int mo9626e(int i);

    /* renamed from: f */
    public abstract boolean mo9627f();

    /* renamed from: g */
    public abstract C7985qs mo9916g();

    /* renamed from: h */
    public abstract C8129ss mo9628h();

    /* renamed from: i */
    public abstract double mo9629i();

    /* renamed from: j */
    public abstract int mo9630j();

    /* renamed from: k */
    public abstract int mo9631k();

    /* renamed from: l */
    public abstract long mo9632l();

    /* renamed from: m */
    public abstract float mo9633m();

    /* renamed from: n */
    public abstract int mo9634n();

    /* renamed from: o */
    public abstract long mo9635o();

    /* renamed from: p */
    public abstract int mo9636p();

    /* renamed from: q */
    public abstract long mo9637q();

    /* renamed from: r */
    public abstract int mo9638r();

    /* renamed from: s */
    public abstract long mo9639s();

    /* renamed from: t */
    public abstract String mo9640t();

    /* renamed from: u */
    public abstract String mo9641u();

    /* renamed from: v */
    public abstract int mo9642v();

    /* renamed from: w */
    public abstract int mo9643w();

    /* renamed from: x */
    public abstract long mo9644x();

    /* renamed from: y */
    public abstract boolean mo9645y(int i);

    /* renamed from: z */
    public void m28625z() {
        int mo9642v;
        do {
            mo9642v = mo9642v();
            if (mo9642v == 0) {
                return;
            }
            int i = this.f42958a;
            if (i >= 100) {
                throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.f42958a = i + 1;
            this.f42958a--;
        } while (mo9645y(mo9642v));
    }
}

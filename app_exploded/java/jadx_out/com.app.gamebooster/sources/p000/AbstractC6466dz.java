package p000;

import com.google.protobuf.C3082a;
import com.google.protobuf.C3083b;
import com.google.protobuf.C3085d;
import com.google.protobuf.InvalidProtocolBufferException;
import java.io.InputStream;

/* renamed from: dz */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC6466dz {

    /* renamed from: a */
    public int f43720a;

    /* renamed from: b */
    public C3085d f43721b;

    /* renamed from: b */
    public static int m28981b(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    /* renamed from: c */
    public static long m28982c(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    /* renamed from: f */
    public static AbstractC6466dz m28983f(InputStream inputStream) {
        if (inputStream != null) {
            return new C3083b(inputStream);
        }
        byte[] bArr = AbstractC12333ny0.f53669b;
        return m28984g(bArr, 0, bArr.length, false);
    }

    /* renamed from: g */
    public static C3082a m28984g(byte[] bArr, int i, int i2, boolean z) {
        C3082a c3082a = new C3082a(bArr, i, i2, z);
        try {
            c3082a.mo16663i(i2);
            return c3082a;
        } catch (InvalidProtocolBufferException e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* renamed from: s */
    public static int m28985s(int i, InputStream inputStream) {
        if ((i & 128) == 0) {
            return i;
        }
        int i2 = i & 127;
        int i3 = 7;
        while (i3 < 32) {
            int read = inputStream.read();
            if (read == -1) {
                throw InvalidProtocolBufferException.m16648g();
            }
            i2 |= (read & 127) << i3;
            if ((read & 128) == 0) {
                return i2;
            }
            i3 += 7;
        }
        while (i3 < 64) {
            int read2 = inputStream.read();
            if (read2 == -1) {
                throw InvalidProtocolBufferException.m16648g();
            }
            if ((read2 & 128) == 0) {
                return i2;
            }
            i3 += 7;
        }
        throw InvalidProtocolBufferException.m16645d();
    }

    /* renamed from: A */
    public abstract int mo16649A();

    /* renamed from: B */
    public abstract long mo16650B();

    /* renamed from: C */
    public abstract boolean mo16651C(int i);

    /* renamed from: D */
    public final void m28986D() {
        int mo16679z;
        do {
            mo16679z = mo16679z();
            if (mo16679z == 0) {
                return;
            }
            int i = this.f43720a;
            if (i >= 100) {
                throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.f43720a = i + 1;
            this.f43720a--;
        } while (mo16651C(mo16679z));
    }

    /* renamed from: a */
    public abstract void mo16659a(int i);

    /* renamed from: d */
    public abstract int mo16660d();

    /* renamed from: e */
    public abstract boolean mo16661e();

    /* renamed from: h */
    public abstract void mo16662h(int i);

    /* renamed from: i */
    public abstract int mo16663i(int i);

    /* renamed from: j */
    public abstract boolean mo16664j();

    /* renamed from: k */
    public abstract C8065rs mo16665k();

    /* renamed from: l */
    public abstract double mo16666l();

    /* renamed from: m */
    public abstract int mo16667m();

    /* renamed from: n */
    public abstract int mo16668n();

    /* renamed from: o */
    public abstract long mo16669o();

    /* renamed from: p */
    public abstract float mo16670p();

    /* renamed from: q */
    public abstract int mo16671q();

    /* renamed from: r */
    public abstract long mo16672r();

    /* renamed from: t */
    public abstract int mo16673t();

    /* renamed from: u */
    public abstract long mo16674u();

    /* renamed from: v */
    public abstract int mo16675v();

    /* renamed from: w */
    public abstract long mo16676w();

    /* renamed from: x */
    public abstract String mo16677x();

    /* renamed from: y */
    public abstract String mo16678y();

    /* renamed from: z */
    public abstract int mo16679z();
}

package p000;

import com.google.protobuf.CodedOutputStream$OutOfSpaceException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: jz */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7505jz extends AbstractC10075a61 {

    /* renamed from: j */
    public static final Logger f50510j = Logger.getLogger(AbstractC7505jz.class.getName());

    /* renamed from: k */
    public static final boolean f50511k = AbstractC10826ek2.f44371e;

    /* renamed from: i */
    public Q71 f50512i;

    /* renamed from: M0 */
    public static int m31823M0(int i, AbstractC8264us abstractC8264us) {
        return m31824N0(abstractC8264us) + m31827Q0(i);
    }

    /* renamed from: N0 */
    public static int m31824N0(AbstractC8264us abstractC8264us) {
        int size = abstractC8264us.size();
        return m31828R0(size) + size;
    }

    /* renamed from: O0 */
    public static int m31825O0(int i) {
        if (i >= 0) {
            return m31828R0(i);
        }
        return 10;
    }

    /* renamed from: P0 */
    public static int m31826P0(String str) {
        int length;
        try {
            length = Zk2.m9047c(str);
        } catch (Wk2 unused) {
            length = str.getBytes(AbstractC12333ny0.f53668a).length;
        }
        return m31828R0(length) + length;
    }

    /* renamed from: Q0 */
    public static int m31827Q0(int i) {
        return m31828R0(i << 3);
    }

    /* renamed from: R0 */
    public static int m31828R0(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    /* renamed from: S0 */
    public static int m31829S0(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i = 6;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    /* renamed from: T0 */
    public final void m31830T0(String str, Wk2 wk2) {
        f50510j.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) wk2);
        byte[] bytes = str.getBytes(AbstractC12333ny0.f53668a);
        try {
            mo29673l1(bytes.length);
            mo9215L0(0, bytes, bytes.length);
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(e);
        }
    }

    /* renamed from: U0 */
    public abstract void mo29656U0(byte b);

    /* renamed from: V0 */
    public abstract void mo29657V0(int i, boolean z);

    /* renamed from: W0 */
    public abstract void mo29658W0(int i, byte[] bArr);

    /* renamed from: X0 */
    public abstract void mo29659X0(int i, AbstractC8264us abstractC8264us);

    /* renamed from: Y0 */
    public abstract void mo29660Y0(AbstractC8264us abstractC8264us);

    /* renamed from: Z0 */
    public abstract void mo29661Z0(int i, int i2);

    /* renamed from: a1 */
    public abstract void mo29662a1(int i);

    /* renamed from: b1 */
    public abstract void mo29663b1(int i, long j);

    /* renamed from: c1 */
    public abstract void mo29664c1(long j);

    /* renamed from: d1 */
    public abstract void mo29665d1(int i, int i2);

    /* renamed from: e1 */
    public abstract void mo29666e1(int i);

    /* renamed from: f1 */
    public abstract void mo29667f1(int i, ZZ0 zz0, InterfaceC12399oM1 interfaceC12399oM1);

    /* renamed from: g1 */
    public abstract void mo29668g1(ZZ0 zz0);

    /* renamed from: h1 */
    public abstract void mo29669h1(int i, String str);

    /* renamed from: i1 */
    public abstract void mo29670i1(String str);

    /* renamed from: j1 */
    public abstract void mo29671j1(int i, int i2);

    /* renamed from: k1 */
    public abstract void mo29672k1(int i, int i2);

    /* renamed from: l1 */
    public abstract void mo29673l1(int i);

    /* renamed from: m1 */
    public abstract void mo29674m1(int i, long j);

    /* renamed from: n1 */
    public abstract void mo29675n1(long j);
}

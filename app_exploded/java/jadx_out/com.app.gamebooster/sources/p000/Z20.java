package p000;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.apache.commons.p027io.IOUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Z20 {

    /* renamed from: a */
    public final int f18960a;

    /* renamed from: b */
    public final int f18961b;

    /* renamed from: c */
    public final long f18962c;

    /* renamed from: d */
    public final byte[] f18963d;

    public Z20(int i, byte[] bArr, int i2) {
        this(-1L, bArr, i, i2);
    }

    /* renamed from: a */
    public static Z20 m8792a(long j, ByteOrder byteOrder) {
        long[] jArr = {j};
        ByteBuffer wrap = ByteBuffer.wrap(new byte[C10555d30.f43002E[4]]);
        wrap.order(byteOrder);
        wrap.putInt((int) jArr[0]);
        return new Z20(4, wrap.array(), 1);
    }

    /* renamed from: b */
    public static Z20 m8793b(C10228b30 c10228b30, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[C10555d30.f43002E[5]]);
        wrap.order(byteOrder);
        C10228b30 c10228b302 = new C10228b30[]{c10228b30}[0];
        wrap.putInt((int) c10228b302.f21638a);
        wrap.putInt((int) c10228b302.f21639b);
        return new Z20(5, wrap.array(), 1);
    }

    /* renamed from: c */
    public static Z20 m8794c(int i, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[C10555d30.f43002E[3]]);
        wrap.order(byteOrder);
        wrap.putShort((short) new int[]{i}[0]);
        return new Z20(3, wrap.array(), 1);
    }

    /* renamed from: d */
    public final double m8795d(ByteOrder byteOrder) {
        Object m8798g = m8798g(byteOrder);
        if (m8798g == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
        if (m8798g instanceof String) {
            return Double.parseDouble((String) m8798g);
        }
        if (m8798g instanceof long[]) {
            if (((long[]) m8798g).length == 1) {
                return r5[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (m8798g instanceof int[]) {
            if (((int[]) m8798g).length == 1) {
                return r5[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (m8798g instanceof double[]) {
            double[] dArr = (double[]) m8798g;
            if (dArr.length == 1) {
                return dArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(m8798g instanceof C10228b30[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        C10228b30[] c10228b30Arr = (C10228b30[]) m8798g;
        if (c10228b30Arr.length != 1) {
            throw new NumberFormatException("There are more than one component");
        }
        C10228b30 c10228b30 = c10228b30Arr[0];
        return c10228b30.f21638a / c10228b30.f21639b;
    }

    /* renamed from: e */
    public final int m8796e(ByteOrder byteOrder) {
        Object m8798g = m8798g(byteOrder);
        if (m8798g == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
        if (m8798g instanceof String) {
            return Integer.parseInt((String) m8798g);
        }
        if (m8798g instanceof long[]) {
            long[] jArr = (long[]) m8798g;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(m8798g instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) m8798g;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    /* renamed from: f */
    public final String m8797f(ByteOrder byteOrder) {
        Object m8798g = m8798g(byteOrder);
        if (m8798g == null) {
            return null;
        }
        if (m8798g instanceof String) {
            return (String) m8798g;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (m8798g instanceof long[]) {
            long[] jArr = (long[]) m8798g;
            while (i < jArr.length) {
                sb.append(jArr[i]);
                i++;
                if (i != jArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (m8798g instanceof int[]) {
            int[] iArr = (int[]) m8798g;
            while (i < iArr.length) {
                sb.append(iArr[i]);
                i++;
                if (i != iArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (m8798g instanceof double[]) {
            double[] dArr = (double[]) m8798g;
            while (i < dArr.length) {
                sb.append(dArr[i]);
                i++;
                if (i != dArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (!(m8798g instanceof C10228b30[])) {
            return null;
        }
        C10228b30[] c10228b30Arr = (C10228b30[]) m8798g;
        while (i < c10228b30Arr.length) {
            sb.append(c10228b30Arr[i].f21638a);
            sb.append(IOUtils.DIR_SEPARATOR_UNIX);
            sb.append(c10228b30Arr[i].f21639b);
            i++;
            if (i != c10228b30Arr.length) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0032: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:100:0x0032 */
    /* JADX WARN: Removed duplicated region for block: B:103:0x012e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v23, types: [int[]] */
    /* JADX WARN: Type inference failed for: r14v24, types: [long[]] */
    /* JADX WARN: Type inference failed for: r14v25, types: [b30[]] */
    /* JADX WARN: Type inference failed for: r14v26, types: [int[]] */
    /* JADX WARN: Type inference failed for: r14v27, types: [int[]] */
    /* JADX WARN: Type inference failed for: r14v28, types: [b30[]] */
    /* JADX WARN: Type inference failed for: r14v29, types: [double[]] */
    /* JADX WARN: Type inference failed for: r14v30, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r14v31, types: [double[]] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable m8798g(java.nio.ByteOrder r14) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Z20.m8798g(java.nio.ByteOrder):java.io.Serializable");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(C10555d30.f43001D[this.f18960a]);
        sb.append(", data length:");
        return AbstractC0804Lz.m4590g(this.f18963d.length, ")", sb);
    }

    public Z20(long j, byte[] bArr, int i, int i2) {
        this.f18960a = i;
        this.f18961b = i2;
        this.f18962c = j;
        this.f18963d = bArr;
    }
}

package p000;

import java.nio.ByteBuffer;

/* renamed from: hh2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11306hh2 {

    /* renamed from: d */
    public static final ThreadLocal f46507d = new ThreadLocal();

    /* renamed from: a */
    public final int f46508a;

    /* renamed from: b */
    public final C1320Ts f46509b;

    /* renamed from: c */
    public volatile int f46510c = 0;

    public C11306hh2(C1320Ts c1320Ts, int i) {
        this.f46509b = c1320Ts;
        this.f46508a = i;
    }

    /* renamed from: a */
    public final int m30097a(int i) {
        C11362i01 m30098b = m30098b();
        int m2293a = m30098b.m2293a(16);
        if (m2293a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) m30098b.f4284d;
        int i2 = m2293a + m30098b.f4281a;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i2) + i2 + 4);
    }

    /* renamed from: b */
    public final C11362i01 m30098b() {
        ThreadLocal threadLocal = f46507d;
        C11362i01 c11362i01 = (C11362i01) threadLocal.get();
        if (c11362i01 == null) {
            c11362i01 = new C11362i01();
            threadLocal.set(c11362i01);
        }
        C11525j01 c11525j01 = (C11525j01) this.f46509b.f15038b;
        int m2293a = c11525j01.m2293a(6);
        if (m2293a != 0) {
            int i = m2293a + c11525j01.f4281a;
            int i2 = (this.f46508a * 4) + ((ByteBuffer) c11525j01.f4284d).getInt(i) + i + 4;
            int i3 = ((ByteBuffer) c11525j01.f4284d).getInt(i2) + i2;
            ByteBuffer byteBuffer = (ByteBuffer) c11525j01.f4284d;
            c11362i01.f4284d = byteBuffer;
            if (byteBuffer != null) {
                c11362i01.f4281a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                c11362i01.f4282b = i4;
                c11362i01.f4283c = ((ByteBuffer) c11362i01.f4284d).getShort(i4);
                return c11362i01;
            }
            c11362i01.f4281a = 0;
            c11362i01.f4282b = 0;
            c11362i01.f4283c = 0;
        }
        return c11362i01;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        C11362i01 m30098b = m30098b();
        int m2293a = m30098b.m2293a(4);
        sb.append(Integer.toHexString(m2293a != 0 ? ((ByteBuffer) m30098b.f4284d).getInt(m2293a + m30098b.f4281a) : 0));
        sb.append(", codepoints:");
        C11362i01 m30098b2 = m30098b();
        int m2293a2 = m30098b2.m2293a(16);
        if (m2293a2 != 0) {
            int i2 = m2293a2 + m30098b2.f4281a;
            i = ((ByteBuffer) m30098b2.f4284d).getInt(((ByteBuffer) m30098b2.f4284d).getInt(i2) + i2);
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(Integer.toHexString(m30097a(i3)));
            sb.append(" ");
        }
        return sb.toString();
    }
}

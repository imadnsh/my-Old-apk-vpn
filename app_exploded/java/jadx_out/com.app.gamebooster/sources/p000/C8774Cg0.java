package p000;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/* renamed from: Cg0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8774Cg0 {

    /* renamed from: b */
    public ByteBuffer f2129b;

    /* renamed from: c */
    public C8720Bg0 f2130c;

    /* renamed from: a */
    public final byte[] f2128a = new byte[256];

    /* renamed from: d */
    public int f2131d = 0;

    /* renamed from: a */
    public final boolean m1278a() {
        return this.f2130c.f1199b != 0;
    }

    /* renamed from: b */
    public final C8720Bg0 m1279b() {
        byte[] bArr;
        if (this.f2129b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (m1278a()) {
            return this.f2130c;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append((char) m1280c());
        }
        if (sb.toString().startsWith("GIF")) {
            this.f2130c.f1203f = this.f2129b.getShort();
            this.f2130c.f1204g = this.f2129b.getShort();
            int m1280c = m1280c();
            C8720Bg0 c8720Bg0 = this.f2130c;
            c8720Bg0.f1205h = (m1280c & 128) != 0;
            c8720Bg0.f1206i = (int) Math.pow(2.0d, (m1280c & 7) + 1);
            this.f2130c.f1207j = m1280c();
            C8720Bg0 c8720Bg02 = this.f2130c;
            m1280c();
            c8720Bg02.getClass();
            if (this.f2130c.f1205h && !m1278a()) {
                C8720Bg0 c8720Bg03 = this.f2130c;
                c8720Bg03.f1198a = m1282e(c8720Bg03.f1206i);
                C8720Bg0 c8720Bg04 = this.f2130c;
                c8720Bg04.f1208k = c8720Bg04.f1198a[c8720Bg04.f1207j];
            }
        } else {
            this.f2130c.f1199b = 1;
        }
        if (!m1278a()) {
            boolean z = false;
            while (!z && !m1278a() && this.f2130c.f1200c <= Integer.MAX_VALUE) {
                int m1280c2 = m1280c();
                if (m1280c2 == 33) {
                    int m1280c3 = m1280c();
                    if (m1280c3 == 1) {
                        m1283f();
                    } else if (m1280c3 == 249) {
                        this.f2130c.f1201d = new C13749wg0();
                        m1280c();
                        int m1280c4 = m1280c();
                        C13749wg0 c13749wg0 = this.f2130c.f1201d;
                        int i2 = (m1280c4 & 28) >> 2;
                        c13749wg0.f59871g = i2;
                        if (i2 == 0) {
                            c13749wg0.f59871g = 1;
                        }
                        c13749wg0.f59870f = (m1280c4 & 1) != 0;
                        short s = this.f2129b.getShort();
                        if (s < 2) {
                            s = 10;
                        }
                        C13749wg0 c13749wg02 = this.f2130c.f1201d;
                        c13749wg02.f59873i = s * 10;
                        c13749wg02.f59872h = m1280c();
                        m1280c();
                    } else if (m1280c3 == 254) {
                        m1283f();
                    } else if (m1280c3 != 255) {
                        m1283f();
                    } else {
                        m1281d();
                        StringBuilder sb2 = new StringBuilder();
                        int i3 = 0;
                        while (true) {
                            bArr = this.f2128a;
                            if (i3 >= 11) {
                                break;
                            }
                            sb2.append((char) bArr[i3]);
                            i3++;
                        }
                        if (sb2.toString().equals("NETSCAPE2.0")) {
                            do {
                                m1281d();
                                if (bArr[0] == 1) {
                                    byte b = bArr[1];
                                    byte b2 = bArr[2];
                                    this.f2130c.getClass();
                                }
                                if (this.f2131d > 0) {
                                }
                            } while (!m1278a());
                        } else {
                            m1283f();
                        }
                    }
                } else if (m1280c2 == 44) {
                    C8720Bg0 c8720Bg05 = this.f2130c;
                    if (c8720Bg05.f1201d == null) {
                        c8720Bg05.f1201d = new C13749wg0();
                    }
                    c8720Bg05.f1201d.f59865a = this.f2129b.getShort();
                    this.f2130c.f1201d.f59866b = this.f2129b.getShort();
                    this.f2130c.f1201d.f59867c = this.f2129b.getShort();
                    this.f2130c.f1201d.f59868d = this.f2129b.getShort();
                    int m1280c5 = m1280c();
                    boolean z2 = (m1280c5 & 128) != 0;
                    int pow = (int) Math.pow(2.0d, (m1280c5 & 7) + 1);
                    C13749wg0 c13749wg03 = this.f2130c.f1201d;
                    c13749wg03.f59869e = (m1280c5 & 64) != 0;
                    if (z2) {
                        c13749wg03.f59875k = m1282e(pow);
                    } else {
                        c13749wg03.f59875k = null;
                    }
                    this.f2130c.f1201d.f59874j = this.f2129b.position();
                    m1280c();
                    m1283f();
                    if (!m1278a()) {
                        C8720Bg0 c8720Bg06 = this.f2130c;
                        c8720Bg06.f1200c++;
                        c8720Bg06.f1202e.add(c8720Bg06.f1201d);
                    }
                } else if (m1280c2 != 59) {
                    this.f2130c.f1199b = 1;
                } else {
                    z = true;
                }
            }
            C8720Bg0 c8720Bg07 = this.f2130c;
            if (c8720Bg07.f1200c < 0) {
                c8720Bg07.f1199b = 1;
            }
        }
        return this.f2130c;
    }

    /* renamed from: c */
    public final int m1280c() {
        try {
            return this.f2129b.get() & 255;
        } catch (Exception unused) {
            this.f2130c.f1199b = 1;
            return 0;
        }
    }

    /* renamed from: d */
    public final void m1281d() {
        int m1280c = m1280c();
        this.f2131d = m1280c;
        if (m1280c <= 0) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                i2 = this.f2131d;
                if (i >= i2) {
                    return;
                }
                i2 -= i;
                this.f2129b.get(this.f2128a, i, i2);
                i += i2;
            } catch (Exception e) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    StringBuilder m2533o = GD0.m2533o(i, "Error Reading Block n: ", i2, " count: ", " blockSize: ");
                    m2533o.append(this.f2131d);
                    Log.d("GifHeaderParser", m2533o.toString(), e);
                }
                this.f2130c.f1199b = 1;
                return;
            }
        }
    }

    /* renamed from: e */
    public final int[] m1282e(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.f2129b.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = bArr[i3] & 255;
                int i5 = i3 + 2;
                int i6 = bArr[i3 + 1] & 255;
                i3 += 3;
                int i7 = i2 + 1;
                iArr[i2] = (i6 << 8) | (i4 << 16) | (-16777216) | (bArr[i5] & 255);
                i2 = i7;
            }
            return iArr;
        } catch (BufferUnderflowException e) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e);
            }
            this.f2130c.f1199b = 1;
            return iArr;
        }
    }

    /* renamed from: f */
    public final void m1283f() {
        int m1280c;
        do {
            m1280c = m1280c();
            this.f2129b.position(Math.min(this.f2129b.position() + m1280c, this.f2129b.limit()));
        } while (m1280c > 0);
    }
}

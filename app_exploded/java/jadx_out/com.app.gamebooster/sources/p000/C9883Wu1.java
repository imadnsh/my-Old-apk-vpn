package p000;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: Wu1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9883Wu1 {

    /* renamed from: a */
    public byte[] f17272a = new byte[64];

    /* renamed from: b */
    public int f17273b;

    /* renamed from: Wu1$a */
    public static final class C1519a {
        public /* synthetic */ C1519a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C1519a() {
        }
    }

    static {
        new C1519a(null);
    }

    /* renamed from: a */
    public final void m8042a(int i) {
        int i2 = this.f17273b + i;
        byte[] bArr = this.f17272a;
        if (i2 <= bArr.length) {
            return;
        }
        int length = bArr.length;
        do {
            length *= 2;
        } while (length < this.f17273b + i);
        byte[] copyOf = Arrays.copyOf(this.f17272a, length);
        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
        this.f17272a = copyOf;
    }

    /* renamed from: b */
    public final byte[] m8043b() {
        byte[] copyOf = Arrays.copyOf(this.f17272a, this.f17273b);
        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
        return copyOf;
    }

    /* renamed from: c */
    public final void m8044c(int i, long j) {
        m8047f((i << 3) | 1);
        m8042a(8);
        for (int i2 = 0; i2 < 8; i2++) {
            byte[] bArr = this.f17272a;
            int i3 = this.f17273b;
            this.f17273b = i3 + 1;
            bArr[i3] = (byte) (255 & j);
            j >>>= 8;
        }
    }

    /* renamed from: d */
    public final void m8045d(int i, byte[] bArr) {
        m8047f((i << 3) | 2);
        m8047f(bArr.length);
        m8042a(bArr.length);
        AbstractC7626li.m32293l0(bArr, this.f17272a, this.f17273b, 0, 0, 12);
        this.f17273b += bArr.length;
    }

    /* renamed from: e */
    public final void m8046e(int i, String str) {
        AbstractC10379bz0.m10865q(str, "value");
        byte[] bytes = str.getBytes(AbstractC6595fw.f45310a);
        AbstractC10379bz0.m10864p(bytes, "getBytes(...)");
        m8045d(i, bytes);
    }

    /* renamed from: f */
    public final void m8047f(long j) {
        m8042a(10);
        while (true) {
            int i = (int) (127 & j);
            j >>>= 7;
            if (j == 0) {
                byte[] bArr = this.f17272a;
                int i2 = this.f17273b;
                this.f17273b = i2 + 1;
                bArr[i2] = (byte) i;
                return;
            }
            byte[] bArr2 = this.f17272a;
            int i3 = this.f17273b;
            this.f17273b = i3 + 1;
            bArr2[i3] = (byte) (i | 128);
        }
    }
}

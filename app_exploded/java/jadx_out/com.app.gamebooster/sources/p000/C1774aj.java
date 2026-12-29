package p000;

import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.util.SparseArray;
import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.Character;
import java.text.BreakIterator;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Locale;

/* renamed from: aj */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1774aj implements InterfaceC0580Io, InterfaceC1124Qn {

    /* renamed from: a */
    public final /* synthetic */ int f20282a;

    /* renamed from: b */
    public int f20283b;

    /* renamed from: c */
    public int f20284c;

    /* renamed from: d */
    public Object f20285d;

    /* renamed from: e */
    public Object f20286e;

    public /* synthetic */ C1774aj() {
        this.f20282a = 4;
    }

    /* renamed from: e */
    public static int m9314e(int i, int i2) {
        return m9316g(i2) + m9321l(i);
    }

    /* renamed from: f */
    public static int m9315f(int i, int i2) {
        return m9316g(i2) + m9321l(i);
    }

    /* renamed from: g */
    public static int m9316g(int i) {
        if (i >= 0) {
            return m9319j(i);
        }
        return 10;
    }

    /* renamed from: h */
    public static int m9317h(int i, AbstractC0200D1 abstractC0200D1) {
        return m9318i(abstractC0200D1) + m9321l(i);
    }

    /* renamed from: i */
    public static int m9318i(AbstractC0200D1 abstractC0200D1) {
        int mo369a = abstractC0200D1.mo369a();
        return m9319j(mo369a) + mo369a;
    }

    /* renamed from: j */
    public static int m9319j(int i) {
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

    /* renamed from: k */
    public static int m9320k(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    /* renamed from: l */
    public static int m9321l(int i) {
        return m9319j(i << 3);
    }

    /* renamed from: u */
    public static C1774aj m9322u(OutputStream outputStream, int i) {
        return new C1774aj(outputStream, new byte[i]);
    }

    /* renamed from: A */
    public void m9323A(int i, int i2) {
        m9334L(i, 0);
        m9324B(i2);
    }

    /* renamed from: B */
    public void m9324B(int i) {
        if (i >= 0) {
            m9332J(i);
        } else {
            m9333K(i);
        }
    }

    /* renamed from: C */
    public void m9325C(int i, AbstractC0200D1 abstractC0200D1) {
        m9334L(i, 2);
        m9326D(abstractC0200D1);
    }

    /* renamed from: D */
    public void m9326D(AbstractC0200D1 abstractC0200D1) {
        m9332J(abstractC0200D1.mo369a());
        abstractC0200D1.mo372d(this);
    }

    /* renamed from: E */
    public void m9327E(int i) {
        byte b = (byte) i;
        if (this.f20284c == this.f20283b) {
            m9346x();
        }
        byte[] bArr = (byte[]) this.f20285d;
        int i2 = this.f20284c;
        this.f20284c = i2 + 1;
        bArr[i2] = b;
    }

    /* renamed from: F */
    public void m9328F(AbstractC8331vs abstractC8331vs) {
        int size = abstractC8331vs.size();
        byte[] bArr = (byte[]) this.f20285d;
        int i = this.f20283b;
        int i2 = this.f20284c;
        int i3 = i - i2;
        if (i3 >= size) {
            abstractC8331vs.m35229d(0, bArr, i2, size);
            this.f20284c += size;
            return;
        }
        abstractC8331vs.m35229d(0, bArr, i2, i3);
        int i4 = size - i3;
        this.f20284c = i;
        m9346x();
        if (i4 <= i) {
            abstractC8331vs.m35229d(i3, bArr, 0, i4);
            this.f20284c = i4;
            return;
        }
        OutputStream outputStream = (OutputStream) this.f20286e;
        if (i3 < 0) {
            StringBuilder sb = new StringBuilder(30);
            sb.append("Source offset < 0: ");
            sb.append(i3);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i4 < 0) {
            StringBuilder sb2 = new StringBuilder(23);
            sb2.append("Length < 0: ");
            sb2.append(i4);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        int i5 = i3 + i4;
        if (i5 <= abstractC8331vs.size()) {
            if (i4 > 0) {
                abstractC8331vs.mo3453t(outputStream, i3, i4);
            }
        } else {
            StringBuilder sb3 = new StringBuilder(39);
            sb3.append("Source end offset exceeded: ");
            sb3.append(i5);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
    }

    /* renamed from: G */
    public void m9329G(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = (byte[]) this.f20285d;
        int i = this.f20283b;
        int i2 = this.f20284c;
        int i3 = i - i2;
        if (i3 >= length) {
            System.arraycopy(bArr, 0, bArr2, i2, length);
            this.f20284c += length;
            return;
        }
        System.arraycopy(bArr, 0, bArr2, i2, i3);
        int i4 = length - i3;
        this.f20284c = i;
        m9346x();
        if (i4 > i) {
            ((OutputStream) this.f20286e).write(bArr, i3, i4);
        } else {
            System.arraycopy(bArr, i3, bArr2, 0, i4);
            this.f20284c = i4;
        }
    }

    /* renamed from: H */
    public void m9330H(int i) {
        m9327E(i & 255);
        m9327E((i >> 8) & 255);
        m9327E((i >> 16) & 255);
        m9327E((i >> 24) & 255);
    }

    /* renamed from: I */
    public void m9331I(long j) {
        m9327E(((int) j) & 255);
        m9327E(((int) (j >> 8)) & 255);
        m9327E(((int) (j >> 16)) & 255);
        m9327E(((int) (j >> 24)) & 255);
        m9327E(((int) (j >> 32)) & 255);
        m9327E(((int) (j >> 40)) & 255);
        m9327E(((int) (j >> 48)) & 255);
        m9327E(((int) (j >> 56)) & 255);
    }

    /* renamed from: J */
    public void m9332J(int i) {
        while ((i & (-128)) != 0) {
            m9327E((i & 127) | 128);
            i >>>= 7;
        }
        m9327E(i);
    }

    /* renamed from: K */
    public void m9333K(long j) {
        while (((-128) & j) != 0) {
            m9327E((((int) j) & 127) | 128);
            j >>>= 7;
        }
        m9327E((int) j);
    }

    /* renamed from: L */
    public void m9334L(int i, int i2) {
        m9332J((i << 3) | i2);
    }

    @Override // p000.YH1
    /* renamed from: a */
    public void mo836a(Object obj) {
        boolean add;
        Bitmap bitmap = (Bitmap) obj;
        ((C9568Qz0) this.f20285d).getClass();
        AbstractC10379bz0.m10865q(bitmap, "bitmap");
        int m5035d = AbstractC0922No.m5035d(bitmap);
        if (m5035d <= this.f20283b) {
            ((InterfaceC12476oq1) this.f20286e).getClass();
            C9568Qz0 c9568Qz0 = (C9568Qz0) this.f20285d;
            c9568Qz0.getClass();
            AbstractC10379bz0.m10865q(bitmap, "bitmap");
            if (C9568Qz0.m6129v(bitmap)) {
                synchronized (c9568Qz0) {
                    add = ((HashSet) c9568Qz0.f12837a).add(bitmap);
                }
                if (add) {
                    C0495HS c0495hs = (C0495HS) c9568Qz0.f12838b;
                    int m5035d2 = AbstractC0922No.m5035d(bitmap);
                    synchronized (c0495hs) {
                        try {
                            C1447Vq c1447Vq = (C1447Vq) ((SparseArray) c0495hs.f5793a).get(m5035d2);
                            if (c1447Vq == null) {
                                LinkedList linkedList = new LinkedList();
                                c1447Vq = new C1447Vq();
                                c1447Vq.f16500a = null;
                                c1447Vq.f16501b = m5035d2;
                                c1447Vq.f16502c = linkedList;
                                c1447Vq.f16503d = null;
                                ((SparseArray) c0495hs.f5793a).put(m5035d2, c1447Vq);
                            }
                            c1447Vq.f16502c.addLast(bitmap);
                            if (((C1447Vq) c0495hs.f5794b) != c1447Vq) {
                                c0495hs.m3166O(c1447Vq);
                                C1447Vq c1447Vq2 = (C1447Vq) c0495hs.f5794b;
                                if (c1447Vq2 == null) {
                                    c0495hs.f5794b = c1447Vq;
                                    c0495hs.f5795c = c1447Vq;
                                } else {
                                    c1447Vq.f16503d = c1447Vq2;
                                    c1447Vq2.f16500a = c1447Vq;
                                    c0495hs.f5794b = c1447Vq;
                                }
                            }
                        } finally {
                        }
                    }
                }
            }
            synchronized (this) {
                this.f20284c += m5035d;
            }
        }
    }

    @Override // p000.InterfaceC1124Qn
    /* renamed from: b */
    public C1053Pn mo2986b(InterfaceC12520p50 interfaceC12520p50, long j) {
        long j2;
        long position = interfaceC12520p50.getPosition();
        int min = (int) Math.min(this.f20284c, interfaceC12520p50.getLength() - position);
        ParsableByteArray parsableByteArray = (ParsableByteArray) this.f20286e;
        parsableByteArray.reset(min);
        interfaceC12520p50.mo5274d(0, parsableByteArray.getData(), min);
        int limit = parsableByteArray.limit();
        long j3 = -1;
        long j4 = -1;
        long j5 = C1848C.TIME_UNSET;
        while (true) {
            if (parsableByteArray.bytesLeft() < 188) {
                j2 = C1848C.TIME_UNSET;
                break;
            }
            byte[] data = parsableByteArray.getData();
            int position2 = parsableByteArray.getPosition();
            while (true) {
                if (position2 >= limit) {
                    j2 = C1848C.TIME_UNSET;
                    break;
                }
                byte b = data[position2];
                j2 = C1848C.TIME_UNSET;
                if (b == 71) {
                    break;
                }
                position2++;
            }
            int i = position2 + 188;
            if (i > limit) {
                break;
            }
            long m29566g0 = C10987fk0.m29566g0(parsableByteArray, position2, this.f20283b);
            if (m29566g0 != j2) {
                long adjustTsTimestamp = ((TimestampAdjuster) this.f20285d).adjustTsTimestamp(m29566g0);
                if (adjustTsTimestamp > j) {
                    return j5 == j2 ? new C1053Pn(-1, adjustTsTimestamp, position) : new C1053Pn(0, C1848C.TIME_UNSET, position + j4);
                }
                if (100000 + adjustTsTimestamp > j) {
                    return new C1053Pn(0, C1848C.TIME_UNSET, position + position2);
                }
                j5 = adjustTsTimestamp;
                j4 = position2;
            }
            parsableByteArray.setPosition(i);
            j3 = i;
        }
        return j5 != j2 ? new C1053Pn(-2, j5, position + j3) : C1053Pn.f11882d;
    }

    /* renamed from: c */
    public void m9335c(int i) {
        int i2 = this.f20283b;
        int i3 = this.f20284c;
        boolean z = false;
        if (i <= i3 && i2 <= i) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder m2533o = GD0.m2533o(i, "Invalid offset: ", i2, ". Valid range is [", " , ");
        m2533o.append(i3);
        m2533o.append(']');
        AbstractC13308tw0.m34767a(m2533o.toString());
    }

    @Override // p000.InterfaceC1124Qn
    /* renamed from: d */
    public void mo3354d() {
        ((ParsableByteArray) this.f20286e).reset(Util.EMPTY_BYTE_ARRAY);
    }

    @Override // p000.InterfaceC11984lq1
    public Object get(int i) {
        Bitmap bitmap;
        synchronized (this) {
            if (this.f20284c > 0) {
                synchronized (this) {
                    while (this.f20284c > 0 && (bitmap = (Bitmap) ((C9568Qz0) this.f20285d).m6132B()) != null) {
                        ((C9568Qz0) this.f20285d).getClass();
                        this.f20284c -= AbstractC0922No.m5035d(bitmap);
                        ((InterfaceC12476oq1) this.f20286e).getClass();
                    }
                }
            }
            Bitmap m6141k = ((C9568Qz0) this.f20285d).m6141k(i);
            if (m6141k == null) {
                ((InterfaceC12476oq1) this.f20286e).getClass();
                return Bitmap.createBitmap(1, i, Bitmap.Config.ALPHA_8);
            }
            ((C9568Qz0) this.f20285d).getClass();
            this.f20284c -= AbstractC0922No.m5035d(m6141k);
            ((InterfaceC12476oq1) this.f20286e).getClass();
            return m6141k;
        }
    }

    /* renamed from: m */
    public void m9336m() {
        if (((OutputStream) this.f20286e) != null) {
            m9346x();
        }
    }

    /* renamed from: n */
    public int m9337n() {
        C0997Ow c0997Ow = (C0997Ow) this.f20286e;
        if (c0997Ow == null) {
            return ((String) this.f20285d).length();
        }
        return (c0997Ow.f11260b - c0997Ow.m5447d()) + (((String) this.f20285d).length() - (this.f20284c - this.f20283b));
    }

    /* renamed from: o */
    public boolean m9338o(int i) {
        CharSequence charSequence = (CharSequence) this.f20285d;
        int i2 = this.f20283b + 1;
        if (i > this.f20284c || i2 > i) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointBefore(charSequence, i))) {
            int i3 = i - 1;
            if (!Character.isSurrogate(charSequence.charAt(i3))) {
                if (!C0972OZ.m5262d()) {
                    return false;
                }
                C0972OZ m5261a = C0972OZ.m5261a();
                if (m5261a.m5264c() != 1 || m5261a.m5263b(i3, charSequence) == -1) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: p */
    public boolean m9339p(int i) {
        int i2 = this.f20283b + 1;
        if (i > this.f20284c || i2 > i) {
            return false;
        }
        return Gu2.m2814c(Character.codePointBefore((CharSequence) this.f20285d, i));
    }

    /* renamed from: q */
    public boolean m9340q(int i) {
        m9335c(i);
        if (!((BreakIterator) this.f20286e).isBoundary(i)) {
            return false;
        }
        if (m9342s(i) && m9342s(i - 1) && m9342s(i + 1)) {
            return false;
        }
        return i <= 0 || i >= ((CharSequence) this.f20285d).length() - 1 || !(m9341r(i) || m9341r(i + 1));
    }

    /* renamed from: r */
    public boolean m9341r(int i) {
        CharSequence charSequence = (CharSequence) this.f20285d;
        int i2 = i - 1;
        Character.UnicodeBlock of = Character.UnicodeBlock.of(charSequence.charAt(i2));
        Character.UnicodeBlock unicodeBlock = Character.UnicodeBlock.HIRAGANA;
        if (AbstractC10379bz0.m10859k(of, unicodeBlock) && AbstractC10379bz0.m10859k(Character.UnicodeBlock.of(charSequence.charAt(i)), Character.UnicodeBlock.KATAKANA)) {
            return true;
        }
        return AbstractC10379bz0.m10859k(Character.UnicodeBlock.of(charSequence.charAt(i)), unicodeBlock) && AbstractC10379bz0.m10859k(Character.UnicodeBlock.of(charSequence.charAt(i2)), Character.UnicodeBlock.KATAKANA);
    }

    /* renamed from: s */
    public boolean m9342s(int i) {
        CharSequence charSequence = (CharSequence) this.f20285d;
        int i2 = this.f20283b;
        if (i >= this.f20284c || i2 > i) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointAt(charSequence, i)) && !Character.isSurrogate(charSequence.charAt(i))) {
            if (!C0972OZ.m5262d()) {
                return false;
            }
            C0972OZ m5261a = C0972OZ.m5261a();
            if (m5261a.m5264c() != 1 || m5261a.m5263b(i, charSequence) == -1) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: t */
    public boolean m9343t(int i) {
        int i2 = this.f20283b;
        if (i >= this.f20284c || i2 > i) {
            return false;
        }
        return Gu2.m2814c(Character.codePointAt((CharSequence) this.f20285d, i));
    }

    public String toString() {
        switch (this.f20282a) {
            case 4:
                C0997Ow c0997Ow = (C0997Ow) this.f20286e;
                if (c0997Ow == null) {
                    return (String) this.f20285d;
                }
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) this.f20285d, 0, this.f20283b);
                sb.append((char[]) c0997Ow.f11263e, 0, c0997Ow.f11261c);
                char[] cArr = (char[]) c0997Ow.f11263e;
                int i = c0997Ow.f11262d;
                sb.append(cArr, i, c0997Ow.f11260b - i);
                String str = (String) this.f20285d;
                sb.append((CharSequence) str, this.f20284c, str.length());
                return sb.toString();
            default:
                return super.toString();
        }
    }

    /* renamed from: v */
    public int m9344v(int i) {
        m9335c(i);
        int following = ((BreakIterator) this.f20286e).following(i);
        return (m9342s(following + (-1)) && m9342s(following) && !m9341r(following)) ? m9344v(following) : following;
    }

    /* renamed from: w */
    public int m9345w(int i) {
        m9335c(i);
        int preceding = ((BreakIterator) this.f20286e).preceding(i);
        return (m9342s(preceding) && m9338o(preceding) && !m9341r(preceding)) ? m9345w(preceding) : preceding;
    }

    /* renamed from: x */
    public void m9346x() {
        OutputStream outputStream = (OutputStream) this.f20286e;
        if (outputStream == null) {
            throw new IOException() { // from class: kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream$OutOfSpaceException
            };
        }
        outputStream.write((byte[]) this.f20285d, 0, this.f20284c);
        this.f20284c = 0;
    }

    /* renamed from: y */
    public void m9347y(int i, int i2, String str) {
        if (i > i2) {
            AbstractC13308tw0.m34767a("start index must be less than or equal to end index: " + i + " > " + i2);
        }
        if (i < 0) {
            AbstractC13308tw0.m34767a("start must be non-negative, but was " + i);
        }
        C0997Ow c0997Ow = (C0997Ow) this.f20286e;
        if (c0997Ow == null) {
            int max = Math.max(255, str.length() + 128);
            char[] cArr = new char[max];
            int min = Math.min(i, 64);
            int min2 = Math.min(((String) this.f20285d).length() - i2, 64);
            String str2 = (String) this.f20285d;
            int i3 = i - min;
            AbstractC10379bz0.m10863o(str2, "null cannot be cast to non-null type java.lang.String");
            str2.getChars(i3, i, cArr, 0);
            String str3 = (String) this.f20285d;
            int i4 = max - min2;
            int i5 = min2 + i2;
            AbstractC10379bz0.m10863o(str3, "null cannot be cast to non-null type java.lang.String");
            str3.getChars(i2, i5, cArr, i4);
            str.getChars(0, str.length(), cArr, min);
            int length = str.length() + min;
            C0997Ow c0997Ow2 = new C0997Ow(1);
            c0997Ow2.f11260b = max;
            c0997Ow2.f11263e = cArr;
            c0997Ow2.f11261c = length;
            c0997Ow2.f11262d = i4;
            this.f20286e = c0997Ow2;
            this.f20283b = i3;
            this.f20284c = i5;
            return;
        }
        int i6 = this.f20283b;
        int i7 = i - i6;
        int i8 = i2 - i6;
        if (i7 < 0 || i8 > c0997Ow.f11260b - c0997Ow.m5447d()) {
            this.f20285d = toString();
            this.f20286e = null;
            this.f20283b = -1;
            this.f20284c = -1;
            m9347y(i, i2, str);
            return;
        }
        int length2 = str.length() - (i8 - i7);
        if (length2 > c0997Ow.m5447d()) {
            int m5447d = length2 - c0997Ow.m5447d();
            int i9 = c0997Ow.f11260b;
            do {
                i9 *= 2;
            } while (i9 - c0997Ow.f11260b < m5447d);
            char[] cArr2 = new char[i9];
            AbstractC7626li.m32289h0((char[]) c0997Ow.f11263e, cArr2, 0, 0, c0997Ow.f11261c);
            int i10 = c0997Ow.f11260b;
            int i11 = c0997Ow.f11262d;
            int i12 = i10 - i11;
            int i13 = i9 - i12;
            AbstractC7626li.m32289h0((char[]) c0997Ow.f11263e, cArr2, i13, i11, i12 + i11);
            c0997Ow.f11263e = cArr2;
            c0997Ow.f11260b = i9;
            c0997Ow.f11262d = i13;
        }
        int i14 = c0997Ow.f11261c;
        if (i7 < i14 && i8 <= i14) {
            int i15 = i14 - i8;
            char[] cArr3 = (char[]) c0997Ow.f11263e;
            AbstractC7626li.m32289h0(cArr3, cArr3, c0997Ow.f11262d - i15, i8, i14);
            c0997Ow.f11261c = i7;
            c0997Ow.f11262d -= i15;
        } else if (i7 >= i14 || i8 < i14) {
            int m5447d2 = c0997Ow.m5447d() + i7;
            int m5447d3 = c0997Ow.m5447d() + i8;
            int i16 = c0997Ow.f11262d;
            char[] cArr4 = (char[]) c0997Ow.f11263e;
            AbstractC7626li.m32289h0(cArr4, cArr4, c0997Ow.f11261c, i16, m5447d2);
            c0997Ow.f11261c += m5447d2 - i16;
            c0997Ow.f11262d = m5447d3;
        } else {
            c0997Ow.f11262d = c0997Ow.m5447d() + i8;
            c0997Ow.f11261c = i7;
        }
        str.getChars(0, str.length(), (char[]) c0997Ow.f11263e, c0997Ow.f11261c);
        c0997Ow.f11261c = str.length() + c0997Ow.f11261c;
    }

    /* renamed from: z */
    public void m9348z(int i, int i2) {
        m9334L(i, 0);
        m9324B(i2);
    }

    public C1774aj(int i, Z81 z81) {
        this.f20282a = 3;
        this.f20285d = new C9568Qz0(6);
        this.f20283b = i;
        this.f20286e = z81;
    }

    public C1774aj(CharSequence charSequence, int i, Locale locale) {
        this.f20282a = 9;
        this.f20285d = charSequence;
        if (charSequence.length() < 0) {
            AbstractC13308tw0.m34767a("input start index is outside the CharSequence");
        }
        if (i < 0 || i > charSequence.length()) {
            AbstractC13308tw0.m34767a("input end index is outside the CharSequence");
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.f20286e = wordInstance;
        this.f20283b = Math.max(0, -50);
        this.f20284c = Math.min(charSequence.length(), i + 50);
        wordInstance.setText(new C1984bw(i, charSequence));
    }

    public C1774aj(int i, String str, int i2, String str2) {
        this.f20282a = 7;
        this.f20283b = i;
        this.f20285d = str;
        this.f20284c = i2;
        this.f20286e = str2;
    }

    public C1774aj(int i, TimestampAdjuster timestampAdjuster, int i2) {
        this.f20282a = 8;
        this.f20283b = i;
        this.f20285d = timestampAdjuster;
        this.f20284c = i2;
        this.f20286e = new ParsableByteArray();
    }

    public C1774aj(OutputStream outputStream, byte[] bArr) {
        this.f20282a = 1;
        this.f20286e = outputStream;
        this.f20285d = bArr;
        this.f20284c = 0;
        this.f20283b = bArr.length;
    }

    public C1774aj(int i, int i2, float[] fArr, float[] fArr2) {
        this.f20282a = 5;
        this.f20283b = i;
        Assertions.checkArgument(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
        this.f20285d = fArr;
        this.f20286e = fArr2;
        this.f20284c = i2;
    }

    public C1774aj(C1774aj c1774aj) {
        this.f20282a = 6;
        float[] fArr = (float[]) c1774aj.f20285d;
        this.f20283b = fArr.length / 3;
        this.f20285d = GlUtil.createBuffer(fArr);
        this.f20286e = GlUtil.createBuffer((float[]) c1774aj.f20286e);
        int i = c1774aj.f20284c;
        if (i == 1) {
            this.f20284c = 5;
        } else if (i != 2) {
            this.f20284c = 4;
        } else {
            this.f20284c = 6;
        }
    }

    public C1774aj(Q00 q00, C12555pI1 c12555pI1) {
        this.f20282a = 2;
        this.f20285d = new SparseArray();
        this.f20286e = q00;
        TypedArray typedArray = (TypedArray) c12555pI1.f54707c;
        this.f20283b = typedArray.getResourceId(28, 0);
        this.f20284c = typedArray.getResourceId(53, 0);
    }

    public C1774aj(int i) {
        this.f20282a = 0;
        this.f20285d = new Rc2[i];
        this.f20284c = 0;
    }
}

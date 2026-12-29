package p000;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import androidx.media3.common.C1848C;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;

/* renamed from: lY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7616lY implements X22 {

    /* renamed from: h */
    public static final byte[] f51627h = {0, 7, 8, 15};

    /* renamed from: i */
    public static final byte[] f51628i = {0, 119, -120, -1};

    /* renamed from: j */
    public static final byte[] f51629j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* renamed from: a */
    public final Paint f51630a;

    /* renamed from: b */
    public final Paint f51631b;

    /* renamed from: c */
    public final Canvas f51632c;

    /* renamed from: d */
    public final C6571fY f51633d;

    /* renamed from: e */
    public final C6504eY f51634e;

    /* renamed from: f */
    public final C7542kY f51635f;

    /* renamed from: g */
    public Bitmap f51636g;

    public C7616lY(List list) {
        ParsableByteArray parsableByteArray = new ParsableByteArray((byte[]) list.get(0));
        int readUnsignedShort = parsableByteArray.readUnsignedShort();
        int readUnsignedShort2 = parsableByteArray.readUnsignedShort();
        Paint paint = new Paint();
        this.f51630a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f51631b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f51632c = new Canvas();
        this.f51633d = new C6571fY(719, 575, 0, 719, 0, 575);
        this.f51634e = new C6504eY(0, new int[]{0, -1, -16777216, -8421505}, m32232b(), m32233c());
        this.f51635f = new C7542kY(readUnsignedShort, readUnsignedShort2);
    }

    /* renamed from: a */
    public static byte[] m32231a(int i, int i2, ParsableBitArray parsableBitArray) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) parsableBitArray.readBits(i2);
        }
        return bArr;
    }

    /* renamed from: b */
    public static int[] m32232b() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = m32234d(255, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                iArr[i] = m32234d(255, (i & 1) != 0 ? 127 : 0, (i & 2) != 0 ? 127 : 0, (i & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    /* renamed from: c */
    public static int[] m32233c() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i = 0; i < 256; i++) {
            if (i < 8) {
                iArr[i] = m32234d(63, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) == 0 ? 0 : 255);
            } else {
                int i2 = i & Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE;
                if (i2 == 0) {
                    iArr[i] = m32234d(255, ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? 170 : 0), ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0), ((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i2 == 8) {
                    iArr[i] = m32234d(127, ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? 170 : 0), ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0), ((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i2 == 128) {
                    iArr[i] = m32234d(255, ((i & 1) != 0 ? 43 : 0) + 127 + ((i & 16) != 0 ? 85 : 0), ((i & 2) != 0 ? 43 : 0) + 127 + ((i & 32) != 0 ? 85 : 0), ((i & 4) == 0 ? 0 : 43) + 127 + ((i & 64) == 0 ? 0 : 85));
                } else if (i2 == 136) {
                    iArr[i] = m32234d(255, ((i & 1) != 0 ? 43 : 0) + ((i & 16) != 0 ? 85 : 0), ((i & 2) != 0 ? 43 : 0) + ((i & 32) != 0 ? 85 : 0), ((i & 4) == 0 ? 0 : 43) + ((i & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    /* renamed from: d */
    public static int m32234d(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01ff A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0203 A[LOOP:3: B:87:0x0156->B:99:0x0203, LOOP_END] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m32235e(byte[] r21, int[] r22, int r23, int r24, int r25, android.graphics.Paint r26, android.graphics.Canvas r27) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7616lY.m32235e(byte[], int[], int, int, int, android.graphics.Paint, android.graphics.Canvas):void");
    }

    /* renamed from: g */
    public static C6504eY m32236g(ParsableBitArray parsableBitArray, int i) {
        int readBits;
        int i2;
        int readBits2;
        int i3;
        int i4;
        int i5 = 8;
        int readBits3 = parsableBitArray.readBits(8);
        parsableBitArray.skipBits(8);
        int i6 = 2;
        int i7 = i - 2;
        int i8 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] m32232b = m32232b();
        int[] m32233c = m32233c();
        while (i7 > 0) {
            int readBits4 = parsableBitArray.readBits(i5);
            int readBits5 = parsableBitArray.readBits(i5);
            int[] iArr2 = (readBits5 & 128) != 0 ? iArr : (readBits5 & 64) != 0 ? m32232b : m32233c;
            if ((readBits5 & 1) != 0) {
                i3 = parsableBitArray.readBits(i5);
                i4 = parsableBitArray.readBits(i5);
                readBits = parsableBitArray.readBits(i5);
                readBits2 = parsableBitArray.readBits(i5);
                i2 = i7 - 6;
            } else {
                int readBits6 = parsableBitArray.readBits(6) << i6;
                int readBits7 = parsableBitArray.readBits(4) << 4;
                readBits = parsableBitArray.readBits(4) << 4;
                i2 = i7 - 4;
                readBits2 = parsableBitArray.readBits(i6) << 6;
                i3 = readBits6;
                i4 = readBits7;
            }
            if (i3 == 0) {
                i4 = i8;
                readBits = i4;
                readBits2 = 255;
            }
            double d = i3;
            double d2 = i4 - 128;
            double d3 = readBits - 128;
            iArr2[readBits4] = m32234d((byte) (255 - (readBits2 & 255)), Util.constrainValue((int) ((1.402d * d2) + d), 0, 255), Util.constrainValue((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255), Util.constrainValue((int) ((d3 * 1.772d) + d), 0, 255));
            i7 = i2;
            i8 = 0;
            readBits3 = readBits3;
            m32233c = m32233c;
            i5 = 8;
            i6 = 2;
        }
        return new C6504eY(readBits3, iArr, m32232b, m32233c);
    }

    /* renamed from: h */
    public static C6635gY m32237h(ParsableBitArray parsableBitArray) {
        byte[] bArr;
        int readBits = parsableBitArray.readBits(16);
        parsableBitArray.skipBits(4);
        int readBits2 = parsableBitArray.readBits(2);
        boolean readBit = parsableBitArray.readBit();
        parsableBitArray.skipBits(1);
        byte[] bArr2 = Util.EMPTY_BYTE_ARRAY;
        if (readBits2 == 1) {
            parsableBitArray.skipBits(parsableBitArray.readBits(8) * 16);
        } else if (readBits2 == 0) {
            int readBits3 = parsableBitArray.readBits(16);
            int readBits4 = parsableBitArray.readBits(16);
            if (readBits3 > 0) {
                bArr2 = new byte[readBits3];
                parsableBitArray.readBytes(bArr2, 0, readBits3);
            }
            if (readBits4 > 0) {
                bArr = new byte[readBits4];
                parsableBitArray.readBytes(bArr, 0, readBits4);
                return new C6635gY(readBits, readBit, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new C6635gY(readBits, readBit, bArr2, bArr);
    }

    @Override // p000.X22
    /* renamed from: I */
    public final int mo66I() {
        return 2;
    }

    @Override // p000.X22
    /* renamed from: r */
    public final void mo67r(byte[] bArr, int i, int i2, W22 w22, Consumer consumer) {
        C7542kY c7542kY;
        boolean z;
        C1346UH c1346uh;
        char c;
        char c2;
        char c3;
        int i3;
        C7542kY c7542kY2;
        C6766iY c6766iY;
        int i4;
        int i5;
        int i6;
        int i7;
        ArrayList arrayList;
        int i8;
        int i9;
        C6766iY c6766iY2;
        int i10;
        int i11;
        int i12;
        int i13;
        ParsableBitArray parsableBitArray = new ParsableBitArray(bArr, i + i2);
        parsableBitArray.setPosition(i);
        while (true) {
            int bitsLeft = parsableBitArray.bitsLeft();
            c7542kY = this.f51635f;
            z = true;
            if (bitsLeft >= 48 && parsableBitArray.readBits(8) == 15) {
                int readBits = parsableBitArray.readBits(8);
                int readBits2 = parsableBitArray.readBits(16);
                int readBits3 = parsableBitArray.readBits(16);
                int bytePosition = parsableBitArray.getBytePosition() + readBits3;
                if (readBits3 * 8 > parsableBitArray.bitsLeft()) {
                    Log.m10132w("DvbParser", "Data field length exceeds limit");
                    parsableBitArray.skipBits(parsableBitArray.bitsLeft());
                } else {
                    switch (readBits) {
                        case 16:
                            if (readBits2 == c7542kY.f50940a) {
                                C8661Ad1 c8661Ad1 = c7542kY.f50948i;
                                parsableBitArray.readBits(8);
                                int readBits4 = parsableBitArray.readBits(4);
                                int readBits5 = parsableBitArray.readBits(2);
                                parsableBitArray.skipBits(2);
                                int i14 = readBits3 - 2;
                                SparseArray sparseArray = new SparseArray();
                                while (i14 > 0) {
                                    int readBits6 = parsableBitArray.readBits(8);
                                    parsableBitArray.skipBits(8);
                                    i14 -= 6;
                                    sparseArray.put(readBits6, new C6701hY(parsableBitArray.readBits(16), parsableBitArray.readBits(16)));
                                }
                                C8661Ad1 c8661Ad12 = new C8661Ad1(readBits4, readBits5, sparseArray);
                                if (readBits5 != 0) {
                                    c7542kY.f50948i = c8661Ad12;
                                    c7542kY.f50942c.clear();
                                    c7542kY.f50943d.clear();
                                    c7542kY.f50944e.clear();
                                    break;
                                } else if (c8661Ad1 != null && c8661Ad1.f373a != readBits4) {
                                    c7542kY.f50948i = c8661Ad12;
                                    break;
                                }
                            }
                            break;
                        case 17:
                            C8661Ad1 c8661Ad13 = c7542kY.f50948i;
                            SparseArray sparseArray2 = c7542kY.f50942c;
                            if (readBits2 == c7542kY.f50940a && c8661Ad13 != null) {
                                int readBits7 = parsableBitArray.readBits(8);
                                parsableBitArray.skipBits(4);
                                boolean readBit = parsableBitArray.readBit();
                                parsableBitArray.skipBits(3);
                                int readBits8 = parsableBitArray.readBits(16);
                                int readBits9 = parsableBitArray.readBits(16);
                                parsableBitArray.readBits(3);
                                int readBits10 = parsableBitArray.readBits(3);
                                parsableBitArray.skipBits(2);
                                int readBits11 = parsableBitArray.readBits(8);
                                int readBits12 = parsableBitArray.readBits(8);
                                int readBits13 = parsableBitArray.readBits(4);
                                int readBits14 = parsableBitArray.readBits(2);
                                parsableBitArray.skipBits(2);
                                int i15 = readBits3 - 10;
                                SparseArray sparseArray3 = new SparseArray();
                                while (i15 > 0) {
                                    int readBits15 = parsableBitArray.readBits(16);
                                    int readBits16 = parsableBitArray.readBits(2);
                                    parsableBitArray.readBits(2);
                                    int readBits17 = parsableBitArray.readBits(12);
                                    parsableBitArray.skipBits(4);
                                    int readBits18 = parsableBitArray.readBits(12);
                                    int i16 = i15 - 6;
                                    if (readBits16 == 1 || readBits16 == 2) {
                                        parsableBitArray.readBits(8);
                                        parsableBitArray.readBits(8);
                                        i15 -= 8;
                                    } else {
                                        i15 = i16;
                                    }
                                    sparseArray3.put(readBits15, new C7477jY(readBits17, readBits18));
                                }
                                C6766iY c6766iY3 = new C6766iY(readBits7, readBit, readBits8, readBits9, readBits10, readBits11, readBits12, readBits13, readBits14, sparseArray3);
                                if (c8661Ad13.f374b == 0 && (c6766iY2 = (C6766iY) sparseArray2.get(readBits7)) != null) {
                                    SparseArray sparseArray4 = c6766iY2.f47173j;
                                    for (int i17 = 0; i17 < sparseArray4.size(); i17++) {
                                        c6766iY3.f47173j.put(sparseArray4.keyAt(i17), (C7477jY) sparseArray4.valueAt(i17));
                                    }
                                }
                                sparseArray2.put(c6766iY3.f47164a, c6766iY3);
                                break;
                            }
                            break;
                        case 18:
                            if (readBits2 == c7542kY.f50940a) {
                                C6504eY m32236g = m32236g(parsableBitArray, readBits3);
                                c7542kY.f50943d.put(m32236g.f44177a, m32236g);
                                break;
                            } else if (readBits2 == c7542kY.f50941b) {
                                C6504eY m32236g2 = m32236g(parsableBitArray, readBits3);
                                c7542kY.f50945f.put(m32236g2.f44177a, m32236g2);
                                break;
                            }
                            break;
                        case 19:
                            if (readBits2 == c7542kY.f50940a) {
                                C6635gY m32237h = m32237h(parsableBitArray);
                                c7542kY.f50944e.put(m32237h.f45645a, m32237h);
                                break;
                            } else if (readBits2 == c7542kY.f50941b) {
                                C6635gY m32237h2 = m32237h(parsableBitArray);
                                c7542kY.f50946g.put(m32237h2.f45645a, m32237h2);
                                break;
                            }
                            break;
                        case 20:
                            if (readBits2 == c7542kY.f50940a) {
                                parsableBitArray.skipBits(4);
                                boolean readBit2 = parsableBitArray.readBit();
                                parsableBitArray.skipBits(3);
                                int readBits19 = parsableBitArray.readBits(16);
                                int readBits20 = parsableBitArray.readBits(16);
                                if (readBit2) {
                                    int readBits21 = parsableBitArray.readBits(16);
                                    i10 = parsableBitArray.readBits(16);
                                    i13 = parsableBitArray.readBits(16);
                                    i11 = parsableBitArray.readBits(16);
                                    i12 = readBits21;
                                } else {
                                    i10 = readBits19;
                                    i11 = readBits20;
                                    i12 = 0;
                                    i13 = 0;
                                }
                                c7542kY.f50947h = new C6571fY(readBits19, readBits20, i12, i10, i13, i11);
                                break;
                            }
                            break;
                    }
                    parsableBitArray.skipBytes(bytePosition - parsableBitArray.getBytePosition());
                }
            }
        }
        C8661Ad1 c8661Ad14 = c7542kY.f50948i;
        if (c8661Ad14 == null) {
            C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
            c1346uh = new C1346UH(C11081gG1.f45491e, C1848C.TIME_UNSET, C1848C.TIME_UNSET);
        } else {
            C6571fY c6571fY = c7542kY.f50947h;
            if (c6571fY == null) {
                c6571fY = this.f51633d;
            }
            Bitmap bitmap = this.f51636g;
            Canvas canvas = this.f51632c;
            if (bitmap == null || c6571fY.f45036a + 1 != bitmap.getWidth() || c6571fY.f45037b + 1 != this.f51636g.getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(c6571fY.f45036a + 1, c6571fY.f45037b + 1, Bitmap.Config.ARGB_8888);
                this.f51636g = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray5 = (SparseArray) c8661Ad14.f375c;
            int i18 = 0;
            while (i18 < sparseArray5.size()) {
                canvas.save();
                C6701hY c6701hY = (C6701hY) sparseArray5.valueAt(i18);
                C6766iY c6766iY4 = (C6766iY) c7542kY.f50942c.get(sparseArray5.keyAt(i18));
                int i19 = c6701hY.f46343a;
                int i20 = c6571fY.f45038c;
                int i21 = c6571fY.f45037b;
                int i22 = c6571fY.f45036a;
                int i23 = i19 + i20;
                int i24 = c6701hY.f46344b + c6571fY.f45040e;
                int i25 = c6766iY4.f47166c;
                boolean z2 = z;
                int i26 = c6766iY4.f47169f;
                int i27 = c6766iY4.f47167d;
                int i28 = i23 + i25;
                SparseArray sparseArray6 = sparseArray5;
                int i29 = i18;
                int i30 = i24 + i27;
                int i31 = i25;
                canvas.clipRect(i23, i24, Math.min(i28, c6571fY.f45039d), Math.min(i30, c6571fY.f45041f));
                C6504eY c6504eY = (C6504eY) c7542kY.f50943d.get(i26);
                if (c6504eY == null && (c6504eY = (C6504eY) c7542kY.f50945f.get(i26)) == null) {
                    c6504eY = this.f51634e;
                }
                SparseArray sparseArray7 = c6766iY4.f47173j;
                C6571fY c6571fY2 = c6571fY;
                int i32 = 0;
                while (i32 < sparseArray7.size()) {
                    int keyAt = sparseArray7.keyAt(i32);
                    SparseArray sparseArray8 = sparseArray7;
                    C7477jY c7477jY = (C7477jY) sparseArray7.valueAt(i32);
                    int i33 = i24;
                    C6635gY c6635gY = (C6635gY) c7542kY.f50944e.get(keyAt);
                    if (c6635gY == null) {
                        c6635gY = (C6635gY) c7542kY.f50946g.get(keyAt);
                    }
                    C6635gY c6635gY2 = c6635gY;
                    if (c6635gY2 != null) {
                        Paint paint = c6635gY2.f45646b ? null : this.f51630a;
                        int i34 = i23;
                        int i35 = c6766iY4.f47168e;
                        c7542kY2 = c7542kY;
                        int i36 = i34 + c7477jY.f50083a;
                        int i37 = i33 + c7477jY.f50084b;
                        i6 = i22;
                        Paint paint2 = paint;
                        C6766iY c6766iY5 = c6766iY4;
                        int[] iArr = i35 == 3 ? c6504eY.f44180d : i35 == 2 ? c6504eY.f44179c : c6504eY.f44178b;
                        c6766iY = c6766iY5;
                        i7 = i31;
                        arrayList = arrayList2;
                        i8 = i33;
                        i9 = i21;
                        i4 = i34;
                        i5 = i32;
                        m32235e(c6635gY2.f45647c, iArr, i35, i36, i37, paint2, canvas);
                        m32235e(c6635gY2.f45648d, iArr, i35, i36, i37 + 1, paint2, canvas);
                    } else {
                        c7542kY2 = c7542kY;
                        c6766iY = c6766iY4;
                        i4 = i23;
                        i5 = i32;
                        i6 = i22;
                        i7 = i31;
                        arrayList = arrayList2;
                        i8 = i33;
                        i9 = i21;
                    }
                    i32 = i5 + 1;
                    i24 = i8;
                    c6766iY4 = c6766iY;
                    i23 = i4;
                    arrayList2 = arrayList;
                    i21 = i9;
                    sparseArray7 = sparseArray8;
                    c7542kY = c7542kY2;
                    i22 = i6;
                    i31 = i7;
                }
                C7542kY c7542kY3 = c7542kY;
                C6766iY c6766iY6 = c6766iY4;
                int i38 = i23;
                int i39 = i21;
                int i40 = i22;
                int i41 = i31;
                ArrayList arrayList3 = arrayList2;
                int i42 = i24;
                if (c6766iY6.f47165b) {
                    int i43 = c6766iY6.f47168e;
                    if (i43 == 3) {
                        i3 = c6504eY.f44180d[c6766iY6.f47170g];
                        c3 = 2;
                    } else {
                        c3 = 2;
                        i3 = i43 == 2 ? c6504eY.f44179c[c6766iY6.f47171h] : c6504eY.f44178b[c6766iY6.f47172i];
                    }
                    Paint paint3 = this.f51631b;
                    paint3.setColor(i3);
                    c = c3;
                    c2 = 3;
                    canvas.drawRect(i38, i42, i28, i30, paint3);
                } else {
                    c = 2;
                    c2 = 3;
                }
                Cue.Builder bitmap2 = new Cue.Builder().setBitmap(Bitmap.createBitmap(this.f51636g, i38, i42, i41, i27));
                float f = i38;
                float f2 = i40;
                float f3 = i39;
                arrayList3.add(bitmap2.setPosition(f / f2).setPositionAnchor(0).setLine(i42 / f3, 0).setLineAnchor(0).setSize(i41 / f2).setBitmapHeight(i27 / f3).build());
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                i18 = i29 + 1;
                z = z2;
                arrayList2 = arrayList3;
                sparseArray5 = sparseArray6;
                c6571fY = c6571fY2;
                c7542kY = c7542kY3;
            }
            c1346uh = new C1346UH(arrayList2, C1848C.TIME_UNSET, C1848C.TIME_UNSET);
        }
        consumer.accept(c1346uh);
    }

    @Override // p000.X22
    public final void reset() {
        C7542kY c7542kY = this.f51635f;
        c7542kY.f50942c.clear();
        c7542kY.f50943d.clear();
        c7542kY.f50944e.clear();
        c7542kY.f50945f.clear();
        c7542kY.f50946g.clear();
        c7542kY.f50947h = null;
        c7542kY.f50948i = null;
    }
}

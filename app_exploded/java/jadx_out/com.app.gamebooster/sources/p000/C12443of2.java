package p000;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.common.C1848C;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import com.unity3d.services.UnityAdsConstants;
import java.nio.charset.Charset;
import java.util.List;

/* renamed from: of2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12443of2 implements X22 {

    /* renamed from: a */
    public final ParsableByteArray f54181a = new ParsableByteArray();

    /* renamed from: b */
    public final boolean f54182b;

    /* renamed from: c */
    public final int f54183c;

    /* renamed from: d */
    public final int f54184d;

    /* renamed from: e */
    public final String f54185e;

    /* renamed from: f */
    public final float f54186f;

    /* renamed from: g */
    public final int f54187g;

    public C12443of2(List list) {
        int size = list.size();
        String str = C1848C.SANS_SERIF_NAME;
        if (size != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.f54183c = 0;
            this.f54184d = -1;
            this.f54185e = C1848C.SANS_SERIF_NAME;
            this.f54182b = false;
            this.f54186f = 0.85f;
            this.f54187g = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.f54183c = bArr[24];
        this.f54184d = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f54185e = "Serif".equals(Util.fromUtf8Bytes(bArr, 43, bArr.length - 43)) ? C1848C.SERIF_NAME : str;
        int i = bArr[25] * 20;
        this.f54187g = i;
        boolean z = (bArr[0] & 32) != 0;
        this.f54182b = z;
        if (z) {
            this.f54186f = Util.constrainValue(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.95f);
        } else {
            this.f54186f = 0.85f;
        }
    }

    /* renamed from: a */
    public static void m33052a(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i >>> 8) | ((i & 255) << 24)), i3, i4, i5 | 33);
        }
    }

    /* renamed from: b */
    public static void m33053b(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            int i6 = i5 | 33;
            boolean z = (i & 1) != 0;
            boolean z2 = (i & 2) != 0;
            if (z) {
                if (z2) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i3, i4, i6);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, i6);
                }
            } else if (z2) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, i6);
            }
            boolean z3 = (i & 4) != 0;
            if (z3) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, i6);
            }
            if (z3 || z || z2) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i3, i4, i6);
        }
    }

    @Override // p000.X22
    /* renamed from: I */
    public final int mo66I() {
        return 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.X22
    /* renamed from: r */
    public final void mo67r(byte[] bArr, int i, int i2, W22 w22, Consumer consumer) {
        String readString;
        int i3;
        int i4;
        ParsableByteArray parsableByteArray = this.f54181a;
        parsableByteArray.reset(bArr, i + i2);
        parsableByteArray.setPosition(i);
        int i5 = 1;
        int i6 = 0;
        int i7 = 2;
        Assertions.checkArgument(parsableByteArray.bytesLeft() >= 2);
        int readUnsignedShort = parsableByteArray.readUnsignedShort();
        if (readUnsignedShort == 0) {
            readString = "";
        } else {
            int position = parsableByteArray.getPosition();
            Charset readUtfCharsetFromBom = parsableByteArray.readUtfCharsetFromBom();
            int position2 = readUnsignedShort - (parsableByteArray.getPosition() - position);
            if (readUtfCharsetFromBom == null) {
                readUtfCharsetFromBom = AbstractC6661gw.f45932c;
            }
            readString = parsableByteArray.readString(position2, readUtfCharsetFromBom);
        }
        if (readString.isEmpty()) {
            C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
            consumer.accept(new C1346UH(C11081gG1.f45491e, C1848C.TIME_UNSET, C1848C.TIME_UNSET));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(readString);
        m33053b(spannableStringBuilder, this.f54183c, 0, 0, spannableStringBuilder.length(), 16711680);
        m33052a(spannableStringBuilder, this.f54184d, -1, 0, spannableStringBuilder.length(), 16711680);
        int length = spannableStringBuilder.length();
        String str = this.f54185e;
        if (str != C1848C.SANS_SERIF_NAME) {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length, 16711713);
        }
        float f = this.f54186f;
        while (parsableByteArray.bytesLeft() >= 8) {
            int position3 = parsableByteArray.getPosition();
            int readInt = parsableByteArray.readInt();
            int readInt2 = parsableByteArray.readInt();
            if (readInt2 == 1937013100) {
                Assertions.checkArgument(parsableByteArray.bytesLeft() >= i7 ? i5 : i6);
                int readUnsignedShort2 = parsableByteArray.readUnsignedShort();
                int i8 = i6;
                while (i8 < readUnsignedShort2) {
                    Assertions.checkArgument(parsableByteArray.bytesLeft() >= 12 ? i5 : i6);
                    int readUnsignedShort3 = parsableByteArray.readUnsignedShort();
                    int readUnsignedShort4 = parsableByteArray.readUnsignedShort();
                    parsableByteArray.skipBytes(i7);
                    int i9 = i8;
                    int readUnsignedByte = parsableByteArray.readUnsignedByte();
                    parsableByteArray.skipBytes(i5);
                    int readInt3 = parsableByteArray.readInt();
                    if (readUnsignedShort4 > spannableStringBuilder.length()) {
                        StringBuilder m4814u = AbstractC9327Mm1.m4814u(readUnsignedShort4, "Truncating styl end (", ") to cueText.length() (");
                        m4814u.append(spannableStringBuilder.length());
                        m4814u.append(").");
                        Log.m10132w("Tx3gParser", m4814u.toString());
                        readUnsignedShort4 = spannableStringBuilder.length();
                    }
                    if (readUnsignedShort3 >= readUnsignedShort4) {
                        Log.m10132w("Tx3gParser", GD0.m2525g(readUnsignedShort3, "Ignoring styl with start (", readUnsignedShort4, ") >= end (", ")."));
                        i4 = i9;
                    } else {
                        i4 = i9;
                        int i10 = readUnsignedShort4;
                        m33053b(spannableStringBuilder, readUnsignedByte, this.f54183c, readUnsignedShort3, i10, 0);
                        m33052a(spannableStringBuilder, readInt3, this.f54184d, readUnsignedShort3, i10, 0);
                    }
                    i8 = i4 + 1;
                    i5 = 1;
                    i6 = 0;
                    i7 = 2;
                }
                i3 = i7;
            } else if (readInt2 == 1952608120 && this.f54182b) {
                i3 = 2;
                Assertions.checkArgument(parsableByteArray.bytesLeft() >= 2);
                f = Util.constrainValue(parsableByteArray.readUnsignedShort() / this.f54187g, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.95f);
            } else {
                i3 = 2;
            }
            parsableByteArray.setPosition(position3 + readInt);
            i7 = i3;
            i5 = 1;
            i6 = 0;
        }
        consumer.accept(new C1346UH(AbstractC12315ns0.m32846u(new Cue.Builder().setText(spannableStringBuilder).setLine(f, 0).setLineAnchor(0).build()), C1848C.TIME_UNSET, C1848C.TIME_UNSET));
    }
}

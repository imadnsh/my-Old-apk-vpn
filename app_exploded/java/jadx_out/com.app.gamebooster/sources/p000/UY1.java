package p000;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.common.C1848C;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.p027io.IOUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class UY1 implements X22 {

    /* renamed from: g */
    public static final Pattern f15560g = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* renamed from: a */
    public final boolean f15561a;

    /* renamed from: b */
    public final TY1 f15562b;

    /* renamed from: d */
    public LinkedHashMap f15564d;

    /* renamed from: e */
    public float f15565e = -3.4028235E38f;

    /* renamed from: f */
    public float f15566f = -3.4028235E38f;

    /* renamed from: c */
    public final ParsableByteArray f15563c = new ParsableByteArray();

    public UY1(List list) {
        if (list == null || list.isEmpty()) {
            this.f15561a = false;
            this.f15562b = null;
            return;
        }
        this.f15561a = true;
        String fromUtf8Bytes = Util.fromUtf8Bytes((byte[]) list.get(0));
        Assertions.checkArgument(fromUtf8Bytes.startsWith("Format:"));
        this.f15562b = (TY1) Assertions.checkNotNull(TY1.m7023a(fromUtf8Bytes));
        m7355b(new ParsableByteArray((byte[]) list.get(1)), AbstractC6661gw.f45932c);
    }

    /* renamed from: a */
    public static int m7353a(long j, ArrayList arrayList, ArrayList arrayList2) {
        int i;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i = 0;
                break;
            }
            if (((Long) arrayList.get(size)).longValue() == j) {
                return size;
            }
            if (((Long) arrayList.get(size)).longValue() < j) {
                i = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i, Long.valueOf(j));
        arrayList2.add(i, i == 0 ? new ArrayList() : new ArrayList((Collection) arrayList2.get(i - 1)));
        return i;
    }

    /* renamed from: c */
    public static long m7354c(String str) {
        Matcher matcher = f15560g.matcher(str.trim());
        if (!matcher.matches()) {
            return C1848C.TIME_UNSET;
        }
        return (Long.parseLong((String) Util.castNonNull(matcher.group(4))) * 10000) + (Long.parseLong((String) Util.castNonNull(matcher.group(3))) * C1848C.MICROS_PER_SECOND) + (Long.parseLong((String) Util.castNonNull(matcher.group(2))) * 60000000) + (Long.parseLong((String) Util.castNonNull(matcher.group(1))) * 3600000000L);
    }

    @Override // p000.X22
    /* renamed from: I */
    public final int mo66I() {
        return 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02c5  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m7355b(androidx.media3.common.util.ParsableByteArray r29, java.nio.charset.Charset r30) {
        /*
            Method dump skipped, instructions count: 814
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.UY1.m7355b(androidx.media3.common.util.ParsableByteArray, java.nio.charset.Charset):void");
    }

    @Override // p000.X22
    /* renamed from: r */
    public final void mo67r(byte[] bArr, int i, int i2, W22 w22, Consumer consumer) {
        Charset charset;
        long j;
        TY1 ty1;
        ParsableByteArray parsableByteArray;
        float f;
        float f2;
        Layout.Alignment alignment;
        int i3;
        int i4;
        int i5;
        float f3;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        UY1 uy1 = this;
        long j2 = w22.f16680b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ParsableByteArray parsableByteArray2 = uy1.f15563c;
        parsableByteArray2.reset(bArr, i + i2);
        parsableByteArray2.setPosition(i);
        Charset readUtfCharsetFromBom = parsableByteArray2.readUtfCharsetFromBom();
        if (readUtfCharsetFromBom == null) {
            readUtfCharsetFromBom = AbstractC6661gw.f45932c;
        }
        boolean z = uy1.f15561a;
        if (!z) {
            uy1.m7355b(parsableByteArray2, readUtfCharsetFromBom);
        }
        TY1 ty12 = z ? uy1.f15562b : null;
        while (true) {
            String readLine = parsableByteArray2.readLine(readUtfCharsetFromBom);
            int i11 = 1;
            if (readLine == null) {
                long j3 = j2;
                ArrayList arrayList3 = (j3 == C1848C.TIME_UNSET || !w22.f16679a) ? null : new ArrayList();
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    List list = (List) arrayList.get(i12);
                    if (!list.isEmpty() || i12 == 0) {
                        if (i12 == arrayList.size() - 1) {
                            throw new IllegalStateException();
                        }
                        long longValue = ((Long) arrayList2.get(i12)).longValue();
                        long longValue2 = ((Long) arrayList2.get(i12 + 1)).longValue() - ((Long) arrayList2.get(i12)).longValue();
                        if (j3 == C1848C.TIME_UNSET || longValue >= j3) {
                            consumer.accept(new C1346UH(list, longValue, longValue2));
                        } else if (arrayList3 != null) {
                            arrayList3.add(new C1346UH(list, longValue, longValue2));
                        }
                    }
                }
                if (arrayList3 != null) {
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        consumer.accept((C1346UH) it.next());
                    }
                    return;
                }
                return;
            }
            if (readLine.startsWith("Format:")) {
                ty12 = TY1.m7023a(readLine);
            } else {
                if (readLine.startsWith("Dialogue:")) {
                    if (ty12 == null) {
                        Log.m10132w("SsaParser", "Skipping dialogue line before complete format: ".concat(readLine));
                    } else {
                        int i13 = ty12.f14794e;
                        Assertions.checkArgument(readLine.startsWith("Dialogue:"));
                        String[] split = readLine.substring(9).split(",", i13);
                        if (split.length != i13) {
                            Log.m10132w("SsaParser", "Skipping dialogue line with fewer columns than format: ".concat(readLine));
                        } else {
                            j = j2;
                            long m7354c = m7354c(split[ty12.f14790a]);
                            if (m7354c == C1848C.TIME_UNSET) {
                                Log.m10132w("SsaParser", "Skipping invalid timing: ".concat(readLine));
                                charset = readUtfCharsetFromBom;
                                ty1 = ty12;
                                parsableByteArray = parsableByteArray2;
                                uy1 = this;
                                j2 = j;
                                parsableByteArray2 = parsableByteArray;
                                readUtfCharsetFromBom = charset;
                                ty12 = ty1;
                            } else {
                                parsableByteArray = parsableByteArray2;
                                long m7354c2 = m7354c(split[ty12.f14791b]);
                                if (m7354c2 == C1848C.TIME_UNSET) {
                                    Log.m10132w("SsaParser", "Skipping invalid timing: ".concat(readLine));
                                    charset = readUtfCharsetFromBom;
                                    ty1 = ty12;
                                } else {
                                    LinkedHashMap linkedHashMap = uy1.f15564d;
                                    XY1 xy1 = (linkedHashMap == null || (i10 = ty12.f14792c) == -1) ? null : (XY1) linkedHashMap.get(split[i10].trim());
                                    String str = split[ty12.f14793d];
                                    Matcher matcher = WY1.f17013a.matcher(str);
                                    int i14 = -1;
                                    PointF pointF = null;
                                    while (matcher.find()) {
                                        String str2 = (String) Assertions.checkNotNull(matcher.group(i11));
                                        try {
                                            PointF m7965a = WY1.m7965a(str2);
                                            if (m7965a != null) {
                                                pointF = m7965a;
                                            }
                                        } catch (RuntimeException unused) {
                                        }
                                        Charset charset2 = readUtfCharsetFromBom;
                                        try {
                                            Matcher matcher2 = WY1.f17016d.matcher(str2);
                                            int m8226a = matcher2.find() ? XY1.m8226a((String) Assertions.checkNotNull(matcher2.group(1))) : -1;
                                            if (m8226a != -1) {
                                                i14 = m8226a;
                                            }
                                        } catch (RuntimeException unused2) {
                                        }
                                        readUtfCharsetFromBom = charset2;
                                        i11 = 1;
                                    }
                                    charset = readUtfCharsetFromBom;
                                    String replace = WY1.f17013a.matcher(str).replaceAll("").replace("\\N", IOUtils.LINE_SEPARATOR_UNIX).replace("\\n", IOUtils.LINE_SEPARATOR_UNIX).replace("\\h", " ");
                                    float f4 = uy1.f15565e;
                                    float f5 = uy1.f15566f;
                                    SpannableString spannableString = new SpannableString(replace);
                                    Cue.Builder text = new Cue.Builder().setText(spannableString);
                                    if (xy1 != null) {
                                        boolean z2 = xy1.f17730g;
                                        Integer num = xy1.f17727d;
                                        Integer num2 = xy1.f17726c;
                                        if (num2 != null) {
                                            ty1 = ty12;
                                            f = f4;
                                            f2 = f5;
                                            i6 = 0;
                                            i7 = 33;
                                            spannableString.setSpan(new ForegroundColorSpan(num2.intValue()), 0, spannableString.length(), 33);
                                        } else {
                                            ty1 = ty12;
                                            f = f4;
                                            f2 = f5;
                                            i6 = 0;
                                            i7 = 33;
                                        }
                                        if (xy1.f17733j == 3 && num != null) {
                                            spannableString.setSpan(new BackgroundColorSpan(num.intValue()), i6, spannableString.length(), i7);
                                        }
                                        float f6 = xy1.f17728e;
                                        if (f6 != -3.4028235E38f && f2 != -3.4028235E38f) {
                                            text.setTextSize(f6 / f2, 1);
                                        }
                                        boolean z3 = xy1.f17729f;
                                        if (z3 && z2) {
                                            i8 = 0;
                                            i9 = 33;
                                            spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
                                        } else {
                                            i8 = 0;
                                            i9 = 33;
                                            if (z3) {
                                                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                            } else if (z2) {
                                                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                            }
                                        }
                                        if (xy1.f17731h) {
                                            spannableString.setSpan(new UnderlineSpan(), i8, spannableString.length(), i9);
                                        }
                                        if (xy1.f17732i) {
                                            spannableString.setSpan(new StrikethroughSpan(), i8, spannableString.length(), i9);
                                        }
                                    } else {
                                        ty1 = ty12;
                                        f = f4;
                                        f2 = f5;
                                    }
                                    int i15 = i14;
                                    int i16 = i15 != -1 ? i15 : xy1 != null ? xy1.f17725b : -1;
                                    switch (i16) {
                                        case 0:
                                        default:
                                            GD0.m2535q(i16, "Unknown alignment: ", "SsaParser");
                                        case -1:
                                            alignment = null;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            alignment = Layout.Alignment.ALIGN_NORMAL;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            alignment = Layout.Alignment.ALIGN_CENTER;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                            break;
                                    }
                                    Cue.Builder textAlignment = text.setTextAlignment(alignment);
                                    int i17 = Integer.MIN_VALUE;
                                    switch (i16) {
                                        case 0:
                                        default:
                                            GD0.m2535q(i16, "Unknown alignment: ", "SsaParser");
                                        case -1:
                                            i3 = Integer.MIN_VALUE;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            i3 = 0;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            i3 = 1;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            i3 = 2;
                                            break;
                                    }
                                    Cue.Builder positionAnchor = textAlignment.setPositionAnchor(i3);
                                    switch (i16) {
                                        case -1:
                                            break;
                                        case 0:
                                        default:
                                            GD0.m2535q(i16, "Unknown alignment: ", "SsaParser");
                                            break;
                                        case 1:
                                        case 2:
                                        case 3:
                                            i17 = 2;
                                            break;
                                        case 4:
                                        case 5:
                                        case 6:
                                            i17 = 1;
                                            break;
                                        case 7:
                                        case 8:
                                        case 9:
                                            i17 = 0;
                                            break;
                                    }
                                    positionAnchor.setLineAnchor(i17);
                                    PointF pointF2 = pointF;
                                    if (pointF2 == null || f2 == -3.4028235E38f || f == -3.4028235E38f) {
                                        int positionAnchor2 = text.getPositionAnchor();
                                        float f7 = 0.5f;
                                        if (positionAnchor2 != 0) {
                                            i5 = 1;
                                            if (positionAnchor2 != 1) {
                                                i4 = 2;
                                                f3 = positionAnchor2 != 2 ? -3.4028235E38f : 0.95f;
                                            } else {
                                                i4 = 2;
                                                f3 = 0.5f;
                                            }
                                        } else {
                                            i4 = 2;
                                            i5 = 1;
                                            f3 = 0.05f;
                                        }
                                        text.setPosition(f3);
                                        int lineAnchor = text.getLineAnchor();
                                        if (lineAnchor == 0) {
                                            f7 = 0.05f;
                                        } else if (lineAnchor != i5) {
                                            f7 = lineAnchor != i4 ? -3.4028235E38f : 0.95f;
                                        }
                                        text.setLine(f7, 0);
                                    } else {
                                        text.setPosition(pointF2.x / f);
                                        text.setLine(pointF2.y / f2, 0);
                                    }
                                    Cue build = text.build();
                                    int m7353a = m7353a(m7354c2, arrayList2, arrayList);
                                    for (int m7353a2 = m7353a(m7354c, arrayList2, arrayList); m7353a2 < m7353a; m7353a2++) {
                                        ((List) arrayList.get(m7353a2)).add(build);
                                    }
                                }
                                uy1 = this;
                                j2 = j;
                                parsableByteArray2 = parsableByteArray;
                                readUtfCharsetFromBom = charset;
                                ty12 = ty1;
                            }
                        }
                    }
                }
                charset = readUtfCharsetFromBom;
                j = j2;
                ty1 = ty12;
                parsableByteArray = parsableByteArray2;
                uy1 = this;
                j2 = j;
                parsableByteArray2 = parsableByteArray;
                readUtfCharsetFromBom = charset;
                ty12 = ty1;
            }
        }
    }
}

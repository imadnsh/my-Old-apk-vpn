package p000;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.media3.common.C1848C;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: d22, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10554d22 implements X22 {

    /* renamed from: d */
    public static final Pattern f42989d = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* renamed from: e */
    public static final Pattern f42990e = Pattern.compile("\\{\\\\.*?\\}");

    /* renamed from: a */
    public final StringBuilder f42991a = new StringBuilder();

    /* renamed from: b */
    public final ArrayList f42992b = new ArrayList();

    /* renamed from: c */
    public final ParsableByteArray f42993c = new ParsableByteArray();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: a */
    public static Cue m28654a(Spanned spanned, String str) {
        char c;
        char c2;
        float f;
        Cue.Builder text = new Cue.Builder().setText(spanned);
        if (str == null) {
            return text.build();
        }
        switch (str.hashCode()) {
            case -685620710:
                if (str.equals("{\\an1}")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -685620679:
                if (str.equals("{\\an2}")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -685620648:
                if (str.equals("{\\an3}")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -685620617:
                if (str.equals("{\\an4}")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -685620586:
                if (str.equals("{\\an5}")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case -685620555:
                if (str.equals("{\\an6}")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -685620524:
                if (str.equals("{\\an7}")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -685620493:
                if (str.equals("{\\an8}")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case -685620462:
                if (str.equals("{\\an9}")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0 || c == 1 || c == 2) {
            text.setPositionAnchor(0);
        } else if (c == 3 || c == 4 || c == 5) {
            text.setPositionAnchor(2);
        } else {
            text.setPositionAnchor(1);
        }
        switch (str.hashCode()) {
            case -685620710:
                if (str.equals("{\\an1}")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case -685620679:
                if (str.equals("{\\an2}")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case -685620648:
                if (str.equals("{\\an3}")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case -685620617:
                if (str.equals("{\\an4}")) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            case -685620586:
                if (str.equals("{\\an5}")) {
                    c2 = 7;
                    break;
                }
                c2 = 65535;
                break;
            case -685620555:
                if (str.equals("{\\an6}")) {
                    c2 = '\b';
                    break;
                }
                c2 = 65535;
                break;
            case -685620524:
                if (str.equals("{\\an7}")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case -685620493:
                if (str.equals("{\\an8}")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case -685620462:
                if (str.equals("{\\an9}")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (c2 == 0 || c2 == 1 || c2 == 2) {
            text.setLineAnchor(2);
        } else if (c2 == 3 || c2 == 4 || c2 == 5) {
            text.setLineAnchor(0);
        } else {
            text.setLineAnchor(1);
        }
        int positionAnchor = text.getPositionAnchor();
        float f2 = 0.08f;
        if (positionAnchor == 0) {
            f = 0.08f;
        } else if (positionAnchor == 1) {
            f = 0.5f;
        } else {
            if (positionAnchor != 2) {
                throw new IllegalArgumentException();
            }
            f = 0.92f;
        }
        Cue.Builder position = text.setPosition(f);
        int lineAnchor = text.getLineAnchor();
        if (lineAnchor != 0) {
            if (lineAnchor == 1) {
                f2 = 0.5f;
            } else {
                if (lineAnchor != 2) {
                    throw new IllegalArgumentException();
                }
                f2 = 0.92f;
            }
        }
        return position.setLine(f2, 0).build();
    }

    /* renamed from: b */
    public static long m28655b(Matcher matcher, int i) {
        String group = matcher.group(i + 1);
        long parseLong = (Long.parseLong((String) Assertions.checkNotNull(matcher.group(i + 3))) * 1000) + (Long.parseLong((String) Assertions.checkNotNull(matcher.group(i + 2))) * 60000) + (group != null ? Long.parseLong(group) * 3600000 : 0L);
        String group2 = matcher.group(i + 4);
        if (group2 != null) {
            parseLong += Long.parseLong(group2);
        }
        return parseLong * 1000;
    }

    @Override // p000.X22
    /* renamed from: I */
    public final int mo66I() {
        return 1;
    }

    @Override // p000.X22
    /* renamed from: r */
    public final void mo67r(byte[] bArr, int i, int i2, W22 w22, Consumer consumer) {
        String readLine;
        String str;
        C10554d22 c10554d22 = this;
        long j = w22.f16680b;
        ParsableByteArray parsableByteArray = c10554d22.f42993c;
        parsableByteArray.reset(bArr, i + i2);
        parsableByteArray.setPosition(i);
        Charset readUtfCharsetFromBom = parsableByteArray.readUtfCharsetFromBom();
        if (readUtfCharsetFromBom == null) {
            readUtfCharsetFromBom = AbstractC6661gw.f45932c;
        }
        long j2 = C1848C.TIME_UNSET;
        ArrayList arrayList = (j == C1848C.TIME_UNSET || !w22.f16679a) ? null : new ArrayList();
        while (true) {
            String readLine2 = parsableByteArray.readLine(readUtfCharsetFromBom);
            if (readLine2 == null) {
                break;
            }
            if (readLine2.length() != 0) {
                try {
                    Integer.parseInt(readLine2);
                    readLine = parsableByteArray.readLine(readUtfCharsetFromBom);
                } catch (NumberFormatException unused) {
                    Log.m10132w("SubripParser", "Skipping invalid index: ".concat(readLine2));
                }
                if (readLine == null) {
                    Log.m10132w("SubripParser", "Unexpected end");
                    break;
                }
                Matcher matcher = f42989d.matcher(readLine);
                if (matcher.matches()) {
                    long m28655b = m28655b(matcher, 1);
                    long m28655b2 = m28655b(matcher, 6);
                    StringBuilder sb = c10554d22.f42991a;
                    sb.setLength(0);
                    long j3 = j2;
                    ArrayList arrayList2 = c10554d22.f42992b;
                    arrayList2.clear();
                    for (String readLine3 = parsableByteArray.readLine(readUtfCharsetFromBom); !TextUtils.isEmpty(readLine3); readLine3 = parsableByteArray.readLine(readUtfCharsetFromBom)) {
                        if (sb.length() > 0) {
                            sb.append("<br>");
                        }
                        String trim = readLine3.trim();
                        StringBuilder sb2 = new StringBuilder(trim);
                        Matcher matcher2 = f42990e.matcher(trim);
                        int i3 = 0;
                        while (matcher2.find()) {
                            String group = matcher2.group();
                            arrayList2.add(group);
                            int start = matcher2.start() - i3;
                            int length = group.length();
                            sb2.replace(start, start + length, "");
                            i3 += length;
                            j = j;
                        }
                        sb.append(sb2.toString());
                    }
                    long j4 = j;
                    Spanned fromHtml = Html.fromHtml(sb.toString());
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList2.size()) {
                            str = null;
                            break;
                        }
                        str = (String) arrayList2.get(i4);
                        if (str.matches("\\{\\\\an[1-9]\\}")) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    if (j4 == j3 || m28655b >= j4) {
                        consumer.accept(new C1346UH(AbstractC12315ns0.m32846u(m28654a(fromHtml, str)), m28655b, m28655b2 - m28655b));
                    } else if (arrayList != null) {
                        arrayList.add(new C1346UH(AbstractC12315ns0.m32846u(m28654a(fromHtml, str)), m28655b, m28655b2 - m28655b));
                    }
                    c10554d22 = this;
                    j2 = j3;
                    j = j4;
                } else {
                    Log.m10132w("SubripParser", "Skipping invalid timing: ".concat(readLine));
                    c10554d22 = this;
                }
            }
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                consumer.accept((C1346UH) it.next());
            }
        }
    }
}

package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.common.util.XmlPullParserUtil;
import androidx.media3.extractor.text.SubtitleDecoderException;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* renamed from: ff2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10974ff2 implements X22 {

    /* renamed from: b */
    public static final Pattern f45099b = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* renamed from: c */
    public static final Pattern f45100c = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* renamed from: d */
    public static final Pattern f45101d = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* renamed from: e */
    public static final Pattern f45102e = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* renamed from: f */
    public static final Pattern f45103f = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* renamed from: g */
    public static final Pattern f45104g = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* renamed from: h */
    public static final Pattern f45105h = Pattern.compile("^(\\d+) (\\d+)$");

    /* renamed from: i */
    public static final C13217tN1 f45106i = new C13217tN1(30.0f, 1, 1);

    /* renamed from: a */
    public final XmlPullParserFactory f45107a;

    public C10974ff2() {
        try {
            XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
            this.f45107a = newInstance;
            newInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* renamed from: a */
    public static C11300hf2 m29505a(C11300hf2 c11300hf2) {
        return c11300hf2 == null ? new C11300hf2() : c11300hf2;
    }

    /* renamed from: b */
    public static boolean m29506b(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    /* renamed from: c */
    public static int m29507c(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return 15;
        }
        Matcher matcher = f45105h.matcher(attributeValue);
        if (!matcher.matches()) {
            Log.m10132w("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
        boolean z = true;
        try {
            int parseInt = Integer.parseInt((String) Assertions.checkNotNull(matcher.group(1)));
            int parseInt2 = Integer.parseInt((String) Assertions.checkNotNull(matcher.group(2)));
            if (parseInt == 0 || parseInt2 == 0) {
                z = false;
            }
            Assertions.checkArgument(z, "Invalid cell resolution " + parseInt + " " + parseInt2);
            return parseInt2;
        } catch (NumberFormatException unused) {
            Log.m10132w("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
    }

    /* renamed from: d */
    public static void m29508d(String str, C11300hf2 c11300hf2) {
        Matcher matcher;
        String str2;
        String[] split = Util.split(str, "\\s+");
        int length = split.length;
        Pattern pattern = f45101d;
        if (length == 1) {
            matcher = pattern.matcher(str);
        } else {
            if (split.length != 2) {
                throw new SubtitleDecoderException(AbstractC0804Lz.m4590g(split.length, ".", new StringBuilder("Invalid number of entries for fontSize: ")));
            }
            matcher = pattern.matcher(split[1]);
            Log.m10132w("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new SubtitleDecoderException(AbstractC8323vk.m35203n("Invalid expression for fontSize: '", str, "'."));
        }
        str2 = (String) Assertions.checkNotNull(matcher.group(3));
        str2.getClass();
        switch (str2) {
            case "%":
                c11300hf2.f46440j = 3;
                break;
            case "em":
                c11300hf2.f46440j = 2;
                break;
            case "px":
                c11300hf2.f46440j = 1;
                break;
            default:
                throw new SubtitleDecoderException(AbstractC8323vk.m35203n("Invalid unit for fontSize: '", str2, "'."));
        }
        c11300hf2.f46441k = Float.parseFloat((String) Assertions.checkNotNull(matcher.group(1)));
    }

    /* renamed from: e */
    public static C13217tN1 m29509e(XmlPullParser xmlPullParser) {
        float f;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int parseInt = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            Assertions.checkArgument(Util.split(attributeValue2, " ").length == 2, "frameRateMultiplier doesn't have 2 parts");
            f = Integer.parseInt(r2[0]) / Integer.parseInt(r2[1]);
        } else {
            f = 1.0f;
        }
        C13217tN1 c13217tN1 = f45106i;
        int i = c13217tN1.f57680b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i = Integer.parseInt(attributeValue3);
        }
        int i2 = c13217tN1.f57681c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i2 = Integer.parseInt(attributeValue4);
        }
        return new C13217tN1(parseInt * f, i, i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01d5, code lost:
    
        if (r3.equals("tb") == false) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a6  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m29510g(org.xmlpull.v1.XmlPullParser r18, java.util.HashMap r19, int r20, p000.C8189ti r21, java.util.HashMap r22, java.util.HashMap r23) {
        /*
            Method dump skipped, instructions count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10974ff2.m29510g(org.xmlpull.v1.XmlPullParser, java.util.HashMap, int, ti, java.util.HashMap, java.util.HashMap):void");
    }

    /* renamed from: h */
    public static C10811ef2 m29511h(XmlPullParser xmlPullParser, C10811ef2 c10811ef2, HashMap hashMap, C13217tN1 c13217tN1) {
        long j;
        String attributeValue;
        int attributeCount = xmlPullParser.getAttributeCount();
        String[] strArr = null;
        C11300hf2 m29512i = m29512i(xmlPullParser, null);
        String str = null;
        String str2 = "";
        long j2 = C1848C.TIME_UNSET;
        long j3 = C1848C.TIME_UNSET;
        long j4 = C1848C.TIME_UNSET;
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            attributeValue = xmlPullParser.getAttributeValue(i);
            attributeName.getClass();
            switch (attributeName) {
                case "region":
                    if (hashMap.containsKey(attributeValue)) {
                        str2 = attributeValue;
                        break;
                    } else {
                        break;
                    }
                case "dur":
                    j4 = m29513j(attributeValue, c13217tN1);
                    break;
                case "end":
                    j3 = m29513j(attributeValue, c13217tN1);
                    break;
                case "begin":
                    j2 = m29513j(attributeValue, c13217tN1);
                    break;
                case "style":
                    String trim = attributeValue.trim();
                    String[] split = trim.isEmpty() ? new String[0] : Util.split(trim, "\\s+");
                    if (split.length > 0) {
                        strArr = split;
                    }
                    break;
                case "backgroundImage":
                    if (attributeValue.startsWith("#")) {
                        str = attributeValue.substring(1);
                        break;
                    }
            }
        }
        if (c10811ef2 != null) {
            long j5 = c10811ef2.f44287d;
            if (j5 != C1848C.TIME_UNSET) {
                if (j2 != C1848C.TIME_UNSET) {
                    j2 += j5;
                }
                if (j3 != C1848C.TIME_UNSET) {
                    j3 += j5;
                }
            }
        }
        if (j3 == C1848C.TIME_UNSET) {
            if (j4 != C1848C.TIME_UNSET) {
                j3 = j2 + j4;
            } else if (c10811ef2 != null) {
                long j6 = c10811ef2.f44288e;
                if (j6 != C1848C.TIME_UNSET) {
                    j = j6;
                    return new C10811ef2(xmlPullParser.getName(), null, j2, j, m29512i, strArr, str2, str, c10811ef2);
                }
            }
        }
        j = j3;
        return new C10811ef2(xmlPullParser.getName(), null, j2, j, m29512i, strArr, str2, str, c10811ef2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x024d  */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p000.C11300hf2 m29512i(org.xmlpull.v1.XmlPullParser r19, p000.C11300hf2 r20) {
        /*
            Method dump skipped, instructions count: 1524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10974ff2.m29512i(org.xmlpull.v1.XmlPullParser, hf2):hf2");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00bc, code lost:
    
        if (r13.equals("ms") == false) goto L21;
     */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long m29513j(java.lang.String r13, p000.C13217tN1 r14) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10974ff2.m29513j(java.lang.String, tN1):long");
    }

    /* renamed from: k */
    public static C8189ti m29514k(XmlPullParser xmlPullParser) {
        String attributeValue = XmlPullParserUtil.getAttributeValue(xmlPullParser, "extent");
        if (attributeValue == null) {
            return null;
        }
        Matcher matcher = f45104g.matcher(attributeValue);
        if (!matcher.matches()) {
            Log.m10132w("TtmlParser", "Ignoring non-pixel tts extent: ".concat(attributeValue));
            return null;
        }
        try {
            return new C8189ti(Integer.parseInt((String) Assertions.checkNotNull(matcher.group(1))), Integer.parseInt((String) Assertions.checkNotNull(matcher.group(2))));
        } catch (NumberFormatException unused) {
            Log.m10132w("TtmlParser", "Ignoring malformed tts extent: ".concat(attributeValue));
            return null;
        }
    }

    @Override // p000.X22
    /* renamed from: I */
    public final int mo66I() {
        return 1;
    }

    @Override // p000.X22
    /* renamed from: f */
    public final O22 mo8105f(int i, byte[] bArr, int i2) {
        try {
            XmlPullParser newPullParser = this.f45107a.newPullParser();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            hashMap2.put("", new C11137gf2("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            C8189ti c8189ti = null;
            newPullParser.setInput(new ByteArrayInputStream(bArr, i, i2), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            C13217tN1 c13217tN1 = f45106i;
            int i3 = 0;
            int i4 = 15;
            C11463if2 c11463if2 = null;
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.getEventType()) {
                C10811ef2 c10811ef2 = (C10811ef2) arrayDeque.peek();
                if (i3 == 0) {
                    String name = newPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            c13217tN1 = m29509e(newPullParser);
                            i4 = m29507c(newPullParser);
                            c8189ti = m29514k(newPullParser);
                        }
                        C13217tN1 c13217tN12 = c13217tN1;
                        C8189ti c8189ti2 = c8189ti;
                        int i5 = i4;
                        if (m29506b(name)) {
                            if ("head".equals(name)) {
                                m29510g(newPullParser, hashMap, i5, c8189ti2, hashMap2, hashMap3);
                            } else {
                                try {
                                    C10811ef2 m29511h = m29511h(newPullParser, c10811ef2, hashMap2, c13217tN12);
                                    arrayDeque.push(m29511h);
                                    if (c10811ef2 != null) {
                                        if (c10811ef2.f44296m == null) {
                                            c10811ef2.f44296m = new ArrayList();
                                        }
                                        c10811ef2.f44296m.add(m29511h);
                                    }
                                } catch (SubtitleDecoderException e) {
                                    Log.m10133w("TtmlParser", "Suppressing parser error", e);
                                }
                            }
                            i4 = i5;
                            c8189ti = c8189ti2;
                            c13217tN1 = c13217tN12;
                        } else {
                            Log.m10130i("TtmlParser", "Ignoring unsupported tag: " + newPullParser.getName());
                        }
                        i3++;
                        i4 = i5;
                        c8189ti = c8189ti2;
                        c13217tN1 = c13217tN12;
                    } else if (eventType == 4) {
                        C10811ef2 c10811ef22 = (C10811ef2) Assertions.checkNotNull(c10811ef2);
                        C10811ef2 m29166a = C10811ef2.m29166a(newPullParser.getText());
                        if (c10811ef22.f44296m == null) {
                            c10811ef22.f44296m = new ArrayList();
                        }
                        c10811ef22.f44296m.add(m29166a);
                    } else if (eventType == 3) {
                        if (newPullParser.getName().equals("tt")) {
                            c11463if2 = new C11463if2((C10811ef2) Assertions.checkNotNull((C10811ef2) arrayDeque.peek()), hashMap, hashMap2, hashMap3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i3++;
                } else if (eventType == 3) {
                    i3--;
                }
                newPullParser.next();
            }
            return (O22) Assertions.checkNotNull(c11463if2);
        } catch (IOException e2) {
            throw new IllegalStateException("Unexpected error when reading input.", e2);
        } catch (XmlPullParserException e3) {
            throw new IllegalStateException("Unable to decode source", e3);
        }
    }

    @Override // p000.X22
    /* renamed from: r */
    public final void mo67r(byte[] bArr, int i, int i2, W22 w22, Consumer consumer) {
        AbstractC1609YI.m8505N(mo8105f(i, bArr, i2), w22, consumer);
    }
}

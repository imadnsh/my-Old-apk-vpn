package p000;

import android.graphics.Rect;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AU0 {

    /* renamed from: a */
    public static final C9568Qz0 f230a = C9568Qz0.m6130w("w", "h", "ip", "op", "fr", "v", "layers", ViewConfigurationMapper.ASSETS, "fonts", "chars", "markers");

    /* renamed from: b */
    public static final C9568Qz0 f231b = C9568Qz0.m6130w("id", "layers", "w", "h", "p", "u");

    /* renamed from: c */
    public static final C9568Qz0 f232c = C9568Qz0.m6130w("list");

    /* renamed from: d */
    public static final C9568Qz0 f233d = C9568Qz0.m6130w("cm", "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0045. Please report as an issue. */
    /* renamed from: a */
    public static C13393uU0 m182a(FC0 fc0) {
        C13393uU0 c13393uU0;
        float f;
        C13393uU0 c13393uU02;
        C13393uU0 c13393uU03;
        int i;
        float f2;
        C13393uU0 c13393uU04;
        float f3;
        float f4;
        int i2;
        float m31761c = AbstractC11644jl2.m31761c();
        ST0 st0 = new ST0((Object) null);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        WX1 wx1 = new WX1(0);
        C13393uU0 c13393uU05 = new C13393uU0();
        fc0.beginObject();
        int i3 = 0;
        int i4 = 0;
        float f5 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float f6 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float f7 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        while (fc0.hasNext()) {
            switch (fc0.mo2243i(f230a)) {
                case 0:
                    c13393uU0 = c13393uU05;
                    i3 = (int) fc0.nextDouble();
                    c13393uU05 = c13393uU0;
                    break;
                case 1:
                    c13393uU0 = c13393uU05;
                    i4 = (int) fc0.nextDouble();
                    c13393uU05 = c13393uU0;
                    break;
                case 2:
                    c13393uU0 = c13393uU05;
                    f6 = (float) fc0.nextDouble();
                    c13393uU05 = c13393uU0;
                    break;
                case 3:
                    f = m31761c;
                    c13393uU02 = c13393uU05;
                    f5 = ((float) fc0.nextDouble()) - 0.01f;
                    c13393uU05 = c13393uU02;
                    m31761c = f;
                    break;
                case 4:
                    f = m31761c;
                    c13393uU02 = c13393uU05;
                    f7 = (float) fc0.nextDouble();
                    c13393uU05 = c13393uU02;
                    m31761c = f;
                    break;
                case 5:
                    f = m31761c;
                    c13393uU03 = c13393uU05;
                    i = i4;
                    f2 = f6;
                    String[] split = fc0.nextString().split("\\.");
                    int parseInt = Integer.parseInt(split[0]);
                    int parseInt2 = Integer.parseInt(split[1]);
                    int parseInt3 = Integer.parseInt(split[2]);
                    if (parseInt < 4 || (parseInt <= 4 && (parseInt2 < 4 || (parseInt2 <= 4 && parseInt3 < 0)))) {
                        c13393uU03.m34907a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    c13393uU05 = c13393uU03;
                    i4 = i;
                    f6 = f2;
                    m31761c = f;
                    break;
                case 6:
                    f = m31761c;
                    C13393uU0 c13393uU06 = c13393uU05;
                    i = i4;
                    f2 = f6;
                    fc0.beginArray();
                    int i5 = 0;
                    while (fc0.hasNext()) {
                        C13393uU0 c13393uU07 = c13393uU06;
                        KI0 m4330a = LI0.m4330a(fc0, c13393uU07);
                        if (m4330a.f7823e == 3) {
                            i5++;
                        }
                        arrayList.add(m4330a);
                        st0.m6723e(m4330a.f7822d, m4330a);
                        if (i5 > 4) {
                            AS0.m177b("You have " + i5 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
                        }
                        c13393uU06 = c13393uU07;
                    }
                    c13393uU03 = c13393uU06;
                    fc0.endArray();
                    c13393uU05 = c13393uU03;
                    i4 = i;
                    f6 = f2;
                    m31761c = f;
                    break;
                case 7:
                    f = m31761c;
                    i = i4;
                    f2 = f6;
                    fc0.beginArray();
                    while (fc0.hasNext()) {
                        ArrayList arrayList3 = new ArrayList();
                        ST0 st02 = new ST0((Object) null);
                        fc0.beginObject();
                        String str = null;
                        String str2 = null;
                        String str3 = null;
                        int i6 = 0;
                        int i7 = 0;
                        while (fc0.hasNext()) {
                            int mo2243i = fc0.mo2243i(f231b);
                            if (mo2243i != 0) {
                                if (mo2243i == 1) {
                                    fc0.beginArray();
                                    while (fc0.hasNext()) {
                                        KI0 m4330a2 = LI0.m4330a(fc0, c13393uU05);
                                        st02.m6723e(m4330a2.f7822d, m4330a2);
                                        arrayList3.add(m4330a2);
                                        c13393uU05 = c13393uU05;
                                    }
                                    c13393uU04 = c13393uU05;
                                    fc0.endArray();
                                } else if (mo2243i == 2) {
                                    i6 = fc0.nextInt();
                                } else if (mo2243i == 3) {
                                    i7 = fc0.nextInt();
                                } else if (mo2243i == 4) {
                                    str2 = fc0.nextString();
                                } else if (mo2243i != 5) {
                                    fc0.mo2244p();
                                    fc0.skipValue();
                                    c13393uU04 = c13393uU05;
                                } else {
                                    str3 = fc0.nextString();
                                }
                                c13393uU05 = c13393uU04;
                            } else {
                                str = fc0.nextString();
                            }
                        }
                        C13393uU0 c13393uU08 = c13393uU05;
                        fc0.endObject();
                        if (str2 != null) {
                            hashMap2.put(str, new LU0(i6, str, i7, str2, str3));
                        } else {
                            hashMap.put(str, arrayList3);
                        }
                        c13393uU05 = c13393uU08;
                    }
                    fc0.endArray();
                    c13393uU03 = c13393uU05;
                    c13393uU05 = c13393uU03;
                    i4 = i;
                    f6 = f2;
                    m31761c = f;
                    break;
                case 8:
                    f = m31761c;
                    i = i4;
                    float f8 = f6;
                    fc0.beginObject();
                    while (fc0.hasNext()) {
                        if (fc0.mo2243i(f232c) != 0) {
                            fc0.mo2244p();
                            fc0.skipValue();
                        } else {
                            fc0.beginArray();
                            while (fc0.hasNext()) {
                                C9568Qz0 c9568Qz0 = AbstractC9519Qb0.f12545a;
                                fc0.beginObject();
                                String str4 = null;
                                String str5 = null;
                                String str6 = null;
                                while (fc0.hasNext()) {
                                    int mo2243i2 = fc0.mo2243i(AbstractC9519Qb0.f12545a);
                                    if (mo2243i2 != 0) {
                                        float f9 = f8;
                                        if (mo2243i2 == 1) {
                                            str5 = fc0.nextString();
                                        } else if (mo2243i2 == 2) {
                                            str6 = fc0.nextString();
                                        } else if (mo2243i2 != 3) {
                                            fc0.mo2244p();
                                            fc0.skipValue();
                                        } else {
                                            fc0.nextDouble();
                                        }
                                        f8 = f9;
                                    } else {
                                        str4 = fc0.nextString();
                                    }
                                }
                                fc0.endObject();
                                hashMap3.put(str5, new C8709Bb0(str4, str5, str6));
                                f8 = f8;
                            }
                            fc0.endArray();
                        }
                    }
                    f2 = f8;
                    fc0.endObject();
                    c13393uU03 = c13393uU05;
                    c13393uU05 = c13393uU03;
                    i4 = i;
                    f6 = f2;
                    m31761c = f;
                    break;
                case 9:
                    f = m31761c;
                    i = i4;
                    f3 = f6;
                    fc0.beginArray();
                    while (fc0.hasNext()) {
                        C9568Qz0 c9568Qz02 = AbstractC8871Eb0.f3515a;
                        ArrayList arrayList4 = new ArrayList();
                        fc0.beginObject();
                        double d = 0.0d;
                        char c = 0;
                        String str7 = null;
                        String str8 = null;
                        while (fc0.hasNext()) {
                            int mo2243i3 = fc0.mo2243i(AbstractC8871Eb0.f3515a);
                            if (mo2243i3 == 0) {
                                c = fc0.nextString().charAt(0);
                            } else if (mo2243i3 == 1) {
                                fc0.nextDouble();
                            } else if (mo2243i3 == 2) {
                                d = fc0.nextDouble();
                            } else if (mo2243i3 == 3) {
                                str7 = fc0.nextString();
                            } else if (mo2243i3 == 4) {
                                str8 = fc0.nextString();
                            } else if (mo2243i3 != 5) {
                                fc0.mo2244p();
                                fc0.skipValue();
                            } else {
                                fc0.beginObject();
                                while (fc0.hasNext()) {
                                    if (fc0.mo2243i(AbstractC8871Eb0.f3516b) != 0) {
                                        fc0.mo2244p();
                                        fc0.skipValue();
                                    } else {
                                        fc0.beginArray();
                                        while (fc0.hasNext()) {
                                            arrayList4.add((MS1) AbstractC1672ZE.m8864a(fc0, c13393uU05));
                                        }
                                        fc0.endArray();
                                    }
                                }
                                fc0.endObject();
                            }
                        }
                        fc0.endObject();
                        C8817Db0 c8817Db0 = new C8817Db0(arrayList4, c, d, str7, str8);
                        wx1.m7963d(c8817Db0.hashCode(), c8817Db0);
                    }
                    fc0.endArray();
                    f2 = f3;
                    c13393uU03 = c13393uU05;
                    c13393uU05 = c13393uU03;
                    i4 = i;
                    f6 = f2;
                    m31761c = f;
                    break;
                case 10:
                    fc0.beginArray();
                    while (fc0.hasNext()) {
                        fc0.beginObject();
                        String str9 = null;
                        float f10 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        float f11 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        while (fc0.hasNext()) {
                            int mo2243i4 = fc0.mo2243i(f233d);
                            if (mo2243i4 != 0) {
                                f4 = m31761c;
                                if (mo2243i4 == 1) {
                                    i2 = i4;
                                    f6 = f6;
                                    f10 = (float) fc0.nextDouble();
                                } else if (mo2243i4 != 2) {
                                    fc0.mo2244p();
                                    fc0.skipValue();
                                } else {
                                    i2 = i4;
                                    f6 = f6;
                                    f11 = (float) fc0.nextDouble();
                                }
                                i4 = i2;
                            } else {
                                f4 = m31761c;
                                str9 = fc0.nextString();
                            }
                            m31761c = f4;
                        }
                        fc0.endObject();
                        arrayList2.add(new C11275hW0(str9, f10, f11));
                        f6 = f6;
                        i4 = i4;
                        m31761c = m31761c;
                    }
                    f = m31761c;
                    i = i4;
                    f3 = f6;
                    fc0.endArray();
                    f2 = f3;
                    c13393uU03 = c13393uU05;
                    c13393uU05 = c13393uU03;
                    i4 = i;
                    f6 = f2;
                    m31761c = f;
                    break;
                default:
                    fc0.mo2244p();
                    fc0.skipValue();
                    f = m31761c;
                    c13393uU03 = c13393uU05;
                    i = i4;
                    f2 = f6;
                    c13393uU05 = c13393uU03;
                    i4 = i;
                    f6 = f2;
                    m31761c = f;
                    break;
            }
        }
        float f12 = m31761c;
        C13393uU0 c13393uU09 = c13393uU05;
        Rect rect = new Rect(0, 0, (int) (i3 * f12), (int) (i4 * f12));
        float m31761c2 = AbstractC11644jl2.m31761c();
        c13393uU09.f58476k = rect;
        c13393uU09.f58477l = f6;
        c13393uU09.f58478m = f5;
        c13393uU09.f58479n = f7;
        c13393uU09.f58475j = arrayList;
        c13393uU09.f58474i = st0;
        c13393uU09.f58468c = hashMap;
        c13393uU09.f58469d = hashMap2;
        c13393uU09.f58470e = m31761c2;
        c13393uU09.f58473h = wx1;
        c13393uU09.f58471f = hashMap3;
        c13393uU09.f58472g = arrayList2;
        return c13393uU09;
    }
}

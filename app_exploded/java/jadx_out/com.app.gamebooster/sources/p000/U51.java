package p000;

import android.content.Context;
import android.graphics.Color;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import androidx.media3.common.C1848C;
import androidx.media3.common.util.Util;
import androidx.media3.common.util.XmlPullParserUtil;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsCxxInterop;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.soloader.OpenSourceMergedSoMapping;
import com.facebook.react.views.view.WindowUtilKt;
import com.facebook.soloader.SoLoader;
import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.LinkedHashSet;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import org.apache.commons.p027io.FilenameUtils;
import org.apache.commons.p027io.IOUtils;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class U51 {

    /* renamed from: a */
    public static final C1058Ps f15179a = new C1058Ps(10);

    /* renamed from: b */
    public static final C1058Ps f15180b = new C1058Ps(11);

    /* renamed from: c */
    public static final ExecutorC8284v9 f15181c = new ExecutorC8284v9(5);

    /* renamed from: d */
    public static final ExecutorC8284v9 f15182d = new ExecutorC8284v9(4);

    /* renamed from: e */
    public static final C7894pV f15183e = new C7894pV("NO_VALUE", 2);

    /* renamed from: f */
    public static final String[] f15184f = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* renamed from: g */
    public static final String[] f15185g = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* renamed from: h */
    public static final String[] f15186h = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* renamed from: i */
    public static C9714Tr0 f15187i;

    /* renamed from: j */
    public static ReactHostImpl f15188j;

    /* renamed from: A */
    public static int m7228A(Context context) {
        Network m7240M;
        ConnectivityManager connectivityManager = (ConnectivityManager) (context != null ? context.getSystemService("connectivity") : null);
        if (connectivityManager != null && (m7240M = m7240M(context)) != null) {
            try {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(m7240M);
                if (networkCapabilities != null) {
                    if (networkCapabilities.hasTransport(3)) {
                        return 2;
                    }
                    if (networkCapabilities.hasTransport(1)) {
                        return 0;
                    }
                    if (networkCapabilities.hasTransport(0)) {
                        return 1;
                    }
                }
            } catch (SecurityException unused) {
            }
        }
        return -1;
    }

    /* renamed from: B */
    public static final int m7229B(C13862xK0 c13862xK0, EnumC8937Fg1 enumC8937Fg1) {
        return (int) (enumC8937Fg1 == EnumC8937Fg1.f4454a ? c13862xK0.f60293o & 4294967295L : c13862xK0.f60293o >> 32);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
    
        if (r6 == (-1)) goto L20;
     */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p000.C8069rw m7230C(java.lang.String r19) {
        /*
            org.xmlpull.v1.XmlPullParserFactory r0 = org.xmlpull.v1.XmlPullParserFactory.newInstance()
            org.xmlpull.v1.XmlPullParser r0 = r0.newPullParser()
            java.io.StringReader r1 = new java.io.StringReader
            r2 = r19
            r1.<init>(r2)
            r0.setInput(r1)
            r0.next()
            java.lang.String r1 = "x:xmpmeta"
            boolean r2 = androidx.media3.common.util.XmlPullParserUtil.isStartTag(r0, r1)
            r3 = 0
            if (r2 == 0) goto Lcf
            js0 r2 = p000.AbstractC12315ns0.f53588b
            gG1 r2 = p000.C11081gG1.f45491e
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6 = r4
        L28:
            r0.next()
            java.lang.String r8 = "rdf:Description"
            boolean r8 = androidx.media3.common.util.XmlPullParserUtil.isStartTag(r0, r8)
            if (r8 == 0) goto L9b
            r2 = 0
            r6 = r2
        L35:
            r7 = 4
            if (r6 >= r7) goto Lc8
            java.lang.String[] r8 = p000.U51.f15184f
            r8 = r8[r6]
            java.lang.String r8 = androidx.media3.common.util.XmlPullParserUtil.getAttributeValue(r0, r8)
            if (r8 == 0) goto L98
            int r6 = java.lang.Integer.parseInt(r8)
            r8 = 1
            if (r6 != r8) goto Lc8
            r6 = r2
        L4a:
            if (r6 >= r7) goto L60
            java.lang.String[] r8 = p000.U51.f15185g
            r8 = r8[r6]
            java.lang.String r8 = androidx.media3.common.util.XmlPullParserUtil.getAttributeValue(r0, r8)
            if (r8 == 0) goto L62
            long r6 = java.lang.Long.parseLong(r8)
            r8 = -1
            int r8 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r8 != 0) goto L65
        L60:
            r6 = r4
            goto L65
        L62:
            int r6 = r6 + 1
            goto L4a
        L65:
            r8 = 2
            if (r2 >= r8) goto L93
            java.lang.String[] r8 = p000.U51.f15186h
            r8 = r8[r2]
            java.lang.String r8 = androidx.media3.common.util.XmlPullParserUtil.getAttributeValue(r0, r8)
            if (r8 == 0) goto L90
            long r11 = java.lang.Long.parseLong(r8)
            b21 r13 = new b21
            r15 = 0
            r17 = 0
            java.lang.String r14 = "image/jpeg"
            r13.<init>(r14, r15, r17)
            r2 = r13
            b21 r9 = new b21
            java.lang.String r10 = "video/mp4"
            r13 = 0
            r9.<init>(r10, r11, r13)
            gG1 r2 = p000.AbstractC12315ns0.m32847v(r2, r9)
            goto Lbc
        L90:
            int r2 = r2 + 1
            goto L65
        L93:
            js0 r2 = p000.AbstractC12315ns0.f53588b
            gG1 r2 = p000.C11081gG1.f45491e
            goto Lbc
        L98:
            int r6 = r6 + 1
            goto L35
        L9b:
            java.lang.String r8 = "Container:Directory"
            boolean r8 = androidx.media3.common.util.XmlPullParserUtil.isStartTag(r0, r8)
            if (r8 == 0) goto Lac
            java.lang.String r2 = "Container"
            java.lang.String r8 = "Item"
            gG1 r2 = m7231D(r0, r2, r8)
            goto Lbc
        Lac:
            java.lang.String r8 = "GContainer:Directory"
            boolean r8 = androidx.media3.common.util.XmlPullParserUtil.isStartTag(r0, r8)
            if (r8 == 0) goto Lbc
            java.lang.String r2 = "GContainer"
            java.lang.String r8 = "GContainerItem"
            gG1 r2 = m7231D(r0, r2, r8)
        Lbc:
            boolean r8 = androidx.media3.common.util.XmlPullParserUtil.isEndTag(r0, r1)
            if (r8 == 0) goto L28
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto Lc9
        Lc8:
            return r3
        Lc9:
            rw r0 = new rw
            r0.<init>(r6, r2)
            return r0
        Lcf:
            java.lang.String r0 = "Couldn't find xmp metadata"
            androidx.media3.common.ParserException r0 = androidx.media3.common.ParserException.createForMalformedContainer(r0, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.U51.m7230C(java.lang.String):rw");
    }

    /* renamed from: D */
    public static C11081gG1 m7231D(XmlPullParser xmlPullParser, String str, String str2) {
        C11500is0 m32841n = AbstractC12315ns0.m32841n();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.isStartTag(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String attributeValue = XmlPullParserUtil.getAttributeValue(xmlPullParser, concat3);
                String attributeValue2 = XmlPullParserUtil.getAttributeValue(xmlPullParser, concat4);
                String attributeValue3 = XmlPullParserUtil.getAttributeValue(xmlPullParser, concat5);
                String attributeValue4 = XmlPullParserUtil.getAttributeValue(xmlPullParser, concat6);
                if (attributeValue == null || attributeValue2 == null) {
                    return C11081gG1.f45491e;
                }
                m32841n.m29208a(new C10226b21(attributeValue, attributeValue3 != null ? Long.parseLong(attributeValue3) : 0L, attributeValue4 != null ? Long.parseLong(attributeValue4) : 0L));
            }
        } while (!XmlPullParserUtil.isEndTag(xmlPullParser, concat2));
        return m32841n.m31341g();
    }

    /* renamed from: E */
    public static PB0 m7232E(C12541pC0 c12541pC0) {
        EnumC12510p12 strictness = c12541pC0.getStrictness();
        if (strictness == EnumC12510p12.f54529b) {
            c12541pC0.setStrictness(EnumC12510p12.f54528a);
        }
        try {
            try {
                return AbstractC8978Ga2.m2687b0(c12541pC0);
            } catch (OutOfMemoryError e) {
                throw new JsonParseException("Failed parsing JSON source: " + c12541pC0 + " to Json", e);
            } catch (StackOverflowError e2) {
                throw new JsonParseException("Failed parsing JSON source: " + c12541pC0 + " to Json", e2);
            }
        } finally {
            c12541pC0.setStrictness(strictness);
        }
    }

    /* renamed from: F */
    public static PB0 m7233F(String str) {
        try {
            C12541pC0 c12541pC0 = new C12541pC0(new StringReader(str));
            PB0 m7232E = m7232E(c12541pC0);
            m7232E.getClass();
            if (!(m7232E instanceof C10418cC0) && c12541pC0.peek() != EnumC13193tC0.f57616j) {
                throw new JsonSyntaxException("Did not consume the entire document.");
            }
            return m7232E;
        } catch (MalformedJsonException e) {
            throw new JsonSyntaxException(e);
        } catch (IOException e2) {
            throw new JsonIOException(e2);
        } catch (NumberFormatException e3) {
            throw new JsonSyntaxException(e3);
        }
    }

    /* renamed from: G */
    public static InterfaceC11202h11 m7234G(InterfaceC11202h11 interfaceC11202h11, C7899pa c7899pa) {
        return interfaceC11202h11.then(new C9549Qp1(c7899pa));
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00da  */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p000.InterfaceC14014yF0 m7235H(p000.C14084yj1 r5, p000.InterfaceC14176zF0 r6, boolean r7) {
        /*
            XD0 r0 = p000.Uv2.m7481P(r6)
            boolean r1 = r6.mo491c()
            java.util.List r6 = r6.mo493j()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = p000.AbstractC8272uz.m35021t0(r6, r3)
            r2.<init>(r3)
            java.util.Iterator r6 = r6.iterator()
        L1d:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L4e
            java.lang.Object r3 = r6.next()
            GF0 r3 = (p000.GF0) r3
            java.lang.String r4 = "<this>"
            p000.AbstractC10379bz0.m10865q(r3, r4)
            zF0 r3 = r3.f4865b
            if (r3 == 0) goto L36
            r2.add(r3)
            goto L1d
        L36:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Star projections in type arguments are not allowed, but had "
            r5.<init>(r6)
            r5.append(r3)
            java.lang.String r5 = r5.toString()
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        L4e:
            boolean r6 = r2.isEmpty()
            r3 = 0
            if (r6 == 0) goto L74
            boolean r6 = p000.AbstractC10379bz0.m10827J(r0)
            if (r6 == 0) goto L5e
            p000.C14084yj1.m36204k(r5, r0)
        L5e:
            LQ1 r6 = p000.OQ1.f10887a
            if (r1 != 0) goto L6d
            LQ1 r6 = p000.OQ1.f10887a
            yF0 r6 = r6.mo4341g(r0)
            if (r6 == 0) goto L6b
            goto L94
        L6b:
            r6 = r3
            goto L94
        L6d:
            LQ1 r6 = p000.OQ1.f10888b
            yF0 r6 = r6.mo4341g(r0)
            goto L94
        L74:
            r5.getClass()
            LQ1 r6 = p000.OQ1.f10887a
            java.lang.String r6 = "clazz"
            p000.AbstractC10379bz0.m10865q(r0, r6)
            if (r1 != 0) goto L87
            yl1 r6 = p000.OQ1.f10889c
            java.lang.Object r6 = r6.mo6137c(r0, r2)
            goto L8d
        L87:
            yl1 r6 = p000.OQ1.f10890d
            java.lang.Object r6 = r6.mo6137c(r0, r2)
        L8d:
            boolean r4 = r6 instanceof p000.C11411iI1
            if (r4 == 0) goto L92
            r6 = r3
        L92:
            yF0 r6 = (p000.InterfaceC14014yF0) r6
        L94:
            if (r6 == 0) goto L97
            return r6
        L97:
            boolean r6 = r2.isEmpty()
            if (r6 == 0) goto Lb5
            yF0 r6 = p000.AbstractC12586pY0.m33264G(r0)
            if (r6 != 0) goto Ld8
            p000.C14084yj1.m36204k(r5, r0)
            boolean r5 = p000.AbstractC10379bz0.m10827J(r0)
            if (r5 == 0) goto Lb3
            hq1 r5 = new hq1
            r5.<init>(r0)
        Lb1:
            r6 = r5
            goto Ld8
        Lb3:
            r6 = r3
            goto Ld8
        Lb5:
            java.util.ArrayList r6 = p000.AbstractC12586pY0.m33265H(r5, r2, r7)
            if (r6 != 0) goto Lbc
            goto Le2
        Lbc:
            PQ1 r7 = new PQ1
            r4 = 0
            r7.<init>(r4, r2)
            yF0 r7 = p000.AbstractC12586pY0.m33298z(r0, r6, r7)
            if (r7 != 0) goto Ld7
            r5.m36207j(r0, r6)
            boolean r5 = p000.AbstractC10379bz0.m10827J(r0)
            if (r5 == 0) goto Lb3
            hq1 r5 = new hq1
            r5.<init>(r0)
            goto Lb1
        Ld7:
            r6 = r7
        Ld8:
            if (r6 == 0) goto Le2
            if (r1 == 0) goto Le1
            yF0 r5 = p000.AbstractC10379bz0.m10824G(r6)
            return r5
        Le1:
            return r6
        Le2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.U51.m7235H(yj1, zF0, boolean):yF0");
    }

    /* renamed from: I */
    public static final Pair m7236I(Object obj, Object obj2) {
        return new Pair(obj, obj2);
    }

    /* renamed from: J */
    public static final long m7237J(long j) {
        IJ0 ij0 = IJ0.f6297a;
        return AbstractC8158tE.m34611a(C7945qE.m33515j(j), C7945qE.m33513h(j), C7945qE.m33514i(j), C7945qE.m33512g(j));
    }

    /* renamed from: K */
    public static final C7576kx m7238K(String str) {
        boolean m1735v0 = E12.m1735v0(str, ".", false);
        if (m1735v0) {
            str = str.substring(1);
            AbstractC10379bz0.m10864p(str, "substring(...)");
        }
        return new C7576kx(new C9576Rc0(E12.m1731r0(AbstractC13814x12.m35622h1(IOUtils.DIR_SEPARATOR_UNIX, str, ""), IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR)), new C9576Rc0(AbstractC13814x12.m35618d1(IOUtils.DIR_SEPARATOR_UNIX, str, str)), m1735v0);
    }

    /* renamed from: L */
    public static String m7239L(int i) {
        return Util.formatInvariant("rgba(%d,%d,%d,%.3f)", Integer.valueOf(Color.red(i)), Integer.valueOf(Color.green(i)), Integer.valueOf(Color.blue(i)), Double.valueOf(Color.alpha(i) / 255.0d));
    }

    /* renamed from: M */
    public static Network m7240M(Context context) {
        Network network = null;
        ConnectivityManager connectivityManager = (ConnectivityManager) (context != null ? context.getSystemService("connectivity") : null);
        if (connectivityManager == null) {
            return null;
        }
        try {
            Network[] allNetworks = connectivityManager.getAllNetworks();
            AbstractC10379bz0.m10862n(allNetworks);
            Network network2 = null;
            Network network3 = null;
            for (Network network4 : allNetworks) {
                try {
                    NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network4);
                    if (networkCapabilities != null && !networkCapabilities.hasTransport(4)) {
                        if (networkCapabilities.hasTransport(3) && network == null) {
                            network = network4;
                        }
                        if (networkCapabilities.hasTransport(1) && network2 == null) {
                            network2 = network4;
                        }
                        if (networkCapabilities.hasTransport(0) && network3 == null) {
                            network3 = network4;
                        }
                    }
                } catch (SecurityException unused) {
                }
            }
            return network == null ? network2 == null ? network3 : network2 : network;
        } catch (SecurityException unused2) {
            return null;
        }
    }

    /* renamed from: N */
    public static final KU1 m7241N(KU1 ku1, KU1 ku12) {
        AbstractC10379bz0.m10865q(ku1, "<this>");
        AbstractC10379bz0.m10865q(ku12, "abbreviatedType");
        return AbstractC12602pe0.m33328C(ku1) ? ku1 : new C7996r(ku1, ku12);
    }

    /* renamed from: a */
    public static final void m7242a(InterfaceC13254te0 interfaceC13254te0, InterfaceC11202h11 interfaceC11202h11, boolean z, AS1 as1, C0729Kr c0729Kr, AbstractC12586pY0 abstractC12586pY0, InterfaceC12947rk1 interfaceC12947rk1, InterfaceC9040He0 interfaceC9040He0, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        AS1 as12;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(650121315);
        if ((i & 6) == 0) {
            i2 = i | (c6548fC.m29353h(interfaceC13254te0) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29349f(interfaceC11202h11) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29351g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            as12 = as1;
            i2 |= c6548fC.m29349f(as12) ? 2048 : 1024;
        } else {
            as12 = as1;
        }
        if ((i & 24576) == 0) {
            i2 |= c6548fC.m29349f(c0729Kr) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= c6548fC.m29349f(abstractC12586pY0) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i) == 0) {
            i2 |= c6548fC.m29349f(null) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= c6548fC.m29349f(interfaceC12947rk1) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= c6548fC.m29349f(null) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= c6548fC.m29353h(interfaceC9040He0) ? C1848C.BUFFER_FLAG_LAST_SAMPLE : 268435456;
        }
        if ((i2 & 306783379) == 306783378 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            c6548fC.m29332T();
            if ((i & 1) != 0 && !c6548fC.m29376y()) {
                c6548fC.m29330R();
            }
            c6548fC.m29368q();
            c6548fC.m29337Y(-239156623);
            Object m29325L = c6548fC.m29325L();
            if (m29325L == C1472WB.f16785a) {
                m29325L = AbstractC8323vk.m35193d(c6548fC);
            }
            InterfaceC13004s31 interfaceC13004s31 = (InterfaceC13004s31) m29325L;
            c6548fC.m29367p(false);
            long j = z ? c0729Kr.f8227a : c0729Kr.f8229c;
            long j2 = z ? c0729Kr.f8228b : c0729Kr.f8230d;
            c6548fC.m29337Y(-239150048);
            c6548fC.m29367p(false);
            InterfaceC11202h11 m4973c = NP1.m4973c(interfaceC11202h11, false, C6734i3.f46790D);
            C8352wB m2174x0 = FB1.m2174x0(956488494, new C0992Or(j2, interfaceC12947rk1, interfaceC9040He0, 0), c6548fC);
            C1602YC c1602yc = G32.f4762a;
            float f = ((C0432GV) c6548fC.m29357j(c1602yc)).f5027a + 0;
            AbstractC9028Gz0.m2873c(new C11021fv1[]{AbstractC0544IE.f6244a.mo1432a(new C8604zz(j2)), c1602yc.mo1432a(new C0432GV(f))}, FB1.m2174x0(1279702876, new E32(m4973c, as12, j, f, interfaceC13004s31, z, interfaceC13254te0, 0, m2174x0), c6548fC), c6548fC, 56);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C1057Pr(interfaceC13254te0, interfaceC11202h11, z, as1, c0729Kr, abstractC12586pY0, interfaceC12947rk1, interfaceC9040He0, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0056  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m7243b(p000.InterfaceC13254te0 r20, p000.C0164CT r21, p000.C8352wB r22, p000.InterfaceC1537XB r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.U51.m7243b(te0, CT, wB, XB, int, int):void");
    }

    /* renamed from: c */
    public static final C12577pT1 m7244c(int i, int i2, EnumC6392cr enumC6392cr) {
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "replay cannot be negative, but was ").toString());
        }
        if (i2 < 0) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i2, "extraBufferCapacity cannot be negative, but was ").toString());
        }
        if (i <= 0 && i2 <= 0 && enumC6392cr != EnumC6392cr.f42842a) {
            throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + enumC6392cr).toString());
        }
        int i3 = i2 + i;
        if (i3 < 0) {
            i3 = Integer.MAX_VALUE;
        }
        return new C12577pT1(i, i3, enumC6392cr);
    }

    /* renamed from: d */
    public static /* synthetic */ C12577pT1 m7245d(int i, int i2, EnumC6392cr enumC6392cr, int i3) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            enumC6392cr = EnumC6392cr.f42842a;
        }
        return m7244c(i, i2, enumC6392cr);
    }

    /* renamed from: e */
    public static final MJ1 m7246e(float f, float f2, float f3, float f4, long j) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (4294967295L & Float.floatToRawIntBits(intBitsToFloat2));
        return new MJ1(f, f2, f3, f4, floatToRawIntBits, floatToRawIntBits, floatToRawIntBits, floatToRawIntBits);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x007c  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m7247f(p000.InterfaceC13254te0 r20, p000.InterfaceC11202h11 r21, boolean r22, p000.AS1 r23, p000.C0729Kr r24, p000.InterfaceC12947rk1 r25, p000.InterfaceC9040He0 r26, p000.InterfaceC1537XB r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.U51.m7247f(te0, h11, boolean, AS1, Kr, rk1, He0, XB, int, int):void");
    }

    /* renamed from: g */
    public static final void m7248g(InterfaceC11202h11 interfaceC11202h11, Function2 function2, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1090521195);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29353h(function2) ? 32 : 16;
        }
        if (c6548fC.m29327O(i2 & 1, (i2 & 19) != 18)) {
            Object m29325L = c6548fC.m29325L();
            if (m29325L == C1472WB.f16785a) {
                m29325L = C6741i9.f46934b;
                c6548fC.m29358j0(m29325L);
            }
            InterfaceC12255nX0 interfaceC12255nX0 = (InterfaceC12255nX0) m29325L;
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, interfaceC11202h11);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            int i3 = (((((i2 << 3) & 112) | (((i2 >> 3) & 14) | 384)) << 6) & 896) | 6;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, interfaceC12255nX0, C1276TB.f14537f);
            C90.m1074Z(c6548fC, m29361l, C1276TB.f14536e);
            C90.m1064P(c6548fC, Integer.valueOf(hashCode), C1276TB.f14538g);
            C90.m1070V(c6548fC, C1276TB.f14539h);
            C90.m1074Z(c6548fC, m34941E, C1276TB.f14535d);
            function2.invoke(c6548fC, Integer.valueOf((i3 >> 6) & 14));
            c6548fC.m29367p(true);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C7452j9(interfaceC11202h11, function2, i, 0);
        }
    }

    /* renamed from: h */
    public static final LR0 m7249h(InterfaceC11974ln0 interfaceC11974ln0, InterfaceC10996fn0 interfaceC10996fn0, InterfaceC11811kn0 interfaceC11811kn0) {
        BS0.f1069a.getClass();
        AbstractC10379bz0.m10865q(interfaceC11974ln0, "platformProvider");
        AbstractC10379bz0.m10865q(interfaceC10996fn0, "fileStore");
        C12245nS0 c12245nS0 = new C12245nS0(interfaceC10996fn0, new C10288bS0(interfaceC11974ln0), new ZR0(interfaceC11974ln0));
        AbstractC10379bz0.m10865q(interfaceC11811kn0, "logger");
        return new LR0(c12245nS0, interfaceC11811kn0);
    }

    /* renamed from: i */
    public static final C11403iE1 m7250i(AbstractC10674do1 abstractC10674do1, int i, Md2 md2, C10738e92 c10738e92, boolean z, int i2) {
        C11403iE1 m29012c = c10738e92 != null ? c10738e92.m29012c(md2.f9461b.mo238N(i)) : C11403iE1.f47004e;
        float f = m29012c.f47005a;
        int mo1649G = abstractC10674do1.mo1649G(H72.f5485a);
        return new C11403iE1(z ? (i2 - f) - mo1649G : f, m29012c.f47006b, z ? i2 - f : mo1649G + f, m29012c.f47008d);
    }

    /* renamed from: j */
    public static final void m7251j(Object[] objArr, long j, Object obj) {
        objArr[((int) j) & (objArr.length - 1)] = obj;
    }

    /* renamed from: k */
    public static final void m7252k(C6646gi c6646gi, int i) {
        c6646gi.f45770a = new int[i];
        c6646gi.f45771b = new Object[i];
    }

    /* renamed from: l */
    public static final void m7253l(C8248ud c8248ud, String str) {
        C12673q12 c12673q12 = new C12673q12(str);
        StringBuilder sb = c8248ud.f58565a;
        C8184td c8184td = new C8184td(c12673q12, sb.length(), 0, 4);
        ArrayList arrayList = c8248ud.f58566b;
        arrayList.add(c8184td);
        c8248ud.f58567c.add(c8184td);
        arrayList.size();
        sb.append(" ");
        c8248ud.m34931b();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0065 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0063 -> B:10:0x0066). Please report as a decompilation issue!!! */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m7254m(p000.InterfaceC7978ql r8, p000.EnumC9387Np1 r9, p000.AbstractC7556km r10) {
        /*
            boolean r0 = r10 instanceof p000.C13085sc0
            if (r0 == 0) goto L13
            r0 = r10
            sc0 r0 = (p000.C13085sc0) r0
            int r1 = r0.f57095i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f57095i = r1
            goto L18
        L13:
            sc0 r0 = new sc0
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f57094h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f57095i
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L2f
            Np1 r8 = r0.f57093g
            ql r9 = r0.f57092f
            p000.AbstractC13426uh0.m34954S(r10)
            r7 = r9
            r9 = r8
            r8 = r7
            goto L66
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            p000.AbstractC13426uh0.m34954S(r10)
            r10 = r8
            X32 r10 = (p000.X32) r10
            Z32 r10 = r10.f17386f
            Lp1 r10 = r10.f18979f
            java.lang.Object r10 = r10.f8964a
            r2 = r10
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r5 = r3
        L4b:
            if (r5 >= r2) goto L85
            java.lang.Object r6 = r10.get(r5)
            Up1 r6 = (p000.C9765Up1) r6
            boolean r6 = r6.f15747d
            if (r6 == 0) goto L82
        L57:
            r0.f57092f = r8
            r0.f57093g = r9
            r0.f57095i = r4
            X32 r8 = (p000.X32) r8
            java.lang.Object r10 = r8.m8119c(r9, r0)
            if (r10 != r1) goto L66
            return r1
        L66:
            Lp1 r10 = (p000.C9279Lp1) r10
            java.lang.Object r10 = r10.f8964a
            r2 = r10
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r5 = r3
        L72:
            if (r5 >= r2) goto L85
            java.lang.Object r6 = r10.get(r5)
            Up1 r6 = (p000.C9765Up1) r6
            boolean r6 = r6.f15747d
            if (r6 == 0) goto L7f
            goto L57
        L7f:
            int r5 = r5 + 1
            goto L72
        L82:
            int r5 = r5 + 1
            goto L4b
        L85:
            Ti2 r8 = p000.Ti2.f14964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.U51.m7254m(ql, Np1, km):java.lang.Object");
    }

    /* renamed from: n */
    public static final Object m7255n(InterfaceC9981Yp1 interfaceC9981Yp1, Function2 function2, InterfaceC8489yF interfaceC8489yF) {
        Object m8799r0 = ((Z32) interfaceC9981Yp1).m8799r0(new C13248tc0(interfaceC8489yF.get$context(), function2, null), interfaceC8489yF);
        return m8799r0 == EnumC1281TG.f14601a ? m8799r0 : Ti2.f14964a;
    }

    /* renamed from: o */
    public static long m7256o(long j, IJ0 ij0) {
        IJ0 ij02 = IJ0.f6297a;
        return AbstractC8158tE.m34611a(ij0 == ij02 ? C7945qE.m33515j(j) : C7945qE.m33514i(j), ij0 == ij02 ? C7945qE.m33513h(j) : C7945qE.m33512g(j), ij0 == ij02 ? C7945qE.m33514i(j) : C7945qE.m33515j(j), ij0 == ij02 ? C7945qE.m33512g(j) : C7945qE.m33513h(j));
    }

    /* renamed from: p */
    public static long m7257p(int i, long j) {
        return AbstractC8158tE.m34611a(0, C7945qE.m33513h(j), (i & 4) != 0 ? C7945qE.m33514i(j) : 0, C7945qE.m33512g(j));
    }

    /* renamed from: q */
    public static final String m7258q(InterfaceC11466ig2 interfaceC11466ig2) {
        StringBuilder sb = new StringBuilder();
        m7259r(sb, "type: " + interfaceC11466ig2);
        m7259r(sb, "hashCode: " + interfaceC11466ig2.hashCode());
        m7259r(sb, "javaClass: " + interfaceC11466ig2.getClass().getCanonicalName());
        for (InterfaceC7602lM mo1043c = interfaceC11466ig2.mo1043c(); mo1043c != null; mo1043c = mo1043c.mo521f()) {
            m7259r(sb, "fqName: " + C0095BR.f1058c.m597w(mo1043c));
            m7259r(sb, "javaClass: " + mo1043c.getClass().getCanonicalName());
        }
        return sb.toString();
    }

    /* renamed from: r */
    public static final void m7259r(StringBuilder sb, String str) {
        AbstractC10379bz0.m10865q(str, "<this>");
        sb.append(str);
        sb.append('\n');
    }

    /* renamed from: s */
    public static final InterfaceC13999y90 m7260s(InterfaceC12085mT1 interfaceC12085mT1, InterfaceC0481HG interfaceC0481HG, int i, EnumC6392cr enumC6392cr) {
        return ((i == 0 || i == -3) && enumC6392cr == EnumC6392cr.f42842a) ? interfaceC12085mT1 : new C0322Ev(i, enumC6392cr, interfaceC0481HG, interfaceC12085mT1);
    }

    /* renamed from: t */
    public static boolean m7261t(InterfaceC7703mt interfaceC7703mt) {
        AbstractC10379bz0.m10865q(interfaceC7703mt, "callableMemberDescriptor");
        if (!AbstractC0318Er.f3766d.contains(interfaceC7703mt.getName())) {
            return false;
        }
        if (AbstractC8207tz.m34790L0(AbstractC0318Er.f3765c, AbstractC0557IR.m3542c(interfaceC7703mt)) && interfaceC7703mt.mo1413z().isEmpty()) {
            return true;
        }
        if (!AbstractC11247hI0.m29992A(interfaceC7703mt)) {
            return false;
        }
        Collection mo913g = interfaceC7703mt.mo913g();
        AbstractC10379bz0.m10864p(mo913g, "getOverriddenDescriptors(...)");
        Collection<InterfaceC7703mt> collection = mo913g;
        if (collection.isEmpty()) {
            return false;
        }
        for (InterfaceC7703mt interfaceC7703mt2 : collection) {
            AbstractC10379bz0.m10862n(interfaceC7703mt2);
            if (m7261t(interfaceC7703mt2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: u */
    public static final int m7262u(C6646gi c6646gi, Object obj, int i) {
        int i2 = c6646gi.f45772c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int m8521c = AbstractC1609YI.m8521c(i2, i, c6646gi.f45770a);
            if (m8521c < 0 || AbstractC10379bz0.m10859k(obj, c6646gi.f45771b[m8521c])) {
                return m8521c;
            }
            int i3 = m8521c + 1;
            while (i3 < i2 && c6646gi.f45770a[i3] == i) {
                if (AbstractC10379bz0.m10859k(obj, c6646gi.f45771b[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = m8521c - 1; i4 >= 0 && c6646gi.f45770a[i4] == i; i4--) {
                if (AbstractC10379bz0.m10859k(obj, c6646gi.f45771b[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: v */
    public static final boolean m7263v(MJ1 mj1) {
        long j = mj1.f9281e;
        return (j >>> 32) == (4294967295L & j) && j == mj1.f9282f && j == mj1.f9283g && j == mj1.f9284h;
    }

    /* renamed from: w */
    public static void m7264w(Context context) {
        try {
            OpenSourceMergedSoMapping openSourceMergedSoMapping = OpenSourceMergedSoMapping.f26837a;
            boolean z = SoLoader.f26862a;
            synchronized (SoLoader.class) {
                SoLoader.f26876o = openSourceMergedSoMapping;
            }
            SoLoader.init(context, 0);
            int ordinal = AbstractC6692hP.f46255a.ordinal();
            int i = 23;
            if (ordinal == 0) {
                LA1 la1 = new LA1(i);
                ((JA1) AbstractC1676ZI.f19141f).getClass();
                ReactNativeFeatureFlagsCxxInterop.override(la1);
            } else if (ordinal == 1) {
                KA1 ka1 = new KA1(i);
                ((JA1) AbstractC1676ZI.f19141f).getClass();
                ReactNativeFeatureFlagsCxxInterop.override(ka1);
            } else {
                if (ordinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                MA1 ma1 = new MA1(i);
                ((JA1) AbstractC1676ZI.f19141f).getClass();
                ReactNativeFeatureFlagsCxxInterop.override(ma1);
            }
            AbstractC6692hP.f46256b = true;
            AbstractC0492HP.m3105I();
            WindowUtilKt.setEdgeToEdgeFeatureFlagOn();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: x */
    public static final AbstractC11967lk2 m7265x(AbstractC11967lk2 abstractC11967lk2, boolean z) {
        AbstractC10379bz0.m10865q(abstractC11967lk2, "<this>");
        C8568zQ m6955n = TA1.m6955n(abstractC11967lk2, z);
        if (m6955n != null) {
            return m6955n;
        }
        KU1 m7266y = m7266y(abstractC11967lk2);
        return m7266y != null ? m7266y : abstractC11967lk2.mo365w0(false);
    }

    /* renamed from: y */
    public static final KU1 m7266y(AbstractC11967lk2 abstractC11967lk2) {
        C9080Hy0 c9080Hy0;
        InterfaceC11466ig2 mo362r0 = abstractC11967lk2.mo362r0();
        C9080Hy0 c9080Hy02 = mo362r0 instanceof C9080Hy0 ? (C9080Hy0) mo362r0 : null;
        if (c9080Hy02 != null) {
            LinkedHashSet<AbstractC13206tI0> linkedHashSet = c9080Hy02.f6115b;
            ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(linkedHashSet, 10));
            boolean z = false;
            for (AbstractC13206tI0 abstractC13206tI0 : linkedHashSet) {
                if (Ug2.m7392e(abstractC13206tI0)) {
                    abstractC13206tI0 = m7265x(abstractC13206tI0.mo6344v0(), false);
                    z = true;
                }
                arrayList.add(abstractC13206tI0);
            }
            if (z) {
                AbstractC13206tI0 abstractC13206tI02 = c9080Hy02.f6114a;
                if (abstractC13206tI02 == null) {
                    abstractC13206tI02 = null;
                } else if (Ug2.m7392e(abstractC13206tI02)) {
                    abstractC13206tI02 = m7265x(abstractC13206tI02.mo6344v0(), false);
                }
                arrayList.isEmpty();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList);
                linkedHashSet2.hashCode();
                c9080Hy0 = new C9080Hy0(linkedHashSet2);
                c9080Hy0.f6114a = abstractC13206tI02;
            } else {
                c9080Hy0 = null;
            }
            if (c9080Hy0 != null) {
                return c9080Hy0.m3389f();
            }
        }
        return null;
    }

    /* renamed from: z */
    public static final InterfaceC11202h11 m7267z(InterfaceC11202h11 interfaceC11202h11, InterfaceC13016s71 interfaceC13016s71, C13505v71 c13505v71) {
        return interfaceC11202h11.then(new C13668w71(interfaceC13016s71, c13505v71));
    }
}

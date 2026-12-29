package p000;

import android.R;
import android.content.Context;
import android.graphics.Path;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import androidx.compose.p003ui.graphics.painter.BitmapPainter;
import com.adjust.sdk.AdjustAttribution;
import com.adjust.sdk.AdjustFactory;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableMap;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C5126m4;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.config.AbstractC7152a;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.TimeoutCancellationException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class C90 {

    /* renamed from: g */
    public static Method f1664g;

    /* renamed from: h */
    public static boolean f1665h;

    /* renamed from: a */
    public static final int[] f1658a = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};

    /* renamed from: b */
    public static final int[] f1659b = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};

    /* renamed from: c */
    public static final int[] f1660c = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};

    /* renamed from: d */
    public static final int[] f1661d = {R.attr.name, R.attr.pathData};

    /* renamed from: e */
    public static final C1420VS f1662e = new C1420VS();

    /* renamed from: f */
    public static final Object f1663f = new Object();

    /* renamed from: i */
    public static final C1072Q3 f1666i = new C1072Q3("android.widget.extra.CHECKED");

    /* renamed from: A */
    public static Os2 m1049A(C7662mE c7662mE, int i, ArrayList arrayList, Os2 os2) {
        int i2;
        int i3 = i == 0 ? c7662mE.f52263n0 : c7662mE.f52265o0;
        if (i3 != -1 && (os2 == null || i3 != os2.f11185b)) {
            int i4 = 0;
            while (true) {
                if (i4 >= arrayList.size()) {
                    break;
                }
                Os2 os22 = (Os2) arrayList.get(i4);
                if (os22.f11185b == i3) {
                    if (os2 != null) {
                        os2.m5425c(i, os22);
                        arrayList.remove(os2);
                    }
                    os2 = os22;
                } else {
                    i4++;
                }
            }
        } else if (i3 != -1) {
            return os2;
        }
        if (os2 == null) {
            if (c7662mE instanceof AbstractC9860Wj0) {
                AbstractC9860Wj0 abstractC9860Wj0 = (AbstractC9860Wj0) c7662mE;
                int i5 = 0;
                while (true) {
                    if (i5 >= abstractC9860Wj0.f17154r0) {
                        i2 = -1;
                        break;
                    }
                    C7662mE c7662mE2 = abstractC9860Wj0.f17153q0[i5];
                    if ((i == 0 && (i2 = c7662mE2.f52263n0) != -1) || (i == 1 && (i2 = c7662mE2.f52265o0) != -1)) {
                        break;
                    }
                    i5++;
                }
                if (i2 != -1) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList.size()) {
                            break;
                        }
                        Os2 os23 = (Os2) arrayList.get(i6);
                        if (os23.f11185b == i2) {
                            os2 = os23;
                            break;
                        }
                        i6++;
                    }
                }
            }
            if (os2 == null) {
                os2 = new Os2();
                os2.f11184a = new ArrayList();
                os2.f11187d = null;
                os2.f11188e = -1;
                int i7 = Os2.f11183f;
                Os2.f11183f = i7 + 1;
                os2.f11185b = i7;
                os2.f11186c = i;
            }
            arrayList.add(os2);
        }
        int i8 = os2.f11185b;
        ArrayList arrayList2 = os2.f11184a;
        if (arrayList2.contains(c7662mE)) {
            return os2;
        }
        arrayList2.add(c7662mE);
        if (c7662mE instanceof C9858Wi0) {
            C9858Wi0 c9858Wi0 = (C9858Wi0) c7662mE;
            c9858Wi0.f17143t0.m6271c(c9858Wi0.f17144u0 == 0 ? 1 : 0, os2, arrayList);
        }
        if (i == 0) {
            c7662mE.f52263n0 = i8;
            c7662mE.f52218I.m6271c(i, os2, arrayList);
            c7662mE.f52220K.m6271c(i, os2, arrayList);
        } else {
            c7662mE.f52265o0 = i8;
            c7662mE.f52219J.m6271c(i, os2, arrayList);
            c7662mE.f52222M.m6271c(i, os2, arrayList);
            c7662mE.f52221L.m6271c(i, os2, arrayList);
        }
        c7662mE.f52225P.m6271c(i, os2, arrayList);
        return os2;
    }

    /* renamed from: B */
    public static final EF1 m1050B(C13316ty2 c13316ty2, C7576kx c7576kx, C12340o01 c12340o01) {
        AbstractC10379bz0.m10865q(c13316ty2, "<this>");
        AbstractC10379bz0.m10865q(c7576kx, "classId");
        AbstractC10379bz0.m10865q(c12340o01, "metadataVersion");
        T41 m34779e = c13316ty2.m34779e(c7576kx, c12340o01);
        if (m34779e != null) {
            return (EF1) m34779e.f14375b;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0069 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m1051C(p000.InterfaceC13999y90 r6, p000.InterfaceC8489yF r7) {
        /*
            pV r0 = p000.Y51.f18240g
            boolean r1 = r7 instanceof p000.C11283ha0
            if (r1 == 0) goto L15
            r1 = r7
            ha0 r1 = (p000.C11283ha0) r1
            int r2 = r1.f46380i
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f46380i = r2
            goto L1a
        L15:
            ha0 r1 = new ha0
            r1.<init>(r7)
        L1a:
            java.lang.Object r7 = r1.f46379h
            TG r2 = p000.EnumC1281TG.f14601a
            int r3 = r1.f46380i
            r4 = 1
            if (r3 == 0) goto L37
            if (r3 != r4) goto L2f
            fa0 r6 = r1.f46378g
            YE1 r2 = r1.f46377f
            p000.AbstractC13426uh0.m34954S(r7)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L2d
            goto L65
        L2d:
            r7 = move-exception
            goto L5a
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            p000.AbstractC13426uh0.m34954S(r7)
            YE1 r7 = new YE1
            r7.<init>()
            r7.f18428a = r0
            fa0 r3 = new fa0
            r5 = 0
            r3.<init>(r7, r5)
            r1.f46377f = r7     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
            r1.f46378g = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
            r1.f46380i = r4     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
            java.lang.Object r6 = r6.collect(r3, r1)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
            if (r6 != r2) goto L54
            return r2
        L54:
            r2 = r7
            goto L65
        L56:
            r6 = move-exception
            r2 = r7
            r7 = r6
            r6 = r3
        L5a:
            java.lang.Object r3 = r7.f51163a
            if (r3 != r6) goto L72
            HG r6 = r1.get$context()
            p000.AbstractC13426uh0.m34977v(r6)
        L65:
            java.lang.Object r6 = r2.f18428a
            if (r6 == r0) goto L6a
            return r6
        L6a:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException
            java.lang.String r7 = "Expected at least one element"
            r6.<init>(r7)
            throw r6
        L72:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C90.m1051C(y90, yF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0069 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m1052D(p000.InterfaceC13999y90 r6, kotlin.jvm.functions.Function2 r7, p000.AbstractC0017AF r8) {
        /*
            pV r0 = p000.Y51.f18240g
            boolean r1 = r8 instanceof p000.C11446ia0
            if (r1 == 0) goto L15
            r1 = r8
            ia0 r1 = (p000.C11446ia0) r1
            int r2 = r1.f47193i
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f47193i = r2
            goto L1a
        L15:
            ia0 r1 = new ia0
            r1.<init>(r8)
        L1a:
            java.lang.Object r8 = r1.f47192h
            TG r2 = p000.EnumC1281TG.f14601a
            int r3 = r1.f47193i
            r4 = 1
            if (r3 == 0) goto L37
            if (r3 != r4) goto L2f
            Q90 r6 = r1.f47191g
            YE1 r7 = r1.f47190f
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L2d
            goto L65
        L2d:
            r8 = move-exception
            goto L5a
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            p000.AbstractC13426uh0.m34954S(r8)
            YE1 r8 = new YE1
            r8.<init>()
            r8.f18428a = r0
            Q90 r3 = new Q90
            r5 = 4
            r3.<init>(r5, r7, r8)
            r1.f47190f = r8     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
            r1.f47191g = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
            r1.f47193i = r4     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
            java.lang.Object r6 = r6.collect(r3, r1)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
            if (r6 != r2) goto L54
            return r2
        L54:
            r7 = r8
            goto L65
        L56:
            r6 = move-exception
            r7 = r8
            r8 = r6
            r6 = r3
        L5a:
            java.lang.Object r2 = r8.f51163a
            if (r2 != r6) goto L72
            HG r6 = r1.get$context()
            p000.AbstractC13426uh0.m34977v(r6)
        L65:
            java.lang.Object r6 = r7.f18428a
            if (r6 == r0) goto L6a
            return r6
        L6a:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException
            java.lang.String r7 = "Expected at least one element matching the predicate"
            r6.<init>(r7)
            throw r6
        L72:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C90.m1052D(y90, kotlin.jvm.functions.Function2, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m1053E(p000.InterfaceC13999y90 r5, p000.AbstractC0017AF r6) {
        /*
            boolean r0 = r6 instanceof p000.C11609ja0
            if (r0 == 0) goto L13
            r0 = r6
            ja0 r0 = (p000.C11609ja0) r0
            int r1 = r0.f50117i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f50117i = r1
            goto L18
        L13:
            ja0 r0 = new ja0
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f50116h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f50117i
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            fa0 r5 = r0.f50115g
            YE1 r1 = r0.f50114f
            p000.AbstractC13426uh0.m34954S(r6)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L2b
            goto L61
        L2b:
            r6 = move-exception
            goto L56
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            p000.AbstractC13426uh0.m34954S(r6)
            YE1 r6 = new YE1
            r6.<init>()
            fa0 r2 = new fa0
            r4 = 1
            r2.<init>(r6, r4)
            r0.f50114f = r6     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L52
            r0.f50115g = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L52
            r0.f50117i = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L52
            java.lang.Object r5 = r5.collect(r2, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L52
            if (r5 != r1) goto L50
            return r1
        L50:
            r1 = r6
            goto L61
        L52:
            r5 = move-exception
            r1 = r6
            r6 = r5
            r5 = r2
        L56:
            java.lang.Object r2 = r6.f51163a
            if (r2 != r5) goto L64
            HG r5 = r0.get$context()
            p000.AbstractC13426uh0.m34977v(r5)
        L61:
            java.lang.Object r5 = r1.f18428a
            return r5
        L64:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C90.m1053E(y90, AF):java.lang.Object");
    }

    /* renamed from: F */
    public static final O90 m1054F(InterfaceC13999y90 interfaceC13999y90, Function2 function2) {
        int i = AbstractC10794ea0.f44237a;
        return new O90(new J90(interfaceC13999y90, function2, 4), 2);
    }

    /* renamed from: G */
    public static final InterfaceC13999y90 m1055G(InterfaceC13999y90 interfaceC13999y90, InterfaceC0481HG interfaceC0481HG) {
        if (interfaceC0481HG.get(V81.f16067h) == null) {
            return interfaceC0481HG.equals(C12505p00.f54523a) ? interfaceC13999y90 : interfaceC13999y90 instanceof InterfaceC12276nf0 ? Cg2.m1299N((InterfaceC12276nf0) interfaceC13999y90, interfaceC0481HG, 0, null, 6) : new C0322Ev(interfaceC13999y90, interfaceC0481HG, 0, null, 12);
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + interfaceC0481HG).toString());
    }

    /* renamed from: H */
    public static final String m1056H(String str, String str2, StackTraceElement[] stackTraceElementArr) {
        AbstractC10379bz0.m10865q(str2, "exceptionMessage");
        String lineSeparator = System.lineSeparator();
        StringBuilder m35205p = AbstractC8323vk.m35205p(str);
        if (str2.length() > 0) {
            m35205p.append(": ");
            m35205p.append(str2);
        }
        m35205p.append(lineSeparator);
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            m35205p.append("\tat ");
            m35205p.append(stackTraceElement);
            m35205p.append(lineSeparator);
        }
        String sb = m35205p.toString();
        AbstractC10379bz0.m10864p(sb, "toString(...)");
        return sb;
    }

    /* renamed from: I */
    public static final String m1057I(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    /* renamed from: J */
    public static int m1058J() {
        int i;
        int i2 = 0;
        int i3 = -1;
        for (int i4 = 0; i4 < m1063O(); i4++) {
            try {
                File file = new File("/sys/devices/system/cpu/cpu" + i4 + "/cpufreq/cpuinfo_max_freq");
                if (file.exists() && file.canRead()) {
                    byte[] bArr = new byte[128];
                    FileInputStream m31037g = AbstractC7152a.m31037g(new FileInputStream(file), file);
                    try {
                        m31037g.read(bArr);
                        int i5 = 0;
                        while (Character.isDigit(bArr[i5]) && i5 < 128) {
                            i5++;
                        }
                        int parseInt = Integer.parseInt(new String(bArr, 0, i5));
                        if (parseInt > i3) {
                            i3 = parseInt;
                        }
                    } catch (NumberFormatException unused) {
                    } catch (Throwable th) {
                        m31037g.close();
                        throw th;
                    }
                    m31037g.close();
                }
            } catch (IOException unused2) {
                return -1;
            }
        }
        if (i3 == -1) {
            FileInputStream m31039i = AbstractC7152a.m31039i(new FileInputStream("/proc/cpuinfo"), "/proc/cpuinfo");
            try {
                byte[] bArr2 = new byte[1024];
                try {
                    int read = m31039i.read(bArr2);
                    loop2: while (i2 < read) {
                        byte b = bArr2[i2];
                        if (b == 10 || i2 == 0) {
                            if (b == 10) {
                                i2++;
                            }
                            for (int i6 = i2; i6 < read; i6++) {
                                int i7 = i6 - i2;
                                if (bArr2[i6] != "cpu MHz".charAt(i7)) {
                                    break;
                                }
                                if (i7 == 6) {
                                    i = m1113z(i6, bArr2);
                                    break loop2;
                                }
                            }
                        }
                        i2++;
                    }
                } catch (IOException | NumberFormatException unused3) {
                }
                i = -1;
                int i8 = i * 1000;
                if (i8 > i3) {
                    i3 = i8;
                }
            } finally {
                m31039i.close();
            }
        }
        return i3;
    }

    /* renamed from: K */
    public static int m1059K(String str) {
        int i = -1;
        FileInputStream fileInputStream = null;
        try {
            fileInputStream = AbstractC7152a.m31039i(new FileInputStream(str), str);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
            String readLine = bufferedReader.readLine();
            bufferedReader.close();
            if (readLine != null && readLine.matches("0-[\\d]+$")) {
                i = Integer.valueOf(readLine.substring(2)).intValue() + 1;
            }
            try {
                fileInputStream.close();
            } catch (IOException unused) {
            }
            return i;
        } catch (IOException unused2) {
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException unused3) {
                }
            }
            return -1;
        } catch (Throwable th) {
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException unused4) {
                }
            }
            throw th;
        }
    }

    /* renamed from: L */
    public static final Object m1060L(AbstractC9420Of0 abstractC9420Of0, C9582Rf0 c9582Rf0) {
        AbstractC10379bz0.m10865q(abstractC9420Of0, "<this>");
        AbstractC10379bz0.m10865q(c9582Rf0, "extension");
        if (abstractC9420Of0.m5309j(c9582Rf0)) {
            return abstractC9420Of0.m5308i(c9582Rf0);
        }
        return null;
    }

    /* renamed from: M */
    public static final Object m1061M(AbstractC9420Of0 abstractC9420Of0, C9582Rf0 c9582Rf0, int i) {
        AbstractC10379bz0.m10865q(abstractC9420Of0, "<this>");
        AbstractC10379bz0.m10865q(c9582Rf0, "extension");
        abstractC9420Of0.m5312m(c9582Rf0);
        K60 k60 = abstractC9420Of0.f11040a;
        C9474Pf0 c9474Pf0 = c9582Rf0.f13275d;
        k60.getClass();
        C12419oW1 c12419oW1 = k60.f7657a;
        if (!c9474Pf0.f11741c) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object obj = c12419oW1.get(c9474Pf0);
        if (i >= (obj == null ? 0 : ((List) obj).size())) {
            return null;
        }
        abstractC9420Of0.m5312m(c9582Rf0);
        if (!c9474Pf0.f11741c) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object obj2 = c12419oW1.get(c9474Pf0);
        if (obj2 != null) {
            return c9582Rf0.m6455a(((List) obj2).get(i));
        }
        throw new IndexOutOfBoundsException();
    }

    /* renamed from: N */
    public static final KN0 m1062N(XN0 xn0) {
        AbstractC10379bz0.m10865q(xn0, "<this>");
        HN0 lifecycle = xn0.getLifecycle();
        AbstractC10379bz0.m10865q(lifecycle, "<this>");
        C13893xZ1 c13893xZ1 = lifecycle.f5677a;
        while (true) {
            KN0 kn0 = (KN0) ((AtomicReference) c13893xZ1.f60442b).get();
            if (kn0 != null) {
                return kn0;
            }
            C11698k32 m8520b = AbstractC1609YI.m8520b();
            C0027AP c0027ap = AbstractC0624JU.f7176a;
            KN0 kn02 = new KN0(lifecycle, AbstractC13032sC2.m34158L(m8520b, AbstractC11925lV0.f51611a.f55730e));
            AtomicReference atomicReference = (AtomicReference) c13893xZ1.f60442b;
            while (!atomicReference.compareAndSet(null, kn02)) {
                if (atomicReference.get() != null) {
                    break;
                }
            }
            C0027AP c0027ap2 = AbstractC0624JU.f7176a;
            AbstractC13263th0.m34687G(kn02, AbstractC11925lV0.f51611a.f55730e, null, new JN0(kn02, null), 2);
            return kn02;
        }
    }

    /* renamed from: O */
    public static int m1063O() {
        try {
            int m1059K = m1059K("/sys/devices/system/cpu/possible");
            if (m1059K == -1) {
                m1059K = m1059K("/sys/devices/system/cpu/present");
            }
            return m1059K == -1 ? new File("/sys/devices/system/cpu/").listFiles(f1662e).length : m1059K;
        } catch (NullPointerException | SecurityException unused) {
            return -1;
        }
    }

    /* renamed from: P */
    public static final void m1064P(InterfaceC1537XB interfaceC1537XB, Integer num, Function2 function2) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        if (c6548fC.f44762S) {
            c6548fC.m29341b(num, function2);
        }
    }

    /* renamed from: Q */
    public static final boolean m1065Q(InterfaceC14276zt1 interfaceC14276zt1) {
        AbstractC10379bz0.m10865q(interfaceC14276zt1, "<this>");
        return interfaceC14276zt1.getGetter() == null;
    }

    /* renamed from: R */
    public static final C14217zZ1 m1066R(InterfaceC13999y90 interfaceC13999y90, InterfaceC1218SG interfaceC1218SG) {
        return AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new E90(interfaceC13999y90, null), 3);
    }

    /* renamed from: S */
    public static final InterfaceC11202h11 m1067S(InterfaceC11202h11 interfaceC11202h11, InterfaceC9040He0 interfaceC9040He0) {
        return interfaceC11202h11.then(new C10597dJ0(interfaceC9040He0));
    }

    /* renamed from: T */
    public static final C0587Iv m1068T(InterfaceC13999y90 interfaceC13999y90, Function2 function2) {
        int i = AbstractC10794ea0.f44237a;
        return new C0587Iv(new C13079sa0(function2, (InterfaceC8489yF) null), interfaceC13999y90, C12505p00.f54523a, -2, EnumC6392cr.f42842a);
    }

    /* renamed from: U */
    public static C6654gq m1069U(Context context, ReadableMap readableMap) {
        Integer num;
        Integer valueOf;
        if (readableMap == null || !readableMap.hasKey("offsetX") || !readableMap.hasKey("offsetY")) {
            return null;
        }
        float f = (float) readableMap.getDouble("offsetX");
        float f2 = (float) readableMap.getDouble("offsetY");
        if (readableMap.hasKey(C5126m4.i.f35949V)) {
            ReadableType type = readableMap.getType(C5126m4.i.f35949V);
            int i = AbstractC6589fq.f45224a[type.ordinal()];
            if (i == 1) {
                valueOf = Integer.valueOf(readableMap.getInt(C5126m4.i.f35949V));
            } else {
                if (i != 2) {
                    throw new JSApplicationCausedNativeException("Unsupported color type " + type);
                }
                valueOf = ColorPropConverter.getColor(readableMap.getMap(C5126m4.i.f35949V), context);
            }
            num = valueOf;
        } else {
            num = null;
        }
        return new C6654gq(f, f2, num, readableMap.hasKey("blurRadius") ? Float.valueOf((float) readableMap.getDouble("blurRadius")) : null, readableMap.hasKey("spreadDistance") ? Float.valueOf((float) readableMap.getDouble("spreadDistance")) : null, readableMap.hasKey("inset") ? Boolean.valueOf(readableMap.getBoolean("inset")) : null);
    }

    /* renamed from: V */
    public static final void m1070V(InterfaceC1537XB interfaceC1537XB, Function1 function1) {
        ((C6548fC) interfaceC1537XB).m29341b(Ti2.f14964a, new C2025ca(function1, 19));
    }

    /* renamed from: W */
    public static final Object m1071W(Object[] objArr, KL1 kl1, InterfaceC13254te0 interfaceC13254te0, InterfaceC1537XB interfaceC1537XB, int i) {
        return m1072X(Arrays.copyOf(objArr, objArr.length), kl1, interfaceC13254te0, interfaceC1537XB, 384 | ((i << 3) & 7168), 0);
    }

    /* renamed from: X */
    public static final Object m1072X(Object[] objArr, KL1 kl1, InterfaceC13254te0 interfaceC13254te0, InterfaceC1537XB interfaceC1537XB, int i, int i2) {
        Object[] objArr2;
        Object obj;
        Object mo1168e;
        if ((i2 & 2) != 0) {
            kl1 = AbstractC13100sh0.f57138a;
        }
        KL1 kl12 = kl1;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        long j = c6548fC.f44763T;
        AbstractC10379bz0.m10867s(36);
        String l = Long.toString(j, 36);
        AbstractC10379bz0.m10864p(l, "toString(...)");
        AbstractC10379bz0.m10863o(kl12, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>");
        InterfaceC13213tL1 interfaceC13213tL1 = (InterfaceC13213tL1) c6548fC.m29357j(AbstractC13539vL1.f58995a);
        Object m29325L = c6548fC.m29325L();
        Z81 z81 = C1472WB.f16785a;
        if (m29325L == z81) {
            Object mo4112e = (interfaceC13213tL1 == null || (mo1168e = interfaceC13213tL1.mo1168e(l)) == null) ? null : kl12.mo4112e(mo1168e);
            if (mo4112e == null) {
                mo4112e = interfaceC13254te0.invoke();
            }
            objArr2 = objArr;
            C12561pL1 c12561pL1 = new C12561pL1(kl12, interfaceC13213tL1, l, mo4112e, objArr2);
            c6548fC.m29358j0(c12561pL1);
            m29325L = c12561pL1;
        } else {
            objArr2 = objArr;
        }
        C12561pL1 c12561pL12 = (C12561pL1) m29325L;
        Object obj2 = Arrays.equals(objArr2, c12561pL12.f54742e) ? c12561pL12.f54741d : null;
        if (obj2 == null) {
            obj2 = interfaceC13254te0.invoke();
        }
        boolean m29353h = c6548fC.m29353h(c12561pL12) | ((((i & 112) ^ 48) > 32 && c6548fC.m29353h(kl12)) || (i & 48) == 32) | c6548fC.m29353h(interfaceC13213tL1) | c6548fC.m29349f(l) | c6548fC.m29353h(obj2) | c6548fC.m29353h(objArr2);
        Object m29325L2 = c6548fC.m29325L();
        if (m29353h || m29325L2 == z81) {
            Object[] objArr3 = objArr2;
            obj = obj2;
            C10019Zh1 c10019Zh1 = new C10019Zh1(c12561pL12, kl12, interfaceC13213tL1, l, obj, objArr3, 1);
            c6548fC.m29358j0(c10019Zh1);
            m29325L2 = c10019Zh1;
        } else {
            obj = obj2;
        }
        AbstractC9028Gz0.m2891p((InterfaceC13254te0) m29325L2, c6548fC);
        return obj;
    }

    /* renamed from: Y */
    public static final AbstractC13206tI0 m1073Y(AbstractC13206tI0 abstractC13206tI0, ArrayList arrayList) {
        IZ1 iz1;
        abstractC13206tI0.mo360l0().size();
        arrayList.size();
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C10324bg2 c10324bg2 = (C10324bg2) it.next();
            c10324bg2.getClass();
            AbstractC13206tI0 abstractC13206tI02 = c10324bg2.f21930c;
            AbstractC13206tI0 abstractC13206tI03 = c10324bg2.f21929b;
            Eg2 eg2 = c10324bg2.f21928a;
            InterfaceC13532vI0.f58956a.m4284b(abstractC13206tI03, abstractC13206tI02);
            if (!AbstractC10379bz0.m10859k(abstractC13206tI03, abstractC13206tI02)) {
                Rl2 mo1944s = eg2.mo1944s();
                Rl2 rl2 = Rl2.f13334d;
                if (mo1944s != rl2) {
                    if (AbstractC11247hI0.m29997F(abstractC13206tI03) && eg2.mo1944s() != rl2) {
                        Rl2 rl22 = Rl2.f13335e;
                        if (rl22 == eg2.mo1944s()) {
                            rl22 = Rl2.f13333c;
                        }
                        iz1 = new IZ1(abstractC13206tI02, rl22);
                    } else {
                        if (abstractC13206tI02 == null) {
                            AbstractC11247hI0.m30002a(140);
                            throw null;
                        }
                        if (AbstractC11247hI0.m30006y(abstractC13206tI02) && abstractC13206tI02.mo363t0()) {
                            if (rl2 == eg2.mo1944s()) {
                                rl2 = Rl2.f13333c;
                            }
                            iz1 = new IZ1(abstractC13206tI03, rl2);
                        } else {
                            Rl2 rl23 = Rl2.f13335e;
                            if (rl23 == eg2.mo1944s()) {
                                rl23 = Rl2.f13333c;
                            }
                            iz1 = new IZ1(abstractC13206tI02, rl23);
                        }
                    }
                    arrayList2.add(iz1);
                }
            }
            iz1 = new IZ1(abstractC13206tI03);
            arrayList2.add(iz1);
        }
        return AbstractC12776qh2.m33644j0(abstractC13206tI0, arrayList2, null, 6);
    }

    /* renamed from: Z */
    public static final void m1074Z(InterfaceC1537XB interfaceC1537XB, Object obj, Function2 function2) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), obj)) {
            c6548fC.m29358j0(obj);
            c6548fC.m29341b(obj, function2);
        }
    }

    /* renamed from: a */
    public static C1079QA m1075a() {
        C1079QA c1079qa = new C1079QA(true);
        c1079qa.m32619O(null);
        return c1079qa;
    }

    /* renamed from: a0 */
    public static final Object m1076a0(RunnableC9143Jb2 runnableC9143Jb2, Function2 function2) {
        AbstractC13426uh0.m34938B(runnableC9143Jb2, true, new C1359UU(FB1.m2158f0(runnableC9143Jb2.f57676d.get$context()).mo1180M(runnableC9143Jb2.f7262e, runnableC9143Jb2, runnableC9143Jb2.f55247c), 0));
        return AbstractC6490eM.m29079o0(runnableC9143Jb2, false, runnableC9143Jb2, function2);
    }

    /* renamed from: b */
    public static final void m1077b(C10645de2 c10645de2, InterfaceC11202h11 interfaceC11202h11, C11952lf2 c11952lf2, Function1 function1, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        Object obj;
        Function1 function12;
        C10645de2 c10645de22 = c10645de2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1877370462);
        int i2 = (c6548fC.m29349f(c10645de22) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29349f(interfaceC11202h11) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29353h(c11952lf2) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if ((i & 24576) == 0) {
            obj = c8352wB;
            i3 |= c6548fC.m29353h(obj) ? 16384 : 8192;
        } else {
            obj = c8352wB;
        }
        if (c6548fC.m29327O(i3 & 1, (i3 & 9363) != 9362)) {
            Object m29325L = c6548fC.m29325L();
            Object obj2 = C1472WB.f16785a;
            if (m29325L == obj2) {
                m29325L = C6734i3.f46795I;
                c6548fC.m29358j0(m29325L);
            }
            Function1 function13 = (Function1) m29325L;
            Object m29325L2 = c6548fC.m29325L();
            Object obj3 = m29325L2;
            if (m29325L2 == obj2) {
                C11930lX1 c11930lX1 = new C11930lX1();
                c11930lX1.add(c10645de22.m28847c());
                c6548fC.m29358j0(c11930lX1);
                obj3 = c11930lX1;
            }
            C11930lX1 c11930lX12 = (C11930lX1) obj3;
            Object m29325L3 = c6548fC.m29325L();
            if (m29325L3 == obj2) {
                long[] jArr = XL1.f17624a;
                m29325L3 = new O31();
                c6548fC.m29358j0(m29325L3);
            }
            O31 o31 = (O31) m29325L3;
            Object m28847c = c10645de22.m28847c();
            C9433Ol1 c9433Ol1 = c10645de22.f43504d;
            if (AbstractC10379bz0.m10859k(m28847c, c9433Ol1.getValue())) {
                c6548fC.m29337Y(321145192);
                if (c11930lX12.size() == 1 && AbstractC10379bz0.m10859k(c11930lX12.get(0), c9433Ol1.getValue())) {
                    c6548fC.m29337Y(316295552);
                } else {
                    c6548fC.m29337Y(321279546);
                    int i4 = 14;
                    boolean z = (i3 & 14) == 4;
                    Object m29325L4 = c6548fC.m29325L();
                    if (z || m29325L4 == obj2) {
                        m29325L4 = new C8150t7(c10645de22, i4);
                        c6548fC.m29358j0(m29325L4);
                    }
                    AbstractC8539yz.m36248A0(c11930lX12, (Function1) m29325L4);
                    o31.m5129a();
                }
                c6548fC.m29367p(false);
            } else {
                c6548fC.m29337Y(316295552);
            }
            c6548fC.m29367p(false);
            if (o31.m5130b(c9433Ol1.getValue())) {
                c6548fC.m29337Y(316295552);
            } else {
                c6548fC.m29337Y(321536443);
                ListIterator listIterator = c11930lX12.listIterator();
                int i5 = 0;
                while (true) {
                    C11476ik0 c11476ik0 = (C11476ik0) listIterator;
                    if (!c11476ik0.hasNext()) {
                        i5 = -1;
                        break;
                    } else if (AbstractC10379bz0.m10859k(function13.invoke(c11476ik0.next()), function13.invoke(c9433Ol1.getValue()))) {
                        break;
                    } else {
                        i5++;
                    }
                }
                if (i5 == -1) {
                    c11930lX12.add(c9433Ol1.getValue());
                } else {
                    c11930lX12.set(i5, c9433Ol1.getValue());
                }
                o31.m5129a();
                int size = c11930lX12.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj4 = c11930lX12.get(i6);
                    o31.m5141m(obj4, FB1.m2174x0(-934471669, new C0151CH(c10645de22, c11952lf2, obj4, obj, 0), c6548fC));
                    i6++;
                    c10645de22 = c10645de2;
                    obj = c8352wB;
                }
            }
            c6548fC.m29367p(false);
            InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, interfaceC11202h11);
            InterfaceC1340UB.f15274S8.getClass();
            InterfaceC13254te0 interfaceC13254te0 = C1276TB.f14533b;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(interfaceC13254te0);
            } else {
                c6548fC.m29364m0();
            }
            m1074Z(c6548fC, m10735d, C1276TB.f14537f);
            m1074Z(c6548fC, m29361l, C1276TB.f14536e);
            m1064P(c6548fC, Integer.valueOf(hashCode), C1276TB.f14538g);
            m1070V(c6548fC, C1276TB.f14539h);
            m1074Z(c6548fC, m34941E, C1276TB.f14535d);
            c6548fC.m29337Y(-1312707512);
            int size2 = c11930lX12.size();
            for (int i7 = 0; i7 < size2; i7++) {
                Object obj5 = c11930lX12.get(i7);
                c6548fC.m29334V(1171574969, function13.invoke(obj5));
                Function2 function2 = (Function2) o31.m5135g(obj5);
                if (function2 == null) {
                    c6548fC.m29337Y(1959122128);
                } else {
                    c6548fC.m29337Y(1171576145);
                    function2.invoke(c6548fC, 0);
                }
                c6548fC.m29367p(false);
                c6548fC.m29367p(false);
            }
            c6548fC.m29367p(false);
            c6548fC.m29367p(true);
            function12 = function13;
        } else {
            c6548fC.m29330R();
            function12 = function1;
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C6508ec(c10645de2, interfaceC11202h11, c11952lf2, function12, c8352wB, i);
        }
    }

    /* renamed from: b0 */
    public static final C13034sD1 m1078b0(InterfaceC13999y90 interfaceC13999y90, InterfaceC1218SG interfaceC1218SG, int i) {
        C1760aa m3135s = AbstractC0492HP.m3135s(interfaceC13999y90, i);
        C12577pT1 m7244c = U51.m7244c(i, m3135s.f20128a, (EnumC6392cr) m3135s.f20130c);
        InterfaceC0481HG interfaceC0481HG = (InterfaceC0481HG) m3135s.f20131d;
        InterfaceC13999y90 interfaceC13999y902 = (InterfaceC13999y90) m3135s.f20129b;
        C7894pV c7894pV = U51.f15183e;
        C9523Qc1 c9523Qc1 = FT1.f4272a;
        EnumC1408VG enumC1408VG = c9523Qc1.equals(c9523Qc1) ? EnumC1408VG.f16167a : EnumC1408VG.f16170d;
        C12261na0 c12261na0 = new C12261na0(c9523Qc1, interfaceC13999y902, m7244c, c7894pV, null);
        InterfaceC0481HG m4022T = AbstractC0677K8.m4022T(interfaceC1218SG, interfaceC0481HG);
        AbstractC7931q0 fm0 = enumC1408VG == EnumC1408VG.f16168b ? new FM0(m4022T, c12261na0) : new C14217zZ1(m4022T, true);
        fm0.m33463i0(enumC1408VG, fm0, c12261na0);
        return new C13034sD1(m7244c);
    }

    /* renamed from: c */
    public static final void m1079c(Object obj, InterfaceC11202h11 interfaceC11202h11, C11952lf2 c11952lf2, String str, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        C11952lf2 c11952lf22;
        C8352wB c8352wB2;
        InterfaceC11202h11 interfaceC11202h112;
        String str2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-513216493);
        int i2 = (c6548fC.m29349f(obj) ? 4 : 2) | i | (c6548fC.m29349f(interfaceC11202h11) ? 32 : 16) | 3072;
        if (c6548fC.m29327O(i2 & 1, (i2 & 9363) != 9362)) {
            c11952lf22 = c11952lf2;
            m1077b(AbstractC10971fe2.m29500d(obj, "Crossfade", c6548fC, (i2 & 14) | 48), interfaceC11202h11, c11952lf22, null, c8352wB, c6548fC, i2 & 58352);
            interfaceC11202h112 = interfaceC11202h11;
            c8352wB2 = c8352wB;
            str2 = "Crossfade";
        } else {
            c11952lf22 = c11952lf2;
            c8352wB2 = c8352wB;
            interfaceC11202h112 = interfaceC11202h11;
            c6548fC.m29330R();
            str2 = str;
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C8559zH(obj, interfaceC11202h112, c11952lf22, str2, c8352wB2, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0053 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: c0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m1080c0(p000.InterfaceC13999y90 r6, p000.AbstractC0017AF r7) {
        /*
            pV r0 = p000.Y51.f18240g
            boolean r1 = r7 instanceof p000.C11772ka0
            if (r1 == 0) goto L15
            r1 = r7
            ka0 r1 = (p000.C11772ka0) r1
            int r2 = r1.f50992h
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f50992h = r2
            goto L1a
        L15:
            ka0 r1 = new ka0
            r1.<init>(r7)
        L1a:
            java.lang.Object r7 = r1.f50991g
            TG r2 = p000.EnumC1281TG.f14601a
            int r3 = r1.f50992h
            r4 = 1
            if (r3 == 0) goto L33
            if (r3 != r4) goto L2b
            YE1 r6 = r1.f50990f
            p000.AbstractC13426uh0.m34954S(r7)
            goto L4f
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            p000.AbstractC13426uh0.m34954S(r7)
            YE1 r7 = new YE1
            r7.<init>()
            r7.f18428a = r0
            fa0 r3 = new fa0
            r5 = 2
            r3.<init>(r7, r5)
            r1.f50990f = r7
            r1.f50992h = r4
            java.lang.Object r6 = r6.collect(r3, r1)
            if (r6 != r2) goto L4e
            return r2
        L4e:
            r6 = r7
        L4f:
            java.lang.Object r6 = r6.f18428a
            if (r6 == r0) goto L54
            return r6
        L54:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException
            java.lang.String r7 = "Flow is empty"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C90.m1080c0(y90, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0078  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1081d(final p000.AbstractC11317hl1 r18, final java.lang.String r19, final p000.InterfaceC11202h11 r20, p000.InterfaceC7869p7 r21, p000.InterfaceC2003cF r22, float r23, p000.AbstractC0262Dz r24, p000.InterfaceC1537XB r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C90.m1081d(hl1, java.lang.String, h11, p7, cF, float, Dz, XB, int, int):void");
    }

    /* renamed from: d0 */
    public static String m1082d0(Throwable th) {
        AbstractC10379bz0.m10865q(th, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String stringWriter2 = stringWriter.toString();
        AbstractC10379bz0.m10864p(stringWriter2, "toString(...)");
        return stringWriter2;
    }

    /* renamed from: e */
    public static final void m1083e(InterfaceC9928Xq0 interfaceC9928Xq0, InterfaceC11202h11 interfaceC11202h11, InterfaceC7869p7 interfaceC7869p7, InterfaceC2003cF interfaceC2003cF, AbstractC0262Dz abstractC0262Dz, InterfaceC1537XB interfaceC1537XB, int i, int i2) {
        InterfaceC7869p7 interfaceC7869p72 = (i2 & 8) != 0 ? C14046yV0.f61195f : interfaceC7869p7;
        InterfaceC2003cF interfaceC2003cF2 = (i2 & 16) != 0 ? C1739aF.f19907b : interfaceC2003cF;
        AbstractC0262Dz abstractC0262Dz2 = (i2 & 64) != 0 ? null : abstractC0262Dz;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        boolean m29349f = c6548fC.m29349f(interfaceC9928Xq0);
        Object m29325L = c6548fC.m29325L();
        if (m29349f || m29325L == C1472WB.f16785a) {
            C0402G9 c0402g9 = (C0402G9) interfaceC9928Xq0;
            BitmapPainter bitmapPainter = new BitmapPainter(interfaceC9928Xq0, (c0402g9.f4794a.getWidth() << 32) | (c0402g9.f4794a.getHeight() & 4294967295L));
            bitmapPainter.f20631g = 1;
            c6548fC.m29358j0(bitmapPainter);
            m29325L = bitmapPainter;
        }
        m1081d((BitmapPainter) m29325L, null, interfaceC11202h11, interfaceC7869p72, interfaceC2003cF2, 1.0f, abstractC0262Dz2, c6548fC, (i & 896) | 56 | (i & 57344), 0);
    }

    /* renamed from: e0 */
    public static final long m1084e0(long j, long j2, long j3, String str) {
        String str2;
        int i = U42.f15168a;
        try {
            str2 = System.getProperty(str);
        } catch (SecurityException unused) {
            str2 = null;
        }
        if (str2 == null) {
            return j;
        }
        Long m1737x0 = E12.m1737x0(str2);
        if (m1737x0 == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + '\'').toString());
        }
        long longValue = m1737x0.longValue();
        if (j2 <= longValue && longValue <= j3) {
            return longValue;
        }
        StringBuilder sb = new StringBuilder("System property '");
        sb.append(str);
        sb.append("' should be in range ");
        sb.append(j2);
        AbstractC0804Lz.m4607x(sb, "..", j3, ", but is '");
        sb.append(longValue);
        sb.append('\'');
        throw new IllegalStateException(sb.toString().toString());
    }

    /* renamed from: f */
    public static final C12569pP1 m1085f(C11437iV1 c11437iV1, InterfaceC1446Vp interfaceC1446Vp) {
        EnumC8491yH m30302j = c11437iV1.m30302j();
        C0997Ow c0997Ow = (C0997Ow) c11437iV1.f47149d;
        boolean z = m30302j == EnumC8491yH.f60992a;
        return new C12569pP1(m1091i(c0997Ow, z, true, interfaceC1446Vp), m1091i(c0997Ow, z, false, interfaceC1446Vp), z);
    }

    /* renamed from: f0 */
    public static int m1086f0(int i, int i2, String str) {
        return (int) m1084e0(i, 1, (i2 & 8) != 0 ? Integer.MAX_VALUE : 2097150, str);
    }

    /* renamed from: g */
    public static final C12405oP1 m1087g(final C11437iV1 c11437iV1, final C0997Ow c0997Ow, C12405oP1 c12405oP1) {
        int i = c0997Ow.f11261c;
        int i2 = c0997Ow.f11260b;
        boolean z = c11437iV1.f47147b;
        final int i3 = z ? i2 : i;
        C10738e92 c10738e92 = (C10738e92) c0997Ow.f11263e;
        int i4 = c0997Ow.f11262d;
        OM0 om0 = OM0.f10863c;
        final Lazy m34079V = AbstractC13019s81.m34079V(om0, new C12895rP1(c0997Ow, i3, 0));
        final int i5 = z ? i : i2;
        Lazy m34079V2 = AbstractC13019s81.m34079V(om0, new InterfaceC13254te0() { // from class: sP1
            /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, kotlin.Lazy] */
            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                C0997Ow c0997Ow2 = C0997Ow.this;
                C10738e92 c10738e922 = (C10738e92) c0997Ow2.f11263e;
                int intValue = ((Number) m34079V.getValue()).intValue();
                C11437iV1 c11437iV12 = c11437iV1;
                boolean z2 = c11437iV12.f47147b;
                boolean z3 = c11437iV12.m30302j() == EnumC8491yH.f60992a;
                int i6 = i3;
                long m29019j = c10738e922.m29019j(i6);
                S21 s21 = c10738e922.f43866b;
                int i7 = C13512v92.f58876c;
                int i8 = (int) (m29019j >> 32);
                int m6609d = s21.m6609d(i8);
                int i9 = s21.f13602f;
                if (m6609d != intValue) {
                    i8 = intValue >= i9 ? c10738e922.m29016g(i9 - 1) : c10738e922.m29016g(intValue);
                }
                int i10 = (int) (m29019j & 4294967295L);
                if (s21.m6609d(i10) != intValue) {
                    i10 = intValue >= i9 ? s21.m6608c(i9 - 1, false) : s21.m6608c(intValue, false);
                }
                int i11 = i5;
                if (i8 == i11) {
                    return c0997Ow2.m5445b(i10);
                }
                if (i10 == i11) {
                    return c0997Ow2.m5445b(i8);
                }
                if (!(z2 ^ z3) ? i6 >= i8 : i6 > i10) {
                    i8 = i10;
                }
                return c0997Ow2.m5445b(i8);
            }
        });
        if (1 != c12405oP1.f53973c) {
            return (C12405oP1) m34079V2.getValue();
        }
        if (i3 == i4) {
            return c12405oP1;
        }
        if (((Number) m34079V.getValue()).intValue() != c10738e92.f43866b.m6609d(i4)) {
            return (C12405oP1) m34079V2.getValue();
        }
        int i6 = c12405oP1.f53972b;
        long m29019j = c10738e92.m29019j(i6);
        if (i4 != -1) {
            if (i3 != i4) {
                if (((z ? 1 : 0) ^ ((i2 < i ? EnumC8491yH.f60993b : i2 > i ? EnumC8491yH.f60992a : EnumC8491yH.f60994c) == EnumC8491yH.f60992a ? 1 : 0)) == 0) {
                }
            }
            return c0997Ow.m5445b(i3);
        }
        int i7 = C13512v92.f58876c;
        return (i6 == ((int) (m29019j >> 32)) || i6 == ((int) (m29019j & 4294967295L))) ? (C12405oP1) m34079V2.getValue() : c0997Ow.m5445b(i3);
    }

    /* renamed from: g0 */
    public static List m1088g0(ReadableArray readableArray) {
        if (readableArray == null) {
            return null;
        }
        List arrayList = new ArrayList(readableArray.size());
        for (int i = 0; i < readableArray.size(); i++) {
            switch (AbstractC8480y6.f60904a[readableArray.getType(i).ordinal()]) {
                case 1:
                    arrayList.add(null);
                    break;
                case 2:
                    arrayList.add(Boolean.valueOf(readableArray.getBoolean(i)));
                    break;
                case 3:
                    double d = readableArray.getDouble(i);
                    int i2 = (int) d;
                    if (d == i2) {
                        arrayList.add(Integer.valueOf(i2));
                        break;
                    } else {
                        arrayList.add(Double.valueOf(d));
                        break;
                    }
                case 4:
                    arrayList.add(readableArray.getString(i));
                    break;
                case 5:
                    arrayList.add(m1090h0(readableArray.getMap(i)));
                    break;
                case 6:
                    arrayList = m1088g0(readableArray.getArray(i));
                    break;
                default:
                    AdjustFactory.getLogger().error(GD0.m2526h(i, "Could not convert object with index: ", "."), new Object[0]);
                    break;
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public static void m1089h(Throwable th, Throwable th2) {
        AbstractC10379bz0.m10865q(th, "<this>");
        AbstractC10379bz0.m10865q(th2, "exception");
        if (th != th2) {
            Integer num = AbstractC8866Dz0.f3047a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = AbstractC13285to1.f58008a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: h0 */
    public static HashMap m1090h0(ReadableMap readableMap) {
        Object valueOf;
        if (readableMap != null) {
            ReadableMapKeySetIterator keySetIterator = readableMap.keySetIterator();
            if (keySetIterator.hasNextKey()) {
                HashMap hashMap = new HashMap();
                while (keySetIterator.hasNextKey()) {
                    String nextKey = keySetIterator.nextKey();
                    switch (AbstractC8480y6.f60904a[readableMap.getType(nextKey).ordinal()]) {
                        case 1:
                            valueOf = null;
                            break;
                        case 2:
                            valueOf = Boolean.valueOf(readableMap.getBoolean(nextKey));
                            break;
                        case 3:
                            double d = readableMap.getDouble(nextKey);
                            int i = (int) d;
                            if (d != i) {
                                valueOf = Double.valueOf(d);
                                break;
                            } else {
                                valueOf = Integer.valueOf(i);
                                break;
                            }
                        case 4:
                            valueOf = readableMap.getString(nextKey);
                            break;
                        case 5:
                            valueOf = m1090h0(readableMap.getMap(nextKey));
                            break;
                        case 6:
                            valueOf = m1088g0(readableMap.getArray(nextKey));
                            break;
                        default:
                            AdjustFactory.getLogger().error(AbstractC8323vk.m35203n("Could not convert object with key: ", nextKey, "."), new Object[0]);
                            valueOf = null;
                            break;
                    }
                    String obj = valueOf.toString();
                    if (obj == null) {
                        AdjustFactory.getLogger().warn(AbstractC8323vk.m35202m("Null parameter inside key-value pair with key: ", nextKey), new Object[0]);
                    } else {
                        hashMap.put(nextKey, obj);
                    }
                }
                return hashMap;
            }
        }
        return null;
    }

    /* renamed from: i */
    public static final C12405oP1 m1091i(C0997Ow c0997Ow, boolean z, boolean z2, InterfaceC1446Vp interfaceC1446Vp) {
        long j;
        long mo7753j = interfaceC1446Vp.mo7753j(c0997Ow, z2 ? c0997Ow.f11260b : c0997Ow.f11261c);
        if (z ^ z2) {
            int i = C13512v92.f58876c;
            j = mo7753j >> 32;
        } else {
            int i2 = C13512v92.f58876c;
            j = 4294967295L & mo7753j;
        }
        return c0997Ow.m5445b((int) j);
    }

    /* renamed from: i0 */
    public static final void m1092i0(List list, InterfaceC11809km1 interfaceC11809km1) {
        Path path;
        int i;
        float f;
        int i2;
        AbstractC9219Km1 abstractC9219Km1;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        List list2 = list;
        C6768ia c6768ia = (C6768ia) interfaceC11809km1;
        Path path2 = c6768ia.f47186a;
        Path path3 = c6768ia.f47186a;
        Path.FillType fillType = path2.getFillType();
        Path.FillType fillType2 = Path.FillType.EVEN_ODD;
        boolean z = fillType == fillType2;
        path3.rewind();
        if (!z) {
            fillType2 = Path.FillType.WINDING;
        }
        path3.setFillType(fillType2);
        AbstractC9219Km1 abstractC9219Km12 = list2.isEmpty() ? C13116sm1.f57209c : (AbstractC9219Km1) list2.get(0);
        int size = list2.size();
        float f10 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        int i3 = 0;
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        while (i3 < size) {
            AbstractC9219Km1 abstractC9219Km13 = (AbstractC9219Km1) list2.get(i3);
            if (abstractC9219Km13 instanceof C13116sm1) {
                path3.close();
                path = path3;
                i = size;
                f = f10;
                i2 = i3;
                abstractC9219Km1 = abstractC9219Km13;
                f11 = f15;
                f13 = f11;
                f12 = f16;
            } else {
                if (abstractC9219Km13 instanceof C8895Em1) {
                    C8895Em1 c8895Em1 = (C8895Em1) abstractC9219Km13;
                    float f17 = c8895Em1.f3687c;
                    f13 += f17;
                    float f18 = c8895Em1.f3688d;
                    f14 += f18;
                    path3.rMoveTo(f17, f18);
                    path = path3;
                    i = size;
                    f = f10;
                    i2 = i3;
                    f15 = f13;
                    f16 = f14;
                } else {
                    if (abstractC9219Km13 instanceof C13768wm1) {
                        C13768wm1 c13768wm1 = (C13768wm1) abstractC9219Km13;
                        float f19 = c13768wm1.f59954c;
                        float f20 = c13768wm1.f59955d;
                        path3.moveTo(f19, f20);
                        f14 = f20;
                        f16 = f14;
                        path = path3;
                        f13 = f19;
                        f15 = f13;
                    } else {
                        if (abstractC9219Km13 instanceof C8841Dm1) {
                            C8841Dm1 c8841Dm1 = (C8841Dm1) abstractC9219Km13;
                            float f21 = c8841Dm1.f2899c;
                            float f22 = c8841Dm1.f2900d;
                            path3.rLineTo(f21, f22);
                            f13 += c8841Dm1.f2899c;
                            f14 += f22;
                        } else if (abstractC9219Km13 instanceof C13605vm1) {
                            C13605vm1 c13605vm1 = (C13605vm1) abstractC9219Km13;
                            float f23 = c13605vm1.f59332c;
                            float f24 = c13605vm1.f59333d;
                            c6768ia.m30346e(f23, f24);
                            f13 = c13605vm1.f59332c;
                            path = path3;
                            f14 = f24;
                        } else if (abstractC9219Km13 instanceof C8787Cm1) {
                            C8787Cm1 c8787Cm1 = (C8787Cm1) abstractC9219Km13;
                            path3.rLineTo(c8787Cm1.f2214c, f10);
                            f13 += c8787Cm1.f2214c;
                        } else if (abstractC9219Km13 instanceof C13442um1) {
                            C13442um1 c13442um1 = (C13442um1) abstractC9219Km13;
                            c6768ia.m30346e(c13442um1.f58647c, f14);
                            f13 = c13442um1.f58647c;
                        } else {
                            if (abstractC9219Km13 instanceof C9111Im1) {
                                C9111Im1 c9111Im1 = (C9111Im1) abstractC9219Km13;
                                path3.rLineTo(f10, c9111Im1.f6598c);
                                f9 = c9111Im1.f6598c;
                            } else if (abstractC9219Km13 instanceof C9165Jm1) {
                                C9165Jm1 c9165Jm1 = (C9165Jm1) abstractC9219Km13;
                                c6768ia.m30346e(f13, c9165Jm1.f7418c);
                                f14 = c9165Jm1.f7418c;
                            } else if (abstractC9219Km13 instanceof C8733Bm1) {
                                C8733Bm1 c8733Bm1 = (C8733Bm1) abstractC9219Km13;
                                path3.rCubicTo(c8733Bm1.f1285c, c8733Bm1.f1286d, c8733Bm1.f1287e, c8733Bm1.f1288f, c8733Bm1.f1289g, c8733Bm1.f1290h);
                                f11 = c8733Bm1.f1287e + f13;
                                f12 = c8733Bm1.f1288f + f14;
                                f13 += c8733Bm1.f1289g;
                                f9 = c8733Bm1.f1290h;
                            } else {
                                if (abstractC9219Km13 instanceof C13279tm1) {
                                    C13279tm1 c13279tm1 = (C13279tm1) abstractC9219Km13;
                                    path3.cubicTo(c13279tm1.f57990c, c13279tm1.f57991d, c13279tm1.f57992e, c13279tm1.f57993f, c13279tm1.f57994g, c13279tm1.f57995h);
                                    f11 = c13279tm1.f57992e;
                                    f12 = c13279tm1.f57993f;
                                    f5 = c13279tm1.f57994g;
                                    f6 = c13279tm1.f57995h;
                                } else if (abstractC9219Km13 instanceof C9003Gm1) {
                                    if (abstractC9219Km12.f8190a) {
                                        f8 = f14 - f12;
                                        f7 = f13 - f11;
                                    } else {
                                        f7 = f10;
                                        f8 = f7;
                                    }
                                    C9003Gm1 c9003Gm1 = (C9003Gm1) abstractC9219Km13;
                                    path3.rCubicTo(f7, f8, c9003Gm1.f5233c, c9003Gm1.f5234d, c9003Gm1.f5235e, c9003Gm1.f5236f);
                                    f11 = c9003Gm1.f5233c + f13;
                                    f12 = c9003Gm1.f5234d + f14;
                                    f13 += c9003Gm1.f5235e;
                                    f9 = c9003Gm1.f5236f;
                                } else if (abstractC9219Km13 instanceof C14093ym1) {
                                    if (abstractC9219Km12.f8190a) {
                                        float f25 = 2;
                                        f13 = (f13 * f25) - f11;
                                        f14 = (f25 * f14) - f12;
                                    }
                                    C14093ym1 c14093ym1 = (C14093ym1) abstractC9219Km13;
                                    path3.cubicTo(f13, f14, c14093ym1.f61412c, c14093ym1.f61413d, c14093ym1.f61414e, c14093ym1.f61415f);
                                    f11 = c14093ym1.f61412c;
                                    f12 = c14093ym1.f61413d;
                                    f5 = c14093ym1.f61414e;
                                    f6 = c14093ym1.f61415f;
                                } else {
                                    if (abstractC9219Km13 instanceof C8949Fm1) {
                                        C8949Fm1 c8949Fm1 = (C8949Fm1) abstractC9219Km13;
                                        float f26 = c8949Fm1.f4513c;
                                        float f27 = c8949Fm1.f4516f;
                                        float f28 = c8949Fm1.f4515e;
                                        float f29 = c8949Fm1.f4514d;
                                        path3.rQuadTo(f26, f29, f28, f27);
                                        float f30 = c8949Fm1.f4513c + f13;
                                        f4 = f29 + f14;
                                        f13 += f28;
                                        f14 += f27;
                                        f11 = f30;
                                        path = path3;
                                    } else if (abstractC9219Km13 instanceof C13931xm1) {
                                        C13931xm1 c13931xm1 = (C13931xm1) abstractC9219Km13;
                                        float f31 = c13931xm1.f60593c;
                                        float f32 = c13931xm1.f60596f;
                                        float f33 = c13931xm1.f60595e;
                                        f4 = c13931xm1.f60594d;
                                        path3.quadTo(f31, f4, f33, f32);
                                        f11 = c13931xm1.f60593c;
                                        path = path3;
                                        f14 = f32;
                                        f13 = f33;
                                    } else {
                                        if (abstractC9219Km13 instanceof C9057Hm1) {
                                            if (abstractC9219Km12.f8191b) {
                                                f2 = f13 - f11;
                                                f3 = f14 - f12;
                                            } else {
                                                f2 = f10;
                                                f3 = f2;
                                            }
                                            C9057Hm1 c9057Hm1 = (C9057Hm1) abstractC9219Km13;
                                            float f34 = c9057Hm1.f5974c;
                                            float f35 = c9057Hm1.f5975d;
                                            path3.rQuadTo(f2, f3, f34, f35);
                                            float f36 = f2 + f13;
                                            float f37 = f3 + f14;
                                            f13 += c9057Hm1.f5974c;
                                            f14 += f35;
                                            path = path3;
                                            f12 = f37;
                                            i = size;
                                            f = f10;
                                            i2 = i3;
                                            abstractC9219Km1 = abstractC9219Km13;
                                            f11 = f36;
                                        } else if (abstractC9219Km13 instanceof C14255zm1) {
                                            if (abstractC9219Km12.f8191b) {
                                                float f38 = 2;
                                                f13 = (f13 * f38) - f11;
                                                f14 = (f38 * f14) - f12;
                                            }
                                            C14255zm1 c14255zm1 = (C14255zm1) abstractC9219Km13;
                                            float f39 = c14255zm1.f62025c;
                                            float f40 = c14255zm1.f62026d;
                                            path3.quadTo(f13, f14, f39, f40);
                                            float f41 = f14;
                                            f14 = f40;
                                            f12 = f41;
                                            path = path3;
                                            i = size;
                                            f = f10;
                                            i2 = i3;
                                            f11 = f13;
                                            abstractC9219Km1 = abstractC9219Km13;
                                            f13 = c14255zm1.f62025c;
                                        } else if (abstractC9219Km13 instanceof C8679Am1) {
                                            C8679Am1 c8679Am1 = (C8679Am1) abstractC9219Km13;
                                            float f42 = c8679Am1.f507h + f13;
                                            float f43 = c8679Am1.f508i + f14;
                                            double d = c8679Am1.f502c;
                                            double d2 = c8679Am1.f503d;
                                            double d3 = c8679Am1.f504e;
                                            boolean z2 = c8679Am1.f505f;
                                            boolean z3 = c8679Am1.f506g;
                                            path = path3;
                                            i2 = i3;
                                            f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                                            i = size;
                                            c6768ia = c6768ia;
                                            m1109v(c6768ia, f13, f14, f42, f43, d, d2, d3, z2, z3);
                                            f11 = f42;
                                            f13 = f11;
                                            f12 = f43;
                                            f14 = f12;
                                            abstractC9219Km1 = abstractC9219Km13;
                                        } else {
                                            path = path3;
                                            i = size;
                                            f = f10;
                                            i2 = i3;
                                            if (!(abstractC9219Km13 instanceof C12953rm1)) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            C12953rm1 c12953rm1 = (C12953rm1) abstractC9219Km13;
                                            float f44 = c12953rm1.f56450h;
                                            float f45 = c12953rm1.f56451i;
                                            abstractC9219Km1 = abstractC9219Km13;
                                            c6768ia = c6768ia;
                                            m1109v(c6768ia, f13, f14, f44, f45, c12953rm1.f56445c, c12953rm1.f56446d, c12953rm1.f56447e, c12953rm1.f56448f, c12953rm1.f56449g);
                                            f11 = c12953rm1.f56450h;
                                            f13 = f11;
                                            f12 = f45;
                                        }
                                        i3 = i2 + 1;
                                        list2 = list;
                                        path3 = path;
                                        size = i;
                                        abstractC9219Km12 = abstractC9219Km1;
                                        f10 = f;
                                    }
                                    f12 = f4;
                                }
                                f14 = f6;
                                path = path3;
                                f13 = f5;
                            }
                            f14 += f9;
                        }
                        path = path3;
                    }
                    i = size;
                    f = f10;
                    i2 = i3;
                }
                abstractC9219Km1 = abstractC9219Km13;
                i3 = i2 + 1;
                list2 = list;
                path3 = path;
                size = i;
                abstractC9219Km12 = abstractC9219Km1;
                f10 = f;
            }
            f14 = f12;
            i3 = i2 + 1;
            list2 = list;
            path3 = path;
            size = i;
            abstractC9219Km12 = abstractC9219Km1;
            f10 = f;
        }
    }

    /* renamed from: j */
    public static final C0178Ch m1093j(AbstractC13206tI0 abstractC13206tI0) {
        C10324bg2 c10324bg2;
        AbstractC10379bz0.m10865q(abstractC13206tI0, "type");
        if (AbstractC14007yB2.m36006J(abstractC13206tI0)) {
            C0178Ch m1093j = m1093j(AbstractC14007yB2.m36010N(abstractC13206tI0));
            C0178Ch m1093j2 = m1093j(AbstractC14007yB2.m36025c0(abstractC13206tI0));
            return new C0178Ch(AbstractC11188gw2.m29875H(AbstractC11621je0.m31696y(AbstractC14007yB2.m36010N((AbstractC13206tI0) m1093j.f2141a), AbstractC14007yB2.m36025c0((AbstractC13206tI0) m1093j2.f2141a)), abstractC13206tI0), AbstractC11188gw2.m29875H(AbstractC11621je0.m31696y(AbstractC14007yB2.m36010N((AbstractC13206tI0) m1093j.f2142b), AbstractC14007yB2.m36025c0((AbstractC13206tI0) m1093j2.f2142b)), abstractC13206tI0));
        }
        InterfaceC11466ig2 mo362r0 = abstractC13206tI0.mo362r0();
        boolean z = true;
        if (abstractC13206tI0.mo362r0() instanceof InterfaceC0191Cu) {
            AbstractC10379bz0.m10863o(mo362r0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor");
            Ig2 mo1041a = ((InterfaceC0191Cu) mo362r0).mo1041a();
            AbstractC13206tI0 mo3231b = mo1041a.mo3231b();
            AbstractC10379bz0.m10864p(mo3231b, "getType(...)");
            AbstractC13206tI0 m7395h = Ug2.m7395h(mo3231b, abstractC13206tI0.mo363t0());
            int ordinal = mo1041a.mo3230a().ordinal();
            if (ordinal == 1) {
                return new C0178Ch(m7395h, Uv2.m7473E(abstractC13206tI0).m30019p());
            }
            if (ordinal == 2) {
                return new C0178Ch(Ug2.m7395h(Uv2.m7473E(abstractC13206tI0).m30018o(), abstractC13206tI0.mo363t0()), m7395h);
            }
            throw new AssertionError("Only nontrivial projections should have been captured, not: " + mo1041a);
        }
        if (abstractC13206tI0.mo360l0().isEmpty() || abstractC13206tI0.mo360l0().size() != mo362r0.getParameters().size()) {
            return new C0178Ch(abstractC13206tI0, abstractC13206tI0);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List mo360l0 = abstractC13206tI0.mo360l0();
        List parameters = mo362r0.getParameters();
        AbstractC10379bz0.m10864p(parameters, "getParameters(...)");
        Iterator it = AbstractC8207tz.m34782A1(mo360l0, parameters).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            Ig2 ig2 = (Ig2) pair.f51157a;
            Eg2 eg2 = (Eg2) pair.f51158b;
            AbstractC10379bz0.m10862n(eg2);
            Rl2 mo1944s = eg2.mo1944s();
            if (mo1944s == null) {
                Qg2.m6072a(35);
                throw null;
            }
            if (ig2 == null) {
                Qg2.m6072a(36);
                throw null;
            }
            Qg2 qg2 = Qg2.f12593b;
            int ordinal2 = (ig2.mo3232c() ? Rl2.f13335e : Qg2.m6073b(mo1944s, ig2.mo3230a())).ordinal();
            if (ordinal2 == 0) {
                AbstractC13206tI0 mo3231b2 = ig2.mo3231b();
                AbstractC10379bz0.m10864p(mo3231b2, "getType(...)");
                AbstractC13206tI0 mo3231b3 = ig2.mo3231b();
                AbstractC10379bz0.m10864p(mo3231b3, "getType(...)");
                c10324bg2 = new C10324bg2(eg2, mo3231b2, mo3231b3);
            } else if (ordinal2 == 1) {
                AbstractC13206tI0 mo3231b4 = ig2.mo3231b();
                AbstractC10379bz0.m10864p(mo3231b4, "getType(...)");
                KU1 m30019p = AbstractC0557IR.m3544e(eg2).m30019p();
                AbstractC10379bz0.m10864p(m30019p, "getNullableAnyType(...)");
                c10324bg2 = new C10324bg2(eg2, mo3231b4, m30019p);
            } else {
                if (ordinal2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                KU1 m30018o = AbstractC0557IR.m3544e(eg2).m30018o();
                AbstractC13206tI0 mo3231b5 = ig2.mo3231b();
                AbstractC10379bz0.m10864p(mo3231b5, "getType(...)");
                c10324bg2 = new C10324bg2(eg2, m30018o, mo3231b5);
            }
            if (ig2.mo3232c()) {
                arrayList.add(c10324bg2);
                arrayList2.add(c10324bg2);
            } else {
                C0178Ch m1093j3 = m1093j(c10324bg2.f21929b);
                AbstractC13206tI0 abstractC13206tI02 = (AbstractC13206tI0) m1093j3.f2141a;
                AbstractC13206tI0 abstractC13206tI03 = (AbstractC13206tI0) m1093j3.f2142b;
                C0178Ch m1093j4 = m1093j(c10324bg2.f21930c);
                AbstractC13206tI0 abstractC13206tI04 = (AbstractC13206tI0) m1093j4.f2141a;
                AbstractC13206tI0 abstractC13206tI05 = (AbstractC13206tI0) m1093j4.f2142b;
                Eg2 eg22 = c10324bg2.f21928a;
                C10324bg2 c10324bg22 = new C10324bg2(eg22, abstractC13206tI03, abstractC13206tI04);
                C10324bg2 c10324bg23 = new C10324bg2(eg22, abstractC13206tI02, abstractC13206tI05);
                arrayList.add(c10324bg22);
                arrayList2.add(c10324bg23);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C10324bg2 c10324bg24 = (C10324bg2) it2.next();
                c10324bg24.getClass();
                if (!InterfaceC13532vI0.f58956a.m4284b(c10324bg24.f21929b, c10324bg24.f21930c)) {
                    break;
                }
            }
        }
        z = false;
        return new C0178Ch(z ? Uv2.m7473E(abstractC13206tI0).m30018o() : m1073Y(abstractC13206tI0, arrayList), m1073Y(abstractC13206tI0, arrayList2));
    }

    /* renamed from: j0 */
    public static C7473jU m1094j0(Object obj) {
        return new C7473jU(obj.getClass().getSimpleName(), 24);
    }

    /* renamed from: k */
    public static WritableMap m1095k(AdjustAttribution adjustAttribution) {
        WritableMap createMap = Arguments.createMap();
        if (adjustAttribution == null) {
            return createMap;
        }
        String str = adjustAttribution.trackerToken;
        if (str == null) {
            str = "";
        }
        createMap.putString("trackerToken", str);
        String str2 = adjustAttribution.trackerName;
        if (str2 == null) {
            str2 = "";
        }
        createMap.putString("trackerName", str2);
        String str3 = adjustAttribution.network;
        if (str3 == null) {
            str3 = "";
        }
        createMap.putString("network", str3);
        String str4 = adjustAttribution.campaign;
        if (str4 == null) {
            str4 = "";
        }
        createMap.putString("campaign", str4);
        String str5 = adjustAttribution.adgroup;
        if (str5 == null) {
            str5 = "";
        }
        createMap.putString("adgroup", str5);
        String str6 = adjustAttribution.creative;
        if (str6 == null) {
            str6 = "";
        }
        createMap.putString("creative", str6);
        String str7 = adjustAttribution.clickLabel;
        if (str7 == null) {
            str7 = "";
        }
        createMap.putString("clickLabel", str7);
        String str8 = adjustAttribution.costType;
        if (str8 == null) {
            str8 = "";
        }
        createMap.putString("costType", str8);
        Double d = adjustAttribution.costAmount;
        createMap.putDouble("costAmount", (d == null || d.isNaN()) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : adjustAttribution.costAmount.doubleValue());
        String str9 = adjustAttribution.costCurrency;
        if (str9 == null) {
            str9 = "";
        }
        createMap.putString("costCurrency", str9);
        String str10 = adjustAttribution.jsonResponse;
        createMap.putString("jsonResponse", str10 != null ? str10.toString() : "");
        String str11 = adjustAttribution.fbInstallReferrer;
        createMap.putString("fbInstallReferrer", str11 != null ? str11 : "");
        return createMap;
    }

    /* renamed from: k0 */
    public static boolean m1096k0(int i, int i2, int i3, int i4) {
        return (i3 == 1 || i3 == 2 || (i3 == 4 && i != 2)) || (i4 == 1 || i4 == 2 || (i4 == 4 && i2 != 2));
    }

    /* renamed from: l */
    public static final int m1097l(long[] jArr, long j) {
        int length = jArr.length - 1;
        int i = 0;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            long j2 = jArr[i2];
            if (j > j2) {
                i = i2 + 1;
            } else {
                if (j >= j2) {
                    return i2;
                }
                length = i2 - 1;
            }
        }
        return -(i + 1);
    }

    /* renamed from: l0 */
    public static final Object m1098l0(long j, Function2 function2, AbstractC0017AF abstractC0017AF) {
        if (j <= 0) {
            throw new TimeoutCancellationException("Timed out immediately", null);
        }
        Object m1076a0 = m1076a0(new RunnableC9143Jb2(j, abstractC0017AF), function2);
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        return m1076a0;
    }

    /* renamed from: m */
    public static InterfaceC13999y90 m1099m(InterfaceC13999y90 interfaceC13999y90, int i) {
        EnumC6392cr enumC6392cr = EnumC6392cr.f42842a;
        if (i < 0 && i != -2 && i != -1) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ").toString());
        }
        if (i == -1) {
            enumC6392cr = EnumC6392cr.f42843b;
            i = 0;
        }
        int i2 = i;
        EnumC6392cr enumC6392cr2 = enumC6392cr;
        return interfaceC13999y90 instanceof InterfaceC12276nf0 ? Cg2.m1299N((InterfaceC12276nf0) interfaceC13999y90, null, i2, enumC6392cr2, 1) : new C0322Ev(interfaceC13999y90, null, i2, enumC6392cr2, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: m0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m1100m0(long r6, kotlin.jvm.functions.Function2 r8, p000.InterfaceC8489yF r9) {
        /*
            boolean r0 = r9 instanceof p000.C9197Kb2
            if (r0 == 0) goto L13
            r0 = r9
            Kb2 r0 = (p000.C9197Kb2) r0
            int r1 = r0.f8068h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f8068h = r1
            goto L18
        L13:
            Kb2 r0 = new Kb2
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f8067g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f8068h
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            YE1 r6 = r0.f8066f
            p000.AbstractC13426uh0.m34954S(r9)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L29
            return r9
        L29:
            r7 = move-exception
            goto L57
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            p000.AbstractC13426uh0.m34954S(r9)
            r4 = 0
            int r9 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r9 > 0) goto L3d
            goto L5d
        L3d:
            YE1 r9 = new YE1
            r9.<init>()
            r0.f8066f = r9     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L55
            r0.f8068h = r3     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L55
            Jb2 r2 = new Jb2     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L55
            r2.<init>(r6, r0)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L55
            r9.f18428a = r2     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L55
            java.lang.Object r6 = m1076a0(r2, r8)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L55
            if (r6 != r1) goto L54
            return r1
        L54:
            return r6
        L55:
            r7 = move-exception
            r6 = r9
        L57:
            ZA0 r8 = r7.f51162a
            java.lang.Object r6 = r6.f18428a
            if (r8 != r6) goto L5f
        L5d:
            r6 = 0
            return r6
        L5f:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C90.m1100m0(long, kotlin.jvm.functions.Function2, yF):java.lang.Object");
    }

    /* renamed from: n */
    public static final C6553fH m1101n(String str, StackTraceElement[] stackTraceElementArr, long j) {
        String str2;
        StackTraceElement stackTraceElement;
        String str3;
        StringBuilder m4815v = AbstractC9327Mm1.m4815v(j, "Background main-thread block for ", "ms | ");
        StackTraceElement stackTraceElement2 = (StackTraceElement) AbstractC7626li.m32304w0(stackTraceElementArr);
        if (stackTraceElement2 == null || (str2 = stackTraceElement2.toString()) == null) {
            str2 = "unknown";
        }
        int length = stackTraceElementArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                stackTraceElement = null;
                break;
            }
            stackTraceElement = stackTraceElementArr[i];
            String className = stackTraceElement.getClassName();
            AbstractC10379bz0.m10864p(className, "getClassName(...)");
            if (E12.m1735v0(className, "com.onesignal", false)) {
                break;
            }
            i++;
        }
        if (stackTraceElement == null || (str3 = stackTraceElement.toString()) == null) {
            str3 = "none";
        }
        m4815v.append("top=" + str2 + "|onesignal=" + str3);
        String sb = m4815v.toString();
        return new C6553fH(str, "BackgroundMainThreadBlockException", sb, m1056H("BackgroundMainThreadBlockException", sb, stackTraceElementArr));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0082 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.io.Serializable m1102o(p000.AbstractC0017AF r5, p000.InterfaceC13999y90 r6, p000.A90 r7) {
        /*
            boolean r0 = r5 instanceof p000.L90
            if (r0 == 0) goto L13
            r0 = r5
            L90 r0 = (p000.L90) r0
            int r1 = r0.f8456h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f8456h = r1
            goto L18
        L13:
            L90 r0 = new L90
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f8455g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f8456h
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            YE1 r6 = r0.f8454f
            p000.AbstractC13426uh0.m34954S(r5)     // Catch: java.lang.Throwable -> L29
            goto L4b
        L29:
            r5 = move-exception
            goto L51
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            p000.AbstractC13426uh0.m34954S(r5)
            YE1 r5 = new YE1
            r5.<init>()
            WU r2 = new WU     // Catch: java.lang.Throwable -> L4d
            r2.<init>(r7, r5)     // Catch: java.lang.Throwable -> L4d
            r0.f8454f = r5     // Catch: java.lang.Throwable -> L4d
            r0.f8456h = r3     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r5 = r6.collect(r2, r0)     // Catch: java.lang.Throwable -> L4d
            if (r5 != r1) goto L4b
            return r1
        L4b:
            r5 = 0
            return r5
        L4d:
            r6 = move-exception
            r4 = r6
            r6 = r5
            r5 = r4
        L51:
            java.lang.Object r6 = r6.f18428a
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            if (r6 == 0) goto L5d
            boolean r7 = r6.equals(r5)
            if (r7 != 0) goto L7f
        L5d:
            HG r7 = r0.get$context()
            V81 r0 = p000.V81.f16067h
            FG r7 = r7.get(r0)
            ZA0 r7 = (p000.ZA0) r7
            if (r7 == 0) goto L80
            boolean r0 = r7.mo8853Q()
            if (r0 != 0) goto L72
            goto L80
        L72:
            java.util.concurrent.CancellationException r7 = r7.mo8855g()
            if (r7 == 0) goto L80
            boolean r7 = r7.equals(r5)
            if (r7 != 0) goto L7f
            goto L80
        L7f:
            throw r5
        L80:
            if (r6 != 0) goto L83
            return r5
        L83:
            boolean r7 = r5 instanceof java.util.concurrent.CancellationException
            if (r7 == 0) goto L8b
            m1089h(r6, r5)
            throw r6
        L8b:
            m1089h(r5, r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C90.m1102o(AF, y90, A90):java.io.Serializable");
    }

    /* renamed from: p */
    public static final C12405oP1 m1103p(C12405oP1 c12405oP1, C0997Ow c0997Ow, int i) {
        return new C12405oP1(((C10738e92) c0997Ow.f11263e).m29010a(i), i, c12405oP1.f53973c);
    }

    /* renamed from: q */
    public static int m1104q(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    /* renamed from: r */
    public static final Object m1105r(InterfaceC13999y90 interfaceC13999y90, InterfaceC8489yF interfaceC8489yF) {
        Object collect = interfaceC13999y90.collect(C13511v91.f58874a, interfaceC8489yF);
        return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
    }

    /* renamed from: s */
    public static final Object m1106s(InterfaceC13999y90 interfaceC13999y90, Function2 function2, P32 p32) {
        Object m1105r = m1105r(m1099m(m1068T(interfaceC13999y90, function2), 0), p32);
        return m1105r == EnumC1281TG.f14601a ? m1105r : Ti2.f14964a;
    }

    /* renamed from: t */
    public static List m1107t(ReactApplicationContext reactApplicationContext) {
        LinkProperties linkProperties;
        ConnectivityManager connectivityManager = (ConnectivityManager) reactApplicationContext.getSystemService("connectivity");
        if (connectivityManager == null) {
            throw new IllegalStateException("ConnectivityManager is unavailable");
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null || (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) == null) {
            return C12994s00.f56619a;
        }
        List<InetAddress> dnsServers = linkProperties.getDnsServers();
        AbstractC10379bz0.m10864p(dnsServers, "getDnsServers(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = dnsServers.iterator();
        while (it.hasNext()) {
            String hostAddress = ((InetAddress) it.next()).getHostAddress();
            if (hostAddress != null) {
                arrayList.add(hostAddress);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((String) next).length() > 0) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList(AbstractC8272uz.m35021t0(arrayList2, 10));
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(AbstractC13814x12.m35620f1((String) it3.next(), '%'));
        }
        return AbstractC8207tz.m34791M0(arrayList3);
    }

    /* renamed from: u */
    public static final InterfaceC13999y90 m1108u(InterfaceC13999y90 interfaceC13999y90) {
        if (interfaceC13999y90 instanceof InterfaceC10711e02) {
            return interfaceC13999y90;
        }
        if (!(interfaceC13999y90 instanceof C1556XU)) {
            return new C1556XU(interfaceC13999y90);
        }
        ((C1556XU) interfaceC13999y90).getClass();
        return interfaceC13999y90;
    }

    /* renamed from: v */
    public static final void m1109v(InterfaceC11809km1 interfaceC11809km1, double d, double d2, double d3, double d4, double d5, double d6, double d7, boolean z, boolean z2) {
        double d8;
        double d9;
        double d10 = d5;
        double d11 = (d7 / 180) * 3.141592653589793d;
        double cos = Math.cos(d11);
        double sin = Math.sin(d11);
        double d12 = ((d2 * sin) + (d * cos)) / d10;
        double d13 = ((d2 * cos) + ((-d) * sin)) / d6;
        double d14 = ((d4 * sin) + (d3 * cos)) / d10;
        double d15 = ((d4 * cos) + ((-d3) * sin)) / d6;
        double d16 = d12 - d14;
        double d17 = d13 - d15;
        double d18 = 2;
        double d19 = (d12 + d14) / d18;
        double d20 = (d13 + d15) / d18;
        double d21 = (d17 * d17) + (d16 * d16);
        if (d21 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return;
        }
        double d22 = (1.0d / d21) - 0.25d;
        if (d22 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            double sqrt = (float) (Math.sqrt(d21) / 1.99999d);
            m1109v(interfaceC11809km1, d, d2, d3, d4, d10 * sqrt, d6 * sqrt, d7, z, z2);
            return;
        }
        double sqrt2 = Math.sqrt(d22);
        double d23 = d16 * sqrt2;
        double d24 = sqrt2 * d17;
        if (z == z2) {
            d8 = d19 - d24;
            d9 = d20 + d23;
        } else {
            d8 = d19 + d24;
            d9 = d20 - d23;
        }
        double atan2 = Math.atan2(d13 - d9, d12 - d8);
        double atan22 = Math.atan2(d15 - d9, d14 - d8) - atan2;
        if (z2 != (atan22 >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
            atan22 = atan22 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? atan22 - 6.283185307179586d : atan22 + 6.283185307179586d;
        }
        double d25 = d8 * d10;
        double d26 = d9 * d6;
        double d27 = (d25 * cos) - (d26 * sin);
        double d28 = (d26 * cos) + (d25 * sin);
        double d29 = 4;
        int ceil = (int) Math.ceil(Math.abs((atan22 * d29) / 3.141592653589793d));
        double cos2 = Math.cos(d11);
        double sin2 = Math.sin(d11);
        double cos3 = Math.cos(atan2);
        double sin3 = Math.sin(atan2);
        double d30 = atan22;
        double d31 = -d10;
        double d32 = d31 * cos2;
        double d33 = d6 * sin2;
        double d34 = (d32 * sin3) - (d33 * cos3);
        double d35 = d31 * sin2;
        double d36 = d6 * cos2;
        double d37 = (cos3 * d36) + (sin3 * d35);
        double d38 = d30 / ceil;
        double d39 = d2;
        double d40 = d37;
        double d41 = d34;
        int i = 0;
        double d42 = atan2;
        double d43 = d;
        while (i < ceil) {
            double d44 = d42 + d38;
            double sin4 = Math.sin(d44);
            double cos4 = Math.cos(d44);
            double m4797d = AbstractC9327Mm1.m4797d(d10, cos2, cos4, d27) - (d33 * sin4);
            double d45 = sin2;
            double m4797d2 = (d36 * sin4) + AbstractC9327Mm1.m4797d(d5, d45, cos4, d28);
            double d46 = (d32 * sin4) - (d33 * cos4);
            double d47 = (cos4 * d36) + (sin4 * d35);
            double d48 = d44 - d42;
            double tan = Math.tan(d48 / d18);
            double d49 = d29;
            double sqrt3 = ((Math.sqrt(AbstractC9327Mm1.m4797d(tan, 3.0d, tan, d49)) - 1) * Math.sin(d48)) / 3;
            ((C6768ia) interfaceC11809km1).f47186a.cubicTo((float) ((d41 * sqrt3) + d43), (float) ((d40 * sqrt3) + d39), (float) (m4797d - (sqrt3 * d46)), (float) (m4797d2 - (sqrt3 * d47)), (float) m4797d, (float) m4797d2);
            i++;
            d27 = d27;
            d43 = m4797d;
            d39 = m4797d2;
            ceil = ceil;
            d29 = d49;
            d42 = d44;
            sin2 = d45;
            d41 = d46;
            d40 = d47;
            d10 = d5;
        }
    }

    /* renamed from: w */
    public static final Object m1110w(AbstractC0017AF abstractC0017AF, InterfaceC13999y90 interfaceC13999y90, A90 a90) {
        if (a90 instanceof C13081sa2) {
            throw ((C13081sa2) a90).f57071a;
        }
        Object collect = interfaceC13999y90.collect(a90, abstractC0017AF);
        return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
    }

    /* renamed from: x */
    public static final C12569pP1 m1111x(C12569pP1 c12569pP1, C11437iV1 c11437iV1) {
        C0997Ow c0997Ow = (C0997Ow) c11437iV1.f47149d;
        if (c12569pP1 != null) {
            C12405oP1 c12405oP1 = c12569pP1.f54799a;
            long j = c12405oP1.f53973c;
            C12405oP1 c12405oP12 = c12569pP1.f54800b;
            if (j != c12405oP12.f53973c) {
                boolean z = c12569pP1.f54801c;
                if ((z ? c12405oP1 : c12405oP12).f53972b != 0) {
                    return c12569pP1;
                }
                if (z) {
                    c12405oP1 = c12405oP12;
                }
                if (((C10738e92) c0997Ow.f11263e).f43865a.f19049a.f59823b.length() != c12405oP1.f53972b) {
                    return c12569pP1;
                }
            } else if (c12405oP1.f53972b != c12405oP12.f53972b) {
                return c12569pP1;
            }
        }
        String str = ((C10738e92) c0997Ow.f11263e).f43865a.f19049a.f59823b;
        C12569pP1 c12569pP12 = (C12569pP1) c11437iV1.f47148c;
        boolean z2 = c11437iV1.f47147b;
        if (c12569pP12 == null || str.length() == 0) {
            return c12569pP1;
        }
        String str2 = ((C10738e92) c0997Ow.f11263e).f43865a.f19049a.f59823b;
        int i = c0997Ow.f11260b;
        int length = str2.length();
        if (i == 0) {
            int m33616J = AbstractC12776qh2.m33616J(0, str2);
            return z2 ? C12569pP1.m33222a(c12569pP1, m1103p(c12569pP1.f54799a, c0997Ow, m33616J), null, true, 2) : C12569pP1.m33222a(c12569pP1, null, m1103p(c12569pP1.f54800b, c0997Ow, m33616J), false, 1);
        }
        if (i == length) {
            int m33622P = AbstractC12776qh2.m33622P(length, str2);
            return z2 ? C12569pP1.m33222a(c12569pP1, m1103p(c12569pP1.f54799a, c0997Ow, m33622P), null, false, 2) : C12569pP1.m33222a(c12569pP1, null, m1103p(c12569pP1.f54800b, c0997Ow, m33622P), true, 1);
        }
        boolean z3 = c12569pP12.f54801c;
        int m33622P2 = z2 ^ z3 ? AbstractC12776qh2.m33622P(i, str2) : AbstractC12776qh2.m33616J(i, str2);
        return z2 ? C12569pP1.m33222a(c12569pP1, m1103p(c12569pP1.f54799a, c0997Ow, m33622P2), null, z3, 2) : C12569pP1.m33222a(c12569pP1, null, m1103p(c12569pP1.f54800b, c0997Ow, m33622P2), z3, 1);
    }

    /* renamed from: y */
    public static boolean m1112y(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: z */
    public static int m1113z(int i, byte[] bArr) {
        byte b;
        while (i < bArr.length && (b = bArr[i]) != 10) {
            if (Character.isDigit(b)) {
                int i2 = i + 1;
                while (i2 < bArr.length && Character.isDigit(bArr[i2])) {
                    i2++;
                }
                return Integer.parseInt(new String(bArr, 0, i, i2 - i));
            }
            i++;
        }
        return -1;
    }
}

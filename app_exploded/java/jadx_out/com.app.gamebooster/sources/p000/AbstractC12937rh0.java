package p000;

import android.app.AppOpsManager;
import android.content.Context;
import android.database.Cursor;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.Process;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.HandwritingGesture;
import android.widget.TextView;
import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.common.C1848C;
import com.facebook.react.bridge.SoftAssertions;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.protobuf.InvalidProtocolBufferException;
import com.ironsource.C5126m4;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: rh0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC12937rh0 {

    /* renamed from: a */
    public static final C7621ld f56325a = new C7621ld(Float.POSITIVE_INFINITY);

    /* renamed from: b */
    public static final C7687md f56326b = new C7687md(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* renamed from: c */
    public static final C7750nd f56327c = new C7750nd(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* renamed from: d */
    public static final C7821od f56328d = new C7821od(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* renamed from: e */
    public static final C7621ld f56329e = new C7621ld(Float.NEGATIVE_INFINITY);

    /* renamed from: f */
    public static final C7687md f56330f = new C7687md(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* renamed from: g */
    public static final C7750nd f56331g = new C7750nd(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* renamed from: h */
    public static final C7821od f56332h = new C7821od(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* renamed from: i */
    public static final Class[] f56333i = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    /* renamed from: j */
    public static final C10084a91 f56334j = new C10084a91();

    /* renamed from: k */
    public static final C10737e91 f56335k = new C10737e91();

    /* renamed from: l */
    public static final C10900f91 f56336l = new C10900f91();

    /* renamed from: m */
    public static final Object f56337m = new Object();

    /* renamed from: n */
    public static volatile Q71 f56338n;

    /* renamed from: o */
    public static volatile K71 f56339o;

    /* renamed from: A */
    public static final IH1 m33893A(C10738e92 c10738e92, int i) {
        Z82 z82 = c10738e92.f43865a;
        S21 s21 = c10738e92.f43866b;
        if (z82.f19049a.f59823b.length() != 0) {
            int m6609d = s21.m6609d(i);
            if ((i != 0 && m6609d == s21.m6609d(i - 1)) || (i != z82.f19049a.f59823b.length() && m6609d == s21.m6609d(i + 1))) {
                return c10738e92.m29010a(i);
            }
        }
        return c10738e92.m29017h(i);
    }

    /* renamed from: B */
    public static final void m33894B() {
        throw new IllegalStateException("Invalid applier");
    }

    /* renamed from: C */
    public static final boolean m33895C(LayoutNode layoutNode) {
        int ordinal = layoutNode.f20652H.f61009d.ordinal();
        if (ordinal == 0) {
            return false;
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                return false;
            }
            if (ordinal != 3) {
                if (ordinal != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                LayoutNode m9509w = layoutNode.m9509w();
                if (m9509w != null) {
                    return m33895C(m9509w);
                }
                throw new IllegalArgumentException("no parent for idle node");
            }
        }
        return true;
    }

    /* renamed from: D */
    public static boolean m33896D(byte b) {
        return b > -65;
    }

    /* renamed from: E */
    public static final InterfaceC11202h11 m33897E(InterfaceC11202h11 interfaceC11202h11, InterfaceC10425cF0 interfaceC10425cF0, ZL0 zl0, EnumC8937Fg1 enumC8937Fg1, boolean z) {
        return interfaceC11202h11.then(new C10439cM0(interfaceC10425cF0, zl0, enumC8937Fg1, z));
    }

    /* renamed from: F */
    public static final long m33898F(long j, long j2, float f) {
        float m29056a0 = AbstractC6490eM.m29056a0(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 >> 32)), f);
        float m29056a02 = AbstractC6490eM.m29056a0(Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 & 4294967295L)), f);
        return (Float.floatToRawIntBits(m29056a0) << 32) | (Float.floatToRawIntBits(m29056a02) & 4294967295L);
    }

    /* renamed from: G */
    public static Fc2 m33899G(int i, int i2, Gc2 gc2, MotionEvent motionEvent, long j, float f, float f2, C14213zX1 c14213zX1) {
        AbstractC10379bz0.m10865q(c14213zX1, "touchEventCoalescingKeyHelper");
        SparseIntArray sparseIntArray = (SparseIntArray) c14213zX1.f61867a;
        Fc2 fc2 = (Fc2) Fc2.f4394f.mo3940b();
        if (fc2 == null) {
            fc2 = new Fc2();
        }
        R81.m6236m(motionEvent);
        fc2.init(i, i2, motionEvent.getEventTime());
        short s = 0;
        SoftAssertions.assertCondition(j != Long.MIN_VALUE, "Gesture start time must be initialized");
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            sparseIntArray.put((int) j, 0);
        } else if (action == 1) {
            sparseIntArray.delete((int) j);
        } else if (action == 2) {
            int i3 = sparseIntArray.get((int) j, -1);
            if (i3 == -1) {
                throw new RuntimeException("Tried to get non-existent cookie");
            }
            s = (short) (i3 & 65535);
        } else if (action == 3) {
            sparseIntArray.delete((int) j);
        } else if (action == 5 || action == 6) {
            int i4 = (int) j;
            int i5 = sparseIntArray.get(i4, -1);
            if (i5 == -1) {
                throw new RuntimeException("Tried to increment non-existent cookie");
            }
            sparseIntArray.put(i4, i5 + 1);
        }
        fc2.f4395a = MotionEvent.obtain(motionEvent);
        fc2.f4396b = gc2;
        fc2.f4397c = s;
        fc2.f4398d = f;
        fc2.f4399e = f2;
        return fc2;
    }

    /* renamed from: H */
    public static void m33900H(long j, C8380wd c8380wd, boolean z, C11599jV0 c11599jV0) {
        if (z) {
            int i = C13512v92.f58876c;
            int i2 = (int) (j >> 32);
            int i3 = (int) (j & 4294967295L);
            int codePointBefore = i2 > 0 ? Character.codePointBefore(c8380wd, i2) : 10;
            int codePointAt = i3 < c8380wd.f59823b.length() ? Character.codePointAt(c8380wd, i3) : 10;
            if (AbstractC13100sh0.m34338N(codePointBefore) && (AbstractC13100sh0.m34337M(codePointAt) || AbstractC13100sh0.m34336L(codePointAt))) {
                do {
                    i2 -= Character.charCount(codePointBefore);
                    if (i2 == 0) {
                        break;
                    } else {
                        codePointBefore = Character.codePointBefore(c8380wd, i2);
                    }
                } while (AbstractC13100sh0.m34338N(codePointBefore));
                j = AbstractC10369bv2.m10785g(i2, i3);
            } else if (AbstractC13100sh0.m34338N(codePointAt) && (AbstractC13100sh0.m34337M(codePointBefore) || AbstractC13100sh0.m34336L(codePointBefore))) {
                do {
                    i3 += Character.charCount(codePointAt);
                    if (i3 == c8380wd.f59823b.length()) {
                        break;
                    } else {
                        codePointAt = Character.codePointAt(c8380wd, i3);
                    }
                } while (AbstractC13100sh0.m34338N(codePointAt));
                j = AbstractC10369bv2.m10785g(i2, i3);
            }
        }
        int i4 = (int) (4294967295L & j);
        c11599jV0.invoke(new C13269tj0(new InterfaceC6572fZ[]{new C10779eS1(i4, i4), new C1355UQ(C13512v92.m35089d(j), 0)}));
    }

    /* renamed from: I */
    public static final String m33901I(File file) {
        AbstractC10379bz0.m10865q(file, "root");
        new File(file, "data").mkdirs();
        m33925s(new File(file, "logs"));
        m33925s(new File(file, "rules"));
        new File(file, "logs").mkdirs();
        new File(file, "rules").mkdirs();
        String absolutePath = file.getAbsolutePath();
        AbstractC10379bz0.m10864p(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    /* renamed from: J */
    public static final List m33902J(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex(Constants.MessagePayloadKeys.FROM);
        int columnIndex4 = cursor.getColumnIndex("to");
        XO0 m7534x = Uv2.m7534x();
        while (cursor.moveToNext()) {
            int i = cursor.getInt(columnIndex);
            int i2 = cursor.getInt(columnIndex2);
            String string = cursor.getString(columnIndex3);
            AbstractC10379bz0.m10864p(string, "cursor.getString(fromColumnIndex)");
            String string2 = cursor.getString(columnIndex4);
            AbstractC10379bz0.m10864p(string2, "cursor.getString(toColumnIndex)");
            m7534x.add(new C10563d52(i, string, i2, string2));
        }
        return AbstractC8207tz.m34818n1(Uv2.m7518n(m7534x));
    }

    /* renamed from: K */
    public static final C10726e52 m33903K(C10479ce0 c10479ce0, String str, boolean z) {
        Cursor mo11076V = c10479ce0.mo11076V("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = mo11076V.getColumnIndex("seqno");
            int columnIndex2 = mo11076V.getColumnIndex("cid");
            int columnIndex3 = mo11076V.getColumnIndex("name");
            int columnIndex4 = mo11076V.getColumnIndex("desc");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1) {
                TreeMap treeMap = new TreeMap();
                TreeMap treeMap2 = new TreeMap();
                while (mo11076V.moveToNext()) {
                    if (mo11076V.getInt(columnIndex2) >= 0) {
                        int i = mo11076V.getInt(columnIndex);
                        String string = mo11076V.getString(columnIndex3);
                        String str2 = mo11076V.getInt(columnIndex4) > 0 ? "DESC" : "ASC";
                        Integer valueOf = Integer.valueOf(i);
                        AbstractC10379bz0.m10864p(string, "columnName");
                        treeMap.put(valueOf, string);
                        treeMap2.put(Integer.valueOf(i), str2);
                    }
                }
                Collection values = treeMap.values();
                AbstractC10379bz0.m10864p(values, "columnsMap.values");
                List m34825u1 = AbstractC8207tz.m34825u1(values);
                Collection values2 = treeMap2.values();
                AbstractC10379bz0.m10864p(values2, "ordersMap.values");
                C10726e52 c10726e52 = new C10726e52(str, z, m34825u1, AbstractC8207tz.m34825u1(values2));
                mo11076V.close();
                return c10726e52;
            }
            mo11076V.close();
            return null;
        } finally {
        }
    }

    /* renamed from: L */
    public static final C6417dC m33904L(InterfaceC1537XB interfaceC1537XB) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29333U(206, AbstractC6613gC.f45432e);
        if (c6548fC.f44762S) {
            C11602jW1.m31540z(c6548fC.f44752I);
        }
        Object m29317D = c6548fC.m29317D();
        C13692wG1 c13692wG1 = m29317D instanceof C13692wG1 ? (C13692wG1) m29317D : null;
        if (c13692wG1 == null) {
            c13692wG1 = new CI1(new C2000cC(new C6417dC(c6548fC, c6548fC.f44763T, c6548fC.f44781q, c6548fC.f44746C, c6548fC.f44772h.f8500t)), -1);
            c6548fC.m29360k0(c13692wG1);
        }
        InterfaceC13529vG1 interfaceC13529vG1 = c13692wG1.f59620a;
        AbstractC10379bz0.m10863o(interfaceC13529vG1, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl.CompositionContextHolder");
        C6417dC c6417dC = ((C2000cC) interfaceC13529vG1).f22311a;
        c6417dC.f43235f.setValue(c6548fC.m29361l());
        c6548fC.m29367p(false);
        return c6417dC;
    }

    /* renamed from: N */
    public static final void m33905N(Object[] objArr, int i, int i2) {
        AbstractC10379bz0.m10865q(objArr, "<this>");
        while (i < i2) {
            objArr[i] = null;
            i++;
        }
    }

    /* renamed from: O */
    public static OA0 m33906O(Sg2 sg2, boolean z, C12560pL0 c12560pL0, int i) {
        boolean z2 = (i & 1) != 0 ? false : z;
        boolean z3 = (i & 2) == 0;
        if ((i & 4) != 0) {
            c12560pL0 = null;
        }
        return new OA0(sg2, z3, z2, c12560pL0 != null ? AbstractC13019s81.m34095f0(c12560pL0) : null, 34);
    }

    /* renamed from: a */
    public static C0844Mb m33907a(float f) {
        return new C0844Mb(Float.valueOf(f), AbstractC13100sh0.f57139b, Float.valueOf(0.01f), 8);
    }

    /* renamed from: b */
    public static final long m33908b(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    /* renamed from: c */
    public static final void m33909c(InterfaceC11202h11 interfaceC11202h11, final String str, String str2, final boolean z, boolean z2, final Function1 function1, InterfaceC1537XB interfaceC1537XB, final int i, final int i2) {
        String str3;
        int i3;
        boolean z3;
        int i4;
        final InterfaceC11202h11 interfaceC11202h112;
        final boolean z4;
        boolean z5;
        AbstractC10379bz0.m10865q(str, C5126m4.i.f35925G0);
        AbstractC10379bz0.m10865q(function1, "onCheckedChange");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1041877841);
        int i5 = i | 6 | (c6548fC.m29349f(str) ? 32 : 16);
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 = i5 | 384;
            str3 = str2;
        } else {
            str3 = str2;
            i3 = i5 | (c6548fC.m29349f(str3) ? 256 : 128);
        }
        int i7 = i3 | (c6548fC.m29351g(z) ? 2048 : 1024);
        int i8 = i2 & 16;
        if (i8 != 0) {
            i4 = i7 | 24576;
            z3 = z2;
        } else {
            z3 = z2;
            i4 = i7 | (c6548fC.m29351g(z3) ? 16384 : 8192);
        }
        int i9 = i4 | (c6548fC.m29353h(function1) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if (c6548fC.m29327O(i9 & 1, (74899 & i9) != 74898)) {
            String str4 = i6 != 0 ? null : str3;
            boolean z6 = i8 != 0 ? true : z3;
            N30 m10839V = AbstractC10379bz0.m10839V(c6548fC);
            C10713e11 c10713e11 = C10713e11.f43760a;
            InterfaceC11202h11 m9425d = AbstractC1783b.m9425d(c10713e11, 1.0f);
            SJ1 sj1 = AbstractC12840r30.f55919d;
            InterfaceC11202h11 m6242s = R81.m6242s(m9425d, sj1);
            long j = AbstractC11370i30.f46820c;
            InterfaceC11202h11 m2911J = H02.m2911J(AbstractC1676ZI.m8929h(AbstractC9028Gz0.m2901z(m6242s, C8604zz.m36408b(0.25f, j), AbstractC6490eM.f44028d), 1, C8604zz.m36408b(0.5f, j), sj1), AbstractC13492v30.f58822e, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2);
            V81 v81 = AbstractC0785Lh.f8811a;
            float f = AbstractC13492v30.f58821d;
            C11578jK1 m30281a = AbstractC11415iK1.m30281a(AbstractC0785Lh.m4472g(f), C14046yV0.f61201l, c6548fC, 54);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, m2911J);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C0039Ab c0039Ab = C1276TB.f14537f;
            C90.m1074Z(c6548fC, m30281a, c0039Ab);
            C0039Ab c0039Ab2 = C1276TB.f14536e;
            C90.m1074Z(c6548fC, m29361l, c0039Ab2);
            Integer valueOf = Integer.valueOf(hashCode);
            C0039Ab c0039Ab3 = C1276TB.f14538g;
            C90.m1064P(c6548fC, valueOf, c0039Ab3);
            C6734i3 c6734i3 = C1276TB.f14539h;
            C90.m1070V(c6548fC, c6734i3);
            C0039Ab c0039Ab4 = C1276TB.f14535d;
            C90.m1074Z(c6548fC, m34941E, c0039Ab4);
            if (1.0f <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                AbstractC12819qw0.m33730a("invalid weight; must be greater than zero");
            }
            InterfaceC11202h11 m2911J2 = H02.m2911J(new C10762eK0(1.0f, true), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, 1);
            boolean z7 = ((458752 & i9) == 131072) | ((i9 & 7168) == 2048);
            Object m29325L = c6548fC.m29325L();
            if (z7 || m29325L == C1472WB.f16785a) {
                m29325L = new C11533j30(function1, z, 0);
                c6548fC.m29358j0(m29325L);
            }
            InterfaceC11202h11 m34117r = AbstractC13019s81.m34117r(m2911J2, z6, null, null, (InterfaceC13254te0) m29325L, 14);
            boolean z8 = z6;
            C1734aA m8779a = AbstractC1655Yz.m8779a(AbstractC0785Lh.m4472g(AbstractC13492v30.f58820c), C14046yV0.f61203n, c6548fC, 6);
            int hashCode2 = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l2 = c6548fC.m29361l();
            InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(c6548fC, m34117r);
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m8779a, c0039Ab);
            C90.m1074Z(c6548fC, m29361l2, c0039Ab2);
            AbstractC8323vk.m35207r(hashCode2, c6548fC, c0039Ab3, c6548fC, c6734i3);
            C90.m1074Z(c6548fC, m34941E2, c0039Ab4);
            int i10 = i9 >> 3;
            V82.m7584b(str, null, AbstractC11370i30.f46824g, 0L, null, 0L, null, null, 0L, 0, false, 0, 0, AbstractC10379bz0.m10821D(m10839V, O30.f10616e), c6548fC, (i10 & 14) | 384, 0, 65530);
            c6548fC = c6548fC;
            if (str4 != null) {
                c6548fC.m29337Y(-1110226569);
                String str5 = str4;
                V82.m7584b(str5, null, AbstractC11370i30.f46823f, 0L, null, 0L, null, null, 0L, 0, false, 0, 0, AbstractC10379bz0.m10821D(m10839V, O30.f10614c), c6548fC, ((i9 >> 6) & 14) | 384, 0, 65530);
                str3 = str5;
                c6548fC = c6548fC;
                z5 = false;
            } else {
                str3 = str4;
                z5 = false;
                c6548fC.m29337Y(-1112598069);
            }
            c6548fC.m29367p(z5);
            c6548fC.m29367p(true);
            AbstractC10216az0.m10505a(null, z, function1, z8, c6548fC, ((i9 >> 6) & 112) | ((i9 >> 9) & 896) | (i10 & 7168));
            c6548fC.m29367p(true);
            z4 = z8;
            interfaceC11202h112 = c10713e11;
        } else {
            c6548fC.m29330R();
            interfaceC11202h112 = interfaceC11202h11;
            z4 = z3;
        }
        final String str6 = str3;
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new Function2(str, str6, z, z4, function1, i, i2) { // from class: k30

                /* renamed from: b */
                public final /* synthetic */ String f50563b;

                /* renamed from: c */
                public final /* synthetic */ String f50564c;

                /* renamed from: d */
                public final /* synthetic */ boolean f50565d;

                /* renamed from: e */
                public final /* synthetic */ boolean f50566e;

                /* renamed from: f */
                public final /* synthetic */ Function1 f50567f;

                /* renamed from: g */
                public final /* synthetic */ int f50568g;

                {
                    this.f50568g = i2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m1345r0 = Cg2.m1345r0(1);
                    AbstractC12937rh0.m33909c(InterfaceC11202h11.this, this.f50563b, this.f50564c, this.f50565d, this.f50566e, this.f50567f, (InterfaceC1537XB) obj, m1345r0, this.f50568g);
                    return Ti2.f14964a;
                }
            };
        }
    }

    /* renamed from: d */
    public static final long m33910d(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    /* renamed from: e */
    public static final void m33911e(long j, F92 f92, Function2 function2, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-716124955);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29347e(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29349f(f92) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29353h(function2) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            C1602YC c1602yc = V82.f16074a;
            AbstractC9028Gz0.m2873c(new C11021fv1[]{AbstractC0544IE.f6244a.mo1432a(new C8604zz(j)), c1602yc.mo1432a(((F92) c6548fC.m29357j(c1602yc)).m2123d(f92))}, function2, c6548fC, ((i2 >> 3) & 112) | 8);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C10858ev1(j, f92, function2, i, 0);
        }
    }

    /* renamed from: f */
    public static void m33912f(byte b, byte b2, byte b3, byte b4, char[] cArr, int i) {
        if (!m33896D(b2)) {
            if ((((b2 + 112) + (b << 28)) >> 30) == 0 && !m33896D(b3) && !m33896D(b4)) {
                int i2 = ((b & 7) << 18) | ((b2 & 63) << 12) | ((b3 & 63) << 6) | (b4 & 63);
                cArr[i] = (char) ((i2 >>> 10) + 55232);
                cArr[i + 1] = (char) ((i2 & 1023) + 56320);
                return;
            }
        }
        throw InvalidProtocolBufferException.m16643b();
    }

    /* renamed from: g */
    public static void m33913g(byte b, byte b2, char[] cArr, int i) {
        if (b < -62 || m33896D(b2)) {
            throw InvalidProtocolBufferException.m16643b();
        }
        cArr[i] = (char) (((b & 31) << 6) | (b2 & 63));
    }

    /* renamed from: h */
    public static void m33914h(byte b, byte b2, byte b3, char[] cArr, int i) {
        if (m33896D(b2) || ((b == -32 && b2 < -96) || ((b == -19 && b2 >= -96) || m33896D(b3)))) {
            throw InvalidProtocolBufferException.m16643b();
        }
        cArr[i] = (char) (((b & 15) << 12) | ((b2 & 63) << 6) | (b3 & 63));
    }

    /* renamed from: i */
    public static final View m33915i(AbstractC11039g11 abstractC11039g11) {
        En2 en2 = IK1.m3494s0(abstractC11039g11.getNode()).f20678p;
        View interopView = en2 != null ? en2.getInteropView() : null;
        if (interopView != null) {
            return interopView;
        }
        throw new IllegalStateException("Could not fetch interop view");
    }

    /* renamed from: j */
    public static final String m33916j(Object[] objArr, int i, int i2, AbstractC0465H1 abstractC0465H1) {
        StringBuilder sb = new StringBuilder((i2 * 3) + 2);
        sb.append(C5126m4.j.f36037d);
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i + i3];
            if (obj == abstractC0465H1) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append(C5126m4.j.f36039e);
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        return sb2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:160:0x028c, code lost:
    
        if (r8.f12950d == r6) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x010c, code lost:
    
        if (r4.f12950d == r8) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x06ad  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x06b4  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x06c4  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x06b0  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x06a7  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0116 A[SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m33917k(p000.C7725nE r40, p000.GO0 r41, java.util.ArrayList r42, int r43) {
        /*
            Method dump skipped, instructions count: 1779
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC12937rh0.m33917k(nE, GO0, java.util.ArrayList, int):void");
    }

    /* renamed from: l */
    public static final Boolean m33918l(boolean z) {
        return Boolean.valueOf(z);
    }

    /* renamed from: m */
    public static final Double m33919m(double d) {
        return new Double(d);
    }

    /* renamed from: n */
    public static final boolean m33920n(Object obj) {
        if (obj instanceof ZW1) {
            ZW1 zw1 = (ZW1) obj;
            if (zw1.mo4178c() == Y81.f18282g || zw1.mo4178c() == U81.f15242l || zw1.mo4178c() == C6505eZ.f44224h) {
                Object value = zw1.getValue();
                if (value == null) {
                    return true;
                }
                return m33920n(value);
            }
        } else {
            if ((obj instanceof InterfaceC8986Ge0) && (obj instanceof Serializable)) {
                return false;
            }
            for (int i = 0; i < 7; i++) {
                if (f56333i[i].isInstance(obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: o */
    public static int m33921o(Context context, String str) {
        int noteProxyOpNoThrow;
        int myPid = Process.myPid();
        int myUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, myPid, myUid) != -1) {
            String permissionToOp = AppOpsManager.permissionToOp(str);
            if (permissionToOp != null) {
                if (packageName == null) {
                    String[] packagesForUid = context.getPackageManager().getPackagesForUid(myUid);
                    if (packagesForUid != null && packagesForUid.length > 0) {
                        packageName = packagesForUid[0];
                    }
                }
                int myUid2 = Process.myUid();
                String packageName2 = context.getPackageName();
                if (myUid2 != myUid || !Objects.equals(packageName2, packageName)) {
                    noteProxyOpNoThrow = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(permissionToOp, packageName);
                } else if (Build.VERSION.SDK_INT >= 29) {
                    AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class);
                    noteProxyOpNoThrow = appOpsManager == null ? 1 : appOpsManager.checkOpNoThrow(permissionToOp, Binder.getCallingUid(), packageName);
                    if (noteProxyOpNoThrow == 0) {
                        noteProxyOpNoThrow = appOpsManager != null ? appOpsManager.checkOpNoThrow(permissionToOp, myUid, AbstractC0572Ig.m3632j(context)) : 1;
                    }
                } else {
                    noteProxyOpNoThrow = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(permissionToOp, packageName);
                }
                if (noteProxyOpNoThrow != 0) {
                    return -2;
                }
            }
            return 0;
        }
        return -1;
    }

    /* renamed from: p */
    public static final boolean m33922p(C11403iE1 c11403iE1, float f, float f2) {
        float f3 = c11403iE1.f47005a;
        if (f > c11403iE1.f47007c || f3 > f) {
            return false;
        }
        return f2 <= c11403iE1.f47008d && c11403iE1.f47006b <= f2;
    }

    /* renamed from: q */
    public static C13074sX1 m33923q(String str, UnsatisfiedLinkError unsatisfiedLinkError) {
        C13074sX1 c13074sX1;
        if (unsatisfiedLinkError.getMessage() == null || !unsatisfiedLinkError.getMessage().contains("ELF")) {
            Matcher matcher = Pattern.compile("\\P{ASCII}+").matcher(str);
            if (matcher.find()) {
                AbstractC6925S.m30769z("SoLoader", "Library name is corrupted, contains non-ASCII characters " + matcher.group());
                AbstractC12586pY0.m33284l("Corrupted lib name detected");
                c13074sX1 = new C12748qX1(str, "corrupted lib name: " + unsatisfiedLinkError.toString());
            } else {
                c13074sX1 = new C13074sX1(str, unsatisfiedLinkError.toString());
            }
        } else {
            AbstractC12586pY0.m33284l("Corrupted lib file detected");
            c13074sX1 = new C12585pX1(str, unsatisfiedLinkError.toString());
        }
        c13074sX1.initCause(unsatisfiedLinkError);
        return c13074sX1;
    }

    /* renamed from: r */
    public static final C13865xL1 m33924r(AbstractC8161tH abstractC8161tH) {
        AbstractC10379bz0.m10865q(abstractC8161tH, "<this>");
        HL1 hl1 = (HL1) abstractC8161tH.mo31836a(f56334j);
        if (hl1 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        InterfaceC13449uo2 interfaceC13449uo2 = (InterfaceC13449uo2) abstractC8161tH.mo31836a(f56335k);
        if (interfaceC13449uo2 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) abstractC8161tH.mo31836a(f56336l);
        String str = (String) abstractC8161tH.mo31836a(AbstractC10216az0.f21598e);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        DL1 m1858b = hl1.getSavedStateRegistry().m1858b();
        Bundle bundle2 = null;
        AL1 al1 = m1858b instanceof AL1 ? (AL1) m1858b : null;
        if (al1 == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        LinkedHashMap linkedHashMap = m33932z(interfaceC13449uo2).f996a;
        C13865xL1 c13865xL1 = (C13865xL1) linkedHashMap.get(str);
        if (c13865xL1 != null) {
            return c13865xL1;
        }
        al1.m156b();
        Bundle bundle3 = al1.f189c;
        if (bundle3 != null && bundle3.containsKey(str)) {
            Bundle bundle4 = bundle3.getBundle(str);
            if (bundle4 == null) {
                bundle4 = C10987fk0.m29569i((Pair[]) Arrays.copyOf(new Pair[0], 0));
            }
            bundle3.remove(str);
            if (bundle3.isEmpty()) {
                al1.f189c = null;
            }
            bundle2 = bundle4;
        }
        C13865xL1 m2719v = AbstractC8978Ga2.m2719v(bundle2, bundle);
        linkedHashMap.put(str, m2719v);
        return m2719v;
    }

    /* renamed from: s */
    public static final boolean m33925s(File file) {
        boolean z;
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                z = true;
                for (File file2 : listFiles) {
                    z = !file2.isDirectory() ? !(file2.delete() && z) : !(m33925s(file2) && z);
                }
            } else {
                z = true;
            }
            if (file.delete() && z) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: t */
    public static final void m33926t(HL1 hl1) {
        FN0 fn0 = ((ZN0) hl1.getLifecycle()).f19234d;
        if (fn0 != FN0.f4189b && fn0 != FN0.f4190c) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (hl1.getSavedStateRegistry().m1858b() == null) {
            AL1 al1 = new AL1(hl1.getSavedStateRegistry(), (InterfaceC13449uo2) hl1);
            hl1.getSavedStateRegistry().m1859c("androidx.lifecycle.internal.SavedStateHandlesProvider", al1);
            hl1.getLifecycle().mo3078a(new C11077gE1(al1, 3));
        }
    }

    /* renamed from: u */
    public static int m33927u(HandwritingGesture handwritingGesture, C11599jV0 c11599jV0) {
        String fallbackText;
        fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        c11599jV0.invoke(new C0078BA(fallbackText, 1));
        return 5;
    }

    /* renamed from: v */
    public static View m33928v(FragmentActivity fragmentActivity, String str) {
        View inflate = LayoutInflater.from(fragmentActivity).inflate(2131558430, (ViewGroup) null);
        AbstractC10379bz0.m10864p(inflate, "inflate(...)");
        View findViewById = inflate.findViewById(2131361888);
        R81.m6236m(findViewById);
        TextView textView = (TextView) findViewById;
        textView.setText(str);
        textView.setFocusable(true);
        if (Build.VERSION.SDK_INT >= 28) {
            textView.setAccessibilityHeading(true);
            return inflate;
        }
        AbstractC13935xn2.m35857q(textView, new LB1(textView, 1));
        return inflate;
    }

    /* renamed from: w */
    public static final ArrayList m33929w(InterfaceC9728Ty0 interfaceC9728Ty0) {
        AbstractC10379bz0.m10863o(interfaceC9728Ty0, "null cannot be cast to non-null type androidx.compose.ui.node.MeasureScopeWithLayoutNode");
        LayoutNode mo8609B0 = ((YT0) interfaceC9728Ty0).mo8609B0();
        boolean m33895C = m33895C(mo8609B0);
        List m9501o = mo8609B0.m9501o();
        C31 c31 = (C31) m9501o;
        ArrayList arrayList = new ArrayList(((X31) c31.f1571b).f17380c);
        int size = m9501o.size();
        for (int i = 0; i < size; i++) {
            LayoutNode layoutNode = (LayoutNode) c31.get(i);
            arrayList.add(m33895C ? layoutNode.m9499m() : layoutNode.m9500n());
        }
        return arrayList;
    }

    /* renamed from: x */
    public static /* synthetic */ Collection m33930x(GH1 gh1, C8501yR c8501yR, int i) {
        if ((i & 1) != 0) {
            c8501yR = C8501yR.f61130m;
        }
        InterfaceC10139aZ0.f20125a.getClass();
        return gh1.mo387d(c8501yR, C10.f1532v);
    }

    /* renamed from: y */
    public static final int m33931y(InterfaceC1537XB interfaceC1537XB) {
        interfaceC1537XB.getClass();
        return Long.hashCode(((C6548fC) interfaceC1537XB).f44763T);
    }

    /* renamed from: z */
    public static final BL1 m33932z(InterfaceC13449uo2 interfaceC13449uo2) {
        C14189zL1 c14189zL1 = new C14189zL1();
        AbstractC8161tH defaultViewModelCreationExtras = interfaceC13449uo2 instanceof InterfaceC13921xj0 ? ((InterfaceC13921xj0) interfaceC13449uo2).getDefaultViewModelCreationExtras() : C8014rH.f56040b;
        AbstractC10379bz0.m10865q(defaultViewModelCreationExtras, HandleInvocationsFromAdViewer.KEY_EXTRAS);
        C13286to2 viewModelStore = interfaceC13449uo2.getViewModelStore();
        AbstractC10379bz0.m10865q(viewModelStore, C5126m4.i.f35951X);
        return (BL1) new RQ1(viewModelStore, c14189zL1, defaultViewModelCreationExtras).m6389g("androidx.lifecycle.internal.SavedStateHandlesVM", IF1.f6249a.mo3768b(BL1.class));
    }

    /* renamed from: M */
    public abstract void m33933M();
}

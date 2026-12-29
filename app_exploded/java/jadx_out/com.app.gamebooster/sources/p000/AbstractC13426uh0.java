package p000;

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.BlendMode;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Build;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.compose.p003ui.node.LayoutNode;
import com.adjust.sdk.Constants;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.ironsource.C5126m4;
import com.safedk.android.utils.Logger;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import kotlin.KotlinNullPointerException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: uh0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC13426uh0 {

    /* renamed from: a */
    public static final float[] f58587a = new float[91];

    /* renamed from: b */
    public static final int[] f58588b = {R.attr.theme, 2130970064};

    /* renamed from: c */
    public static final int[] f58589c = {2130969548};

    /* renamed from: d */
    public static final C10084a91 f58590d = new C10084a91();

    /* renamed from: e */
    public static Boolean f58591e;

    /* renamed from: A */
    public static final boolean m34937A(C8380wd c8380wd) {
        int length = c8380wd.f59823b.length();
        List list = c8380wd.f59822a;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C8315vd c8315vd = (C8315vd) list.get(i);
                if ((c8315vd.f59219a instanceof LO0) && AbstractC8449xd.m35811b(0, length, c8315vd.f59220b, c8315vd.f59221c)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: B */
    public static final InterfaceC1167RU m34938B(ZA0 za0, boolean z, AbstractC10579dB0 abstractC10579dB0) {
        if (za0 instanceof C12209nB0) {
            return ((C12209nB0) za0).m32620P(z, abstractC10579dB0);
        }
        return za0.mo8851D(abstractC10579dB0.mo7316i(), z, new C1391V(1, abstractC10579dB0, AbstractC10579dB0.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, 6));
    }

    /* renamed from: C */
    public static final boolean m34939C(InterfaceC0481HG interfaceC0481HG) {
        ZA0 za0 = (ZA0) interfaceC0481HG.get(V81.f16067h);
        if (za0 != null) {
            return za0.isActive();
        }
        return true;
    }

    /* renamed from: D */
    public static final InterfaceC11202h11 m34940D(InterfaceC1537XB interfaceC1537XB, InterfaceC11202h11 interfaceC11202h11) {
        if (interfaceC11202h11.all(C6734i3.f46794H)) {
            return interfaceC11202h11;
        }
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(1219399079);
        InterfaceC11202h11 interfaceC11202h112 = (InterfaceC11202h11) interfaceC11202h11.foldIn(C10713e11.f43760a, new C7711n0(c6548fC, 5));
        c6548fC.m29367p(false);
        return interfaceC11202h112;
    }

    /* renamed from: E */
    public static final InterfaceC11202h11 m34941E(InterfaceC1537XB interfaceC1537XB, InterfaceC11202h11 interfaceC11202h11) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29337Y(439770924);
        InterfaceC11202h11 m34940D = m34940D(c6548fC, interfaceC11202h11);
        c6548fC.m29367p(false);
        return m34940D;
    }

    /* renamed from: F */
    public static C9023Gw1 m34942F(AbstractC11627jg0 abstractC11627jg0, AbstractC11790kg0 abstractC11790kg0, boolean z) {
        AbstractC10379bz0.m10865q(abstractC11790kg0, "dataBuilder");
        C9023Gw1 c9023Gw1 = (C9023Gw1) C9023Gw1.f5369d.mo3940b();
        if (c9023Gw1 == null) {
            c9023Gw1 = new C9023Gw1();
        }
        View view = abstractC11627jg0.f50204e;
        AbstractC10379bz0.m10862n(view);
        c9023Gw1.init(LV1.m4350F(view), view.getId());
        c9023Gw1.f5370a = abstractC11790kg0;
        c9023Gw1.f5372c = z;
        c9023Gw1.f5371b = abstractC11627jg0.f50217r;
        return c9023Gw1;
    }

    /* renamed from: G */
    public static void m34943G(ReactApplicationContext reactApplicationContext) {
        Intent intent = new Intent();
        String str = Build.MANUFACTURER;
        AbstractC10379bz0.m10864p(str, "MANUFACTURER");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC10379bz0.m10864p(lowerCase, "toLowerCase(...)");
        try {
            if (AbstractC13814x12.m35631y0(lowerCase, Constants.REFERRER_API_XIAOMI, false)) {
                intent.setComponent(new ComponentName("com.miui.powerkeeper", "com.miui.powerkeeper.ui.HiddenAppsConfigActivity"));
                AbstractC10379bz0.m10862n(intent.putExtra(C5126m4.i.f35952Y, reactApplicationContext.getPackageName()));
            } else {
                if (!AbstractC13814x12.m35631y0(lowerCase, "oppo", false) && !AbstractC13814x12.m35631y0(lowerCase, "realme", false)) {
                    if (AbstractC13814x12.m35631y0(lowerCase, Constants.REFERRER_API_VIVO, false)) {
                        intent.setComponent(new ComponentName("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.PurviewTabActivity"));
                        AbstractC10379bz0.m10862n(intent.putExtra("packagename", reactApplicationContext.getPackageName()));
                    } else if (AbstractC13814x12.m35631y0(lowerCase, "huawei", false)) {
                        intent.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.systemmanager.optimize.process.ProtectActivity"));
                    } else if (AbstractC13814x12.m35631y0(lowerCase, Constants.REFERRER_API_SAMSUNG, false)) {
                        m34944H(intent, reactApplicationContext);
                    } else if (AbstractC13814x12.m35631y0(lowerCase, "oneplus", false)) {
                        intent.setComponent(new ComponentName("com.oneplus.security", "com.oneplus.security.chainlaunch.view.ChainLaunchAppListActivity"));
                    } else if (AbstractC13814x12.m35631y0(lowerCase, "asus", false)) {
                        intent.setComponent(new ComponentName("com.asus.mobilemanager", "com.asus.mobilemanager.powersaver.PowerSaverSettings"));
                    } else {
                        m34944H(intent, reactApplicationContext);
                    }
                }
                intent.setComponent(new ComponentName("com.coloros.safecenter", "com.coloros.safecenter.permission.startup.StartupAppListActivity"));
            }
            intent.addFlags(268435456);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(reactApplicationContext, intent);
        } catch (Exception unused) {
            m34944H(intent, reactApplicationContext);
            intent.addFlags(268435456);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(reactApplicationContext, intent);
        }
    }

    /* renamed from: H */
    public static void m34944H(Intent intent, ReactApplicationContext reactApplicationContext) {
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + reactApplicationContext.getPackageName()));
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [EI0, kotlin.jvm.functions.Function1] */
    /* renamed from: I */
    public static final EnumC7461jI m34945I(C11612jb0 c11612jb0, int i) {
        int ordinal = c11612jb0.m31632w0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                C11612jb0 m10518n = AbstractC10216az0.m10518n(c11612jb0);
                if (m10518n == null) {
                    throw new IllegalArgumentException("ActiveParent with no focused child");
                }
                EnumC7461jI m34945I = m34945I(m10518n, i);
                EnumC7461jI enumC7461jI = EnumC7461jI.f49908a;
                if (m34945I == enumC7461jI) {
                    m34945I = null;
                }
                if (m34945I != null) {
                    return m34945I;
                }
                if (c11612jb0.f50132c) {
                    return enumC7461jI;
                }
                c11612jb0.f50132c = true;
                try {
                    C9894Xa0 m31629t0 = c11612jb0.m31629t0();
                    C6593fu c6593fu = new C6593fu(i);
                    C9786Va0 c9786Va0 = (C9786Va0) IK1.m3495t0(c11612jb0).getFocusOwner();
                    C11612jb0 m7678f = c9786Va0.m7678f();
                    m31629t0.f17750k.invoke(c6593fu);
                    C11612jb0 m7678f2 = c9786Va0.m7678f();
                    if (!c6593fu.f45263b) {
                        return (m7678f == m7678f2 || m7678f2 == null) ? enumC7461jI : C10002Za0.f19410d == C10002Za0.f19409c ? EnumC7461jI.f49909b : EnumC7461jI.f49910c;
                    }
                    C10002Za0 c10002Za0 = C10002Za0.f19408b;
                    return EnumC7461jI.f49909b;
                } finally {
                    c11612jb0.f50132c = false;
                }
            }
            if (ordinal == 2) {
                return EnumC7461jI.f49909b;
            }
            if (ordinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return EnumC7461jI.f49908a;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [EI0, kotlin.jvm.functions.Function1] */
    /* renamed from: J */
    public static final EnumC7461jI m34946J(C11612jb0 c11612jb0, int i) {
        if (!c11612jb0.f50133d) {
            c11612jb0.f50133d = true;
            try {
                C9894Xa0 m31629t0 = c11612jb0.m31629t0();
                C6593fu c6593fu = new C6593fu(i);
                C9786Va0 c9786Va0 = (C9786Va0) IK1.m3495t0(c11612jb0).getFocusOwner();
                C11612jb0 m7678f = c9786Va0.m7678f();
                m31629t0.f17749j.invoke(c6593fu);
                C11612jb0 m7678f2 = c9786Va0.m7678f();
                if (c6593fu.f45263b) {
                    C10002Za0 c10002Za0 = C10002Za0.f19408b;
                    return EnumC7461jI.f49909b;
                }
                if (m7678f != m7678f2 && m7678f2 != null) {
                    return C10002Za0.f19410d == C10002Za0.f19409c ? EnumC7461jI.f49909b : EnumC7461jI.f49910c;
                }
            } finally {
                c11612jb0.f50133d = false;
            }
        }
        return EnumC7461jI.f49908a;
    }

    /* renamed from: K */
    public static final EnumC7461jI m34947K(C11612jb0 c11612jb0, int i) {
        AbstractC11039g11 abstractC11039g11;
        C7954qN c7954qN;
        int ordinal = c11612jb0.m31632w0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                C11612jb0 m10518n = AbstractC10216az0.m10518n(c11612jb0);
                if (m10518n != null) {
                    return m34945I(m10518n, i);
                }
                throw new IllegalArgumentException("ActiveParent with no focused child");
            }
            if (ordinal != 2) {
                if (ordinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (!c11612jb0.getNode().isAttached()) {
                    AbstractC13145sw0.m34491b("visitAncestors called on an unattached node");
                }
                AbstractC11039g11 parent$ui = c11612jb0.getNode().getParent$ui();
                LayoutNode m3494s0 = IK1.m3494s0(c11612jb0);
                loop0: while (true) {
                    if (m3494s0 == null) {
                        abstractC11039g11 = null;
                        break;
                    }
                    if ((((AbstractC11039g11) m3494s0.f20651G.f55492g).getAggregateChildKindSet$ui() & 1024) != 0) {
                        while (parent$ui != null) {
                            if ((parent$ui.getKindSet$ui() & 1024) != 0) {
                                abstractC11039g11 = parent$ui;
                                X31 x31 = null;
                                while (abstractC11039g11 != null) {
                                    if (abstractC11039g11 instanceof C11612jb0) {
                                        break loop0;
                                    }
                                    if ((abstractC11039g11.getKindSet$ui() & 1024) != 0 && (abstractC11039g11 instanceof AbstractC0766LQ)) {
                                        int i2 = 0;
                                        for (AbstractC11039g11 abstractC11039g112 = ((AbstractC0766LQ) abstractC11039g11).f8682b; abstractC11039g112 != null; abstractC11039g112 = abstractC11039g112.getChild$ui()) {
                                            if ((abstractC11039g112.getKindSet$ui() & 1024) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    abstractC11039g11 = abstractC11039g112;
                                                } else {
                                                    if (x31 == null) {
                                                        x31 = new X31(new AbstractC11039g11[16]);
                                                    }
                                                    if (abstractC11039g11 != null) {
                                                        x31.m8107b(abstractC11039g11);
                                                        abstractC11039g11 = null;
                                                    }
                                                    x31.m8107b(abstractC11039g112);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    abstractC11039g11 = IK1.m3465M(x31);
                                }
                            }
                            parent$ui = parent$ui.getParent$ui();
                        }
                    }
                    m3494s0 = m3494s0.m9509w();
                    parent$ui = (m3494s0 == null || (c7954qN = m3494s0.f20651G) == null) ? null : (C13663w52) c7954qN.f55491f;
                }
                C11612jb0 c11612jb02 = (C11612jb0) abstractC11039g11;
                if (c11612jb02 == null) {
                    return EnumC7461jI.f49908a;
                }
                int ordinal2 = c11612jb02.m31632w0().ordinal();
                if (ordinal2 == 0) {
                    return m34946J(c11612jb02, i);
                }
                if (ordinal2 == 1) {
                    return m34947K(c11612jb02, i);
                }
                if (ordinal2 == 2) {
                    return EnumC7461jI.f49909b;
                }
                if (ordinal2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                EnumC7461jI m34947K = m34947K(c11612jb02, i);
                EnumC7461jI enumC7461jI = m34947K != EnumC7461jI.f49908a ? m34947K : null;
                return enumC7461jI == null ? m34946J(c11612jb02, i) : enumC7461jI;
            }
        }
        return EnumC7461jI.f49908a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v33, types: [java.lang.Object, java.lang.Object[]] */
    /* renamed from: L */
    public static final boolean m34948L(C11612jb0 c11612jb0) {
        X31 x31;
        C7954qN c7954qN;
        char c;
        C7954qN c7954qN2;
        C9786Va0 c9786Va0 = (C9786Va0) IK1.m3495t0(c11612jb0).getFocusOwner();
        C11612jb0 m7678f = c9786Va0.m7678f();
        EnumC10797eb0 m31632w0 = c11612jb0.m31632w0();
        if (m7678f == c11612jb0) {
            c11612jb0.m31628s0(m31632w0, m31632w0);
            return true;
        }
        int i = 0;
        if ((m7678f == null || m7678f.f50130a) && !c11612jb0.f50130a && !((C9786Va0) IK1.m3495t0(c11612jb0).getFocusOwner()).f16339a.m9524C()) {
            return false;
        }
        char c2 = 16;
        if (m7678f != null) {
            x31 = new X31(new C11612jb0[16]);
            if (!m7678f.getNode().isAttached()) {
                AbstractC13145sw0.m34491b("visitAncestors called on an unattached node");
            }
            AbstractC11039g11 parent$ui = m7678f.getNode().getParent$ui();
            LayoutNode m3494s0 = IK1.m3494s0(m7678f);
            while (m3494s0 != null) {
                if ((((AbstractC11039g11) m3494s0.f20651G.f55492g).getAggregateChildKindSet$ui() & 1024) != 0) {
                    while (parent$ui != null) {
                        if ((parent$ui.getKindSet$ui() & 1024) != 0) {
                            AbstractC11039g11 abstractC11039g11 = parent$ui;
                            X31 x312 = null;
                            while (abstractC11039g11 != null) {
                                if (abstractC11039g11 instanceof C11612jb0) {
                                    x31.m8107b((C11612jb0) abstractC11039g11);
                                } else if ((abstractC11039g11.getKindSet$ui() & 1024) != 0 && (abstractC11039g11 instanceof AbstractC0766LQ)) {
                                    int i2 = 0;
                                    for (AbstractC11039g11 abstractC11039g112 = ((AbstractC0766LQ) abstractC11039g11).f8682b; abstractC11039g112 != null; abstractC11039g112 = abstractC11039g112.getChild$ui()) {
                                        if ((abstractC11039g112.getKindSet$ui() & 1024) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                abstractC11039g11 = abstractC11039g112;
                                            } else {
                                                if (x312 == null) {
                                                    x312 = new X31(new AbstractC11039g11[16]);
                                                }
                                                if (abstractC11039g11 != null) {
                                                    x312.m8107b(abstractC11039g11);
                                                    abstractC11039g11 = null;
                                                }
                                                x312.m8107b(abstractC11039g112);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                abstractC11039g11 = IK1.m3465M(x312);
                            }
                        }
                        parent$ui = parent$ui.getParent$ui();
                    }
                }
                m3494s0 = m3494s0.m9509w();
                parent$ui = (m3494s0 == null || (c7954qN2 = m3494s0.f20651G) == null) ? null : (C13663w52) c7954qN2.f55491f;
            }
        } else {
            x31 = null;
        }
        C11612jb0[] c11612jb0Arr = new C11612jb0[16];
        if (!c11612jb0.getNode().isAttached()) {
            AbstractC13145sw0.m34491b("visitAncestors called on an unattached node");
        }
        AbstractC11039g11 parent$ui2 = c11612jb0.getNode().getParent$ui();
        LayoutNode m3494s02 = IK1.m3494s0(c11612jb0);
        int i3 = 1;
        int i4 = 0;
        while (m3494s02 != null) {
            if ((((AbstractC11039g11) m3494s02.f20651G.f55492g).getAggregateChildKindSet$ui() & 1024) != 0) {
                while (parent$ui2 != null) {
                    if ((parent$ui2.getKindSet$ui() & 1024) != 0) {
                        AbstractC11039g11 abstractC11039g113 = parent$ui2;
                        X31 x313 = null;
                        while (abstractC11039g113 != null) {
                            if (abstractC11039g113 instanceof C11612jb0) {
                                C11612jb0 c11612jb02 = (C11612jb0) abstractC11039g113;
                                Boolean valueOf = x31 != null ? Boolean.valueOf(x31.m8115k(c11612jb02)) : null;
                                if (valueOf == null || !valueOf.booleanValue()) {
                                    int i5 = i4 + 1;
                                    if (c11612jb0Arr.length < i5) {
                                        int length = c11612jb0Arr.length;
                                        ?? r4 = new Object[Math.max(i5, length * 2)];
                                        System.arraycopy(c11612jb0Arr, i, r4, i, length);
                                        c11612jb0Arr = r4;
                                    }
                                    c11612jb0Arr[i4] = c11612jb02;
                                    i4 = i5;
                                }
                                if (c11612jb02 == m7678f) {
                                    i3 = i;
                                }
                            } else if ((abstractC11039g113.getKindSet$ui() & 1024) != 0 && (abstractC11039g113 instanceof AbstractC0766LQ)) {
                                int i6 = i;
                                for (AbstractC11039g11 abstractC11039g114 = ((AbstractC0766LQ) abstractC11039g113).f8682b; abstractC11039g114 != null; abstractC11039g114 = abstractC11039g114.getChild$ui()) {
                                    if ((abstractC11039g114.getKindSet$ui() & 1024) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            abstractC11039g113 = abstractC11039g114;
                                        } else {
                                            if (x313 == null) {
                                                x313 = new X31(new AbstractC11039g11[16]);
                                            }
                                            if (abstractC11039g113 != null) {
                                                x313.m8107b(abstractC11039g113);
                                                abstractC11039g113 = null;
                                            }
                                            x313.m8107b(abstractC11039g114);
                                        }
                                    }
                                }
                                c = 16;
                                if (i6 == 1) {
                                    c2 = 16;
                                    i = 0;
                                }
                                abstractC11039g113 = IK1.m3465M(x313);
                                c2 = c;
                                i = 0;
                            }
                            c = 16;
                            abstractC11039g113 = IK1.m3465M(x313);
                            c2 = c;
                            i = 0;
                        }
                    }
                    parent$ui2 = parent$ui2.getParent$ui();
                    c2 = c2;
                    i = 0;
                }
            }
            char c3 = c2;
            m3494s02 = m3494s02.m9509w();
            parent$ui2 = (m3494s02 == null || (c7954qN = m3494s02.f20651G) == null) ? null : (C13663w52) c7954qN.f55491f;
            c2 = c3;
            i = 0;
        }
        if (i3 == 0 || m7678f == null || m34969l(m7678f, false)) {
            AbstractC12602pe0.m33334I(c11612jb0, new C7684ma(c11612jb0, 9));
            int ordinal = c11612jb0.m31632w0().ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        if (ordinal != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                }
                ((C9786Va0) IK1.m3495t0(c11612jb0).getFocusOwner()).m7681i(c11612jb0);
            }
            if (i3 != 0 && m7678f != null) {
                m7678f.m31628s0(EnumC10797eb0.f44250a, EnumC10797eb0.f44252c);
            }
            if (x31 != null) {
                int i7 = x31.f17380c - 1;
                Object[] objArr = x31.f17378a;
                if (i7 < objArr.length) {
                    while (i7 >= 0) {
                        C11612jb0 c11612jb03 = (C11612jb0) objArr[i7];
                        if (c9786Va0.m7678f() != c11612jb0) {
                            break;
                        }
                        c11612jb03.m31628s0(EnumC10797eb0.f44251b, EnumC10797eb0.f44252c);
                        i7--;
                    }
                }
            }
            int i8 = i4 - 1;
            if (i8 < c11612jb0Arr.length) {
                while (i8 >= 0) {
                    C11612jb0 c11612jb04 = c11612jb0Arr[i8];
                    if (c9786Va0.m7678f() != c11612jb0) {
                        break;
                    }
                    c11612jb04.m31628s0(c11612jb04 == m7678f ? EnumC10797eb0.f44250a : EnumC10797eb0.f44252c, EnumC10797eb0.f44251b);
                    i8--;
                }
            }
            if (c9786Va0.m7678f() == c11612jb0) {
                c11612jb0.m31628s0(m31632w0, EnumC10797eb0.f44250a);
                if (c9786Va0.m7678f() != c11612jb0) {
                    break;
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: M */
    public static C8330vr m34949M(InputStream inputStream) {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        C8754Bx0 c8754Bx0 = new C8754Bx0(1, dataInputStream.readInt(), 1);
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(c8754Bx0, 10));
        C8700Ax0 it = c8754Bx0.iterator();
        while (it.f700c) {
            it.nextInt();
            arrayList.add(Integer.valueOf(dataInputStream.readInt()));
        }
        int[] m34824t1 = AbstractC8207tz.m34824t1(arrayList);
        return new C8330vr(Arrays.copyOf(m34824t1, m34824t1.length));
    }

    /* renamed from: N */
    public static final HN1 m34950N(InterfaceC1537XB interfaceC1537XB) {
        Object[] objArr = new Object[0];
        boolean m29345d = ((C6548fC) interfaceC1537XB).m29345d(0);
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        Object m29325L = c6548fC.m29325L();
        if (m29345d || m29325L == C1472WB.f16785a) {
            m29325L = new R71(21);
            c6548fC.m29358j0(m29325L);
        }
        return (HN1) C90.m1071W(objArr, HN1.f5678j, (InterfaceC13254te0) m29325L, c6548fC, 0);
    }

    /* renamed from: P */
    public static int m34951P(int i) {
        return (int) (Integer.rotateLeft((int) (i * (-862048943)), 15) * 461845907);
    }

    /* renamed from: Q */
    public static int m34952Q(Object obj) {
        return m34951P(obj == null ? 0 : obj.hashCode());
    }

    /* renamed from: R */
    public static boolean m34953R(String str) {
        return str == null || str.isEmpty();
    }

    /* renamed from: S */
    public static final void m34954S(Object obj) {
        if (obj instanceof C11411iI1) {
            throw ((C11411iI1) obj).f47040a;
        }
    }

    /* renamed from: T */
    public static final BlendMode m34955T(int i) {
        BlendMode blendMode;
        BlendMode blendMode2;
        BlendMode blendMode3;
        BlendMode blendMode4;
        BlendMode blendMode5;
        BlendMode blendMode6;
        BlendMode blendMode7;
        BlendMode blendMode8;
        BlendMode blendMode9;
        BlendMode blendMode10;
        BlendMode blendMode11;
        BlendMode blendMode12;
        BlendMode blendMode13;
        BlendMode blendMode14;
        BlendMode blendMode15;
        BlendMode blendMode16;
        BlendMode blendMode17;
        BlendMode blendMode18;
        BlendMode blendMode19;
        BlendMode blendMode20;
        BlendMode blendMode21;
        BlendMode blendMode22;
        BlendMode blendMode23;
        BlendMode blendMode24;
        BlendMode blendMode25;
        BlendMode blendMode26;
        BlendMode blendMode27;
        BlendMode blendMode28;
        BlendMode blendMode29;
        BlendMode blendMode30;
        if (i == 0) {
            blendMode30 = BlendMode.CLEAR;
            return blendMode30;
        }
        if (i == 1) {
            blendMode29 = BlendMode.SRC;
            return blendMode29;
        }
        if (i == 2) {
            blendMode28 = BlendMode.DST;
            return blendMode28;
        }
        if (i == 3) {
            blendMode27 = BlendMode.SRC_OVER;
            return blendMode27;
        }
        if (i == 4) {
            blendMode26 = BlendMode.DST_OVER;
            return blendMode26;
        }
        if (i == 5) {
            blendMode25 = BlendMode.SRC_IN;
            return blendMode25;
        }
        if (i == 6) {
            blendMode24 = BlendMode.DST_IN;
            return blendMode24;
        }
        if (i == 7) {
            blendMode23 = BlendMode.SRC_OUT;
            return blendMode23;
        }
        if (i == 8) {
            blendMode22 = BlendMode.DST_OUT;
            return blendMode22;
        }
        if (i == 9) {
            blendMode21 = BlendMode.SRC_ATOP;
            return blendMode21;
        }
        if (i == 10) {
            blendMode20 = BlendMode.DST_ATOP;
            return blendMode20;
        }
        if (i == 11) {
            blendMode19 = BlendMode.XOR;
            return blendMode19;
        }
        if (i == 12) {
            blendMode18 = BlendMode.PLUS;
            return blendMode18;
        }
        if (i == 13) {
            blendMode17 = BlendMode.MODULATE;
            return blendMode17;
        }
        if (i == 14) {
            blendMode16 = BlendMode.SCREEN;
            return blendMode16;
        }
        if (i == 15) {
            blendMode15 = BlendMode.OVERLAY;
            return blendMode15;
        }
        if (i == 16) {
            blendMode14 = BlendMode.DARKEN;
            return blendMode14;
        }
        if (i == 17) {
            blendMode13 = BlendMode.LIGHTEN;
            return blendMode13;
        }
        if (i == 18) {
            blendMode12 = BlendMode.COLOR_DODGE;
            return blendMode12;
        }
        if (i == 19) {
            blendMode11 = BlendMode.COLOR_BURN;
            return blendMode11;
        }
        if (i == 20) {
            blendMode10 = BlendMode.HARD_LIGHT;
            return blendMode10;
        }
        if (i == 21) {
            blendMode9 = BlendMode.SOFT_LIGHT;
            return blendMode9;
        }
        if (i == 22) {
            blendMode8 = BlendMode.DIFFERENCE;
            return blendMode8;
        }
        if (i == 23) {
            blendMode7 = BlendMode.EXCLUSION;
            return blendMode7;
        }
        if (i == 24) {
            blendMode6 = BlendMode.MULTIPLY;
            return blendMode6;
        }
        if (i == 25) {
            blendMode5 = BlendMode.HUE;
            return blendMode5;
        }
        if (i == 26) {
            blendMode4 = BlendMode.SATURATION;
            return blendMode4;
        }
        if (i == 27) {
            blendMode3 = BlendMode.COLOR;
            return blendMode3;
        }
        if (i == 28) {
            blendMode2 = BlendMode.LUMINOSITY;
            return blendMode2;
        }
        blendMode = BlendMode.SRC_OVER;
        return blendMode;
    }

    /* renamed from: U */
    public static final PorterDuff.Mode m34956U(int i) {
        return i == 0 ? PorterDuff.Mode.CLEAR : i == 1 ? PorterDuff.Mode.SRC : i == 2 ? PorterDuff.Mode.DST : i == 3 ? PorterDuff.Mode.SRC_OVER : i == 4 ? PorterDuff.Mode.DST_OVER : i == 5 ? PorterDuff.Mode.SRC_IN : i == 6 ? PorterDuff.Mode.DST_IN : i == 7 ? PorterDuff.Mode.SRC_OUT : i == 8 ? PorterDuff.Mode.DST_OUT : i == 9 ? PorterDuff.Mode.SRC_ATOP : i == 10 ? PorterDuff.Mode.DST_ATOP : i == 11 ? PorterDuff.Mode.XOR : i == 12 ? PorterDuff.Mode.ADD : i == 14 ? PorterDuff.Mode.SCREEN : i == 15 ? PorterDuff.Mode.OVERLAY : i == 16 ? PorterDuff.Mode.DARKEN : i == 17 ? PorterDuff.Mode.LIGHTEN : i == 13 ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_OVER;
    }

    /* renamed from: V */
    public static InterfaceC11202h11 m34957V(InterfaceC11202h11 interfaceC11202h11, HN1 hn1, int i) {
        boolean z = (i & 8) == 0;
        EnumC8937Fg1 enumC8937Fg1 = EnumC8937Fg1.f4454a;
        C13167t31 c13167t31 = hn1.f5682d;
        float f = AbstractC1719Zx.f19718a;
        return interfaceC11202h11.then(R81.m6242s(C10713e11.f43760a, C10500cl0.f22757c)).then(new JN1(null, null, null, c13167t31, enumC8937Fg1, hn1, true, z, true)).then(new C10771eO1(hn1, z));
    }

    /* renamed from: W */
    public static Context m34958W(int i, int i2, Context context, AttributeSet attributeSet, int[] iArr) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f58589c, i, i2);
        int[] iArr2 = {obtainStyledAttributes.getResourceId(0, 0)};
        obtainStyledAttributes.recycle();
        int i3 = iArr2[0];
        boolean z = (context instanceof C8290vF) && ((C8290vF) context).f58930a == i3;
        if (i3 == 0 || z) {
            return context;
        }
        C8290vF c8290vF = new C8290vF(context, i3);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        if (iArr.length > 0) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
            for (int i4 = 0; i4 < iArr.length; i4++) {
                iArr3[i4] = obtainStyledAttributes2.getResourceId(i4, 0);
            }
            obtainStyledAttributes2.recycle();
        }
        for (int i5 = 0; i5 < length; i5++) {
            int i6 = iArr3[i5];
            if (i6 != 0) {
                c8290vF.getTheme().applyStyle(i6, true);
            }
        }
        TypedArray obtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, f58588b);
        int resourceId = obtainStyledAttributes3.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes3.getResourceId(1, 0);
        obtainStyledAttributes3.recycle();
        if (resourceId == 0) {
            resourceId = resourceId2;
        }
        if (resourceId != 0) {
            c8290vF.getTheme().applyStyle(resourceId, true);
        }
        return c8290vF;
    }

    /* renamed from: X */
    public static Context m34959X(Context context, AttributeSet attributeSet, int i, int i2) {
        return m34958W(i, i2, context, attributeSet, new int[0]);
    }

    /* renamed from: a */
    public static C7496jr m34960a(int i, int i2, EnumC6392cr enumC6392cr) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            enumC6392cr = EnumC6392cr.f42842a;
        }
        if (i == -2) {
            if (enumC6392cr != EnumC6392cr.f42842a) {
                return new C8222uD(1, enumC6392cr);
            }
            InterfaceC8203tv.f58068R8.getClass();
            return new C7496jr(C8134sv.f57361b);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? enumC6392cr == EnumC6392cr.f42842a ? new C7496jr(i) : new C8222uD(i, enumC6392cr) : new C7496jr(Integer.MAX_VALUE) : enumC6392cr == EnumC6392cr.f42842a ? new C7496jr(0) : new C8222uD(1, enumC6392cr);
        }
        if (enumC6392cr == EnumC6392cr.f42842a) {
            return new C8222uD(1, EnumC6392cr.f42843b);
        }
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
    }

    /* renamed from: b */
    public static final void m34961b(final int i, final Function1 function1, final int i2, final int i3, final InterfaceC11202h11 interfaceC11202h11, InterfaceC1537XB interfaceC1537XB, final int i4) {
        int i5;
        C6548fC c6548fC;
        C1986bz c1986bz;
        long j;
        float f;
        long j2;
        AbstractC10379bz0.m10865q(function1, "onValueChange");
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29340a0(772333056);
        if ((i4 & 6) == 0) {
            i5 = (c6548fC2.m29345d(i) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c6548fC2.m29353h(function1) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= c6548fC2.m29345d(i2) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c6548fC2.m29345d(i3) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= c6548fC2.m29349f(interfaceC11202h11) ? 16384 : 8192;
        }
        if (c6548fC2.m29327O(i5 & 1, (i5 & 9363) != 9362)) {
            float f2 = i - i2;
            int i6 = i3 - i2;
            if (i6 < 1) {
                i6 = 1;
            }
            float m29585q = C10987fk0.m29585q(f2 / i6, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
            float f3 = i;
            C1986bz c1986bz2 = new C1986bz(i2, i3);
            int i7 = RV1.f13161a;
            long j3 = C8604zz.f62153f;
            long j4 = C8604zz.f62154g;
            PV1 m6401b = RV1.m6401b((C0737Kz) c6548fC2.m29357j(AbstractC0868Mz.f9806a));
            if (j3 != 16) {
                c1986bz = c1986bz2;
                j = j3;
            } else {
                c1986bz = c1986bz2;
                j = m6401b.f11603a;
            }
            long j5 = j3 != 16 ? j3 : m6401b.f11604b;
            if (j4 != 16) {
                f = m29585q;
                j2 = j4;
            } else {
                f = m29585q;
                j2 = m6401b.f11605c;
            }
            PV1 pv1 = new PV1(j, j5, j2, j3 != 16 ? j3 : m6401b.f11606d, j4 != 16 ? j4 : m6401b.f11607e, j4 != 16 ? j4 : m6401b.f11608f, j4 != 16 ? j4 : m6401b.f11609g, j4 != 16 ? j4 : m6401b.f11610h, j4 != 16 ? j4 : m6401b.f11611i, j4 != 16 ? j4 : m6401b.f11612j);
            boolean z = ((i5 & 112) == 32) | ((i5 & 896) == 256) | ((i5 & 7168) == 2048);
            Object m29325L = c6548fC2.m29325L();
            if (z || m29325L == C1472WB.f16785a) {
                m29325L = new C13003s30(i2, i3, 0, function1);
                c6548fC2.m29358j0(m29325L);
            }
            final float f4 = f;
            c6548fC = c6548fC2;
            YV1.m8628a(f3, (Function1) m29325L, interfaceC11202h11, false, pv1, null, 0, AbstractC12776qh2.f55714a, FB1.m2174x0(1172666211, new InterfaceC9040He0() { // from class: t30
                @Override // p000.InterfaceC9040He0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    AbstractC10379bz0.m10865q((C10297bW1) obj, "it");
                    C6548fC c6548fC3 = (C6548fC) interfaceC1537XB2;
                    if (c6548fC3.m29327O(intValue & 1, (intValue & 17) != 16)) {
                        C10713e11 c10713e11 = C10713e11.f43760a;
                        float f5 = 6;
                        float f6 = 99;
                        InterfaceC11202h11 m2901z = AbstractC9028Gz0.m2901z(R81.m6242s(AbstractC1783b.m9426e(AbstractC1783b.m9425d(c10713e11, 1.0f), f5), TJ1.m6991a(f6)), AbstractC14007yB2.m36028e(452984831), AbstractC6490eM.f44028d);
                        InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
                        int hashCode = Long.hashCode(c6548fC3.f44763T);
                        InterfaceC13119sn1 m29361l = c6548fC3.m29361l();
                        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC3, m2901z);
                        InterfaceC1340UB.f15274S8.getClass();
                        C1081QC c1081qc = C1276TB.f14533b;
                        c6548fC3.m29344c0();
                        if (c6548fC3.f44762S) {
                            c6548fC3.m29359k(c1081qc);
                        } else {
                            c6548fC3.m29364m0();
                        }
                        C90.m1074Z(c6548fC3, m10735d, C1276TB.f14537f);
                        C90.m1074Z(c6548fC3, m29361l, C1276TB.f14536e);
                        C90.m1064P(c6548fC3, Integer.valueOf(hashCode), C1276TB.f14538g);
                        C90.m1070V(c6548fC3, C1276TB.f14539h);
                        C90.m1074Z(c6548fC3, m34941E, C1276TB.f14535d);
                        AbstractC1977bq.m10732a(AbstractC9028Gz0.m2900y(AbstractC1783b.m9426e(AbstractC1783b.m9425d(c10713e11, f4), f5), C1056Pq.m5712a(AbstractC1191Rq.Companion, Uv2.m7484S(new C8604zz(AbstractC14007yB2.m36029f(4294952562L)), new C8604zz(AbstractC14007yB2.m36029f(4294901821L))), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 14), TJ1.m6991a(f6), 4), c6548fC3, 0);
                        c6548fC3.m29367p(true);
                    } else {
                        c6548fC3.m29330R();
                    }
                    return Ti2.f14964a;
                }
            }, c6548fC2), c1986bz, c6548fC, ((i5 >> 6) & 896) | 905969664, Sdk.SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE);
        } else {
            c6548fC = c6548fC2;
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new Function2() { // from class: u30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    AbstractC13426uh0.m34961b(i, function1, i2, i3, interfaceC11202h11, (InterfaceC1537XB) obj, Cg2.m1345r0(i4 | 1));
                    return Ti2.f14964a;
                }
            };
        }
    }

    /* renamed from: c */
    public static C10089aB0 m34962c() {
        return new C10089aB0(null);
    }

    /* renamed from: d */
    public static final QP1 m34963d(LayoutNode layoutNode, boolean z) {
        C7954qN c7954qN = layoutNode.f20651G;
        InterfaceC0620JQ interfaceC0620JQ = null;
        if ((((AbstractC11039g11) c7954qN.f55492g).getAggregateChildKindSet$ui() & 8) != 0) {
            AbstractC11039g11 abstractC11039g11 = (AbstractC11039g11) c7954qN.f55492g;
            loop0: while (true) {
                if (abstractC11039g11 == null) {
                    break;
                }
                if ((abstractC11039g11.getKindSet$ui() & 8) != 0) {
                    AbstractC11039g11 abstractC11039g112 = abstractC11039g11;
                    X31 x31 = null;
                    while (abstractC11039g112 != null) {
                        if (abstractC11039g112 instanceof OP1) {
                            interfaceC0620JQ = abstractC11039g112;
                            break loop0;
                        }
                        if ((abstractC11039g112.getKindSet$ui() & 8) != 0 && (abstractC11039g112 instanceof AbstractC0766LQ)) {
                            int i = 0;
                            for (AbstractC11039g11 abstractC11039g113 = ((AbstractC0766LQ) abstractC11039g112).f8682b; abstractC11039g113 != null; abstractC11039g113 = abstractC11039g113.getChild$ui()) {
                                if ((abstractC11039g113.getKindSet$ui() & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        abstractC11039g112 = abstractC11039g113;
                                    } else {
                                        if (x31 == null) {
                                            x31 = new X31(new AbstractC11039g11[16]);
                                        }
                                        if (abstractC11039g112 != null) {
                                            x31.m8107b(abstractC11039g112);
                                            abstractC11039g112 = null;
                                        }
                                        x31.m8107b(abstractC11039g113);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        abstractC11039g112 = IK1.m3465M(x31);
                    }
                }
                if ((abstractC11039g11.getAggregateChildKindSet$ui() & 8) == 0) {
                    break;
                }
                abstractC11039g11 = abstractC11039g11.getChild$ui();
            }
        }
        AbstractC10379bz0.m10862n(interfaceC0620JQ);
        AbstractC11039g11 node = ((AbstractC11039g11) ((OP1) interfaceC0620JQ)).getNode();
        KP1 m9511y = layoutNode.m9511y();
        if (m9511y == null) {
            m9511y = new KP1();
        }
        return new QP1(node, z, layoutNode, m9511y);
    }

    /* renamed from: e */
    public static final long m34964e(float f, float f2) {
        long floatToRawIntBits = (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        int i = Gd2.f5154c;
        return floatToRawIntBits;
    }

    /* renamed from: f */
    public static final int m34965f(YT0 yt0, C9916Xk0 c9916Xk0) {
        YT0 mo8621y0 = yt0.mo8621y0();
        if (mo8621y0 == null) {
            AbstractC13145sw0.m34491b("Child of " + yt0 + " cannot be null when calculating alignment line");
        }
        if (yt0.mo8610C0().mo510a().containsKey(c9916Xk0)) {
            Integer num = (Integer) yt0.mo8610C0().mo510a().get(c9916Xk0);
            if (num != null) {
                return num.intValue();
            }
        } else {
            int m8620x0 = mo8621y0.m8620x0(c9916Xk0);
            if (m8620x0 != Integer.MIN_VALUE) {
                mo8621y0.f18586j = true;
                yt0.f18587k = true;
                yt0.mo8615I0();
                mo8621y0.f18586j = false;
                yt0.f18587k = false;
                return m8620x0 + ((int) (c9916Xk0 instanceof C9916Xk0 ? mo8621y0.mo8612E0() & 4294967295L : mo8621y0.mo8612E0() >> 32));
            }
        }
        return Integer.MIN_VALUE;
    }

    /* renamed from: h */
    public static final Object m34966h(C12246nS1 c12246nS1, AbstractC0017AF abstractC0017AF) {
        try {
            if (c12246nS1.isDone()) {
                return AbstractC1658Z1.getUninterruptibly(c12246nS1);
            }
            C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(abstractC0017AF));
            c12246nS1.addListener(new RunnableC13709wP0(c12246nS1, c7770nu), EnumC1555XT.f17686a);
            c7770nu.m32865v(new C13546vP0(0, c12246nS1));
            Object m32862s = c7770nu.m32862s();
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            return m32862s;
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause != null) {
                throw cause;
            }
            KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException();
            AbstractC10379bz0.m10840W(kotlinNullPointerException, AbstractC10379bz0.class.getName());
            throw kotlinNullPointerException;
        }
    }

    /* renamed from: j */
    public static final void m34967j(InterfaceC0481HG interfaceC0481HG, CancellationException cancellationException) {
        ZA0 za0 = (ZA0) interfaceC0481HG.get(V81.f16067h);
        if (za0 != null) {
            za0.mo8854c(cancellationException);
        }
    }

    /* renamed from: k */
    public static final Object m34968k(ZA0 za0, AbstractC0017AF abstractC0017AF) {
        za0.mo8854c(null);
        Object mo8850C = za0.mo8850C(abstractC0017AF);
        return mo8850C == EnumC1281TG.f14601a ? mo8850C : Ti2.f14964a;
    }

    /* renamed from: l */
    public static final boolean m34969l(C11612jb0 c11612jb0, boolean z) {
        int ordinal = c11612jb0.m31632w0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                C11612jb0 m10518n = AbstractC10216az0.m10518n(c11612jb0);
                if (!(m10518n != null ? m34969l(m10518n, z) : true)) {
                    return false;
                }
                c11612jb0.m31628s0(EnumC10797eb0.f44251b, EnumC10797eb0.f44252c);
                return true;
            }
            if (ordinal == 2) {
                return z;
            }
            if (ordinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return true;
    }

    /* renamed from: m */
    public static InterfaceC11202h11 m34970m(InterfaceC11202h11 interfaceC11202h11, InterfaceC9040He0 interfaceC9040He0) {
        return interfaceC11202h11.then(new C1403VB(interfaceC9040He0));
    }

    /* renamed from: n */
    public static WritableMap m34971n(AbstractC11790kg0 abstractC11790kg0) {
        AbstractC10379bz0.m10865q(abstractC11790kg0, "dataBuilder");
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        abstractC11790kg0.mo1191a(createMap);
        return createMap;
    }

    /* renamed from: o */
    public static final C11411iI1 m34972o(Throwable th) {
        AbstractC10379bz0.m10865q(th, "exception");
        return new C11411iI1(th);
    }

    /* renamed from: p */
    public static final String m34973p(int i) {
        return AbstractC9327Mm1.m4805l(i, "appWidget-");
    }

    /* renamed from: r */
    public static final InterfaceC11202h11 m34974r(InterfaceC11202h11 interfaceC11202h11, Function1 function1) {
        return interfaceC11202h11.then(new C0296EW(function1));
    }

    /* renamed from: s */
    public static final InterfaceC11202h11 m34975s(InterfaceC11202h11 interfaceC11202h11, Function1 function1) {
        return interfaceC11202h11.then(new C0772LW(function1));
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    /* renamed from: t */
    public static final InterfaceC11202h11 m34976t(InterfaceC11202h11 interfaceC11202h11, Function1 function1) {
        return interfaceC11202h11.then(new C0839MW(function1));
    }

    /* renamed from: v */
    public static final void m34977v(InterfaceC0481HG interfaceC0481HG) {
        ZA0 za0 = (ZA0) interfaceC0481HG.get(V81.f16067h);
        if (za0 != null && !za0.isActive()) {
            throw za0.mo8855g();
        }
    }

    /* renamed from: w */
    public static final float m34978w(Layout layout, int i, Paint paint) {
        float abs;
        float width;
        float lineLeft = layout.getLineLeft(i);
        ThreadLocal threadLocal = AbstractC11064g92.f45403a;
        if (layout.getEllipsisCount(i) <= 0 || layout.getParagraphDirection(i) != 1 || lineLeft >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        float measureText = paint.measureText("…") + (layout.getPrimaryHorizontal(layout.getEllipsisStart(i) + layout.getLineStart(i)) - lineLeft);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i);
        if ((paragraphAlignment == null ? -1 : AbstractC8802Cu0.f2268a[paragraphAlignment.ordinal()]) == 1) {
            abs = Math.abs(lineLeft);
            width = (layout.getWidth() - measureText) / 2.0f;
        } else {
            abs = Math.abs(lineLeft);
            width = layout.getWidth() - measureText;
        }
        return width + abs;
    }

    /* renamed from: x */
    public static final float m34979x(Layout layout, int i, Paint paint) {
        float width;
        float width2;
        ThreadLocal threadLocal = AbstractC11064g92.f45403a;
        if (layout.getEllipsisCount(i) <= 0) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        if (layout.getParagraphDirection(i) != -1 || layout.getWidth() >= layout.getLineRight(i)) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        float measureText = paint.measureText("…") + (layout.getLineRight(i) - layout.getPrimaryHorizontal(layout.getEllipsisStart(i) + layout.getLineStart(i)));
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i);
        if ((paragraphAlignment != null ? AbstractC8802Cu0.f2268a[paragraphAlignment.ordinal()] : -1) == 1) {
            width = layout.getWidth() - layout.getLineRight(i);
            width2 = (layout.getWidth() - measureText) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i);
            width2 = layout.getWidth() - measureText;
        }
        return width - width2;
    }

    /* renamed from: y */
    public static final ZA0 m34980y(InterfaceC0481HG interfaceC0481HG) {
        ZA0 za0 = (ZA0) interfaceC0481HG.get(V81.f16067h);
        if (za0 != null) {
            return za0;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + interfaceC0481HG).toString());
    }

    /* renamed from: z */
    public static final C1389Uy m34981z(AbstractC12305no2 abstractC12305no2) {
        C1389Uy c1389Uy;
        AbstractC10379bz0.m10865q(abstractC12305no2, "<this>");
        synchronized (f58590d) {
            c1389Uy = (C1389Uy) abstractC12305no2.getCloseable("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (c1389Uy == null) {
                InterfaceC0481HG interfaceC0481HG = C12505p00.f54523a;
                try {
                    C0027AP c0027ap = AbstractC0624JU.f7176a;
                    interfaceC0481HG = AbstractC11925lV0.f51611a.f55730e;
                } catch (A91 | IllegalStateException unused) {
                }
                C1389Uy c1389Uy2 = new C1389Uy(interfaceC0481HG.plus(AbstractC1609YI.m8520b()));
                abstractC12305no2.addCloseable("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", c1389Uy2);
                c1389Uy = c1389Uy2;
            }
        }
        return c1389Uy;
    }

    /* renamed from: O */
    public abstract Object mo11021O();

    /* renamed from: g */
    public void mo11022g(Object obj) {
    }

    /* renamed from: i */
    public abstract boolean mo11023i(Object obj);

    /* renamed from: q */
    public abstract String mo7407q(int i, byte[] bArr, int i2);

    /* renamed from: u */
    public abstract int mo7408u(String str, byte[] bArr, int i, int i2);
}

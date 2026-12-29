package p000;

import androidx.compose.p003ui.node.LayoutNode;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: Ab */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0039Ab extends EI0 implements Function2 {

    /* renamed from: A */
    public static final C0039Ab f307A;

    /* renamed from: B */
    public static final C0039Ab f308B;

    /* renamed from: C */
    public static final C0039Ab f309C;

    /* renamed from: D */
    public static final C0039Ab f310D;

    /* renamed from: E */
    public static final C0039Ab f311E;

    /* renamed from: F */
    public static final C0039Ab f312F;

    /* renamed from: G */
    public static final C0039Ab f313G;

    /* renamed from: H */
    public static final C0039Ab f314H;

    /* renamed from: I */
    public static final C0039Ab f315I;

    /* renamed from: J */
    public static final C0039Ab f316J;

    /* renamed from: K */
    public static final C0039Ab f317K;

    /* renamed from: L */
    public static final C0039Ab f318L;

    /* renamed from: M */
    public static final C0039Ab f319M;

    /* renamed from: j */
    public static final C0039Ab f320j;

    /* renamed from: k */
    public static final C0039Ab f321k;

    /* renamed from: l */
    public static final C0039Ab f322l;

    /* renamed from: m */
    public static final C0039Ab f323m;

    /* renamed from: n */
    public static final C0039Ab f324n;

    /* renamed from: o */
    public static final C0039Ab f325o;

    /* renamed from: p */
    public static final C0039Ab f326p;

    /* renamed from: q */
    public static final C0039Ab f327q;

    /* renamed from: r */
    public static final C0039Ab f328r;

    /* renamed from: s */
    public static final C0039Ab f329s;

    /* renamed from: t */
    public static final C0039Ab f330t;

    /* renamed from: u */
    public static final C0039Ab f331u;

    /* renamed from: v */
    public static final C0039Ab f332v;

    /* renamed from: w */
    public static final C0039Ab f333w;

    /* renamed from: x */
    public static final C0039Ab f334x;

    /* renamed from: y */
    public static final C0039Ab f335y;

    /* renamed from: z */
    public static final C0039Ab f336z;

    /* renamed from: i */
    public final /* synthetic */ int f337i;

    static {
        int i = 2;
        f320j = new C0039Ab(i, 0);
        f321k = new C0039Ab(i, 1);
        f322l = new C0039Ab(i, 2);
        f323m = new C0039Ab(i, 3);
        f324n = new C0039Ab(i, 4);
        f325o = new C0039Ab(i, 5);
        f326p = new C0039Ab(i, 6);
        f327q = new C0039Ab(i, 7);
        f328r = new C0039Ab(i, 8);
        f329s = new C0039Ab(i, 9);
        f330t = new C0039Ab(i, 10);
        f331u = new C0039Ab(i, 11);
        f332v = new C0039Ab(i, 12);
        f333w = new C0039Ab(i, 13);
        f334x = new C0039Ab(i, 14);
        f335y = new C0039Ab(i, 15);
        f336z = new C0039Ab(i, 16);
        f307A = new C0039Ab(i, 17);
        f308B = new C0039Ab(i, 18);
        f309C = new C0039Ab(i, 19);
        f310D = new C0039Ab(i, 20);
        f311E = new C0039Ab(i, 21);
        f312F = new C0039Ab(i, 22);
        f313G = new C0039Ab(i, 23);
        f314H = new C0039Ab(i, 24);
        f315I = new C0039Ab(i, 25);
        f316J = new C0039Ab(i, 26);
        f317K = new C0039Ab(i, 27);
        f318L = new C0039Ab(i, 28);
        f319M = new C0039Ab(i, 29);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0039Ab(int i, int i2) {
        super(i);
        this.f337i = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22, types: [g11] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26, types: [g11] */
    /* JADX WARN: Type inference failed for: r4v27, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27, types: [X31] */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30, types: [X31] */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f337i;
        int i2 = 1;
        Ti2 ti2 = Ti2.f14964a;
        switch (i) {
            case 0:
                AbstractC12602pe0.m33359e((LayoutNode) obj).setUpdateBlock((Function1) obj2);
                return ti2;
            case 1:
                AbstractC12602pe0.m33359e((LayoutNode) obj).setReleaseBlock((Function1) obj2);
                return ti2;
            case 2:
                AbstractC12602pe0.m33359e((LayoutNode) obj).setModifier((InterfaceC11202h11) obj2);
                return ti2;
            case 3:
                AbstractC12602pe0.m33359e((LayoutNode) obj).setDensity((InterfaceC2015cR) obj2);
                return ti2;
            case 4:
                AbstractC12602pe0.m33359e((LayoutNode) obj).setLifecycleOwner((XN0) obj2);
                return ti2;
            case 5:
                AbstractC12602pe0.m33359e((LayoutNode) obj).setSavedStateRegistryOwner((HL1) obj2);
                return ti2;
            case 6:
                En2 m33359e = AbstractC12602pe0.m33359e((LayoutNode) obj);
                int ordinal = ((EnumC10270bJ0) obj2).ordinal();
                if (ordinal == 0) {
                    i2 = 0;
                } else if (ordinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                m33359e.setLayoutDirection(i2);
                return ti2;
            case 7:
                long j = ((C9024Gx0) obj).f5379a;
                long j2 = ((C9024Gx0) obj2).f5379a;
                long j3 = 1;
                return AbstractC0677K8.m4049x0(400.0f, 1, new C9024Gx0((j3 & 4294967295L) | (j3 << 32)));
            case 8:
                EnumC10549d10 enumC10549d10 = (EnumC10549d10) obj2;
                return Boolean.valueOf(((EnumC10549d10) obj) == enumC10549d10 && enumC10549d10 == EnumC10549d10.f42981c);
            case 9:
                ((C0037AZ) obj).f287c = (InterfaceC10978fh0) obj2;
                return ti2;
            case 10:
                ((C0037AZ) obj).f288d = (C7785o7) obj2;
                return ti2;
            case 11:
                ((C0103BZ) obj).f1140c = (InterfaceC10978fh0) obj2;
                return ti2;
            case 12:
                ((C0103BZ) obj).f1142e = ((C7514k7) obj2).f50609a;
                return ti2;
            case 13:
                ((C0103BZ) obj).f1141d = ((C7655m7) obj2).f52135a;
                return ti2;
            case 14:
                String str = (String) obj;
                InterfaceC10815eh0 interfaceC10815eh0 = (InterfaceC10815eh0) obj2;
                if (str.length() == 0) {
                    return interfaceC10815eh0.toString();
                }
                return str + ", " + interfaceC10815eh0;
            case 15:
                String str2 = (String) obj;
                InterfaceC10876f11 interfaceC10876f11 = (InterfaceC10876f11) obj2;
                if (str2.length() == 0) {
                    return interfaceC10876f11.toString();
                }
                return str2 + ", " + interfaceC10876f11;
            case 16:
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
                int intValue = ((Number) obj2).intValue();
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (!c6548fC.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    c6548fC.m29330R();
                }
                return ti2;
            case 17:
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                int intValue2 = ((Number) obj2).intValue();
                C6548fC c6548fC2 = (C6548fC) interfaceC1537XB2;
                if (!c6548fC2.m29327O(intValue2 & 1, (intValue2 & 3) != 2)) {
                    c6548fC2.m29330R();
                }
                return ti2;
            case 18:
                InterfaceC1537XB interfaceC1537XB3 = (InterfaceC1537XB) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C6548fC c6548fC3 = (C6548fC) interfaceC1537XB3;
                    if (c6548fC3.m29314A()) {
                        c6548fC3.m29330R();
                        return ti2;
                    }
                }
                C9714Tr0 c9714Tr0 = IK1.f6316e;
                if (c9714Tr0 == null) {
                    C9660Sr0 c9660Sr0 = new C9660Sr0("Filled.Edit", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i3 = AbstractC11647jm2.f50361a;
                    AX1 ax1 = new AX1(C8604zz.f62149b);
                    Ow2 ow2 = new Ow2(24);
                    ArrayList arrayList = (ArrayList) ow2.f11278a;
                    ow2.m5469t(3.0f, 17.25f);
                    arrayList.add(new C9165Jm1(21.0f));
                    ow2.m5466q(3.75f);
                    ow2.m5467r(17.81f, 9.94f);
                    ow2.m5468s(-3.75f, -3.75f);
                    ow2.m5467r(3.0f, 17.25f);
                    ow2.m5458g();
                    ow2.m5469t(20.71f, 7.04f);
                    ow2.m5460k(0.39f, -0.39f, 0.39f, -1.02f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.41f);
                    ow2.m5468s(-2.34f, -2.34f);
                    ow2.m5460k(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    ow2.m5468s(-1.83f, 1.83f);
                    ow2.m5468s(3.75f, 3.75f);
                    ow2.m5468s(1.83f, -1.83f);
                    ow2.m5458g();
                    C9660Sr0.m6796a(c9660Sr0, arrayList, ax1);
                    c9714Tr0 = c9660Sr0.m6797b();
                    IK1.f6316e = c9714Tr0;
                }
                AbstractC13453uq0.m34995a(c9714Tr0, AbstractC0677K8.m4019N(interfaceC1537XB3, 2131951973), null, 0L, interfaceC1537XB3, 0, 12);
                return ti2;
            case 19:
                InterfaceC1537XB interfaceC1537XB4 = (InterfaceC1537XB) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C6548fC c6548fC4 = (C6548fC) interfaceC1537XB4;
                    if (c6548fC4.m29314A()) {
                        c6548fC4.m29330R();
                        return ti2;
                    }
                }
                C9714Tr0 c9714Tr02 = U51.f15187i;
                if (c9714Tr02 == null) {
                    C9660Sr0 c9660Sr02 = new C9660Sr0("Filled.DateRange", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i4 = AbstractC11647jm2.f50361a;
                    AX1 ax12 = new AX1(C8604zz.f62149b);
                    Ow2 ow22 = new Ow2(24);
                    ow22.m5469t(9.0f, 11.0f);
                    ow22.m5467r(7.0f, 11.0f);
                    ow22.m5472y(2.0f);
                    ow22.m5466q(2.0f);
                    ow22.m5472y(-2.0f);
                    ow22.m5458g();
                    ow22.m5469t(13.0f, 11.0f);
                    ow22.m5466q(-2.0f);
                    ow22.m5472y(2.0f);
                    ow22.m5466q(2.0f);
                    ow22.m5472y(-2.0f);
                    ow22.m5458g();
                    ow22.m5469t(17.0f, 11.0f);
                    ow22.m5466q(-2.0f);
                    ow22.m5472y(2.0f);
                    ow22.m5466q(2.0f);
                    ow22.m5472y(-2.0f);
                    ow22.m5458g();
                    ow22.m5469t(19.0f, 4.0f);
                    ow22.m5466q(-1.0f);
                    ow22.m5467r(18.0f, 2.0f);
                    ow22.m5466q(-2.0f);
                    ow22.m5472y(2.0f);
                    ow22.m5467r(8.0f, 4.0f);
                    ow22.m5467r(8.0f, 2.0f);
                    ow22.m5467r(6.0f, 2.0f);
                    ow22.m5472y(2.0f);
                    ow22.m5467r(5.0f, 4.0f);
                    ow22.m5460k(-1.11f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.99f, 0.9f, -1.99f, 2.0f);
                    ow22.m5467r(3.0f, 20.0f);
                    ow22.m5460k(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
                    ow22.m5466q(14.0f);
                    ow22.m5460k(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
                    ow22.m5467r(21.0f, 6.0f);
                    ow22.m5460k(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                    ow22.m5458g();
                    ow22.m5469t(19.0f, 20.0f);
                    ow22.m5467r(5.0f, 20.0f);
                    ow22.m5467r(5.0f, 9.0f);
                    ow22.m5466q(14.0f);
                    ow22.m5472y(11.0f);
                    ow22.m5458g();
                    C9660Sr0.m6796a(c9660Sr02, (ArrayList) ow22.f11278a, ax12);
                    c9714Tr02 = c9660Sr02.m6797b();
                    U51.f15187i = c9714Tr02;
                }
                AbstractC13453uq0.m34995a(c9714Tr02, AbstractC0677K8.m4019N(interfaceC1537XB4, 2131951971), null, 0L, interfaceC1537XB4, 0, 12);
                return ti2;
            case 20:
                InterfaceC1537XB interfaceC1537XB5 = (InterfaceC1537XB) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C6548fC c6548fC5 = (C6548fC) interfaceC1537XB5;
                    if (c6548fC5.m29314A()) {
                        c6548fC5.m29330R();
                        return ti2;
                    }
                }
                C9714Tr0 c9714Tr03 = LV1.f8725k;
                if (c9714Tr03 == null) {
                    C9660Sr0 c9660Sr03 = new C9660Sr0("AutoMirrored.Filled.KeyboardArrowLeft", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                    int i5 = AbstractC11647jm2.f50361a;
                    AX1 ax13 = new AX1(C8604zz.f62149b);
                    ArrayList arrayList2 = new ArrayList(32);
                    arrayList2.add(new C13768wm1(15.41f, 16.59f));
                    arrayList2.add(new C13605vm1(10.83f, 12.0f));
                    arrayList2.add(new C8841Dm1(4.58f, -4.59f));
                    arrayList2.add(new C13605vm1(14.0f, 6.0f));
                    arrayList2.add(new C8841Dm1(-6.0f, 6.0f));
                    arrayList2.add(new C8841Dm1(6.0f, 6.0f));
                    arrayList2.add(new C8841Dm1(1.41f, -1.41f));
                    arrayList2.add(C13116sm1.f57209c);
                    C9660Sr0.m6796a(c9660Sr03, arrayList2, ax13);
                    c9714Tr03 = c9660Sr03.m6797b();
                    LV1.f8725k = c9714Tr03;
                }
                AbstractC13453uq0.m34995a(c9714Tr03, AbstractC0677K8.m4019N(interfaceC1537XB5, 2131951975), null, 0L, interfaceC1537XB5, 0, 12);
                return ti2;
            case 21:
                InterfaceC1537XB interfaceC1537XB6 = (InterfaceC1537XB) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C6548fC c6548fC6 = (C6548fC) interfaceC1537XB6;
                    if (c6548fC6.m29314A()) {
                        c6548fC6.m29330R();
                        return ti2;
                    }
                }
                C9714Tr0 c9714Tr04 = AbstractC1609YI.f18470s;
                if (c9714Tr04 == null) {
                    C9660Sr0 c9660Sr04 = new C9660Sr0("AutoMirrored.Filled.KeyboardArrowRight", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                    int i6 = AbstractC11647jm2.f50361a;
                    AX1 ax14 = new AX1(C8604zz.f62149b);
                    ArrayList arrayList3 = new ArrayList(32);
                    arrayList3.add(new C13768wm1(8.59f, 16.59f));
                    arrayList3.add(new C13605vm1(13.17f, 12.0f));
                    arrayList3.add(new C13605vm1(8.59f, 7.41f));
                    arrayList3.add(new C13605vm1(10.0f, 6.0f));
                    arrayList3.add(new C8841Dm1(6.0f, 6.0f));
                    arrayList3.add(new C8841Dm1(-6.0f, 6.0f));
                    arrayList3.add(new C8841Dm1(-1.41f, -1.41f));
                    arrayList3.add(C13116sm1.f57209c);
                    C9660Sr0.m6796a(c9660Sr04, arrayList3, ax14);
                    c9714Tr04 = c9660Sr04.m6797b();
                    AbstractC1609YI.f18470s = c9714Tr04;
                }
                AbstractC13453uq0.m34995a(c9714Tr04, AbstractC0677K8.m4019N(interfaceC1537XB6, 2131951974), null, 0L, interfaceC1537XB6, 0, 12);
                return ti2;
            case 22:
                InterfaceC1537XB interfaceC1537XB7 = (InterfaceC1537XB) obj;
                int intValue3 = ((Number) obj2).intValue();
                C6548fC c6548fC7 = (C6548fC) interfaceC1537XB7;
                if (!c6548fC7.m29327O(intValue3 & 1, (intValue3 & 3) != 2)) {
                    c6548fC7.m29330R();
                }
                return ti2;
            case 23:
                InterfaceC1537XB interfaceC1537XB8 = (InterfaceC1537XB) obj;
                int intValue4 = ((Number) obj2).intValue();
                C6548fC c6548fC8 = (C6548fC) interfaceC1537XB8;
                if (!c6548fC8.m29327O(intValue4 & 1, (intValue4 & 3) != 2)) {
                    c6548fC8.m29330R();
                }
                return ti2;
            case 24:
                ((Number) obj2).intValue();
                ((InterfaceC1340UB) obj).getClass();
                return ti2;
            case 25:
                ((LayoutNode) ((InterfaceC1340UB) obj)).m9490f0((InterfaceC12255nX0) obj2);
                return ti2;
            case 26:
                ((LayoutNode) ((InterfaceC1340UB) obj)).m9492g0((InterfaceC11202h11) obj2);
                return ti2;
            case 27:
                InterfaceC1014PC interfaceC1014PC = (InterfaceC1014PC) obj2;
                LayoutNode layoutNode = (LayoutNode) ((InterfaceC1340UB) obj);
                layoutNode.f20647C = interfaceC1014PC;
                C7954qN c7954qN = layoutNode.f20651G;
                D02 d02 = AbstractC1277TC.f14551h;
                C12956rn1 c12956rn1 = (C12956rn1) interfaceC1014PC;
                c12956rn1.getClass();
                layoutNode.m9486c0((InterfaceC2015cR) QF0.m5961O(c12956rn1, d02));
                EnumC10270bJ0 enumC10270bJ0 = (EnumC10270bJ0) QF0.m5961O(c12956rn1, AbstractC1277TC.f14557n);
                if (layoutNode.f20645A != enumC10270bJ0) {
                    layoutNode.f20645A = enumC10270bJ0;
                    layoutNode.m9466G();
                    LayoutNode m9509w = layoutNode.m9509w();
                    if (m9509w != null) {
                        m9509w.m9464E();
                    }
                    layoutNode.m9465F();
                    for (AbstractC11039g11 abstractC11039g11 = (AbstractC11039g11) c7954qN.f55492g; abstractC11039g11 != null; abstractC11039g11 = abstractC11039g11.getChild$ui()) {
                        abstractC11039g11.onLayoutDirectionChange();
                    }
                }
                layoutNode.m9494h0((Bn2) QF0.m5961O(c12956rn1, AbstractC1277TC.f14562s));
                if ((((AbstractC11039g11) c7954qN.f55492g).getAggregateChildKindSet$ui() & 32768) != 0) {
                    for (AbstractC11039g11 abstractC11039g112 = (AbstractC11039g11) c7954qN.f55492g; abstractC11039g112 != null; abstractC11039g112 = abstractC11039g112.getChild$ui()) {
                        if ((abstractC11039g112.getKindSet$ui() & 32768) != 0) {
                            AbstractC0766LQ abstractC0766LQ = abstractC11039g112;
                            ?? r5 = 0;
                            while (abstractC0766LQ != 0) {
                                if (abstractC0766LQ instanceof InterfaceC0882NC) {
                                    AbstractC11039g11 node = ((InterfaceC0882NC) abstractC0766LQ).getNode();
                                    if (node.isAttached()) {
                                        AbstractC12041m91.m32394d(node);
                                    } else {
                                        node.setUpdatedNodeAwaitingAttachForInvalidation$ui(true);
                                    }
                                } else if ((abstractC0766LQ.getKindSet$ui() & 32768) != 0 && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                                    AbstractC11039g11 abstractC11039g113 = abstractC0766LQ.f8682b;
                                    int i7 = 0;
                                    abstractC0766LQ = abstractC0766LQ;
                                    r5 = r5;
                                    while (abstractC11039g113 != null) {
                                        if ((abstractC11039g113.getKindSet$ui() & 32768) != 0) {
                                            i7++;
                                            r5 = r5;
                                            if (i7 == 1) {
                                                abstractC0766LQ = abstractC11039g113;
                                            } else {
                                                if (r5 == 0) {
                                                    r5 = new X31(new AbstractC11039g11[16]);
                                                }
                                                if (abstractC0766LQ != 0) {
                                                    r5.m8107b(abstractC0766LQ);
                                                    abstractC0766LQ = 0;
                                                }
                                                r5.m8107b(abstractC11039g113);
                                            }
                                        }
                                        abstractC11039g113 = abstractC11039g113.getChild$ui();
                                        abstractC0766LQ = abstractC0766LQ;
                                        r5 = r5;
                                    }
                                    if (i7 == 1) {
                                    }
                                }
                                abstractC0766LQ = IK1.m3465M(r5);
                            }
                        }
                        if ((abstractC11039g112.getAggregateChildKindSet$ui() & 32768) != 0) {
                        }
                    }
                }
                return ti2;
            case 28:
                long j4 = ((C9024Gx0) obj).f5379a;
                long j5 = ((C9024Gx0) obj2).f5379a;
                return AbstractC0677K8.m4002A0(500, 0, AbstractC11042g21.f45353a, 2);
            default:
                C1090QL c1090ql = (C1090QL) obj2;
                Long m6003b = c1090ql.m6003b();
                Long valueOf = Long.valueOf(((C7498jt) c1090ql.f12412d.getValue()).f50450e);
                C8754Bx0 c8754Bx0 = c1090ql.f12409a;
                return Uv2.m7484S(m6003b, valueOf, Integer.valueOf(c8754Bx0.f62137a), Integer.valueOf(c8754Bx0.f62138b), Integer.valueOf(c1090ql.m6002a()));
        }
    }
}

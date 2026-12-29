package p000;

import android.os.Build;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.compose.p003ui.platform.ComposeView;
import com.app.gamebooster.SoftrouterService;
import com.app.gamebooster.features.overlay.OverlayService;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: oj1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class C12454oj1 implements Function2 {

    /* renamed from: a */
    public final /* synthetic */ int f54240a;

    /* renamed from: b */
    public final /* synthetic */ OverlayService f54241b;

    public /* synthetic */ C12454oj1(OverlayService overlayService, int i) {
        this.f54240a = i;
        this.f54241b = overlayService;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f54240a;
        int i2 = 4;
        final OverlayService overlayService = this.f54241b;
        Object obj3 = C1472WB.f16785a;
        Ti2 ti2 = Ti2.f14964a;
        final int i3 = 1;
        final int i4 = 2;
        final int i5 = 0;
        switch (i) {
            case 0:
                InterfaceC13254te0 interfaceC13254te0 = (InterfaceC13254te0) obj;
                Function1 function1 = (Function1) obj2;
                int i6 = OverlayService.f26618t;
                AbstractC10379bz0.m10865q(interfaceC13254te0, "onSuccess");
                AbstractC10379bz0.m10865q(function1, "onError");
                int i7 = SoftrouterService.f26608j;
                OverlayService overlayService2 = this.f54241b;
                AbstractC13100sh0.m34346X(overlayService2);
                overlayService2.f26634q.post(new RunnableC8003r6(interfaceC13254te0, overlayService2, System.currentTimeMillis(), function1));
                break;
            case 1:
                boolean z = false;
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
                int intValue = ((Integer) obj2).intValue();
                int i8 = OverlayService.f26618t;
                if ((intValue & 3) != 2) {
                    z = true;
                }
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (!c6548fC.m29327O(intValue & 1, z)) {
                    c6548fC.m29330R();
                    break;
                } else {
                    final OverlayService overlayService3 = this.f54241b;
                    C9913Xi1 c9913Xi1 = (C9913Xi1) AbstractC11621je0.m31687n((C13360uD1) overlayService3.f26630m.f45980c, c6548fC).getValue();
                    C11637jj1 m16030e = overlayService3.m16030e();
                    int m16036k = overlayService3.m16036k();
                    int m29576l0 = C10987fk0.m29576l0((((C9913Xi1) r4.getValue()).f17923f * 11.0f) / 100.0f);
                    int i9 = m29576l0 >= 6 ? m29576l0 : 6;
                    boolean m29353h = c6548fC.m29353h(overlayService3);
                    Object m29325L = c6548fC.m29325L();
                    if (m29353h || m29325L == obj3) {
                        m29325L = new C0443Gg(2, overlayService3, OverlayService.class, "handleDrag", "handleDrag(FF)V", 0, 4);
                        c6548fC.m29358j0(m29325L);
                    }
                    Function2 function2 = (Function2) ((InterfaceC13198tE0) m29325L);
                    boolean m29353h2 = c6548fC.m29353h(overlayService3);
                    Object m29325L2 = c6548fC.m29325L();
                    if (m29353h2 || m29325L2 == obj3) {
                        Object c7870p8 = new C7870p8(0, overlayService3, OverlayService.class, "handleOverlayClick", "handleOverlayClick()V", 0, 15);
                        c6548fC.m29358j0(c7870p8);
                        m29325L2 = c7870p8;
                    }
                    InterfaceC13254te0 interfaceC13254te02 = (InterfaceC13254te0) ((InterfaceC13198tE0) m29325L2);
                    boolean m29353h3 = c6548fC.m29353h(overlayService3);
                    Object m29325L3 = c6548fC.m29325L();
                    if (m29353h3 || m29325L3 == obj3) {
                        Object c7870p82 = new C7870p8(0, overlayService3, OverlayService.class, "handlePillLongClick", "handlePillLongClick()V", 0, 16);
                        c6548fC.m29358j0(c7870p82);
                        m29325L3 = c7870p82;
                    }
                    InterfaceC13254te0 interfaceC13254te03 = (InterfaceC13254te0) ((InterfaceC13198tE0) m29325L3);
                    boolean m29353h4 = c6548fC.m29353h(overlayService3);
                    Object m29325L4 = c6548fC.m29325L();
                    if (m29353h4 || m29325L4 == obj3) {
                        m29325L4 = new C12781qj1(overlayService3, i4);
                        c6548fC.m29358j0(m29325L4);
                    }
                    InterfaceC13254te0 interfaceC13254te04 = (InterfaceC13254te0) m29325L4;
                    boolean m29353h5 = c6548fC.m29353h(overlayService3);
                    Object m29325L5 = c6548fC.m29325L();
                    if (m29353h5 || m29325L5 == obj3) {
                        m29325L5 = new C12781qj1(overlayService3, 3);
                        c6548fC.m29358j0(m29325L5);
                    }
                    InterfaceC13254te0 interfaceC13254te05 = (InterfaceC13254te0) m29325L5;
                    boolean m29353h6 = c6548fC.m29353h(overlayService3);
                    Object m29325L6 = c6548fC.m29325L();
                    if (m29353h6 || m29325L6 == obj3) {
                        m29325L6 = new C12781qj1(overlayService3, i2);
                        c6548fC.m29358j0(m29325L6);
                    }
                    InterfaceC13254te0 interfaceC13254te06 = (InterfaceC13254te0) m29325L6;
                    boolean m29353h7 = c6548fC.m29353h(overlayService3);
                    Object m29325L7 = c6548fC.m29325L();
                    if (m29353h7 || m29325L7 == obj3) {
                        Object c7870p83 = new C7870p8(0, overlayService3, OverlayService.class, "showExpandedOverlay", "showExpandedOverlay()V", 0, 17);
                        c6548fC.m29358j0(c7870p83);
                        m29325L7 = c7870p83;
                    }
                    InterfaceC13254te0 interfaceC13254te07 = (InterfaceC13254te0) ((InterfaceC13198tE0) m29325L7);
                    boolean m29353h8 = c6548fC.m29353h(overlayService3);
                    Object m29325L8 = c6548fC.m29325L();
                    if (m29353h8 || m29325L8 == obj3) {
                        m29325L8 = new Function1() { // from class: pj1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                WindowManager.LayoutParams layoutParams;
                                int i10 = i3;
                                Ti2 ti22 = Ti2.f14964a;
                                OverlayService overlayService4 = overlayService3;
                                switch (i10) {
                                    case 0:
                                        C10721e40 c10721e40 = (C10721e40) obj4;
                                        overlayService4.f26627j.m29681j(c10721e40);
                                        if (c10721e40 == null) {
                                            overlayService4.m16027b();
                                        } else if (overlayService4.f26631n) {
                                            ViewGroup viewGroup = overlayService4.f26620c;
                                            if ((viewGroup != null ? viewGroup.getParent() : null) != null) {
                                                ComposeView composeView = overlayService4.f26625h;
                                                if ((composeView != null ? composeView.getParent() : null) == null) {
                                                    WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(-1, -1, 2038, 264, -3);
                                                    layoutParams2.gravity = 8388659;
                                                    if (Build.VERSION.SDK_INT >= 31) {
                                                        layoutParams2.flags |= 4;
                                                        layoutParams2.setBlurBehindRadius(18);
                                                    }
                                                    ComposeView m16032g = overlayService4.m16032g(new C8352wB(new C12454oj1(overlayService4, 2), true, -187781225));
                                                    overlayService4.f26626i = layoutParams2;
                                                    overlayService4.f26625h = m16032g;
                                                    WindowManager windowManager = overlayService4.f26619b;
                                                    if (windowManager == null) {
                                                        AbstractC10379bz0.m10851d0("windowManager");
                                                        throw null;
                                                    }
                                                    windowManager.addView(m16032g, layoutParams2);
                                                } else {
                                                    ComposeView composeView2 = overlayService4.f26625h;
                                                    if (composeView2 != null && (layoutParams = overlayService4.f26626i) != null) {
                                                        try {
                                                            WindowManager windowManager2 = overlayService4.f26619b;
                                                            if (windowManager2 == null) {
                                                                AbstractC10379bz0.m10851d0("windowManager");
                                                                throw null;
                                                            }
                                                            windowManager2.updateViewLayout(composeView2, layoutParams);
                                                        } catch (Throwable th) {
                                                            AbstractC13426uh0.m34972o(th);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        return ti22;
                                    case 1:
                                        overlayService4.f26630m.m29964m(new C9481Pi1(((Integer) obj4).intValue()));
                                        overlayService4.m16033h();
                                        overlayService4.m16034i();
                                        if (overlayService4.f26632o) {
                                            overlayService4.m16040o();
                                        }
                                        return ti22;
                                    default:
                                        int intValue2 = ((Integer) obj4).intValue();
                                        int i11 = OverlayService.f26618t;
                                        overlayService4.f26630m.m29964m(new C9265Li1(intValue2));
                                        overlayService4.m16034i();
                                        if (overlayService4.f26632o) {
                                            overlayService4.m16040o();
                                        }
                                        return ti22;
                                }
                            }
                        };
                        c6548fC.m29358j0(m29325L8);
                    }
                    Function1 function12 = (Function1) m29325L8;
                    boolean m29353h9 = c6548fC.m29353h(overlayService3);
                    Object m29325L9 = c6548fC.m29325L();
                    if (m29353h9 || m29325L9 == obj3) {
                        m29325L9 = new Function1() { // from class: pj1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                WindowManager.LayoutParams layoutParams;
                                int i10 = i4;
                                Ti2 ti22 = Ti2.f14964a;
                                OverlayService overlayService4 = overlayService3;
                                switch (i10) {
                                    case 0:
                                        C10721e40 c10721e40 = (C10721e40) obj4;
                                        overlayService4.f26627j.m29681j(c10721e40);
                                        if (c10721e40 == null) {
                                            overlayService4.m16027b();
                                        } else if (overlayService4.f26631n) {
                                            ViewGroup viewGroup = overlayService4.f26620c;
                                            if ((viewGroup != null ? viewGroup.getParent() : null) != null) {
                                                ComposeView composeView = overlayService4.f26625h;
                                                if ((composeView != null ? composeView.getParent() : null) == null) {
                                                    WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(-1, -1, 2038, 264, -3);
                                                    layoutParams2.gravity = 8388659;
                                                    if (Build.VERSION.SDK_INT >= 31) {
                                                        layoutParams2.flags |= 4;
                                                        layoutParams2.setBlurBehindRadius(18);
                                                    }
                                                    ComposeView m16032g = overlayService4.m16032g(new C8352wB(new C12454oj1(overlayService4, 2), true, -187781225));
                                                    overlayService4.f26626i = layoutParams2;
                                                    overlayService4.f26625h = m16032g;
                                                    WindowManager windowManager = overlayService4.f26619b;
                                                    if (windowManager == null) {
                                                        AbstractC10379bz0.m10851d0("windowManager");
                                                        throw null;
                                                    }
                                                    windowManager.addView(m16032g, layoutParams2);
                                                } else {
                                                    ComposeView composeView2 = overlayService4.f26625h;
                                                    if (composeView2 != null && (layoutParams = overlayService4.f26626i) != null) {
                                                        try {
                                                            WindowManager windowManager2 = overlayService4.f26619b;
                                                            if (windowManager2 == null) {
                                                                AbstractC10379bz0.m10851d0("windowManager");
                                                                throw null;
                                                            }
                                                            windowManager2.updateViewLayout(composeView2, layoutParams);
                                                        } catch (Throwable th) {
                                                            AbstractC13426uh0.m34972o(th);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        return ti22;
                                    case 1:
                                        overlayService4.f26630m.m29964m(new C9481Pi1(((Integer) obj4).intValue()));
                                        overlayService4.m16033h();
                                        overlayService4.m16034i();
                                        if (overlayService4.f26632o) {
                                            overlayService4.m16040o();
                                        }
                                        return ti22;
                                    default:
                                        int intValue2 = ((Integer) obj4).intValue();
                                        int i11 = OverlayService.f26618t;
                                        overlayService4.f26630m.m29964m(new C9265Li1(intValue2));
                                        overlayService4.m16034i();
                                        if (overlayService4.f26632o) {
                                            overlayService4.m16040o();
                                        }
                                        return ti22;
                                }
                            }
                        };
                        c6548fC.m29358j0(m29325L9);
                    }
                    Function1 function13 = (Function1) m29325L9;
                    boolean m29353h10 = c6548fC.m29353h(overlayService3);
                    Object m29325L10 = c6548fC.m29325L();
                    if (m29353h10 || m29325L10 == obj3) {
                        m29325L10 = new C12781qj1(overlayService3, 5);
                        c6548fC.m29358j0(m29325L10);
                    }
                    InterfaceC13254te0 interfaceC13254te08 = (InterfaceC13254te0) m29325L10;
                    boolean m29353h11 = c6548fC.m29353h(overlayService3);
                    Object m29325L11 = c6548fC.m29325L();
                    if (m29353h11 || m29325L11 == obj3) {
                        Object c7870p84 = new C7870p8(0, overlayService3, OverlayService.class, "handlePillLongClick", "handlePillLongClick()V", 0, 12);
                        c6548fC.m29358j0(c7870p84);
                        m29325L11 = c7870p84;
                    }
                    InterfaceC13254te0 interfaceC13254te09 = (InterfaceC13254te0) ((InterfaceC13198tE0) m29325L11);
                    boolean m29353h12 = c6548fC.m29353h(overlayService3);
                    Object m29325L12 = c6548fC.m29325L();
                    if (m29353h12 || m29325L12 == obj3) {
                        Object c7870p85 = new C7870p8(0, overlayService3, OverlayService.class, "handlePillClick", "handlePillClick()V", 0, 13);
                        c6548fC.m29358j0(c7870p85);
                        m29325L12 = c7870p85;
                    }
                    InterfaceC13254te0 interfaceC13254te010 = (InterfaceC13254te0) ((InterfaceC13198tE0) m29325L12);
                    boolean m29353h13 = c6548fC.m29353h(overlayService3);
                    Object m29325L13 = c6548fC.m29325L();
                    if (m29353h13 || m29325L13 == obj3) {
                        Object c7870p86 = new C7870p8(0, overlayService3, OverlayService.class, "refreshOverlayLayout", "refreshOverlayLayout()V", 0, 14);
                        c6548fC.m29358j0(c7870p86);
                        m29325L13 = c7870p86;
                    }
                    FB1.m2138J(null, c9913Xi1, m16030e, m16036k, i9, function2, interfaceC13254te02, interfaceC13254te03, interfaceC13254te04, interfaceC13254te05, interfaceC13254te06, interfaceC13254te07, function12, function13, interfaceC13254te08, interfaceC13254te09, interfaceC13254te010, (InterfaceC13254te0) ((InterfaceC13198tE0) m29325L13), c6548fC, 0);
                    break;
                }
            case 2:
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                int intValue2 = ((Integer) obj2).intValue();
                int i10 = OverlayService.f26618t;
                C6548fC c6548fC2 = (C6548fC) interfaceC1537XB2;
                if (!c6548fC2.m29327O(intValue2 & 1, (intValue2 & 3) != 2)) {
                    c6548fC2.m29330R();
                    break;
                } else {
                    C10721e40 c10721e40 = (C10721e40) AbstractC11621je0.m31687n(overlayService.f26627j, c6548fC2).getValue();
                    if (c10721e40 != null) {
                        c6548fC2.m29337Y(-2142951537);
                        AbstractC13100sh0.m34358f(AbstractC1783b.f20567c, c10721e40.f43787a, c10721e40.f43788b, c10721e40.f43789c, c10721e40.f43790d, c10721e40.f43791e, c10721e40.f43792f, c10721e40.f43793g, c10721e40.f43794h, c10721e40.f43795i, c10721e40.f43796j, c10721e40.f43797k, c10721e40.f43798l, c10721e40.f43799m, c6548fC2, 6);
                        c6548fC2.m29367p(false);
                        break;
                    } else {
                        c6548fC2.m29337Y(-2142951538);
                        c6548fC2.m29367p(false);
                        break;
                    }
                }
            case 3:
                InterfaceC1537XB interfaceC1537XB3 = (InterfaceC1537XB) obj;
                int intValue3 = ((Integer) obj2).intValue();
                int i11 = OverlayService.f26618t;
                C6548fC c6548fC3 = (C6548fC) interfaceC1537XB3;
                if (!c6548fC3.m29327O(intValue3 & 1, (intValue3 & 3) != 2)) {
                    c6548fC3.m29330R();
                    break;
                } else {
                    final boolean z2 = ((C9913Xi1) AbstractC11621je0.m31687n((C13360uD1) overlayService.f26630m.f45980c, c6548fC3).getValue()).f17920c;
                    if (Build.VERSION.SDK_INT >= 31) {
                        c6548fC3.m29337Y(-1124860516);
                        boolean m29353h14 = c6548fC3.m29353h(overlayService) | c6548fC3.m29351g(z2);
                        Object m29325L14 = c6548fC3.m29325L();
                        if (m29353h14 || m29325L14 == obj3) {
                            m29325L14 = new InterfaceC13254te0() { // from class: rj1
                                @Override // p000.InterfaceC13254te0
                                public final Object invoke() {
                                    int blurBehindRadius;
                                    switch (i5) {
                                        case 0:
                                            OverlayService overlayService4 = overlayService;
                                            WindowManager.LayoutParams layoutParams = overlayService4.f26624g;
                                            if (layoutParams != null) {
                                                boolean z3 = z2;
                                                int i12 = z3 ? 18 : 0;
                                                int i13 = layoutParams.flags;
                                                int i14 = z3 ? i13 & (-17) : i13 | 16;
                                                int i15 = z3 ? i14 | 4 : i14 & (-5);
                                                int i16 = z3 ? -1 : 1;
                                                int i17 = z3 ? -1 : 1;
                                                blurBehindRadius = layoutParams.getBlurBehindRadius();
                                                if (blurBehindRadius != i12 || layoutParams.flags != i15 || layoutParams.width != i16 || layoutParams.height != i17) {
                                                    layoutParams.setBlurBehindRadius(i12);
                                                    layoutParams.flags = i15;
                                                    layoutParams.width = i16;
                                                    layoutParams.height = i17;
                                                    ComposeView composeView = overlayService4.f26623f;
                                                    if (composeView != null && composeView.getParent() != null) {
                                                        WindowManager windowManager = overlayService4.f26619b;
                                                        if (windowManager == null) {
                                                            AbstractC10379bz0.m10851d0("windowManager");
                                                            throw null;
                                                        }
                                                        windowManager.updateViewLayout(composeView, layoutParams);
                                                    }
                                                }
                                            }
                                            return Ti2.f14964a;
                                        default:
                                            OverlayService overlayService5 = overlayService;
                                            WindowManager.LayoutParams layoutParams2 = overlayService5.f26624g;
                                            if (layoutParams2 != null) {
                                                boolean z4 = z2;
                                                int i18 = z4 ? layoutParams2.flags & (-17) : layoutParams2.flags | 16;
                                                int i19 = z4 ? -1 : 1;
                                                int i20 = z4 ? -1 : 1;
                                                if (layoutParams2.flags != i18 || layoutParams2.width != i19 || layoutParams2.height != i20) {
                                                    layoutParams2.flags = i18;
                                                    layoutParams2.width = i19;
                                                    layoutParams2.height = i20;
                                                    ComposeView composeView2 = overlayService5.f26623f;
                                                    if (composeView2 != null && composeView2.getParent() != null) {
                                                        WindowManager windowManager2 = overlayService5.f26619b;
                                                        if (windowManager2 == null) {
                                                            AbstractC10379bz0.m10851d0("windowManager");
                                                            throw null;
                                                        }
                                                        windowManager2.updateViewLayout(composeView2, layoutParams2);
                                                    }
                                                }
                                            }
                                            return Ti2.f14964a;
                                    }
                                }
                            };
                            c6548fC3.m29358j0(m29325L14);
                        }
                        AbstractC9028Gz0.m2891p((InterfaceC13254te0) m29325L14, c6548fC3);
                        c6548fC3.m29367p(false);
                    } else {
                        c6548fC3.m29337Y(-1123644324);
                        boolean m29353h15 = c6548fC3.m29353h(overlayService) | c6548fC3.m29351g(z2);
                        Object m29325L15 = c6548fC3.m29325L();
                        if (m29353h15 || m29325L15 == obj3) {
                            m29325L15 = new InterfaceC13254te0() { // from class: rj1
                                @Override // p000.InterfaceC13254te0
                                public final Object invoke() {
                                    int blurBehindRadius;
                                    switch (i3) {
                                        case 0:
                                            OverlayService overlayService4 = overlayService;
                                            WindowManager.LayoutParams layoutParams = overlayService4.f26624g;
                                            if (layoutParams != null) {
                                                boolean z3 = z2;
                                                int i12 = z3 ? 18 : 0;
                                                int i13 = layoutParams.flags;
                                                int i14 = z3 ? i13 & (-17) : i13 | 16;
                                                int i15 = z3 ? i14 | 4 : i14 & (-5);
                                                int i16 = z3 ? -1 : 1;
                                                int i17 = z3 ? -1 : 1;
                                                blurBehindRadius = layoutParams.getBlurBehindRadius();
                                                if (blurBehindRadius != i12 || layoutParams.flags != i15 || layoutParams.width != i16 || layoutParams.height != i17) {
                                                    layoutParams.setBlurBehindRadius(i12);
                                                    layoutParams.flags = i15;
                                                    layoutParams.width = i16;
                                                    layoutParams.height = i17;
                                                    ComposeView composeView = overlayService4.f26623f;
                                                    if (composeView != null && composeView.getParent() != null) {
                                                        WindowManager windowManager = overlayService4.f26619b;
                                                        if (windowManager == null) {
                                                            AbstractC10379bz0.m10851d0("windowManager");
                                                            throw null;
                                                        }
                                                        windowManager.updateViewLayout(composeView, layoutParams);
                                                    }
                                                }
                                            }
                                            return Ti2.f14964a;
                                        default:
                                            OverlayService overlayService5 = overlayService;
                                            WindowManager.LayoutParams layoutParams2 = overlayService5.f26624g;
                                            if (layoutParams2 != null) {
                                                boolean z4 = z2;
                                                int i18 = z4 ? layoutParams2.flags & (-17) : layoutParams2.flags | 16;
                                                int i19 = z4 ? -1 : 1;
                                                int i20 = z4 ? -1 : 1;
                                                if (layoutParams2.flags != i18 || layoutParams2.width != i19 || layoutParams2.height != i20) {
                                                    layoutParams2.flags = i18;
                                                    layoutParams2.width = i19;
                                                    layoutParams2.height = i20;
                                                    ComposeView composeView2 = overlayService5.f26623f;
                                                    if (composeView2 != null && composeView2.getParent() != null) {
                                                        WindowManager windowManager2 = overlayService5.f26619b;
                                                        if (windowManager2 == null) {
                                                            AbstractC10379bz0.m10851d0("windowManager");
                                                            throw null;
                                                        }
                                                        windowManager2.updateViewLayout(composeView2, layoutParams2);
                                                    }
                                                }
                                            }
                                            return Ti2.f14964a;
                                    }
                                }
                            };
                            c6548fC3.m29358j0(m29325L15);
                        }
                        AbstractC9028Gz0.m2891p((InterfaceC13254te0) m29325L15, c6548fC3);
                        c6548fC3.m29367p(false);
                    }
                    AbstractC13100sh0.m34353c(z2, null, AbstractC11527j10.m31408d(AbstractC0677K8.m4002A0(200, 0, null, 6), 2), AbstractC11527j10.m31409e(AbstractC0677K8.m4002A0(200, 0, null, 6), 2), null, FB1.m2174x0(-1723189700, new C8490yG(overlayService, i2), c6548fC3), c6548fC3, 200064, 18);
                    break;
                }
            default:
                InterfaceC1537XB interfaceC1537XB4 = (InterfaceC1537XB) obj;
                int intValue4 = ((Integer) obj2).intValue();
                int i12 = OverlayService.f26618t;
                C6548fC c6548fC4 = (C6548fC) interfaceC1537XB4;
                if (!c6548fC4.m29327O(intValue4 & 1, (intValue4 & 3) != 2)) {
                    c6548fC4.m29330R();
                    break;
                } else {
                    final OverlayService overlayService4 = this.f54241b;
                    C11637jj1 m16030e2 = overlayService4.m16030e();
                    C11197gz2 c11197gz2 = overlayService4.f26630m;
                    String str = overlayService4.f26633p;
                    String str2 = ((C9913Xi1) ((C13360uD1) c11197gz2.f45980c).f58302a.getValue()).f17929l;
                    boolean m29353h16 = c6548fC4.m29353h(overlayService4);
                    Object m29325L16 = c6548fC4.m29325L();
                    if (m29353h16 || m29325L16 == obj3) {
                        Object c7870p87 = new C7870p8(0, overlayService4, OverlayService.class, "showIdleOverlay", "showIdleOverlay()V", 0, 9);
                        c6548fC4.m29358j0(c7870p87);
                        m29325L16 = c7870p87;
                    }
                    InterfaceC13254te0 interfaceC13254te011 = (InterfaceC13254te0) ((InterfaceC13198tE0) m29325L16);
                    boolean m29353h17 = c6548fC4.m29353h(overlayService4);
                    Object m29325L17 = c6548fC4.m29325L();
                    if (m29353h17 || m29325L17 == obj3) {
                        Object c7870p88 = new C7870p8(0, overlayService4, OverlayService.class, "hideOverlay", "hideOverlay()V", 0, 10);
                        c6548fC4.m29358j0(c7870p88);
                        m29325L17 = c7870p88;
                    }
                    InterfaceC13254te0 interfaceC13254te012 = (InterfaceC13254te0) ((InterfaceC13198tE0) m29325L17);
                    boolean m29353h18 = c6548fC4.m29353h(overlayService4);
                    Object m29325L18 = c6548fC4.m29325L();
                    if (m29353h18 || m29325L18 == obj3) {
                        Object c7870p89 = new C7870p8(0, overlayService4, OverlayService.class, "openApp", "openApp()V", 0, 11);
                        c6548fC4.m29358j0(c7870p89);
                        m29325L18 = c7870p89;
                    }
                    InterfaceC13254te0 interfaceC13254te013 = (InterfaceC13254te0) ((InterfaceC13198tE0) m29325L18);
                    boolean m29353h19 = c6548fC4.m29353h(overlayService4);
                    Object m29325L19 = c6548fC4.m29325L();
                    if (m29353h19 || m29325L19 == obj3) {
                        m29325L19 = new C12454oj1(overlayService4, i5);
                        c6548fC4.m29358j0(m29325L19);
                    }
                    Function2 function22 = (Function2) m29325L19;
                    Object m29325L20 = c6548fC4.m29325L();
                    if (m29325L20 == obj3) {
                        m29325L20 = new R71(2);
                        c6548fC4.m29358j0(m29325L20);
                    }
                    InterfaceC13254te0 interfaceC13254te014 = (InterfaceC13254te0) m29325L20;
                    boolean m29353h20 = c6548fC4.m29353h(overlayService4);
                    Object m29325L21 = c6548fC4.m29325L();
                    if (m29353h20 || m29325L21 == obj3) {
                        m29325L21 = new Function1() { // from class: pj1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                WindowManager.LayoutParams layoutParams;
                                int i102 = i5;
                                Ti2 ti22 = Ti2.f14964a;
                                OverlayService overlayService42 = overlayService4;
                                switch (i102) {
                                    case 0:
                                        C10721e40 c10721e402 = (C10721e40) obj4;
                                        overlayService42.f26627j.m29681j(c10721e402);
                                        if (c10721e402 == null) {
                                            overlayService42.m16027b();
                                        } else if (overlayService42.f26631n) {
                                            ViewGroup viewGroup = overlayService42.f26620c;
                                            if ((viewGroup != null ? viewGroup.getParent() : null) != null) {
                                                ComposeView composeView = overlayService42.f26625h;
                                                if ((composeView != null ? composeView.getParent() : null) == null) {
                                                    WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(-1, -1, 2038, 264, -3);
                                                    layoutParams2.gravity = 8388659;
                                                    if (Build.VERSION.SDK_INT >= 31) {
                                                        layoutParams2.flags |= 4;
                                                        layoutParams2.setBlurBehindRadius(18);
                                                    }
                                                    ComposeView m16032g = overlayService42.m16032g(new C8352wB(new C12454oj1(overlayService42, 2), true, -187781225));
                                                    overlayService42.f26626i = layoutParams2;
                                                    overlayService42.f26625h = m16032g;
                                                    WindowManager windowManager = overlayService42.f26619b;
                                                    if (windowManager == null) {
                                                        AbstractC10379bz0.m10851d0("windowManager");
                                                        throw null;
                                                    }
                                                    windowManager.addView(m16032g, layoutParams2);
                                                } else {
                                                    ComposeView composeView2 = overlayService42.f26625h;
                                                    if (composeView2 != null && (layoutParams = overlayService42.f26626i) != null) {
                                                        try {
                                                            WindowManager windowManager2 = overlayService42.f26619b;
                                                            if (windowManager2 == null) {
                                                                AbstractC10379bz0.m10851d0("windowManager");
                                                                throw null;
                                                            }
                                                            windowManager2.updateViewLayout(composeView2, layoutParams);
                                                        } catch (Throwable th) {
                                                            AbstractC13426uh0.m34972o(th);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        return ti22;
                                    case 1:
                                        overlayService42.f26630m.m29964m(new C9481Pi1(((Integer) obj4).intValue()));
                                        overlayService42.m16033h();
                                        overlayService42.m16034i();
                                        if (overlayService42.f26632o) {
                                            overlayService42.m16040o();
                                        }
                                        return ti22;
                                    default:
                                        int intValue22 = ((Integer) obj4).intValue();
                                        int i112 = OverlayService.f26618t;
                                        overlayService42.f26630m.m29964m(new C9265Li1(intValue22));
                                        overlayService42.m16034i();
                                        if (overlayService42.f26632o) {
                                            overlayService42.m16040o();
                                        }
                                        return ti22;
                                }
                            }
                        };
                        c6548fC4.m29358j0(m29325L21);
                    }
                    Function1 function14 = (Function1) m29325L21;
                    boolean m29353h21 = c6548fC4.m29353h(overlayService4);
                    Object m29325L22 = c6548fC4.m29325L();
                    if (m29353h21 || m29325L22 == obj3) {
                        m29325L22 = new C12781qj1(overlayService4, i5);
                        c6548fC4.m29358j0(m29325L22);
                    }
                    AbstractC13019s81.m34090d(m16030e2, c11197gz2, str, str2, interfaceC13254te011, interfaceC13254te012, interfaceC13254te013, function22, interfaceC13254te014, function14, (InterfaceC13254te0) m29325L22, c6548fC4, 100663296);
                    break;
                }
        }
        return ti2;
    }
}

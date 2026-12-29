package p000;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class WM1 extends HM1 {

    /* renamed from: h */
    public final ArrayList f16879h;

    /* renamed from: i */
    public final HashSet f16880i;

    /* renamed from: j */
    public List f16881j;

    /* renamed from: k */
    public final ArrayList f16882k;

    /* renamed from: l */
    public ArrayList f16883l;

    /* renamed from: m */
    public InterfaceC10279bN1 f16884m;

    /* renamed from: n */
    public boolean f16885n;

    /* renamed from: o */
    public SM1 f16886o;

    /* renamed from: p */
    public AbstractC7575kw f16887p;

    /* renamed from: q */
    public final ArrayList f16888q;

    /* renamed from: r */
    public boolean f16889r;

    public WM1(S92 s92) {
        super(s92);
        this.f16879h = new ArrayList();
        this.f16880i = new HashSet();
        this.f16881j = new ArrayList();
        this.f16882k = new ArrayList();
        this.f16883l = new ArrayList();
        this.f16888q = new ArrayList();
    }

    /* renamed from: j */
    public static void m7911j(DM1 dm1, boolean z) {
        C1283TI toolbar;
        C1283TI toolbar2;
        int i = z ? 262144 : 393216;
        int i2 = z ? 16 : 0;
        dm1.setFocusable(i2);
        C10442cN1 headerConfig = dm1.getHeaderConfig();
        if (headerConfig != null && (toolbar2 = headerConfig.getToolbar()) != null) {
            toolbar2.setFocusable(i2);
        }
        dm1.setDescendantFocusability(i);
        C10442cN1 headerConfig2 = dm1.getHeaderConfig();
        if (headerConfig2 == null || (toolbar = headerConfig2.getToolbar()) == null) {
            return;
        }
        toolbar.setDescendantFocusability(i);
    }

    @Override // p000.HM1
    /* renamed from: a */
    public final SM1 mo3069a(DM1 dm1) {
        AbstractC10379bz0.m10865q(dm1, "screen");
        return VM1.f16225a[dm1.getStackPresentation().ordinal()] == 1 ? new C10116aN1(dm1) : new C10116aN1(dm1);
    }

    @Override // p000.HM1
    /* renamed from: c */
    public final boolean mo3071c(SM1 sm1) {
        return AbstractC8207tz.m34790L0(this.f5670a, sm1) && !AbstractC8207tz.m34790L0(this.f16880i, sm1);
    }

    @Override // p000.HM1
    /* renamed from: d */
    public final void mo3072d() {
        Iterator it = this.f16879h.iterator();
        while (it.hasNext()) {
            ((C10116aN1) ((InterfaceC10279bN1) it.next())).mo6347b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        AbstractC10379bz0.m10865q(canvas, "canvas");
        super.dispatchDraw(canvas);
        AbstractC7575kw abstractC7575kw = this.f16887p;
        if (abstractC7575kw != null) {
            abstractC7575kw.mo1490a(this.f16883l);
        }
        ArrayList arrayList = this.f16883l;
        this.f16883l = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            UM1 um1 = (UM1) it.next();
            WM1 wm1 = um1.f15361d;
            Canvas canvas2 = um1.f15358a;
            AbstractC10379bz0.m10862n(canvas2);
            super.drawChild(canvas2, um1.f15359b, um1.f15360c);
            um1.f15358a = null;
            um1.f15359b = null;
            um1.f15360c = 0L;
            this.f16882k.add(um1);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        AbstractC10379bz0.m10865q(canvas, "canvas");
        AbstractC10379bz0.m10865q(view, "child");
        ArrayList arrayList = this.f16883l;
        ArrayList arrayList2 = this.f16882k;
        UM1 um1 = arrayList2.isEmpty() ? new UM1(this) : (UM1) arrayList2.remove(Uv2.m7475H(arrayList2));
        um1.f15358a = canvas;
        um1.f15359b = view;
        um1.f15360c = j;
        arrayList.add(um1);
        return true;
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        AbstractC7575kw abstractC7575kw;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.endViewTransition(view);
        ArrayList arrayList = this.f16888q;
        arrayList.remove(view);
        if (arrayList.isEmpty() && (abstractC7575kw = this.f16887p) != null) {
            abstractC7575kw.f51252a = false;
        }
        if (this.f16885n) {
            this.f16885n = false;
            m7912k();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0328 A[LOOP:3: B:105:0x0322->B:107:0x0328, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0225 A[LOOP:0: B:82:0x021f->B:84:0x0225, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x025a A[LOOP:1: B:87:0x0254->B:89:0x025a, LOOP_END] */
    @Override // p000.HM1
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo3074f() {
        /*
            Method dump skipped, instructions count: 894
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.WM1.mo3074f():void");
    }

    public final ArrayList<InterfaceC10279bN1> getFragments() {
        return this.f16879h;
    }

    public final boolean getGoingForward() {
        return this.f16889r;
    }

    public final DM1 getRootScreen() {
        Object obj;
        DM1 screen;
        Iterator it = this.f5670a.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (!AbstractC8207tz.m34790L0(this.f16880i, (SM1) obj)) {
                break;
            }
        }
        SM1 sm1 = (SM1) obj;
        if (sm1 == null || (screen = sm1.getScreen()) == null) {
            throw new IllegalStateException("[RNScreens] Stack has no root screen set");
        }
        return screen;
    }

    public final List<String> getScreenIds() {
        ArrayList arrayList = this.f5670a;
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((SM1) it.next()).getScreen().getScreenId());
        }
        return arrayList2;
    }

    @Override // p000.HM1
    public DM1 getTopScreen() {
        InterfaceC10279bN1 interfaceC10279bN1 = this.f16884m;
        if (interfaceC10279bN1 != null) {
            return interfaceC10279bN1.getScreen();
        }
        return null;
    }

    @Override // p000.HM1
    /* renamed from: h */
    public final void mo3076h() {
        this.f16880i.clear();
        super.mo3076h();
    }

    @Override // p000.HM1
    /* renamed from: i */
    public final void mo3077i(int i) {
        Object obj = this.f5670a.get(i);
        AbstractC10379bz0.m10864p(obj, "get(...)");
        Cg2.m1330k(this.f16880i).remove((SM1) obj);
        super.mo3077i(i);
    }

    /* renamed from: k */
    public final void m7912k() {
        int m4350F = LV1.m4350F(this);
        Context context = getContext();
        AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher m4412z = LV1.m4412z((ReactContext) context, getId());
        if (m4412z != null) {
            m4412z.mo85g(new C12848r52(m4350F, getId(), 25));
        }
    }

    /* renamed from: l */
    public final void m7913l() {
        C1283TI toolbar;
        InterfaceC10279bN1 interfaceC10279bN1;
        boolean mo6346a;
        SM1 sm1;
        C1283TI toolbar2;
        KT1 kt1;
        ArrayList arrayList = this.f5670a;
        if (arrayList.size() > 1 && this.f16886o != null && (interfaceC10279bN1 = this.f16884m) != null) {
            if (Cg2.m1347s0(interfaceC10279bN1.getScreen())) {
                DM1 screen = interfaceC10279bN1.getScreen();
                AbstractC10379bz0.m10865q(screen, "<this>");
                AbstractComponentCallbacksC1822o fragment = screen.getFragment();
                mo6346a = ((fragment == null || (kt1 = ((C10116aN1) fragment).f20004r) == null) ? screen.getSheetInitialDetentIndex() : kt1.f7971g) > screen.getSheetLargestUndimmedDetentIndex();
            } else {
                mo6346a = ((C10116aN1) interfaceC10279bN1).mo6346a();
            }
            Iterator it = AbstractC8207tz.m34785G0(AbstractC8207tz.m34817m1(arrayList, C10987fk0.m29598w0(0, arrayList.size() - 1))).iterator();
            do {
                ListIterator listIterator = (ListIterator) ((GI1) it).f4875b;
                if (!listIterator.hasPrevious()) {
                    break;
                }
                sm1 = (SM1) listIterator.previous();
                int i = mo6346a ? 4 : 0;
                DM1 screen2 = sm1.getScreen();
                screen2.setImportantForAccessibility(i);
                C10442cN1 headerConfig = screen2.getHeaderConfig();
                if (headerConfig != null && (toolbar2 = headerConfig.getToolbar()) != null) {
                    toolbar2.setImportantForAccessibility(i);
                }
                m7911j(sm1.getScreen(), !mo6346a);
            } while (!sm1.equals(this.f16886o));
        }
        DM1 topScreen = getTopScreen();
        if (topScreen != null) {
            topScreen.setImportantForAccessibility(0);
            C10442cN1 headerConfig2 = topScreen.getHeaderConfig();
            if (headerConfig2 != null && (toolbar = headerConfig2.getToolbar()) != null) {
                toolbar.setImportantForAccessibility(0);
            }
        }
        DM1 topScreen2 = getTopScreen();
        if (topScreen2 != null) {
            m7911j(topScreen2, true);
        }
    }

    public final void setGoingForward(boolean z) {
        this.f16889r = z;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        AbstractC7575kw abstractC7575kw;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (!(view instanceof C12073mN1)) {
            throw new IllegalStateException(AbstractC9327Mm1.m4809p(view.getClass(), "[RNScreens] Unexpected type of ScreenStack direct subview ").toString());
        }
        super.startViewTransition(view);
        boolean isRemoving = ((C12073mN1) view).getFragment$react_native_screens_release().isRemoving();
        ArrayList arrayList = this.f16888q;
        if (isRemoving) {
            arrayList.add(view);
        }
        if (!arrayList.isEmpty() && (abstractC7575kw = this.f16887p) != null) {
            abstractC7575kw.f51252a = true;
        }
        this.f16885n = true;
    }
}

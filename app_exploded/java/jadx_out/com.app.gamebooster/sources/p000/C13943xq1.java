package p000;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import com.unity3d.services.UnityAdsConstants;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;

/* renamed from: xq1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13943xq1 extends AbstractC7777o0 {

    /* renamed from: a */
    public InterfaceC13254te0 f60667a;

    /* renamed from: b */
    public C8687Aq1 f60668b;

    /* renamed from: c */
    public String f60669c;

    /* renamed from: d */
    public final View f60670d;

    /* renamed from: e */
    public final boolean f60671e;

    /* renamed from: f */
    public final C10021Zi1 f60672f;

    /* renamed from: g */
    public final WindowManager f60673g;

    /* renamed from: h */
    public final WindowManager.LayoutParams f60674h;

    /* renamed from: i */
    public InterfaceC14267zq1 f60675i;

    /* renamed from: j */
    public EnumC10270bJ0 f60676j;

    /* renamed from: k */
    public final C9433Ol1 f60677k;

    /* renamed from: l */
    public final C9433Ol1 f60678l;

    /* renamed from: m */
    public C8808Cx0 f60679m;

    /* renamed from: n */
    public final C8024rR f60680n;

    /* renamed from: o */
    public final Rect f60681o;

    /* renamed from: p */
    public final C12256nX1 f60682p;

    /* renamed from: q */
    public C8450xe f60683q;

    /* renamed from: r */
    public final C9433Ol1 f60684r;

    /* renamed from: s */
    public boolean f60685s;

    /* renamed from: t */
    public final int[] f60686t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13943xq1(InterfaceC13254te0 interfaceC13254te0, C8687Aq1 c8687Aq1, String str, View view, InterfaceC2015cR interfaceC2015cR, InterfaceC14267zq1 interfaceC14267zq1, UUID uuid, boolean z) {
        super(view.getContext());
        C10021Zi1 c14105yq1 = Build.VERSION.SDK_INT >= 29 ? new C14105yq1(1) : new C10021Zi1(1);
        this.f60667a = interfaceC13254te0;
        this.f60668b = c8687Aq1;
        this.f60669c = str;
        this.f60670d = view;
        this.f60671e = z;
        this.f60672f = c14105yq1;
        Object systemService = view.getContext().getSystemService("window");
        AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f60673g = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        C8687Aq1 c8687Aq12 = this.f60668b;
        boolean m36160b = AbstractC8514ya.m36160b(view);
        boolean z2 = c8687Aq12.f534b;
        int i = c8687Aq12.f533a;
        if (z2 && m36160b) {
            i |= 8192;
        } else if (z2 && !m36160b) {
            i &= -8193;
        }
        layoutParams.flags = i;
        layoutParams.type = 1002;
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(2131951803));
        this.f60674h = layoutParams;
        this.f60675i = interfaceC14267zq1;
        this.f60676j = EnumC10270bJ0.f21742a;
        this.f60677k = AbstractC11621je0.m31648I(null);
        this.f60678l = AbstractC11621je0.m31648I(null);
        this.f60680n = AbstractC11621je0.m31691t(new C7684ma(this, 21));
        this.f60681o = new Rect();
        this.f60682p = new C12256nX1(new C8245ua(this, 2));
        setId(R.id.content);
        Yo2.m8700g(this, Yo2.m8695b(view));
        AbstractC10188ap2.m10473b(this, AbstractC10188ap2.m10472a(view));
        Zo2.m9068c(this, Zo2.m9067b(view));
        setTag(2131362080, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(interfaceC2015cR.mo1656f0((float) 8));
        setOutlineProvider(new C0867My(2));
        this.f60684r = AbstractC11621je0.m31648I(AbstractC8485yB.f60955a);
        this.f60686t = new int[2];
    }

    private final Function2 getContent() {
        return (Function2) this.f60684r.getValue();
    }

    public static /* synthetic */ void getParams$ui$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final YI0 getParentLayoutCoordinates() {
        return (YI0) this.f60678l.getValue();
    }

    private final C8808Cx0 getVisibleDisplayBounds() {
        this.f60672f.getClass();
        View view = this.f60670d;
        Rect rect = this.f60681o;
        view.getWindowVisibleDisplayFrame(rect);
        return new C8808Cx0(rect.left, rect.top, rect.right, rect.bottom);
    }

    private final void setContent(Function2 function2) {
        this.f60684r.setValue(function2);
    }

    private final void setParentLayoutCoordinates(YI0 yi0) {
        this.f60678l.setValue(yi0);
    }

    @Override // p000.AbstractC7777o0
    public final void Content(InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-857613600);
        int i2 = (c6548fC.m29353h(this) ? 4 : 2) | i;
        if (c6548fC.m29327O(i2 & 1, (i2 & 3) != 2)) {
            getContent().invoke(c6548fC, 0);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C7711n0(this, i, 8);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f60668b.f535c) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getKeyCode() == 4 || keyEvent.getKeyCode() == 111) {
            KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
            if (keyDispatcherState == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                keyDispatcherState.startTracking(keyEvent, this);
                return true;
            }
            if (keyEvent.getAction() == 1 && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                InterfaceC13254te0 interfaceC13254te0 = this.f60667a;
                if (interfaceC13254te0 != null) {
                    interfaceC13254te0.invoke();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    /* renamed from: e */
    public final void m35877e(AbstractC0340FC abstractC0340FC, Function2 function2) {
        setParentCompositionContext(abstractC0340FC);
        setContent(function2);
        this.f60685s = true;
    }

    /* renamed from: f */
    public final void m35878f(InterfaceC13254te0 interfaceC13254te0, C8687Aq1 c8687Aq1, String str, EnumC10270bJ0 enumC10270bJ0) {
        int i;
        this.f60667a = interfaceC13254te0;
        this.f60669c = str;
        if (!AbstractC10379bz0.m10859k(this.f60668b, c8687Aq1)) {
            c8687Aq1.getClass();
            this.f60668b = c8687Aq1;
            boolean m36160b = AbstractC8514ya.m36160b(this.f60670d);
            boolean z = c8687Aq1.f534b;
            int i2 = c8687Aq1.f533a;
            if (z && m36160b) {
                i2 |= 8192;
            } else if (z && !m36160b) {
                i2 &= -8193;
            }
            WindowManager.LayoutParams layoutParams = this.f60674h;
            layoutParams.flags = i2;
            this.f60672f.getClass();
            this.f60673g.updateViewLayout(this, layoutParams);
        }
        int ordinal = enumC10270bJ0.ordinal();
        if (ordinal != 0) {
            i = 1;
            if (ordinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            i = 0;
        }
        super.setLayoutDirection(i);
    }

    /* renamed from: g */
    public final void m35879g() {
        YI0 parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.mo8553k()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates == null) {
                return;
            }
            long mo8555o = parentLayoutCoordinates.mo8555o();
            long mo8549O = this.f60671e ? parentLayoutCoordinates.mo8549O(0L) : parentLayoutCoordinates.mo8547F(0L);
            long round = (Math.round(Float.intBitsToFloat((int) (mo8549O >> 32))) << 32) | (Math.round(Float.intBitsToFloat((int) (mo8549O & 4294967295L))) & 4294967295L);
            int i = (int) (round >> 32);
            int i2 = (int) (round & 4294967295L);
            C8808Cx0 c8808Cx0 = new C8808Cx0(i, i2, ((int) (mo8555o >> 32)) + i, ((int) (mo8555o & 4294967295L)) + i2);
            if (c8808Cx0.equals(this.f60679m)) {
                return;
            }
            this.f60679m = c8808Cx0;
            m35881i();
        }
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.f60680n.getValue()).booleanValue();
    }

    public final WindowManager.LayoutParams getParams$ui() {
        return this.f60674h;
    }

    public final EnumC10270bJ0 getParentLayoutDirection() {
        return this.f60676j;
    }

    /* renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final C9024Gx0 m37046getPopupContentSizebOM6tXw() {
        return (C9024Gx0) this.f60677k.getValue();
    }

    public final InterfaceC14267zq1 getPositionProvider() {
        return this.f60675i;
    }

    @Override // p000.AbstractC7777o0
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f60685s;
    }

    public AbstractC7777o0 getSubCompositionView() {
        return this;
    }

    public final String getTestTag() {
        return this.f60669c;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    /* renamed from: h */
    public final void m35880h(YI0 yi0) {
        setParentLayoutCoordinates(yi0);
        m35879g();
    }

    /* renamed from: i */
    public final void m35881i() {
        C9024Gx0 m37046getPopupContentSizebOM6tXw;
        C8808Cx0 c8808Cx0 = this.f60679m;
        if (c8808Cx0 == null || (m37046getPopupContentSizebOM6tXw = m37046getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        long j = m37046getPopupContentSizebOM6tXw.f5379a;
        C8808Cx0 visibleDisplayBounds = getVisibleDisplayBounds();
        long j2 = ((visibleDisplayBounds.f2323d - visibleDisplayBounds.f2321b) & 4294967295L) | ((visibleDisplayBounds.f2322c - visibleDisplayBounds.f2320a) << 32);
        XE1 xe1 = new XE1();
        xe1.f17533a = 0L;
        this.f60682p.m32751c(this, C9267Lj1.f8854r, new C13780wq1(xe1, this, c8808Cx0, j2, j));
        long j3 = xe1.f17533a;
        WindowManager.LayoutParams layoutParams = this.f60674h;
        layoutParams.x = (int) (j3 >> 32);
        layoutParams.y = (int) (j3 & 4294967295L);
        boolean z = this.f60668b.f537e;
        C10021Zi1 c10021Zi1 = this.f60672f;
        if (z) {
            c10021Zi1.mo9039f(this, (int) (j2 >> 32), (int) (j2 & 4294967295L));
        }
        c10021Zi1.getClass();
        this.f60673g.updateViewLayout(this, layoutParams);
    }

    @Override // p000.AbstractC7777o0
    public final void internalOnLayout$ui(boolean z, int i, int i2, int i3, int i4) {
        super.internalOnLayout$ui(z, i, i2, i3, i4);
        this.f60668b.getClass();
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        WindowManager.LayoutParams layoutParams = this.f60674h;
        layoutParams.width = measuredWidth;
        layoutParams.height = childAt.getMeasuredHeight();
        this.f60672f.getClass();
        this.f60673g.updateViewLayout(this, layoutParams);
    }

    @Override // p000.AbstractC7777o0
    public final void internalOnMeasure$ui(int i, int i2) {
        this.f60668b.getClass();
        C8808Cx0 visibleDisplayBounds = getVisibleDisplayBounds();
        super.internalOnMeasure$ui(View.MeasureSpec.makeMeasureSpec(visibleDisplayBounds.f2322c - visibleDisplayBounds.f2320a, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(visibleDisplayBounds.f2323d - visibleDisplayBounds.f2321b, Integer.MIN_VALUE));
    }

    @Override // p000.AbstractC7777o0, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f60682p.m32752d();
        if (!this.f60668b.f535c || Build.VERSION.SDK_INT < 33) {
            return;
        }
        if (this.f60683q == null) {
            this.f60683q = new C8450xe(this.f60667a, 0);
        }
        AbstractC1394V2.m7556e(this, this.f60683q);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C12256nX1 c12256nX1 = this.f60682p;
        WX0 wx0 = c12256nX1.f53291h;
        if (wx0 != null) {
            wx0.m7959g();
        }
        c12256nX1.m32749a();
        if (Build.VERSION.SDK_INT >= 33) {
            AbstractC1394V2.m7557f(this, this.f60683q);
        }
        this.f60683q = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f60668b.f536d) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || motionEvent.getX() >= getWidth() || motionEvent.getY() < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || motionEvent.getY() >= getHeight())) {
            InterfaceC13254te0 interfaceC13254te0 = this.f60667a;
            if (interfaceC13254te0 != null) {
                interfaceC13254te0.invoke();
                return true;
            }
        } else {
            if (motionEvent == null || motionEvent.getAction() != 4) {
                return super.onTouchEvent(motionEvent);
            }
            InterfaceC13254te0 interfaceC13254te02 = this.f60667a;
            if (interfaceC13254te02 != null) {
                interfaceC13254te02.invoke();
            }
        }
        return true;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
    }

    public final void setParentLayoutDirection(EnumC10270bJ0 enumC10270bJ0) {
        this.f60676j = enumC10270bJ0;
    }

    /* renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m37047setPopupContentSizefhxjrPA(C9024Gx0 c9024Gx0) {
        this.f60677k.setValue(c9024Gx0);
    }

    public final void setPositionProvider(InterfaceC14267zq1 interfaceC14267zq1) {
        this.f60675i = interfaceC14267zq1;
    }

    public final void setTestTag(String str) {
        this.f60669c = str;
    }
}

package p000;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import kotlin.KotlinNothingValueException;

/* renamed from: o0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7777o0 extends ViewGroup {
    public static final int $stable = 8;
    private WeakReference<AbstractC0340FC> cachedViewTreeCompositionContext;
    private InterfaceC0276EC composition;
    private boolean creatingComposition;
    private InterfaceC13254te0 disposeViewCompositionStrategy;
    private boolean isTransitionGroupSet;
    private AbstractC0340FC parentContext;
    private IBinder previousAttachedWindowToken;
    private boolean showLayoutBounds;

    public AbstractC7777o0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        ViewOnAttachStateChangeListenerC14097yn2 viewOnAttachStateChangeListenerC14097yn2 = new ViewOnAttachStateChangeListenerC14097yn2(this, 1);
        addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC14097yn2);
        C14259zn2 c14259zn2 = new C14259zn2(this);
        FB1.m2161k0(this).f57269a.add(c14259zn2);
        this.disposeViewCompositionStrategy = new C0961OP(this, viewOnAttachStateChangeListenerC14097yn2, c14259zn2, 2);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    private final void setParentContext(AbstractC0340FC abstractC0340FC) {
        if (this.parentContext != abstractC0340FC) {
            this.parentContext = abstractC0340FC;
            if (abstractC0340FC != null) {
                this.cachedViewTreeCompositionContext = null;
            }
            InterfaceC0276EC interfaceC0276EC = this.composition;
            if (interfaceC0276EC != null) {
                interfaceC0276EC.dispose();
                this.composition = null;
                if (isAttachedToWindow()) {
                    m32889b();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.previousAttachedWindowToken != iBinder) {
            this.previousAttachedWindowToken = iBinder;
            this.cachedViewTreeCompositionContext = null;
        }
    }

    public abstract void Content(InterfaceC1537XB interfaceC1537XB, int i);

    /* renamed from: a */
    public final void m32888a() {
        if (this.creatingComposition) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        m32888a();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams) {
        m32888a();
        return super.addViewInLayout(view, i, layoutParams);
    }

    /* renamed from: b */
    public final void m32889b() {
        if (this.composition == null) {
            try {
                this.creatingComposition = true;
                this.composition = Lv2.m4580a(this, m32890c(), new C8352wB(new C7711n0(this, 0), true, -656146368));
            } finally {
                this.creatingComposition = false;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public final AbstractC0340FC m32890c() {
        VD1 vd1;
        InterfaceC0481HG interfaceC0481HG;
        C7685mb c7685mb;
        AbstractC0340FC abstractC0340FC = this.parentContext;
        if (abstractC0340FC == null) {
            abstractC0340FC = AbstractC12160mu2.m32552b(this);
            if (abstractC0340FC == null) {
                Object parent = getParent();
                while (abstractC0340FC == null && (parent instanceof View)) {
                    View view = (View) parent;
                    abstractC0340FC = AbstractC12160mu2.m32552b(view);
                    parent = Xo2.m8273b(view);
                }
            }
            if (abstractC0340FC != null) {
                AbstractC0340FC abstractC0340FC2 = (!(abstractC0340FC instanceof VD1) || ((PD1) ((VD1) abstractC0340FC).f16154v.getValue()).compareTo(PD1.f11415b) > 0) ? abstractC0340FC : null;
                if (abstractC0340FC2 != null) {
                    this.cachedViewTreeCompositionContext = new WeakReference<>(abstractC0340FC2);
                }
            } else {
                abstractC0340FC = null;
            }
            if (abstractC0340FC == null) {
                WeakReference<AbstractC0340FC> weakReference = this.cachedViewTreeCompositionContext;
                if (weakReference == null || (abstractC0340FC = weakReference.get()) == null || ((abstractC0340FC instanceof VD1) && ((PD1) ((VD1) abstractC0340FC).f16154v.getValue()).compareTo(PD1.f11415b) <= 0)) {
                    abstractC0340FC = null;
                }
                if (abstractC0340FC == null) {
                    if (!isAttachedToWindow()) {
                        AbstractC13145sw0.m34491b("Cannot locate windowRecomposer; View " + this + " is not attached to a window");
                    }
                    Object parent2 = getParent();
                    View view2 = this;
                    while (parent2 instanceof View) {
                        View view3 = (View) parent2;
                        if (view3.getId() == 16908290) {
                            break;
                        }
                        view2 = view3;
                        parent2 = view3.getParent();
                    }
                    AbstractC0340FC m32552b = AbstractC12160mu2.m32552b(view2);
                    if (m32552b == null) {
                        ((C10856eu2) AbstractC11182gu2.f45915a.get()).getClass();
                        C12505p00 c12505p00 = C12505p00.f54523a;
                        C13497v42 c13497v42 = C7545kb.f51001l;
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            interfaceC0481HG = (InterfaceC0481HG) C7545kb.f51001l.getValue();
                        } else {
                            interfaceC0481HG = (InterfaceC0481HG) C7545kb.f51002m.get();
                            if (interfaceC0481HG == null) {
                                throw new IllegalStateException("no AndroidUiDispatcher for this thread");
                            }
                        }
                        InterfaceC0481HG plus = interfaceC0481HG.plus(c12505p00);
                        N11 n11 = (N11) plus.get(V81.f16068i);
                        if (n11 != null) {
                            C7685mb c7685mb2 = new C7685mb(n11);
                            C12273ne0 c12273ne0 = (C12273ne0) c7685mb2.f52588c;
                            synchronized (c12273ne0.f53351b) {
                                c12273ne0.f53350a = false;
                                c7685mb = c7685mb2;
                            }
                        } else {
                            c7685mb = 0;
                        }
                        YE1 ye1 = new YE1();
                        InterfaceC0481HG interfaceC0481HG2 = (W11) plus.get(W81.f16755g);
                        if (interfaceC0481HG2 == null) {
                            interfaceC0481HG2 = new X11();
                            ye1.f18428a = interfaceC0481HG2;
                        }
                        if (c7685mb != 0) {
                            c12505p00 = c7685mb;
                        }
                        InterfaceC0481HG plus2 = plus.plus(c12505p00).plus(interfaceC0481HG2);
                        vd1 = new VD1(plus2);
                        synchronized (vd1.f16136d) {
                            vd1.f16153u = true;
                        }
                        C8224uF m8923b = AbstractC1676ZI.m8923b(plus2);
                        XN0 m8695b = Yo2.m8695b(view2);
                        HN0 lifecycle = m8695b != null ? m8695b.getLifecycle() : null;
                        if (lifecycle == null) {
                            AbstractC13145sw0.m34492c("ViewTreeLifecycleOwner not found from " + view2);
                            throw new KotlinNothingValueException();
                        }
                        view2.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC11881lA1(view2, vd1));
                        lifecycle.mo3078a(new C11834ku2(m8923b, c7685mb, vd1, ye1, view2));
                        view2.setTag(2131361895, vd1);
                        C9046Hh0 c9046Hh0 = C9046Hh0.f5938a;
                        Handler handler = view2.getHandler();
                        int i = AbstractC12943rj0.f56394a;
                        view2.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0273E9(AbstractC13263th0.m34687G(c9046Hh0, new C12780qj0(handler, "windowRecomposer cleanup", false).f55730e, null, new C11019fu2(vd1, view2, null), 2), 8));
                    } else {
                        if (!(m32552b instanceof VD1)) {
                            throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
                        }
                        vd1 = (VD1) m32552b;
                    }
                    VD1 vd12 = ((PD1) vd1.f16154v.getValue()).compareTo(PD1.f11415b) > 0 ? vd1 : null;
                    if (vd12 != null) {
                        this.cachedViewTreeCompositionContext = new WeakReference<>(vd12);
                    }
                    return vd1;
                }
            }
        }
        return abstractC0340FC;
    }

    public final void createComposition() {
        if (this.parentContext == null && !isAttachedToWindow()) {
            throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
        }
        m32889b();
    }

    public final void disposeComposition() {
        InterfaceC0276EC interfaceC0276EC = this.composition;
        if (interfaceC0276EC != null) {
            interfaceC0276EC.dispose();
        }
        this.composition = null;
        requestLayout();
    }

    /* renamed from: getAutoClearFocusBehavior-4UtRPd4, reason: not valid java name */
    public final int m36880getAutoClearFocusBehavior4UtRPd4() {
        Object tag = getTag(2131361929);
        C8120sk c8120sk = tag instanceof C8120sk ? (C8120sk) tag : null;
        if (c8120sk != null) {
            return c8120sk.f57179a;
        }
        return 1;
    }

    public final boolean getHasComposition() {
        return this.composition != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.showLayoutBounds;
    }

    public void internalOnLayout$ui(boolean z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i3 - i) - getPaddingRight(), (i4 - i2) - getPaddingBottom());
        }
    }

    public void internalOnMeasure$ui(int i, int i2) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i, i2);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i2)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup
    public boolean isTransitionGroup() {
        return !this.isTransitionGroupSet || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            m32889b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        internalOnLayout$ui(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        m32889b();
        internalOnMeasure$ui(i, i2);
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i);
        }
    }

    /* renamed from: setAutoClearFocusBehavior-17tfJxM, reason: not valid java name */
    public final void m36881setAutoClearFocusBehavior17tfJxM(int i) {
        setTag(2131361929, new C8120sk(i));
    }

    public final void setParentCompositionContext(AbstractC0340FC abstractC0340FC) {
        setParentContext(abstractC0340FC);
    }

    public final void setShowLayoutBounds(boolean z) {
        this.showLayoutBounds = z;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((InterfaceC9159Jj1) childAt).setShowLayoutBounds(z);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z) {
        super.setTransitionGroup(z);
        this.isTransitionGroupSet = true;
    }

    public final void setViewCompositionStrategy(An2 an2) {
        InterfaceC13254te0 interfaceC13254te0 = this.disposeViewCompositionStrategy;
        if (interfaceC13254te0 != null) {
            interfaceC13254te0.invoke();
        }
        this.disposeViewCompositionStrategy = an2.mo313d(this);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i) {
        m32888a();
        super.addView(view, i);
    }

    @Override // android.view.ViewGroup
    public boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        m32888a();
        return super.addViewInLayout(view, i, layoutParams, z);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, int i2) {
        m32888a();
        super.addView(view, i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        m32888a();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        m32888a();
        super.addView(view, i, layoutParams);
    }

    public /* synthetic */ AbstractC7777o0(Context context) {
        this(context, null, 0);
    }
}

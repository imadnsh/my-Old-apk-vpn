package androidx.fragment.app;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13935xn2;
import p000.AbstractC8323vk;
import p000.AbstractC9993Yv1;
import p000.C11129gd0;
import p000.Qt2;

@Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00028\u0000\"\n\b\u0000\u0010\u0010*\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m32050d2 = {"Landroidx/fragment/app/FragmentContainerView;", "Landroid/widget/FrameLayout;", "Landroid/animation/LayoutTransition;", "transition", "LTi2;", "setLayoutTransition", "(Landroid/animation/LayoutTransition;)V", "Landroid/view/View$OnApplyWindowInsetsListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnApplyWindowInsetsListener", "(Landroid/view/View$OnApplyWindowInsetsListener;)V", "", "drawDisappearingViewsFirst", "setDrawDisappearingViewsLast", "(Z)V", "Landroidx/fragment/app/o;", "F", "getFragment", "()Landroidx/fragment/app/o;", "fragment_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class FragmentContainerView extends FrameLayout {

    /* renamed from: a */
    public final ArrayList f20960a;

    /* renamed from: b */
    public final ArrayList f20961b;

    /* renamed from: c */
    public View.OnApplyWindowInsetsListener f20962c;

    /* renamed from: d */
    public boolean f20963d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        String str;
        AbstractC10379bz0.m10865q(context, "context");
        this.f20960a = new ArrayList();
        this.f20961b = new ArrayList();
        this.f20963d = true;
        if (attributeSet != null) {
            String classAttribute = attributeSet.getClassAttribute();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC9993Yv1.f18913b, 0, 0);
            if (classAttribute == null) {
                classAttribute = obtainStyledAttributes.getString(0);
                str = "android:name";
            } else {
                str = "class";
            }
            obtainStyledAttributes.recycle();
            if (classAttribute == null || isInEditMode()) {
                return;
            }
            throw new UnsupportedOperationException("FragmentContainerView must be within a FragmentActivity to use " + str + "=\"" + classAttribute + '\"');
        }
    }

    /* renamed from: a */
    public final void m9801a(View view) {
        if (this.f20961b.contains(view)) {
            this.f20960a.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        AbstractC10379bz0.m10865q(view, "child");
        Object tag = view.getTag(2131362230);
        if ((tag instanceof AbstractComponentCallbacksC1822o ? (AbstractComponentCallbacksC1822o) tag : null) != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        Qt2 m35851k;
        AbstractC10379bz0.m10865q(windowInsets, "insets");
        Qt2 m6113g = Qt2.m6113g(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f20962c;
        if (onApplyWindowInsetsListener != null) {
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            AbstractC10379bz0.m10864p(onApplyWindowInsets, "onApplyWindowInsetsListe…lyWindowInsets(v, insets)");
            m35851k = Qt2.m6113g(null, onApplyWindowInsets);
        } else {
            m35851k = AbstractC13935xn2.m35851k(this, m6113g);
        }
        AbstractC10379bz0.m10864p(m35851k, "if (applyWindowInsetsLis…, insetsCompat)\n        }");
        if (!m35851k.f12764a.mo2808o()) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                AbstractC13935xn2.m35843c(getChildAt(i), m35851k);
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        AbstractC10379bz0.m10865q(canvas, "canvas");
        if (this.f20963d) {
            Iterator it = this.f20960a.iterator();
            while (it.hasNext()) {
                super.drawChild(canvas, (View) it.next(), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        AbstractC10379bz0.m10865q(canvas, "canvas");
        AbstractC10379bz0.m10865q(view, "child");
        if (this.f20963d) {
            ArrayList arrayList = this.f20960a;
            if (!arrayList.isEmpty() && arrayList.contains(view)) {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        this.f20961b.remove(view);
        if (this.f20960a.remove(view)) {
            this.f20963d = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends AbstractComponentCallbacksC1822o> F getFragment() {
        FragmentActivity fragmentActivity;
        AbstractC1831x supportFragmentManager;
        AbstractComponentCallbacksC1822o m9839F = AbstractC1831x.m9839F(this);
        if (m9839F == null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    fragmentActivity = null;
                    break;
                }
                if (context instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (fragmentActivity == null) {
                throw new IllegalStateException("View " + this + " is not within a subclass of FragmentActivity.");
            }
            supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        } else {
            if (!m9839F.isAdded()) {
                throw new IllegalStateException("The Fragment " + m9839F + " that owns View " + this + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
            }
            supportFragmentManager = m9839F.getChildFragmentManager();
        }
        return (F) supportFragmentManager.m9847D(getId());
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        AbstractC10379bz0.m10865q(windowInsets, "insets");
        return windowInsets;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View childAt = getChildAt(childCount);
                AbstractC10379bz0.m10864p(childAt, AdaptyUiEventListener.VIEW);
                m9801a(childAt);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        m9801a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        View childAt = getChildAt(i);
        AbstractC10379bz0.m10864p(childAt, AdaptyUiEventListener.VIEW);
        m9801a(childAt);
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        m9801a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            AbstractC10379bz0.m10864p(childAt, AdaptyUiEventListener.VIEW);
            m9801a(childAt);
        }
        super.removeViews(i, i2);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            AbstractC10379bz0.m10864p(childAt, AdaptyUiEventListener.VIEW);
            m9801a(childAt);
        }
        super.removeViewsInLayout(i, i2);
    }

    public final void setDrawDisappearingViewsLast(boolean drawDisappearingViewsFirst) {
        this.f20963d = drawDisappearingViewsFirst;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition transition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener listener) {
        this.f20962c = listener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (view.getParent() == this) {
            this.f20961b.add(view);
        }
        super.startViewTransition(view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet, AbstractC1831x abstractC1831x) {
        super(context, attributeSet);
        View view;
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(attributeSet, "attrs");
        this.f20960a = new ArrayList();
        this.f20961b = new ArrayList();
        this.f20963d = true;
        String classAttribute = attributeSet.getClassAttribute();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC9993Yv1.f18913b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        AbstractComponentCallbacksC1822o m9847D = abstractC1831x.m9847D(id);
        if (classAttribute != null && m9847D == null) {
            if (id == -1) {
                throw new IllegalStateException(AbstractC8323vk.m35203n("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
            }
            C11129gd0 m9851J = abstractC1831x.m9851J();
            context.getClassLoader();
            AbstractComponentCallbacksC1822o instantiate = AbstractComponentCallbacksC1822o.instantiate(m9851J.f45706a.f21066w.f22651b, classAttribute, null);
            AbstractC10379bz0.m10864p(instantiate, "fm.fragmentFactory.insta…ontext.classLoader, name)");
            instantiate.mFragmentId = id;
            instantiate.mContainerId = id;
            instantiate.mTag = string;
            instantiate.mFragmentManager = abstractC1831x;
            instantiate.mHost = abstractC1831x.f21066w;
            instantiate.onInflate(context, attributeSet, (Bundle) null);
            C1808a c1808a = new C1808a(abstractC1831x);
            c1808a.f60490p = true;
            instantiate.mContainer = this;
            instantiate.mInDynamicContainer = true;
            c1808a.mo9803c(getId(), instantiate, string, 1);
            c1808a.m9807i();
        }
        Iterator it = abstractC1831x.f21046c.m9785d().iterator();
        while (it.hasNext()) {
            C1802A c1802a = (C1802A) it.next();
            AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = c1802a.f20933c;
            if (abstractComponentCallbacksC1822o.mContainerId == getId() && (view = abstractComponentCallbacksC1822o.mView) != null && view.getParent() == null) {
                abstractComponentCallbacksC1822o.mContainer = this;
                c1802a.m9768b();
                c1802a.m9777k();
            }
        }
    }
}

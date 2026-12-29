package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.strictmode.FragmentTagUsageViolation;
import p000.AbstractC10476cd0;
import p000.AbstractC13577vd0;
import p000.AbstractC8323vk;
import p000.AbstractC9993Yv1;
import p000.C11129gd0;
import p000.C13414ud0;

/* renamed from: androidx.fragment.app.u */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class LayoutInflaterFactory2C1828u implements LayoutInflater.Factory2 {

    /* renamed from: a */
    public final AbstractC1831x f21025a;

    public LayoutInflaterFactory2C1828u(AbstractC1831x abstractC1831x) {
        this.f21025a = abstractC1831x;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        C1802A m9877g;
        boolean equals = FragmentContainerView.class.getName().equals(str);
        AbstractC1831x abstractC1831x = this.f21025a;
        if (equals) {
            return new FragmentContainerView(context, attributeSet, abstractC1831x);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC9993Yv1.f18912a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = AbstractComponentCallbacksC1822o.class.isAssignableFrom(C11129gd0.m29800a(attributeValue, context.getClassLoader()));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    AbstractComponentCallbacksC1822o m9847D = resourceId != -1 ? abstractC1831x.m9847D(resourceId) : null;
                    if (m9847D == null && string != null) {
                        m9847D = abstractC1831x.m9848E(string);
                    }
                    if (m9847D == null && id != -1) {
                        m9847D = abstractC1831x.m9847D(id);
                    }
                    if (m9847D == null) {
                        C11129gd0 m9851J = abstractC1831x.m9851J();
                        context.getClassLoader();
                        m9847D = AbstractComponentCallbacksC1822o.instantiate(m9851J.f45706a.f21066w.f22651b, attributeValue, null);
                        m9847D.mFromLayout = true;
                        m9847D.mFragmentId = resourceId != 0 ? resourceId : id;
                        m9847D.mContainerId = id;
                        m9847D.mTag = string;
                        m9847D.mInLayout = true;
                        m9847D.mFragmentManager = abstractC1831x;
                        AbstractC10476cd0 abstractC10476cd0 = abstractC1831x.f21066w;
                        m9847D.mHost = abstractC10476cd0;
                        m9847D.onInflate((Context) abstractC10476cd0.f22651b, attributeSet, m9847D.mSavedFragmentState);
                        m9877g = abstractC1831x.m9865a(m9847D);
                        if (AbstractC1831x.m9841M(2)) {
                            Log.v("FragmentManager", "Fragment " + m9847D + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (m9847D.mInLayout) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        m9847D.mInLayout = true;
                        m9847D.mFragmentManager = abstractC1831x;
                        AbstractC10476cd0 abstractC10476cd02 = abstractC1831x.f21066w;
                        m9847D.mHost = abstractC10476cd02;
                        m9847D.onInflate((Context) abstractC10476cd02.f22651b, attributeSet, m9847D.mSavedFragmentState);
                        m9877g = abstractC1831x.m9877g(m9847D);
                        if (AbstractC1831x.m9841M(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + m9847D + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    C13414ud0 c13414ud0 = AbstractC13577vd0.f59223a;
                    AbstractC13577vd0.m35178b(new FragmentTagUsageViolation(m9847D, viewGroup));
                    AbstractC13577vd0.m35177a(m9847D).getClass();
                    m9847D.mContainer = viewGroup;
                    m9877g.m9777k();
                    m9877g.m9776j();
                    View view2 = m9847D.mView;
                    if (view2 == null) {
                        throw new IllegalStateException(AbstractC8323vk.m35203n("Fragment ", attributeValue, " did not create a view."));
                    }
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (m9847D.mView.getTag() == null) {
                        m9847D.mView.setTag(string);
                    }
                    m9847D.mView.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1827t(this, m9877g));
                    return m9847D.mView;
                }
            }
        }
        return null;
    }
}

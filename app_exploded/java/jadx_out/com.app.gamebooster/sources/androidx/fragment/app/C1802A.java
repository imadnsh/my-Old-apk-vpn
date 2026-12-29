package androidx.fragment.app;

import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.strictmode.WrongFragmentContainerViolation;
import androidx.fragment.app.strictmode.WrongNestedHierarchyViolation;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import p000.AbstractC0804Lz;
import p000.AbstractC10476cd0;
import p000.AbstractC12302nn2;
import p000.AbstractC13577vd0;
import p000.AbstractC13935xn2;
import p000.AbstractC8432xM;
import p000.C11129gd0;
import p000.C13414ud0;
import p000.C9076Hw0;
import p000.FN0;
import p000.InterfaceC13449uo2;
import p000.ViewOnAttachStateChangeListenerC0273E9;
import p000.YX1;

/* renamed from: androidx.fragment.app.A */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C1802A {

    /* renamed from: a */
    public final C9076Hw0 f20931a;

    /* renamed from: b */
    public final C1803B f20932b;

    /* renamed from: c */
    public final AbstractComponentCallbacksC1822o f20933c;

    /* renamed from: d */
    public boolean f20934d = false;

    /* renamed from: e */
    public int f20935e = -1;

    public C1802A(C9076Hw0 c9076Hw0, C1803B c1803b, AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        this.f20931a = c9076Hw0;
        this.f20932b = c1803b;
        this.f20933c = abstractComponentCallbacksC1822o;
    }

    /* renamed from: a */
    public final void m9767a() {
        boolean m9841M = AbstractC1831x.m9841M(3);
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.f20933c;
        if (m9841M) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + abstractComponentCallbacksC1822o);
        }
        Bundle bundle = abstractComponentCallbacksC1822o.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        abstractComponentCallbacksC1822o.performActivityCreated(bundle2);
        this.f20931a.m3356g(abstractComponentCallbacksC1822o, bundle2, false);
    }

    /* renamed from: b */
    public final void m9768b() {
        View view;
        View view2;
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.f20933c;
        AbstractComponentCallbacksC1822o m9839F = AbstractC1831x.m9839F(abstractComponentCallbacksC1822o.mContainer);
        AbstractComponentCallbacksC1822o parentFragment = abstractComponentCallbacksC1822o.getParentFragment();
        if (m9839F != null && !m9839F.equals(parentFragment)) {
            int i = abstractComponentCallbacksC1822o.mContainerId;
            C13414ud0 c13414ud0 = AbstractC13577vd0.f59223a;
            StringBuilder sb = new StringBuilder("Attempting to nest fragment ");
            sb.append(abstractComponentCallbacksC1822o);
            sb.append(" within the view of parent fragment ");
            sb.append(m9839F);
            sb.append(" via container with ID ");
            AbstractC13577vd0.m35178b(new WrongNestedHierarchyViolation(abstractComponentCallbacksC1822o, AbstractC0804Lz.m4590g(i, " without using parent's childFragmentManager", sb)));
            AbstractC13577vd0.m35177a(abstractComponentCallbacksC1822o).getClass();
        }
        ArrayList arrayList = this.f20932b.f20936a;
        ViewGroup viewGroup = abstractComponentCallbacksC1822o.mContainer;
        int i2 = -1;
        if (viewGroup != null) {
            int indexOf = arrayList.indexOf(abstractComponentCallbacksC1822o);
            int i3 = indexOf - 1;
            while (true) {
                if (i3 < 0) {
                    while (true) {
                        indexOf++;
                        if (indexOf >= arrayList.size()) {
                            break;
                        }
                        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = (AbstractComponentCallbacksC1822o) arrayList.get(indexOf);
                        if (abstractComponentCallbacksC1822o2.mContainer == viewGroup && (view = abstractComponentCallbacksC1822o2.mView) != null) {
                            i2 = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o3 = (AbstractComponentCallbacksC1822o) arrayList.get(i3);
                    if (abstractComponentCallbacksC1822o3.mContainer == viewGroup && (view2 = abstractComponentCallbacksC1822o3.mView) != null) {
                        i2 = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i3--;
                }
            }
        }
        abstractComponentCallbacksC1822o.mContainer.addView(abstractComponentCallbacksC1822o.mView, i2);
    }

    /* renamed from: c */
    public final void m9769c() {
        boolean m9841M = AbstractC1831x.m9841M(3);
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.f20933c;
        if (m9841M) {
            Log.d("FragmentManager", "moveto ATTACHED: " + abstractComponentCallbacksC1822o);
        }
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = abstractComponentCallbacksC1822o.mTarget;
        C1802A c1802a = null;
        C1803B c1803b = this.f20932b;
        if (abstractComponentCallbacksC1822o2 != null) {
            C1802A c1802a2 = (C1802A) c1803b.f20937b.get(abstractComponentCallbacksC1822o2.mWho);
            if (c1802a2 == null) {
                throw new IllegalStateException("Fragment " + abstractComponentCallbacksC1822o + " declared target fragment " + abstractComponentCallbacksC1822o.mTarget + " that does not belong to this FragmentManager!");
            }
            abstractComponentCallbacksC1822o.mTargetWho = abstractComponentCallbacksC1822o.mTarget.mWho;
            abstractComponentCallbacksC1822o.mTarget = null;
            c1802a = c1802a2;
        } else {
            String str = abstractComponentCallbacksC1822o.mTargetWho;
            if (str != null && (c1802a = (C1802A) c1803b.f20937b.get(str)) == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(abstractComponentCallbacksC1822o);
                sb.append(" declared target fragment ");
                throw new IllegalStateException(AbstractC0804Lz.m4595l(abstractComponentCallbacksC1822o.mTargetWho, " that does not belong to this FragmentManager!", sb));
            }
        }
        if (c1802a != null) {
            c1802a.m9777k();
        }
        AbstractC1831x abstractC1831x = abstractComponentCallbacksC1822o.mFragmentManager;
        abstractComponentCallbacksC1822o.mHost = abstractC1831x.f21066w;
        abstractComponentCallbacksC1822o.mParentFragment = abstractC1831x.f21068y;
        C9076Hw0 c9076Hw0 = this.f20931a;
        c9076Hw0.m3363n(abstractComponentCallbacksC1822o, false);
        abstractComponentCallbacksC1822o.performAttach();
        c9076Hw0.m3357h(abstractComponentCallbacksC1822o, false);
    }

    /* renamed from: d */
    public final int m9770d() {
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.f20933c;
        if (abstractComponentCallbacksC1822o.mFragmentManager == null) {
            return abstractComponentCallbacksC1822o.mState;
        }
        int i = this.f20935e;
        int ordinal = abstractComponentCallbacksC1822o.mMaxState.ordinal();
        if (ordinal == 1) {
            i = Math.min(i, 0);
        } else if (ordinal == 2) {
            i = Math.min(i, 1);
        } else if (ordinal == 3) {
            i = Math.min(i, 5);
        } else if (ordinal != 4) {
            i = Math.min(i, -1);
        }
        if (abstractComponentCallbacksC1822o.mFromLayout) {
            if (abstractComponentCallbacksC1822o.mInLayout) {
                i = Math.max(this.f20935e, 2);
                View view = abstractComponentCallbacksC1822o.mView;
                if (view != null && view.getParent() == null) {
                    i = Math.min(i, 2);
                }
            } else {
                i = this.f20935e < 4 ? Math.min(i, abstractComponentCallbacksC1822o.mState) : Math.min(i, 1);
            }
        }
        if (abstractComponentCallbacksC1822o.mInDynamicContainer && abstractComponentCallbacksC1822o.mContainer == null) {
            i = Math.min(i, 4);
        }
        if (!abstractComponentCallbacksC1822o.mAdded) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = abstractComponentCallbacksC1822o.mContainer;
        if (viewGroup != null) {
            C1815h m9818j = C1815h.m9818j(viewGroup, abstractComponentCallbacksC1822o.getParentFragmentManager());
            m9818j.getClass();
            C1806E m9825g = m9818j.m9825g(abstractComponentCallbacksC1822o);
            int i2 = m9825g != null ? m9825g.f20949b : 0;
            C1806E m9826h = m9818j.m9826h(abstractComponentCallbacksC1822o);
            r3 = m9826h != null ? m9826h.f20949b : 0;
            int i3 = i2 == 0 ? -1 : YX1.f18653a[AbstractC0804Lz.m4582A(i2)];
            if (i3 != -1 && i3 != 1) {
                r3 = i2;
            }
        }
        if (r3 == 2) {
            i = Math.min(i, 6);
        } else if (r3 == 3) {
            i = Math.max(i, 3);
        } else if (abstractComponentCallbacksC1822o.mRemoving) {
            i = abstractComponentCallbacksC1822o.isInBackStack() ? Math.min(i, 1) : Math.min(i, -1);
        }
        if (abstractComponentCallbacksC1822o.mDeferStart && abstractComponentCallbacksC1822o.mState < 5) {
            i = Math.min(i, 4);
        }
        if (abstractComponentCallbacksC1822o.mTransitioning) {
            i = Math.max(i, 3);
        }
        if (AbstractC1831x.m9841M(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + abstractComponentCallbacksC1822o);
        }
        return i;
    }

    /* renamed from: e */
    public final void m9771e() {
        boolean m9841M = AbstractC1831x.m9841M(3);
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.f20933c;
        if (m9841M) {
            Log.d("FragmentManager", "moveto CREATED: " + abstractComponentCallbacksC1822o);
        }
        Bundle bundle = abstractComponentCallbacksC1822o.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        if (abstractComponentCallbacksC1822o.mIsCreated) {
            abstractComponentCallbacksC1822o.mState = 1;
            abstractComponentCallbacksC1822o.restoreChildFragmentState();
        } else {
            C9076Hw0 c9076Hw0 = this.f20931a;
            c9076Hw0.m3366q(abstractComponentCallbacksC1822o, bundle2, false);
            abstractComponentCallbacksC1822o.performCreate(bundle2);
            c9076Hw0.m3358i(abstractComponentCallbacksC1822o, bundle2, false);
        }
    }

    /* renamed from: f */
    public final void m9772f() {
        String str;
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.f20933c;
        if (abstractComponentCallbacksC1822o.mFromLayout) {
            return;
        }
        int i = 3;
        if (AbstractC1831x.m9841M(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + abstractComponentCallbacksC1822o);
        }
        Bundle bundle = abstractComponentCallbacksC1822o.mSavedFragmentState;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater performGetLayoutInflater = abstractComponentCallbacksC1822o.performGetLayoutInflater(bundle2);
        ViewGroup viewGroup2 = abstractComponentCallbacksC1822o.mContainer;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i2 = abstractComponentCallbacksC1822o.mContainerId;
            if (i2 != 0) {
                if (i2 == -1) {
                    throw new IllegalArgumentException(AbstractC8432xM.m35720f("Cannot create fragment ", abstractComponentCallbacksC1822o, " for a container view with no id"));
                }
                viewGroup = (ViewGroup) abstractComponentCallbacksC1822o.mFragmentManager.f21067x.mo9302b(i2);
                if (viewGroup == null) {
                    if (!abstractComponentCallbacksC1822o.mRestored && !abstractComponentCallbacksC1822o.mInDynamicContainer) {
                        try {
                            str = abstractComponentCallbacksC1822o.getResources().getResourceName(abstractComponentCallbacksC1822o.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            str = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(abstractComponentCallbacksC1822o.mContainerId) + " (" + str + ") for fragment " + abstractComponentCallbacksC1822o);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    C13414ud0 c13414ud0 = AbstractC13577vd0.f59223a;
                    AbstractC13577vd0.m35178b(new WrongFragmentContainerViolation(abstractComponentCallbacksC1822o, viewGroup));
                    AbstractC13577vd0.m35177a(abstractComponentCallbacksC1822o).getClass();
                }
            }
        }
        abstractComponentCallbacksC1822o.mContainer = viewGroup;
        abstractComponentCallbacksC1822o.performCreateView(performGetLayoutInflater, viewGroup, bundle2);
        if (abstractComponentCallbacksC1822o.mView != null) {
            if (AbstractC1831x.m9841M(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + abstractComponentCallbacksC1822o);
            }
            abstractComponentCallbacksC1822o.mView.setSaveFromParentEnabled(false);
            abstractComponentCallbacksC1822o.mView.setTag(2131362230, abstractComponentCallbacksC1822o);
            if (viewGroup != null) {
                m9768b();
            }
            if (abstractComponentCallbacksC1822o.mHidden) {
                abstractComponentCallbacksC1822o.mView.setVisibility(8);
            }
            if (abstractComponentCallbacksC1822o.mView.isAttachedToWindow()) {
                View view = abstractComponentCallbacksC1822o.mView;
                WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                AbstractC12302nn2.m32815c(view);
            } else {
                View view2 = abstractComponentCallbacksC1822o.mView;
                view2.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0273E9(view2, i));
            }
            abstractComponentCallbacksC1822o.performViewCreated();
            this.f20931a.m3371v(abstractComponentCallbacksC1822o, abstractComponentCallbacksC1822o.mView, bundle2, false);
            int visibility = abstractComponentCallbacksC1822o.mView.getVisibility();
            abstractComponentCallbacksC1822o.setPostOnViewCreatedAlpha(abstractComponentCallbacksC1822o.mView.getAlpha());
            if (abstractComponentCallbacksC1822o.mContainer != null && visibility == 0) {
                View findFocus = abstractComponentCallbacksC1822o.mView.findFocus();
                if (findFocus != null) {
                    abstractComponentCallbacksC1822o.setFocusedView(findFocus);
                    if (AbstractC1831x.m9841M(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + abstractComponentCallbacksC1822o);
                    }
                }
                abstractComponentCallbacksC1822o.mView.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            }
        }
        abstractComponentCallbacksC1822o.mState = 2;
    }

    /* renamed from: g */
    public final void m9773g() {
        AbstractComponentCallbacksC1822o m9783b;
        boolean m9841M = AbstractC1831x.m9841M(3);
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.f20933c;
        if (m9841M) {
            Log.d("FragmentManager", "movefrom CREATED: " + abstractComponentCallbacksC1822o);
        }
        boolean z = true;
        boolean z2 = abstractComponentCallbacksC1822o.mRemoving && !abstractComponentCallbacksC1822o.isInBackStack();
        C1803B c1803b = this.f20932b;
        if (z2 && !abstractComponentCallbacksC1822o.mBeingSaved) {
            c1803b.m9790i(null, abstractComponentCallbacksC1822o.mWho);
        }
        if (!z2) {
            C1832y c1832y = c1803b.f20939d;
            if (!((c1832y.f21071a.containsKey(abstractComponentCallbacksC1822o.mWho) && c1832y.f21074d) ? c1832y.f21075e : true)) {
                String str = abstractComponentCallbacksC1822o.mTargetWho;
                if (str != null && (m9783b = c1803b.m9783b(str)) != null && m9783b.mRetainInstance) {
                    abstractComponentCallbacksC1822o.mTarget = m9783b;
                }
                abstractComponentCallbacksC1822o.mState = 0;
                return;
            }
        }
        AbstractC10476cd0 abstractC10476cd0 = abstractComponentCallbacksC1822o.mHost;
        if (abstractC10476cd0 instanceof InterfaceC13449uo2) {
            z = c1803b.f20939d.f21075e;
        } else {
            FragmentActivity fragmentActivity = abstractC10476cd0.f22651b;
            if (fragmentActivity != null) {
                z = true ^ fragmentActivity.isChangingConfigurations();
            }
        }
        if ((z2 && !abstractComponentCallbacksC1822o.mBeingSaved) || z) {
            c1803b.f20939d.m9900b(abstractComponentCallbacksC1822o, false);
        }
        abstractComponentCallbacksC1822o.performDestroy();
        this.f20931a.m3359j(abstractComponentCallbacksC1822o, false);
        Iterator it = c1803b.m9785d().iterator();
        while (it.hasNext()) {
            C1802A c1802a = (C1802A) it.next();
            if (c1802a != null) {
                AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = c1802a.f20933c;
                if (abstractComponentCallbacksC1822o.mWho.equals(abstractComponentCallbacksC1822o2.mTargetWho)) {
                    abstractComponentCallbacksC1822o2.mTarget = abstractComponentCallbacksC1822o;
                    abstractComponentCallbacksC1822o2.mTargetWho = null;
                }
            }
        }
        String str2 = abstractComponentCallbacksC1822o.mTargetWho;
        if (str2 != null) {
            abstractComponentCallbacksC1822o.mTarget = c1803b.m9783b(str2);
        }
        c1803b.m9789h(this);
    }

    /* renamed from: h */
    public final void m9774h() {
        View view;
        boolean m9841M = AbstractC1831x.m9841M(3);
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.f20933c;
        if (m9841M) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + abstractComponentCallbacksC1822o);
        }
        ViewGroup viewGroup = abstractComponentCallbacksC1822o.mContainer;
        if (viewGroup != null && (view = abstractComponentCallbacksC1822o.mView) != null) {
            viewGroup.removeView(view);
        }
        abstractComponentCallbacksC1822o.performDestroyView();
        this.f20931a.m3372w(abstractComponentCallbacksC1822o, false);
        abstractComponentCallbacksC1822o.mContainer = null;
        abstractComponentCallbacksC1822o.mView = null;
        abstractComponentCallbacksC1822o.mViewLifecycleOwner = null;
        abstractComponentCallbacksC1822o.mViewLifecycleOwnerLiveData.mo6708i(null);
        abstractComponentCallbacksC1822o.mInLayout = false;
    }

    /* renamed from: i */
    public final void m9775i() {
        boolean m9841M = AbstractC1831x.m9841M(3);
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.f20933c;
        if (m9841M) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + abstractComponentCallbacksC1822o);
        }
        abstractComponentCallbacksC1822o.performDetach();
        this.f20931a.m3360k(abstractComponentCallbacksC1822o, false);
        abstractComponentCallbacksC1822o.mState = -1;
        abstractComponentCallbacksC1822o.mHost = null;
        abstractComponentCallbacksC1822o.mParentFragment = null;
        abstractComponentCallbacksC1822o.mFragmentManager = null;
        if (!abstractComponentCallbacksC1822o.mRemoving || abstractComponentCallbacksC1822o.isInBackStack()) {
            C1832y c1832y = this.f20932b.f20939d;
            if (!((c1832y.f21071a.containsKey(abstractComponentCallbacksC1822o.mWho) && c1832y.f21074d) ? c1832y.f21075e : true)) {
                return;
            }
        }
        if (AbstractC1831x.m9841M(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + abstractComponentCallbacksC1822o);
        }
        abstractComponentCallbacksC1822o.initState();
    }

    /* renamed from: j */
    public final void m9776j() {
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.f20933c;
        if (abstractComponentCallbacksC1822o.mFromLayout && abstractComponentCallbacksC1822o.mInLayout && !abstractComponentCallbacksC1822o.mPerformedCreateView) {
            if (AbstractC1831x.m9841M(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + abstractComponentCallbacksC1822o);
            }
            Bundle bundle = abstractComponentCallbacksC1822o.mSavedFragmentState;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            abstractComponentCallbacksC1822o.performCreateView(abstractComponentCallbacksC1822o.performGetLayoutInflater(bundle2), null, bundle2);
            View view = abstractComponentCallbacksC1822o.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                abstractComponentCallbacksC1822o.mView.setTag(2131362230, abstractComponentCallbacksC1822o);
                if (abstractComponentCallbacksC1822o.mHidden) {
                    abstractComponentCallbacksC1822o.mView.setVisibility(8);
                }
                abstractComponentCallbacksC1822o.performViewCreated();
                this.f20931a.m3371v(abstractComponentCallbacksC1822o, abstractComponentCallbacksC1822o.mView, bundle2, false);
                abstractComponentCallbacksC1822o.mState = 2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x01b4, code lost:
    
        continue;
     */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m9777k() {
        /*
            Method dump skipped, instructions count: 678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C1802A.m9777k():void");
    }

    /* renamed from: l */
    public final void m9778l(ClassLoader classLoader) {
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.f20933c;
        Bundle bundle = abstractComponentCallbacksC1822o.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (abstractComponentCallbacksC1822o.mSavedFragmentState.getBundle("savedInstanceState") == null) {
            abstractComponentCallbacksC1822o.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
        }
        try {
            abstractComponentCallbacksC1822o.mSavedViewState = abstractComponentCallbacksC1822o.mSavedFragmentState.getSparseParcelableArray("viewState");
            abstractComponentCallbacksC1822o.mSavedViewRegistryState = abstractComponentCallbacksC1822o.mSavedFragmentState.getBundle("viewRegistryState");
            C1833z c1833z = (C1833z) abstractComponentCallbacksC1822o.mSavedFragmentState.getParcelable("state");
            if (c1833z != null) {
                abstractComponentCallbacksC1822o.mTargetWho = c1833z.f21089m;
                abstractComponentCallbacksC1822o.mTargetRequestCode = c1833z.f21090n;
                Boolean bool = abstractComponentCallbacksC1822o.mSavedUserVisibleHint;
                if (bool != null) {
                    abstractComponentCallbacksC1822o.mUserVisibleHint = bool.booleanValue();
                    abstractComponentCallbacksC1822o.mSavedUserVisibleHint = null;
                } else {
                    abstractComponentCallbacksC1822o.mUserVisibleHint = c1833z.f21091o;
                }
            }
            if (abstractComponentCallbacksC1822o.mUserVisibleHint) {
                return;
            }
            abstractComponentCallbacksC1822o.mDeferStart = true;
        } catch (BadParcelableException e) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + abstractComponentCallbacksC1822o, e);
        }
    }

    /* renamed from: m */
    public final void m9779m() {
        boolean m9841M = AbstractC1831x.m9841M(3);
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.f20933c;
        if (m9841M) {
            Log.d("FragmentManager", "moveto RESUMED: " + abstractComponentCallbacksC1822o);
        }
        View focusedView = abstractComponentCallbacksC1822o.getFocusedView();
        if (focusedView != null) {
            if (focusedView != abstractComponentCallbacksC1822o.mView) {
                for (ViewParent parent = focusedView.getParent(); parent != null; parent = parent.getParent()) {
                    if (parent != abstractComponentCallbacksC1822o.mView) {
                    }
                }
            }
            boolean requestFocus = focusedView.requestFocus();
            if (AbstractC1831x.m9841M(2)) {
                StringBuilder sb = new StringBuilder("requestFocus: Restoring focused view ");
                sb.append(focusedView);
                sb.append(" ");
                sb.append(requestFocus ? "succeeded" : "failed");
                sb.append(" on Fragment ");
                sb.append(abstractComponentCallbacksC1822o);
                sb.append(" resulting in focused view ");
                sb.append(abstractComponentCallbacksC1822o.mView.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        abstractComponentCallbacksC1822o.setFocusedView(null);
        abstractComponentCallbacksC1822o.performResume();
        this.f20931a.m3367r(abstractComponentCallbacksC1822o, false);
        this.f20932b.m9790i(null, abstractComponentCallbacksC1822o.mWho);
        abstractComponentCallbacksC1822o.mSavedFragmentState = null;
        abstractComponentCallbacksC1822o.mSavedViewState = null;
        abstractComponentCallbacksC1822o.mSavedViewRegistryState = null;
    }

    /* renamed from: n */
    public final Bundle m9780n() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.f20933c;
        if (abstractComponentCallbacksC1822o.mState == -1 && (bundle = abstractComponentCallbacksC1822o.mSavedFragmentState) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new C1833z(abstractComponentCallbacksC1822o));
        if (abstractComponentCallbacksC1822o.mState > 0) {
            Bundle bundle3 = new Bundle();
            abstractComponentCallbacksC1822o.performSaveInstanceState(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f20931a.m3368s(abstractComponentCallbacksC1822o, bundle3, false);
            Bundle bundle4 = new Bundle();
            abstractComponentCallbacksC1822o.mSavedStateRegistryController.m2256b(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle m9866a0 = abstractComponentCallbacksC1822o.mChildFragmentManager.m9866a0();
            if (!m9866a0.isEmpty()) {
                bundle2.putBundle("childFragmentManager", m9866a0);
            }
            if (abstractComponentCallbacksC1822o.mView != null) {
                m9781o();
            }
            SparseArray<Parcelable> sparseArray = abstractComponentCallbacksC1822o.mSavedViewState;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = abstractComponentCallbacksC1822o.mSavedViewRegistryState;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = abstractComponentCallbacksC1822o.mArguments;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    /* renamed from: o */
    public final void m9781o() {
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.f20933c;
        if (abstractComponentCallbacksC1822o.mView == null) {
            return;
        }
        if (AbstractC1831x.m9841M(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + abstractComponentCallbacksC1822o + " with view " + abstractComponentCallbacksC1822o.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        abstractComponentCallbacksC1822o.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            abstractComponentCallbacksC1822o.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        abstractComponentCallbacksC1822o.mViewLifecycleOwner.f20945f.m2256b(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        abstractComponentCallbacksC1822o.mSavedViewRegistryState = bundle;
    }

    public C1802A(C9076Hw0 c9076Hw0, C1803B c1803b, ClassLoader classLoader, C11129gd0 c11129gd0, Bundle bundle) {
        this.f20931a = c9076Hw0;
        this.f20932b = c1803b;
        C1833z c1833z = (C1833z) bundle.getParcelable("state");
        AbstractComponentCallbacksC1822o instantiate = AbstractComponentCallbacksC1822o.instantiate(c11129gd0.f45706a.f21066w.f22651b, c1833z.f21077a, null);
        instantiate.mWho = c1833z.f21078b;
        instantiate.mFromLayout = c1833z.f21079c;
        instantiate.mInDynamicContainer = c1833z.f21080d;
        instantiate.mRestored = true;
        instantiate.mFragmentId = c1833z.f21081e;
        instantiate.mContainerId = c1833z.f21082f;
        instantiate.mTag = c1833z.f21083g;
        instantiate.mRetainInstance = c1833z.f21084h;
        instantiate.mRemoving = c1833z.f21085i;
        instantiate.mDetached = c1833z.f21086j;
        instantiate.mHidden = c1833z.f21087k;
        instantiate.mMaxState = FN0.values()[c1833z.f21088l];
        instantiate.mTargetWho = c1833z.f21089m;
        instantiate.mTargetRequestCode = c1833z.f21090n;
        instantiate.mUserVisibleHint = c1833z.f21091o;
        this.f20933c = instantiate;
        instantiate.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        instantiate.setArguments(bundle2);
        if (AbstractC1831x.m9841M(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + instantiate);
        }
    }

    public C1802A(C9076Hw0 c9076Hw0, C1803B c1803b, AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, Bundle bundle) {
        this.f20931a = c9076Hw0;
        this.f20932b = c1803b;
        this.f20933c = abstractComponentCallbacksC1822o;
        abstractComponentCallbacksC1822o.mSavedViewState = null;
        abstractComponentCallbacksC1822o.mSavedViewRegistryState = null;
        abstractComponentCallbacksC1822o.mBackStackNesting = 0;
        abstractComponentCallbacksC1822o.mInLayout = false;
        abstractComponentCallbacksC1822o.mAdded = false;
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = abstractComponentCallbacksC1822o.mTarget;
        abstractComponentCallbacksC1822o.mTargetWho = abstractComponentCallbacksC1822o2 != null ? abstractComponentCallbacksC1822o2.mWho : null;
        abstractComponentCallbacksC1822o.mTarget = null;
        abstractComponentCallbacksC1822o.mSavedFragmentState = bundle;
        abstractComponentCallbacksC1822o.mArguments = bundle.getBundle("arguments");
    }
}

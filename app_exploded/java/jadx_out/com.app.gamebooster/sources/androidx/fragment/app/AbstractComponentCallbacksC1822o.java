package androidx.fragment.app;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.strictmode.GetRetainInstanceUsageViolation;
import androidx.fragment.app.strictmode.GetTargetFragmentRequestCodeUsageViolation;
import androidx.fragment.app.strictmode.GetTargetFragmentUsageViolation;
import androidx.fragment.app.strictmode.SetRetainInstanceUsageViolation;
import androidx.fragment.app.strictmode.SetTargetFragmentUsageViolation;
import androidx.fragment.app.strictmode.SetUserVisibleHintViolation;
import com.safedk.android.utils.Logger;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p000.AbstractC0397G4;
import p000.AbstractC0804Lz;
import p000.AbstractC0810M4;
import p000.AbstractC10150ad0;
import p000.AbstractC10188ap2;
import p000.AbstractC10379bz0;
import p000.AbstractC10476cd0;
import p000.AbstractC11752kQ0;
import p000.AbstractC11922lT1;
import p000.AbstractC1206S4;
import p000.AbstractC12937rh0;
import p000.AbstractC13577vd0;
import p000.AbstractC6490eM;
import p000.AbstractC8161tH;
import p000.AbstractC8323vk;
import p000.AbstractC8432xM;
import p000.AbstractC9900Xc0;
import p000.C11129gd0;
import p000.C11618jd0;
import p000.C11697k31;
import p000.C11915lQ0;
import p000.C12270nd0;
import p000.C12797qo2;
import p000.C13286to2;
import p000.C13330u31;
import p000.C13414ud0;
import p000.C6552fG;
import p000.C9564Qx0;
import p000.C9684Tc0;
import p000.C9792Vc0;
import p000.C9846Wc0;
import p000.C9954Yc0;
import p000.EL1;
import p000.EN0;
import p000.FL1;
import p000.FN0;
import p000.GL1;
import p000.HL1;
import p000.HN0;
import p000.IL1;
import p000.InterfaceC0268E4;
import p000.InterfaceC12762qd0;
import p000.InterfaceC12960ro2;
import p000.InterfaceC13449uo2;
import p000.InterfaceC13921xj0;
import p000.InterfaceC9418Oe0;
import p000.K71;
import p000.RunnableC1464W3;
import p000.RunnableC9738Uc0;
import p000.SP0;
import p000.WX1;
import p000.XN0;
import p000.Yo2;
import p000.ZN0;
import p000.Zo2;

/* renamed from: androidx.fragment.app.o */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractComponentCallbacksC1822o implements ComponentCallbacks, View.OnCreateContextMenuListener, XN0, InterfaceC13449uo2, InterfaceC13921xj0, HL1 {
    static final int ACTIVITY_CREATED = 4;
    static final int ATTACHED = 0;
    static final int AWAITING_ENTER_EFFECTS = 6;
    static final int AWAITING_EXIT_EFFECTS = 3;
    static final int CREATED = 1;
    static final int INITIALIZING = -1;
    static final int RESUMED = 7;
    static final int STARTED = 5;
    static final Object USE_DEFAULT_TRANSITION = new Object();
    static final int VIEW_CREATED = 2;
    boolean mAdded;
    C9846Wc0 mAnimationInfo;
    Bundle mArguments;
    int mBackStackNesting;
    boolean mBeingSaved;
    private boolean mCalled;
    ViewGroup mContainer;
    int mContainerId;
    private int mContentLayoutId;
    InterfaceC12960ro2 mDefaultFactory;
    boolean mDeferStart;
    boolean mDetached;
    int mFragmentId;
    AbstractC1831x mFragmentManager;
    boolean mFromLayout;
    boolean mHasMenu;
    boolean mHidden;
    boolean mHiddenChanged;
    AbstractC10476cd0 mHost;
    boolean mInDynamicContainer;
    boolean mInLayout;
    boolean mIsCreated;
    LayoutInflater mLayoutInflater;
    ZN0 mLifecycleRegistry;
    AbstractComponentCallbacksC1822o mParentFragment;
    boolean mPerformedCreateView;
    Handler mPostponedHandler;
    public String mPreviousWho;
    boolean mRemoving;
    boolean mRestored;
    boolean mRetainInstance;
    boolean mRetainInstanceChangedWhileDetached;
    Bundle mSavedFragmentState;
    FL1 mSavedStateRegistryController;
    Boolean mSavedUserVisibleHint;
    Bundle mSavedViewRegistryState;
    SparseArray<Parcelable> mSavedViewState;
    String mTag;
    AbstractComponentCallbacksC1822o mTarget;
    int mTargetRequestCode;
    boolean mTransitioning;
    View mView;
    C1804C mViewLifecycleOwner;
    int mState = -1;
    String mWho = UUID.randomUUID().toString();
    String mTargetWho = null;
    private Boolean mIsPrimaryNavigationFragment = null;
    AbstractC1831x mChildFragmentManager = new C12270nd0();
    boolean mMenuVisible = true;
    boolean mUserVisibleHint = true;
    Runnable mPostponedDurationRunnable = new RunnableC9738Uc0(this, 0);
    FN0 mMaxState = FN0.f4192e;
    C13330u31 mViewLifecycleOwnerLiveData = new C13330u31();
    private final AtomicInteger mNextLocalRequestCode = new AtomicInteger();
    private final ArrayList<AbstractC9900Xc0> mOnPreAttachedListeners = new ArrayList<>();
    private final AbstractC9900Xc0 mSavedStateAttachListener = new C1818k(this);

    public AbstractComponentCallbacksC1822o() {
        m9835f();
    }

    @Deprecated
    public static AbstractComponentCallbacksC1822o instantiate(Context context, String str) {
        return instantiate(context, str, null);
    }

    public static void safedk_Context_startActivity_0c4df6808b5c0cfc92f23c850e40a674(Context p0, Intent p1, Bundle p2) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;Landroid/os/Bundle;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1, p2);
    }

    public static void safedk_o_startActivityForResult_95f9f7801c36dfcb140409e6cdbe5e5a(AbstractComponentCallbacksC1822o p0, Intent p1, int p2, Bundle p3) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroidx/fragment/app/o;->startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2, p3);
    }

    public static void safedk_o_startActivity_7740528ee5cb6a0d4144639b76abe050(AbstractComponentCallbacksC1822o p0, Intent p1, Bundle p2) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroidx/fragment/app/o;->startActivity(Landroid/content/Intent;Landroid/os/Bundle;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1, p2);
    }

    /* renamed from: c */
    public final C9846Wc0 m9832c() {
        if (this.mAnimationInfo == null) {
            C9846Wc0 c9846Wc0 = new C9846Wc0();
            c9846Wc0.f17055i = null;
            Object obj = USE_DEFAULT_TRANSITION;
            c9846Wc0.f17056j = obj;
            c9846Wc0.f17057k = null;
            c9846Wc0.f17058l = obj;
            c9846Wc0.f17059m = null;
            c9846Wc0.f17060n = obj;
            c9846Wc0.f17063q = 1.0f;
            c9846Wc0.f17064r = null;
            this.mAnimationInfo = c9846Wc0;
        }
        return this.mAnimationInfo;
    }

    public void callStartTransitionListener(boolean z) {
        ViewGroup viewGroup;
        AbstractC1831x abstractC1831x;
        C9846Wc0 c9846Wc0 = this.mAnimationInfo;
        if (c9846Wc0 != null) {
            c9846Wc0.f17065s = false;
        }
        if (this.mView == null || (viewGroup = this.mContainer) == null || (abstractC1831x = this.mFragmentManager) == null) {
            return;
        }
        C1815h m9818j = C1815h.m9818j(viewGroup, abstractC1831x);
        m9818j.m9828l();
        if (z) {
            this.mHost.f22652c.post(new RunnableC1464W3(m9818j, 18));
        } else {
            m9818j.m9824e();
        }
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
            this.mPostponedHandler = null;
        }
    }

    public AbstractC10150ad0 createFragmentContainer() {
        return new C1819l(this);
    }

    /* renamed from: d */
    public final int m9833d() {
        FN0 fn0 = this.mMaxState;
        return (fn0 == FN0.f4189b || this.mParentFragment == null) ? fn0.ordinal() : Math.min(fn0.ordinal(), this.mParentFragment.m9833d());
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.mFragmentId));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.mContainerId));
        printWriter.print(" mTag=");
        printWriter.println(this.mTag);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.mState);
        printWriter.print(" mWho=");
        printWriter.print(this.mWho);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.mBackStackNesting);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.mAdded);
        printWriter.print(" mRemoving=");
        printWriter.print(this.mRemoving);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.mFromLayout);
        printWriter.print(" mInLayout=");
        printWriter.println(this.mInLayout);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.mHidden);
        printWriter.print(" mDetached=");
        printWriter.print(this.mDetached);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.mMenuVisible);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.mHasMenu);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.mRetainInstance);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.mUserVisibleHint);
        if (this.mFragmentManager != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.mFragmentManager);
        }
        if (this.mHost != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.mHost);
        }
        if (this.mParentFragment != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.mParentFragment);
        }
        if (this.mArguments != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.mArguments);
        }
        if (this.mSavedFragmentState != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.mSavedFragmentState);
        }
        if (this.mSavedViewState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.mSavedViewState);
        }
        if (this.mSavedViewRegistryState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.mSavedViewRegistryState);
        }
        AbstractComponentCallbacksC1822o m9834e = m9834e(false);
        if (m9834e != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(m9834e);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.mTargetRequestCode);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(getPopDirection());
        if (getEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(getEnterAnim());
        }
        if (getExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(getExitAnim());
        }
        if (getPopEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(getPopEnterAnim());
        }
        if (getPopExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(getPopExitAnim());
        }
        if (this.mContainer != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.mContainer);
        }
        if (this.mView != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.mView);
        }
        if (getAnimatingAway() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(getAnimatingAway());
        }
        if (getContext() != null) {
            AbstractC11752kQ0.m31918a(this).m32992b(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.mChildFragmentManager + ":");
        this.mChildFragmentManager.m9894v(AbstractC0804Lz.m4593j(str, "  "), fileDescriptor, printWriter, strArr);
    }

    /* renamed from: e */
    public final AbstractComponentCallbacksC1822o m9834e(boolean z) {
        String str;
        if (z) {
            C13414ud0 c13414ud0 = AbstractC13577vd0.f59223a;
            AbstractC13577vd0.m35178b(new GetTargetFragmentUsageViolation(this, "Attempting to get target fragment from fragment " + this));
            AbstractC13577vd0.m35177a(this).getClass();
        }
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.mTarget;
        if (abstractComponentCallbacksC1822o != null) {
            return abstractComponentCallbacksC1822o;
        }
        AbstractC1831x abstractC1831x = this.mFragmentManager;
        if (abstractC1831x == null || (str = this.mTargetWho) == null) {
            return null;
        }
        return abstractC1831x.f21046c.m9783b(str);
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    /* renamed from: f */
    public final void m9835f() {
        this.mLifecycleRegistry = new ZN0(this, true);
        this.mSavedStateRegistryController = new FL1(new GL1(this, new C6552fG(this, 29)));
        this.mDefaultFactory = null;
        if (this.mOnPreAttachedListeners.contains(this.mSavedStateAttachListener)) {
            return;
        }
        AbstractC9900Xc0 abstractC9900Xc0 = this.mSavedStateAttachListener;
        if (this.mState >= 0) {
            abstractC9900Xc0.mo7687a();
        } else {
            this.mOnPreAttachedListeners.add(abstractC9900Xc0);
        }
    }

    public AbstractComponentCallbacksC1822o findFragmentByWho(String str) {
        return str.equals(this.mWho) ? this : this.mChildFragmentManager.f21046c.m9784c(str);
    }

    /* renamed from: g */
    public final C9684Tc0 m9836g(AbstractC0397G4 abstractC0397G4, InterfaceC9418Oe0 interfaceC9418Oe0, InterfaceC0268E4 interfaceC0268E4) {
        if (this.mState > 1) {
            throw new IllegalStateException(AbstractC8432xM.m35720f("Fragment ", this, " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate())."));
        }
        AtomicReference atomicReference = new AtomicReference();
        C9792Vc0 c9792Vc0 = new C9792Vc0(this, interfaceC9418Oe0, atomicReference, abstractC0397G4, interfaceC0268E4);
        if (this.mState >= 0) {
            c9792Vc0.mo7687a();
        } else {
            this.mOnPreAttachedListeners.add(c9792Vc0);
        }
        return new C9684Tc0(atomicReference);
    }

    public String generateActivityResultKey() {
        return "fragment_" + this.mWho + "_rq#" + this.mNextLocalRequestCode.getAndIncrement();
    }

    public final FragmentActivity getActivity() {
        AbstractC10476cd0 abstractC10476cd0 = this.mHost;
        if (abstractC10476cd0 == null) {
            return null;
        }
        return abstractC10476cd0.f22650a;
    }

    public boolean getAllowEnterTransitionOverlap() {
        Boolean bool;
        C9846Wc0 c9846Wc0 = this.mAnimationInfo;
        if (c9846Wc0 == null || (bool = c9846Wc0.f17062p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public boolean getAllowReturnTransitionOverlap() {
        Boolean bool;
        C9846Wc0 c9846Wc0 = this.mAnimationInfo;
        if (c9846Wc0 == null || (bool = c9846Wc0.f17061o) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public View getAnimatingAway() {
        C9846Wc0 c9846Wc0 = this.mAnimationInfo;
        if (c9846Wc0 == null) {
            return null;
        }
        c9846Wc0.getClass();
        return null;
    }

    public final Bundle getArguments() {
        return this.mArguments;
    }

    public final AbstractC1831x getChildFragmentManager() {
        if (this.mHost != null) {
            return this.mChildFragmentManager;
        }
        throw new IllegalStateException(AbstractC8432xM.m35720f("Fragment ", this, " has not been attached yet."));
    }

    public Context getContext() {
        AbstractC10476cd0 abstractC10476cd0 = this.mHost;
        if (abstractC10476cd0 == null) {
            return null;
        }
        return abstractC10476cd0.f22651b;
    }

    @Override // p000.InterfaceC13921xj0
    public AbstractC8161tH getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && AbstractC1831x.m9841M(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + requireContext().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        C11697k31 c11697k31 = new C11697k31(0);
        LinkedHashMap linkedHashMap = c11697k31.f57637a;
        if (application != null) {
            linkedHashMap.put(C12797qo2.f55781d, application);
        }
        linkedHashMap.put(AbstractC12937rh0.f56334j, this);
        linkedHashMap.put(AbstractC12937rh0.f56335k, this);
        if (getArguments() != null) {
            linkedHashMap.put(AbstractC12937rh0.f56336l, getArguments());
        }
        return c11697k31;
    }

    @Override // p000.InterfaceC13921xj0
    public InterfaceC12960ro2 getDefaultViewModelProviderFactory() {
        Application application;
        if (this.mFragmentManager == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (this.mDefaultFactory == null) {
            Context applicationContext = requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            if (application == null && AbstractC1831x.m9841M(3)) {
                Log.d("FragmentManager", "Could not find Application instance from Context " + requireContext().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
            }
            this.mDefaultFactory = new IL1(application, this, getArguments());
        }
        return this.mDefaultFactory;
    }

    public int getEnterAnim() {
        C9846Wc0 c9846Wc0 = this.mAnimationInfo;
        if (c9846Wc0 == null) {
            return 0;
        }
        return c9846Wc0.f17048b;
    }

    public Object getEnterTransition() {
        C9846Wc0 c9846Wc0 = this.mAnimationInfo;
        if (c9846Wc0 == null) {
            return null;
        }
        return c9846Wc0.f17055i;
    }

    public AbstractC11922lT1 getEnterTransitionCallback() {
        C9846Wc0 c9846Wc0 = this.mAnimationInfo;
        if (c9846Wc0 == null) {
            return null;
        }
        c9846Wc0.getClass();
        return null;
    }

    public int getExitAnim() {
        C9846Wc0 c9846Wc0 = this.mAnimationInfo;
        if (c9846Wc0 == null) {
            return 0;
        }
        return c9846Wc0.f17049c;
    }

    public Object getExitTransition() {
        C9846Wc0 c9846Wc0 = this.mAnimationInfo;
        if (c9846Wc0 == null) {
            return null;
        }
        return c9846Wc0.f17057k;
    }

    public AbstractC11922lT1 getExitTransitionCallback() {
        C9846Wc0 c9846Wc0 = this.mAnimationInfo;
        if (c9846Wc0 == null) {
            return null;
        }
        c9846Wc0.getClass();
        return null;
    }

    public View getFocusedView() {
        C9846Wc0 c9846Wc0 = this.mAnimationInfo;
        if (c9846Wc0 == null) {
            return null;
        }
        return c9846Wc0.f17064r;
    }

    @Deprecated
    public final AbstractC1831x getFragmentManager() {
        return this.mFragmentManager;
    }

    public final Object getHost() {
        AbstractC10476cd0 abstractC10476cd0 = this.mHost;
        if (abstractC10476cd0 == null) {
            return null;
        }
        return ((C1826s) abstractC10476cd0).f21019e;
    }

    public final int getId() {
        return this.mFragmentId;
    }

    public final LayoutInflater getLayoutInflater() {
        LayoutInflater layoutInflater = this.mLayoutInflater;
        return layoutInflater == null ? performGetLayoutInflater(null) : layoutInflater;
    }

    @Override // p000.XN0
    public HN0 getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Deprecated
    public AbstractC11752kQ0 getLoaderManager() {
        return AbstractC11752kQ0.m31918a(this);
    }

    public int getNextTransition() {
        C9846Wc0 c9846Wc0 = this.mAnimationInfo;
        if (c9846Wc0 == null) {
            return 0;
        }
        return c9846Wc0.f17052f;
    }

    public final AbstractComponentCallbacksC1822o getParentFragment() {
        return this.mParentFragment;
    }

    public final AbstractC1831x getParentFragmentManager() {
        AbstractC1831x abstractC1831x = this.mFragmentManager;
        if (abstractC1831x != null) {
            return abstractC1831x;
        }
        throw new IllegalStateException(AbstractC8432xM.m35720f("Fragment ", this, " not associated with a fragment manager."));
    }

    public boolean getPopDirection() {
        C9846Wc0 c9846Wc0 = this.mAnimationInfo;
        if (c9846Wc0 == null) {
            return false;
        }
        return c9846Wc0.f17047a;
    }

    public int getPopEnterAnim() {
        C9846Wc0 c9846Wc0 = this.mAnimationInfo;
        if (c9846Wc0 == null) {
            return 0;
        }
        return c9846Wc0.f17050d;
    }

    public int getPopExitAnim() {
        C9846Wc0 c9846Wc0 = this.mAnimationInfo;
        if (c9846Wc0 == null) {
            return 0;
        }
        return c9846Wc0.f17051e;
    }

    public float getPostOnViewCreatedAlpha() {
        C9846Wc0 c9846Wc0 = this.mAnimationInfo;
        if (c9846Wc0 == null) {
            return 1.0f;
        }
        return c9846Wc0.f17063q;
    }

    public Object getReenterTransition() {
        C9846Wc0 c9846Wc0 = this.mAnimationInfo;
        if (c9846Wc0 == null) {
            return null;
        }
        Object obj = c9846Wc0.f17058l;
        return obj == USE_DEFAULT_TRANSITION ? getExitTransition() : obj;
    }

    public final Resources getResources() {
        return requireContext().getResources();
    }

    @Deprecated
    public final boolean getRetainInstance() {
        C13414ud0 c13414ud0 = AbstractC13577vd0.f59223a;
        AbstractC13577vd0.m35178b(new GetRetainInstanceUsageViolation(this, "Attempting to get retain instance for fragment " + this));
        AbstractC13577vd0.m35177a(this).getClass();
        return this.mRetainInstance;
    }

    public Object getReturnTransition() {
        C9846Wc0 c9846Wc0 = this.mAnimationInfo;
        if (c9846Wc0 == null) {
            return null;
        }
        Object obj = c9846Wc0.f17056j;
        return obj == USE_DEFAULT_TRANSITION ? getEnterTransition() : obj;
    }

    @Override // p000.HL1
    public final EL1 getSavedStateRegistry() {
        return this.mSavedStateRegistryController.f4171b;
    }

    public Object getSharedElementEnterTransition() {
        C9846Wc0 c9846Wc0 = this.mAnimationInfo;
        if (c9846Wc0 == null) {
            return null;
        }
        return c9846Wc0.f17059m;
    }

    public Object getSharedElementReturnTransition() {
        C9846Wc0 c9846Wc0 = this.mAnimationInfo;
        if (c9846Wc0 == null) {
            return null;
        }
        Object obj = c9846Wc0.f17060n;
        return obj == USE_DEFAULT_TRANSITION ? getSharedElementEnterTransition() : obj;
    }

    public ArrayList<String> getSharedElementSourceNames() {
        ArrayList<String> arrayList;
        C9846Wc0 c9846Wc0 = this.mAnimationInfo;
        return (c9846Wc0 == null || (arrayList = c9846Wc0.f17053g) == null) ? new ArrayList<>() : arrayList;
    }

    public ArrayList<String> getSharedElementTargetNames() {
        ArrayList<String> arrayList;
        C9846Wc0 c9846Wc0 = this.mAnimationInfo;
        return (c9846Wc0 == null || (arrayList = c9846Wc0.f17054h) == null) ? new ArrayList<>() : arrayList;
    }

    public final String getString(int i) {
        return getResources().getString(i);
    }

    public final String getTag() {
        return this.mTag;
    }

    @Deprecated
    public final AbstractComponentCallbacksC1822o getTargetFragment() {
        return m9834e(true);
    }

    @Deprecated
    public final int getTargetRequestCode() {
        C13414ud0 c13414ud0 = AbstractC13577vd0.f59223a;
        AbstractC13577vd0.m35178b(new GetTargetFragmentRequestCodeUsageViolation(this, "Attempting to get target request code from fragment " + this));
        AbstractC13577vd0.m35177a(this).getClass();
        return this.mTargetRequestCode;
    }

    public final CharSequence getText(int i) {
        return getResources().getText(i);
    }

    @Deprecated
    public boolean getUserVisibleHint() {
        return this.mUserVisibleHint;
    }

    public View getView() {
        return this.mView;
    }

    public XN0 getViewLifecycleOwner() {
        C1804C c1804c = this.mViewLifecycleOwner;
        if (c1804c != null) {
            return c1804c;
        }
        throw new IllegalStateException(AbstractC8432xM.m35720f("Can't access the Fragment View's LifecycleOwner for ", this, " when getView() is null i.e., before onCreateView() or after onDestroyView()"));
    }

    public SP0 getViewLifecycleOwnerLiveData() {
        return this.mViewLifecycleOwnerLiveData;
    }

    @Override // p000.InterfaceC13449uo2
    public C13286to2 getViewModelStore() {
        if (this.mFragmentManager == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        int m9833d = m9833d();
        FN0 fn0 = FN0.f4188a;
        if (m9833d == 1) {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        HashMap hashMap = this.mFragmentManager.f21042O.f21073c;
        C13286to2 c13286to2 = (C13286to2) hashMap.get(this.mWho);
        if (c13286to2 != null) {
            return c13286to2;
        }
        C13286to2 c13286to22 = new C13286to2();
        hashMap.put(this.mWho, c13286to22);
        return c13286to22;
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public final boolean hasOptionsMenu() {
        return this.mHasMenu;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public void initState() {
        m9835f();
        this.mPreviousWho = this.mWho;
        this.mWho = UUID.randomUUID().toString();
        this.mAdded = false;
        this.mRemoving = false;
        this.mFromLayout = false;
        this.mInLayout = false;
        this.mRestored = false;
        this.mBackStackNesting = 0;
        this.mFragmentManager = null;
        this.mChildFragmentManager = new C12270nd0();
        this.mHost = null;
        this.mFragmentId = 0;
        this.mContainerId = 0;
        this.mTag = null;
        this.mHidden = false;
        this.mDetached = false;
    }

    public final boolean isAdded() {
        return this.mHost != null && this.mAdded;
    }

    public final boolean isDetached() {
        return this.mDetached;
    }

    public final boolean isHidden() {
        if (this.mHidden) {
            return true;
        }
        AbstractC1831x abstractC1831x = this.mFragmentManager;
        if (abstractC1831x != null) {
            AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.mParentFragment;
            abstractC1831x.getClass();
            if (abstractComponentCallbacksC1822o == null ? false : abstractComponentCallbacksC1822o.isHidden()) {
                return true;
            }
        }
        return false;
    }

    public final boolean isInBackStack() {
        return this.mBackStackNesting > 0;
    }

    public final boolean isInLayout() {
        return this.mInLayout;
    }

    public final boolean isMenuVisible() {
        if (!this.mMenuVisible) {
            return false;
        }
        if (this.mFragmentManager != null) {
            AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.mParentFragment;
            if (!(abstractComponentCallbacksC1822o == null ? true : abstractComponentCallbacksC1822o.isMenuVisible())) {
                return false;
            }
        }
        return true;
    }

    public boolean isPostponed() {
        C9846Wc0 c9846Wc0 = this.mAnimationInfo;
        if (c9846Wc0 == null) {
            return false;
        }
        return c9846Wc0.f17065s;
    }

    public final boolean isRemoving() {
        return this.mRemoving;
    }

    public final boolean isResumed() {
        return this.mState >= 7;
    }

    public final boolean isStateSaved() {
        AbstractC1831x abstractC1831x = this.mFragmentManager;
        if (abstractC1831x == null) {
            return false;
        }
        return abstractC1831x.m9855Q();
    }

    public final boolean isVisible() {
        View view;
        return (!isAdded() || isHidden() || (view = this.mView) == null || view.getWindowToken() == null || this.mView.getVisibility() != 0) ? false : true;
    }

    public void noteStateNotSaved() {
        this.mChildFragmentManager.m9857S();
    }

    @Deprecated
    public void onActivityCreated(Bundle bundle) {
        this.mCalled = true;
    }

    @Deprecated
    public void onActivityResult(int i, int i2, Intent intent) {
        if (AbstractC1831x.m9841M(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void onAttach(Context context) {
        this.mCalled = true;
        AbstractC10476cd0 abstractC10476cd0 = this.mHost;
        FragmentActivity fragmentActivity = abstractC10476cd0 == null ? null : abstractC10476cd0.f22650a;
        if (fragmentActivity != null) {
            this.mCalled = false;
            onAttach((Activity) fragmentActivity);
        }
    }

    @Deprecated
    public void onAttachFragment(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.mCalled = true;
    }

    public boolean onContextItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onCreate(Bundle bundle) {
        this.mCalled = true;
        restoreChildFragmentState();
        AbstractC1831x abstractC1831x = this.mChildFragmentManager;
        if (abstractC1831x.f21065v >= 1) {
            return;
        }
        abstractC1831x.f21035H = false;
        abstractC1831x.f21036I = false;
        abstractC1831x.f21042O.f21076f = false;
        abstractC1831x.m9893u(1);
    }

    public Animation onCreateAnimation(int i, boolean z, int i2) {
        return null;
    }

    public Animator onCreateAnimator(int i, boolean z, int i2) {
        return null;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        requireActivity().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Deprecated
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i = this.mContentLayoutId;
        if (i != 0) {
            return layoutInflater.inflate(i, viewGroup, false);
        }
        return null;
    }

    public void onDestroy() {
        this.mCalled = true;
    }

    @Deprecated
    public void onDestroyOptionsMenu() {
    }

    public void onDestroyView() {
        this.mCalled = true;
    }

    public void onDetach() {
        this.mCalled = true;
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return getLayoutInflater(bundle);
    }

    public void onHiddenChanged(boolean z) {
    }

    public void onInflate(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
        AbstractC10476cd0 abstractC10476cd0 = this.mHost;
        FragmentActivity fragmentActivity = abstractC10476cd0 == null ? null : abstractC10476cd0.f22650a;
        if (fragmentActivity != null) {
            this.mCalled = false;
            onInflate((Activity) fragmentActivity, attributeSet, bundle);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.mCalled = true;
    }

    public void onMultiWindowModeChanged(boolean z) {
    }

    @Deprecated
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return false;
    }

    @Deprecated
    public void onOptionsMenuClosed(Menu menu) {
    }

    public void onPause() {
        this.mCalled = true;
    }

    public void onPictureInPictureModeChanged(boolean z) {
    }

    @Deprecated
    public void onPrepareOptionsMenu(Menu menu) {
    }

    public void onPrimaryNavigationFragmentChanged(boolean z) {
    }

    @Deprecated
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
    }

    public void onResume() {
        this.mCalled = true;
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onStart() {
        this.mCalled = true;
    }

    public void onStop() {
        this.mCalled = true;
    }

    public void onViewCreated(View view, Bundle bundle) {
    }

    public void onViewStateRestored(Bundle bundle) {
        this.mCalled = true;
    }

    public void performActivityCreated(Bundle bundle) {
        this.mChildFragmentManager.m9857S();
        this.mState = 3;
        this.mCalled = false;
        onActivityCreated(bundle);
        if (!this.mCalled) {
            throw new C1807F(AbstractC8432xM.m35720f("Fragment ", this, " did not call through to super.onActivityCreated()"));
        }
        if (AbstractC1831x.m9841M(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.mView != null) {
            Bundle bundle2 = this.mSavedFragmentState;
            restoreViewState(bundle2 != null ? bundle2.getBundle("savedInstanceState") : null);
        }
        this.mSavedFragmentState = null;
        AbstractC1831x abstractC1831x = this.mChildFragmentManager;
        abstractC1831x.f21035H = false;
        abstractC1831x.f21036I = false;
        abstractC1831x.f21042O.f21076f = false;
        abstractC1831x.m9893u(4);
    }

    public void performAttach() {
        Iterator<AbstractC9900Xc0> it = this.mOnPreAttachedListeners.iterator();
        while (it.hasNext()) {
            it.next().mo7687a();
        }
        this.mOnPreAttachedListeners.clear();
        this.mChildFragmentManager.m9867b(this.mHost, createFragmentContainer(), this);
        this.mState = 0;
        this.mCalled = false;
        onAttach((Context) this.mHost.f22651b);
        if (!this.mCalled) {
            throw new C1807F(AbstractC8432xM.m35720f("Fragment ", this, " did not call through to super.onAttach()"));
        }
        Iterator it2 = this.mFragmentManager.f21059p.iterator();
        while (it2.hasNext()) {
            ((InterfaceC12762qd0) it2.next()).mo9837a(this);
        }
        AbstractC1831x abstractC1831x = this.mChildFragmentManager;
        abstractC1831x.f21035H = false;
        abstractC1831x.f21036I = false;
        abstractC1831x.f21042O.f21076f = false;
        abstractC1831x.m9893u(0);
    }

    public void performConfigurationChanged(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    public boolean performContextItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (onContextItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.m9882j(menuItem);
    }

    public void performCreate(Bundle bundle) {
        this.mChildFragmentManager.m9857S();
        this.mState = 1;
        this.mCalled = false;
        this.mLifecycleRegistry.mo3078a(new C1820m(this));
        onCreate(bundle);
        this.mIsCreated = true;
        if (!this.mCalled) {
            throw new C1807F(AbstractC8432xM.m35720f("Fragment ", this, " did not call through to super.onCreate()"));
        }
        this.mLifecycleRegistry.m8953e(EN0.ON_CREATE);
    }

    public boolean performCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        boolean z = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onCreateOptionsMenu(menu, menuInflater);
            z = true;
        }
        return this.mChildFragmentManager.m9883k(menu, menuInflater) | z;
    }

    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mChildFragmentManager.m9857S();
        this.mPerformedCreateView = true;
        this.mViewLifecycleOwner = new C1804C(this, getViewModelStore(), new RunnableC1817j(this));
        View onCreateView = onCreateView(layoutInflater, viewGroup, bundle);
        this.mView = onCreateView;
        if (onCreateView == null) {
            if (this.mViewLifecycleOwner.f20944e != null) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.mViewLifecycleOwner = null;
            return;
        }
        this.mViewLifecycleOwner.m9792b();
        if (AbstractC1831x.m9841M(3)) {
            Log.d("FragmentManager", "Setting ViewLifecycleOwner on View " + this.mView + " for Fragment " + this);
        }
        Yo2.m8700g(this.mView, this.mViewLifecycleOwner);
        AbstractC10188ap2.m10473b(this.mView, this.mViewLifecycleOwner);
        Zo2.m9068c(this.mView, this.mViewLifecycleOwner);
        this.mViewLifecycleOwnerLiveData.mo6708i(this.mViewLifecycleOwner);
    }

    public void performDestroy() {
        this.mChildFragmentManager.m9884l();
        this.mLifecycleRegistry.m8953e(EN0.ON_DESTROY);
        this.mState = 0;
        this.mCalled = false;
        this.mIsCreated = false;
        onDestroy();
        if (!this.mCalled) {
            throw new C1807F(AbstractC8432xM.m35720f("Fragment ", this, " did not call through to super.onDestroy()"));
        }
    }

    public void performDestroyView() {
        this.mChildFragmentManager.m9893u(1);
        if (this.mView != null) {
            C1804C c1804c = this.mViewLifecycleOwner;
            c1804c.m9792b();
            if (c1804c.f20944e.f19234d.compareTo(FN0.f4190c) >= 0) {
                this.mViewLifecycleOwner.m9791a(EN0.ON_DESTROY);
            }
        }
        this.mState = 1;
        this.mCalled = false;
        onDestroyView();
        if (!this.mCalled) {
            throw new C1807F(AbstractC8432xM.m35720f("Fragment ", this, " did not call through to super.onDestroyView()"));
        }
        WX1 wx1 = AbstractC11752kQ0.m31918a(this).f53983b.f53201a;
        int i = wx1.f17006c;
        for (int i2 = 0; i2 < i; i2++) {
            ((C11915lQ0) wx1.m7964e(i2)).m32213k();
        }
        this.mPerformedCreateView = false;
    }

    public void performDetach() {
        this.mState = -1;
        this.mCalled = false;
        onDetach();
        this.mLayoutInflater = null;
        if (!this.mCalled) {
            throw new C1807F(AbstractC8432xM.m35720f("Fragment ", this, " did not call through to super.onDetach()"));
        }
        AbstractC1831x abstractC1831x = this.mChildFragmentManager;
        if (abstractC1831x.f21037J) {
            return;
        }
        abstractC1831x.m9884l();
        this.mChildFragmentManager = new C12270nd0();
    }

    public LayoutInflater performGetLayoutInflater(Bundle bundle) {
        LayoutInflater onGetLayoutInflater = onGetLayoutInflater(bundle);
        this.mLayoutInflater = onGetLayoutInflater;
        return onGetLayoutInflater;
    }

    public void performLowMemory() {
        onLowMemory();
    }

    public void performMultiWindowModeChanged(boolean z) {
        onMultiWindowModeChanged(z);
    }

    public boolean performOptionsItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible && onOptionsItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.m9888p(menuItem);
    }

    public void performOptionsMenuClosed(Menu menu) {
        if (this.mHidden) {
            return;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onOptionsMenuClosed(menu);
        }
        this.mChildFragmentManager.m9889q(menu);
    }

    public void performPause() {
        this.mChildFragmentManager.m9893u(5);
        if (this.mView != null) {
            this.mViewLifecycleOwner.m9791a(EN0.ON_PAUSE);
        }
        this.mLifecycleRegistry.m8953e(EN0.ON_PAUSE);
        this.mState = 6;
        this.mCalled = false;
        onPause();
        if (!this.mCalled) {
            throw new C1807F(AbstractC8432xM.m35720f("Fragment ", this, " did not call through to super.onPause()"));
        }
    }

    public void performPictureInPictureModeChanged(boolean z) {
        onPictureInPictureModeChanged(z);
    }

    public boolean performPrepareOptionsMenu(Menu menu) {
        boolean z = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onPrepareOptionsMenu(menu);
            z = true;
        }
        return this.mChildFragmentManager.m9892t(menu) | z;
    }

    public void performPrimaryNavigationFragmentChanged() {
        this.mFragmentManager.getClass();
        boolean m9843P = AbstractC1831x.m9843P(this);
        Boolean bool = this.mIsPrimaryNavigationFragment;
        if (bool == null || bool.booleanValue() != m9843P) {
            this.mIsPrimaryNavigationFragment = Boolean.valueOf(m9843P);
            onPrimaryNavigationFragmentChanged(m9843P);
            AbstractC1831x abstractC1831x = this.mChildFragmentManager;
            abstractC1831x.m9881i0();
            abstractC1831x.m9890r(abstractC1831x.f21069z);
        }
    }

    public void performResume() {
        this.mChildFragmentManager.m9857S();
        this.mChildFragmentManager.m9898z(true);
        this.mState = 7;
        this.mCalled = false;
        onResume();
        if (!this.mCalled) {
            throw new C1807F(AbstractC8432xM.m35720f("Fragment ", this, " did not call through to super.onResume()"));
        }
        ZN0 zn0 = this.mLifecycleRegistry;
        EN0 en0 = EN0.ON_RESUME;
        zn0.m8953e(en0);
        if (this.mView != null) {
            this.mViewLifecycleOwner.f20944e.m8953e(en0);
        }
        AbstractC1831x abstractC1831x = this.mChildFragmentManager;
        abstractC1831x.f21035H = false;
        abstractC1831x.f21036I = false;
        abstractC1831x.f21042O.f21076f = false;
        abstractC1831x.m9893u(7);
    }

    public void performSaveInstanceState(Bundle bundle) {
        onSaveInstanceState(bundle);
    }

    public void performStart() {
        this.mChildFragmentManager.m9857S();
        this.mChildFragmentManager.m9898z(true);
        this.mState = 5;
        this.mCalled = false;
        onStart();
        if (!this.mCalled) {
            throw new C1807F(AbstractC8432xM.m35720f("Fragment ", this, " did not call through to super.onStart()"));
        }
        ZN0 zn0 = this.mLifecycleRegistry;
        EN0 en0 = EN0.ON_START;
        zn0.m8953e(en0);
        if (this.mView != null) {
            this.mViewLifecycleOwner.f20944e.m8953e(en0);
        }
        AbstractC1831x abstractC1831x = this.mChildFragmentManager;
        abstractC1831x.f21035H = false;
        abstractC1831x.f21036I = false;
        abstractC1831x.f21042O.f21076f = false;
        abstractC1831x.m9893u(5);
    }

    public void performStop() {
        AbstractC1831x abstractC1831x = this.mChildFragmentManager;
        abstractC1831x.f21036I = true;
        abstractC1831x.f21042O.f21076f = true;
        abstractC1831x.m9893u(4);
        if (this.mView != null) {
            this.mViewLifecycleOwner.m9791a(EN0.ON_STOP);
        }
        this.mLifecycleRegistry.m8953e(EN0.ON_STOP);
        this.mState = 4;
        this.mCalled = false;
        onStop();
        if (!this.mCalled) {
            throw new C1807F(AbstractC8432xM.m35720f("Fragment ", this, " did not call through to super.onStop()"));
        }
    }

    public void performViewCreated() {
        Bundle bundle = this.mSavedFragmentState;
        onViewCreated(this.mView, bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.mChildFragmentManager.m9893u(2);
    }

    public void postponeEnterTransition() {
        m9832c().f17065s = true;
    }

    public final <I, O> AbstractC0810M4 registerForActivityResult(AbstractC0397G4 abstractC0397G4, InterfaceC0268E4 interfaceC0268E4) {
        return m9836g(abstractC0397G4, new C1821n(this), interfaceC0268E4);
    }

    public void registerForContextMenu(View view) {
        view.setOnCreateContextMenuListener(this);
    }

    @Deprecated
    public final void requestPermissions(String[] strArr, int i) {
        if (this.mHost == null) {
            throw new IllegalStateException(AbstractC8432xM.m35720f("Fragment ", this, " not attached to Activity"));
        }
        AbstractC1831x parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.f21032E == null) {
            parentFragmentManager.f21066w.getClass();
            AbstractC10379bz0.m10865q(strArr, "permissions");
        } else {
            parentFragmentManager.f21033F.addLast(new C11618jd0(this.mWho, i));
            parentFragmentManager.f21032E.mo4619a(strArr);
        }
    }

    public final FragmentActivity requireActivity() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return activity;
        }
        throw new IllegalStateException(AbstractC8432xM.m35720f("Fragment ", this, " not attached to an activity."));
    }

    public final Bundle requireArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments;
        }
        throw new IllegalStateException(AbstractC8432xM.m35720f("Fragment ", this, " does not have any arguments."));
    }

    public final Context requireContext() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        throw new IllegalStateException(AbstractC8432xM.m35720f("Fragment ", this, " not attached to a context."));
    }

    @Deprecated
    public final AbstractC1831x requireFragmentManager() {
        return getParentFragmentManager();
    }

    public final Object requireHost() {
        Object host = getHost();
        if (host != null) {
            return host;
        }
        throw new IllegalStateException(AbstractC8432xM.m35720f("Fragment ", this, " not attached to a host."));
    }

    public final AbstractComponentCallbacksC1822o requireParentFragment() {
        AbstractComponentCallbacksC1822o parentFragment = getParentFragment();
        if (parentFragment != null) {
            return parentFragment;
        }
        if (getContext() == null) {
            throw new IllegalStateException(AbstractC8432xM.m35720f("Fragment ", this, " is not attached to any Fragment or host"));
        }
        throw new IllegalStateException("Fragment " + this + " is not a child Fragment, it is directly attached to " + getContext());
    }

    public final View requireView() {
        View view = getView();
        if (view != null) {
            return view;
        }
        throw new IllegalStateException(AbstractC8432xM.m35720f("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
    }

    public void restoreChildFragmentState() {
        Bundle bundle;
        Bundle bundle2 = this.mSavedFragmentState;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.mChildFragmentManager.m9864Z(bundle);
        AbstractC1831x abstractC1831x = this.mChildFragmentManager;
        abstractC1831x.f21035H = false;
        abstractC1831x.f21036I = false;
        abstractC1831x.f21042O.f21076f = false;
        abstractC1831x.m9893u(1);
    }

    public final void restoreViewState(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.mSavedViewState;
        if (sparseArray != null) {
            this.mView.restoreHierarchyState(sparseArray);
            this.mSavedViewState = null;
        }
        this.mCalled = false;
        onViewStateRestored(bundle);
        if (!this.mCalled) {
            throw new C1807F(AbstractC8432xM.m35720f("Fragment ", this, " did not call through to super.onViewStateRestored()"));
        }
        if (this.mView != null) {
            this.mViewLifecycleOwner.m9791a(EN0.ON_CREATE);
        }
    }

    public void setAllowEnterTransitionOverlap(boolean z) {
        m9832c().f17062p = Boolean.valueOf(z);
    }

    public void setAllowReturnTransitionOverlap(boolean z) {
        m9832c().f17061o = Boolean.valueOf(z);
    }

    public void setAnimations(int i, int i2, int i3, int i4) {
        if (this.mAnimationInfo == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        m9832c().f17048b = i;
        m9832c().f17049c = i2;
        m9832c().f17050d = i3;
        m9832c().f17051e = i4;
    }

    public void setArguments(Bundle bundle) {
        if (this.mFragmentManager != null && isStateSaved()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.mArguments = bundle;
    }

    public void setEnterSharedElementCallback(AbstractC11922lT1 abstractC11922lT1) {
        m9832c().getClass();
    }

    public void setEnterTransition(Object obj) {
        m9832c().f17055i = obj;
    }

    public void setExitSharedElementCallback(AbstractC11922lT1 abstractC11922lT1) {
        m9832c().getClass();
    }

    public void setExitTransition(Object obj) {
        m9832c().f17057k = obj;
    }

    public void setFocusedView(View view) {
        m9832c().f17064r = view;
    }

    @Deprecated
    public void setHasOptionsMenu(boolean z) {
        if (this.mHasMenu != z) {
            this.mHasMenu = z;
            if (!isAdded() || isHidden()) {
                return;
            }
            ((C1826s) this.mHost).f21019e.invalidateMenu();
        }
    }

    public void setInitialSavedState(C9954Yc0 c9954Yc0) {
        Bundle bundle;
        if (this.mFragmentManager != null) {
            throw new IllegalStateException("Fragment already added");
        }
        if (c9954Yc0 == null || (bundle = c9954Yc0.f18697a) == null) {
            bundle = null;
        }
        this.mSavedFragmentState = bundle;
    }

    public void setMenuVisibility(boolean z) {
        if (this.mMenuVisible != z) {
            this.mMenuVisible = z;
            if (this.mHasMenu && isAdded() && !isHidden()) {
                ((C1826s) this.mHost).f21019e.invalidateMenu();
            }
        }
    }

    public void setNextTransition(int i) {
        if (this.mAnimationInfo == null && i == 0) {
            return;
        }
        m9832c();
        this.mAnimationInfo.f17052f = i;
    }

    public void setPopDirection(boolean z) {
        if (this.mAnimationInfo == null) {
            return;
        }
        m9832c().f17047a = z;
    }

    public void setPostOnViewCreatedAlpha(float f) {
        m9832c().f17063q = f;
    }

    public void setReenterTransition(Object obj) {
        m9832c().f17058l = obj;
    }

    @Deprecated
    public void setRetainInstance(boolean z) {
        C13414ud0 c13414ud0 = AbstractC13577vd0.f59223a;
        AbstractC13577vd0.m35178b(new SetRetainInstanceUsageViolation(this, "Attempting to set retain instance for fragment " + this));
        AbstractC13577vd0.m35177a(this).getClass();
        this.mRetainInstance = z;
        AbstractC1831x abstractC1831x = this.mFragmentManager;
        if (abstractC1831x == null) {
            this.mRetainInstanceChangedWhileDetached = true;
        } else if (z) {
            abstractC1831x.f21042O.m9899a(this);
        } else {
            abstractC1831x.f21042O.m9903e(this);
        }
    }

    public void setReturnTransition(Object obj) {
        m9832c().f17056j = obj;
    }

    public void setSharedElementEnterTransition(Object obj) {
        m9832c().f17059m = obj;
    }

    public void setSharedElementNames(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        m9832c();
        C9846Wc0 c9846Wc0 = this.mAnimationInfo;
        c9846Wc0.f17053g = arrayList;
        c9846Wc0.f17054h = arrayList2;
    }

    public void setSharedElementReturnTransition(Object obj) {
        m9832c().f17060n = obj;
    }

    @Deprecated
    public void setTargetFragment(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, int i) {
        if (abstractComponentCallbacksC1822o != null) {
            C13414ud0 c13414ud0 = AbstractC13577vd0.f59223a;
            AbstractC13577vd0.m35178b(new SetTargetFragmentUsageViolation(this, "Attempting to set target fragment " + abstractComponentCallbacksC1822o + " with request code " + i + " for fragment " + this));
            AbstractC13577vd0.m35177a(this).getClass();
        }
        AbstractC1831x abstractC1831x = this.mFragmentManager;
        AbstractC1831x abstractC1831x2 = abstractComponentCallbacksC1822o != null ? abstractComponentCallbacksC1822o.mFragmentManager : null;
        if (abstractC1831x != null && abstractC1831x2 != null && abstractC1831x != abstractC1831x2) {
            throw new IllegalArgumentException(AbstractC8432xM.m35720f("Fragment ", abstractComponentCallbacksC1822o, " must share the same FragmentManager to be set as a target fragment"));
        }
        for (AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = abstractComponentCallbacksC1822o; abstractComponentCallbacksC1822o2 != null; abstractComponentCallbacksC1822o2 = abstractComponentCallbacksC1822o2.m9834e(false)) {
            if (abstractComponentCallbacksC1822o2.equals(this)) {
                throw new IllegalArgumentException("Setting " + abstractComponentCallbacksC1822o + " as the target of " + this + " would create a target cycle");
            }
        }
        if (abstractComponentCallbacksC1822o == null) {
            this.mTargetWho = null;
            this.mTarget = null;
        } else if (this.mFragmentManager == null || abstractComponentCallbacksC1822o.mFragmentManager == null) {
            this.mTargetWho = null;
            this.mTarget = abstractComponentCallbacksC1822o;
        } else {
            this.mTargetWho = abstractComponentCallbacksC1822o.mWho;
            this.mTarget = null;
        }
        this.mTargetRequestCode = i;
    }

    @Deprecated
    public void setUserVisibleHint(boolean z) {
        C13414ud0 c13414ud0 = AbstractC13577vd0.f59223a;
        AbstractC13577vd0.m35178b(new SetUserVisibleHintViolation(this, "Attempting to set user visible hint to " + z + " for fragment " + this));
        AbstractC13577vd0.m35177a(this).getClass();
        boolean z2 = false;
        if (!this.mUserVisibleHint && z && this.mState < 5 && this.mFragmentManager != null && isAdded() && this.mIsCreated) {
            AbstractC1831x abstractC1831x = this.mFragmentManager;
            C1802A m9877g = abstractC1831x.m9877g(this);
            AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = m9877g.f20933c;
            if (abstractComponentCallbacksC1822o.mDeferStart) {
                if (abstractC1831x.f21045b) {
                    abstractC1831x.f21038K = true;
                } else {
                    abstractComponentCallbacksC1822o.mDeferStart = false;
                    m9877g.m9777k();
                }
            }
        }
        this.mUserVisibleHint = z;
        if (this.mState < 5 && !z) {
            z2 = true;
        }
        this.mDeferStart = z2;
        if (this.mSavedFragmentState != null) {
            this.mSavedUserVisibleHint = Boolean.valueOf(z);
        }
    }

    public boolean shouldShowRequestPermissionRationale(String str) {
        AbstractC10476cd0 abstractC10476cd0 = this.mHost;
        if (abstractC10476cd0 != null) {
            return AbstractC6490eM.m29077n0(((C1826s) abstractC10476cd0).f21019e, str);
        }
        return false;
    }

    public void startActivity(Intent intent) {
        safedk_o_startActivity_7740528ee5cb6a0d4144639b76abe050(this, intent, null);
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i) {
        safedk_o_startActivityForResult_95f9f7801c36dfcb140409e6cdbe5e5a(this, intent, i, null);
    }

    @Deprecated
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        if (this.mHost == null) {
            throw new IllegalStateException(AbstractC8432xM.m35720f("Fragment ", this, " not attached to Activity"));
        }
        if (AbstractC1831x.m9841M(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in startIntentSenderForResult() requestCode: " + i + " IntentSender: " + intentSender + " fillInIntent: " + intent + " options: " + bundle);
        }
        AbstractC1831x parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.f21031D == null) {
            AbstractC10476cd0 abstractC10476cd0 = parentFragmentManager.f21066w;
            abstractC10476cd0.getClass();
            AbstractC10379bz0.m10865q(intentSender, "intent");
            if (i != -1) {
                throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
            }
            FragmentActivity fragmentActivity = abstractC10476cd0.f22650a;
            if (fragmentActivity == null) {
                throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
            }
            fragmentActivity.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
            return;
        }
        if (bundle != null) {
            if (intent == null) {
                intent = new Intent();
                intent.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            }
            if (AbstractC1831x.m9841M(2)) {
                Log.v("FragmentManager", "ActivityOptions " + bundle + " were added to fillInIntent " + intent + " for fragment " + this);
            }
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        AbstractC10379bz0.m10865q(intentSender, "intentSender");
        C9564Qx0 c9564Qx0 = new C9564Qx0(intentSender, intent, i2, i3);
        parentFragmentManager.f21033F.addLast(new C11618jd0(this.mWho, i));
        if (AbstractC1831x.m9841M(2)) {
            Log.v("FragmentManager", "Fragment " + this + "is launching an IntentSender for result ");
        }
        parentFragmentManager.f21031D.mo4619a(c9564Qx0);
    }

    public void startPostponedEnterTransition() {
        if (this.mAnimationInfo == null || !m9832c().f17065s) {
            return;
        }
        if (this.mHost == null) {
            m9832c().f17065s = false;
        } else if (Looper.myLooper() != this.mHost.f22652c.getLooper()) {
            this.mHost.f22652c.postAtFrontOfQueue(new RunnableC9738Uc0(this, 1));
        } else {
            callStartTransitionListener(true);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.mWho);
        if (this.mFragmentId != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.mFragmentId));
        }
        if (this.mTag != null) {
            sb.append(" tag=");
            sb.append(this.mTag);
        }
        sb.append(")");
        return sb.toString();
    }

    public void unregisterForContextMenu(View view) {
        view.setOnCreateContextMenuListener(null);
    }

    @Deprecated
    public static AbstractComponentCallbacksC1822o instantiate(Context context, String str, Bundle bundle) {
        try {
            AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = (AbstractComponentCallbacksC1822o) C11129gd0.m29801b(str, context.getClassLoader()).getConstructor(null).newInstance(null);
            if (bundle == null) {
                return abstractComponentCallbacksC1822o;
            }
            bundle.setClassLoader(abstractComponentCallbacksC1822o.getClass().getClassLoader());
            abstractComponentCallbacksC1822o.setArguments(bundle);
            return abstractComponentCallbacksC1822o;
        } catch (IllegalAccessException e) {
            throw new Fragment$InstantiationException(AbstractC8323vk.m35203n("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new Fragment$InstantiationException(AbstractC8323vk.m35203n("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new Fragment$InstantiationException(AbstractC8323vk.m35203n("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new Fragment$InstantiationException(AbstractC8323vk.m35203n("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }

    public final String getString(int i, Object... objArr) {
        return getResources().getString(i, objArr);
    }

    public final void postponeEnterTransition(long j, TimeUnit timeUnit) {
        m9832c().f17065s = true;
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
        }
        AbstractC1831x abstractC1831x = this.mFragmentManager;
        if (abstractC1831x != null) {
            this.mPostponedHandler = abstractC1831x.f21066w.f22652c;
        } else {
            this.mPostponedHandler = new Handler(Looper.getMainLooper());
        }
        this.mPostponedHandler.removeCallbacks(this.mPostponedDurationRunnable);
        this.mPostponedHandler.postDelayed(this.mPostponedDurationRunnable, timeUnit.toMillis(j));
    }

    public final <I, O> AbstractC0810M4 registerForActivityResult(AbstractC0397G4 abstractC0397G4, AbstractC1206S4 abstractC1206S4, InterfaceC0268E4 interfaceC0268E4) {
        return m9836g(abstractC0397G4, new K71(abstractC1206S4, 15), interfaceC0268E4);
    }

    public void startActivity(Intent intent, Bundle bundle) {
        AbstractC10476cd0 abstractC10476cd0 = this.mHost;
        if (abstractC10476cd0 == null) {
            throw new IllegalStateException(AbstractC8432xM.m35720f("Fragment ", this, " not attached to Activity"));
        }
        AbstractC10379bz0.m10865q(intent, "intent");
        safedk_Context_startActivity_0c4df6808b5c0cfc92f23c850e40a674(abstractC10476cd0.f22651b, intent, bundle);
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        if (this.mHost == null) {
            throw new IllegalStateException(AbstractC8432xM.m35720f("Fragment ", this, " not attached to Activity"));
        }
        AbstractC1831x parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.f21030C != null) {
            parentFragmentManager.f21033F.addLast(new C11618jd0(this.mWho, i));
            if (bundle != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            }
            parentFragmentManager.f21030C.mo4619a(intent);
            return;
        }
        AbstractC10476cd0 abstractC10476cd0 = parentFragmentManager.f21066w;
        abstractC10476cd0.getClass();
        AbstractC10379bz0.m10865q(intent, "intent");
        if (i != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        safedk_Context_startActivity_0c4df6808b5c0cfc92f23c850e40a674(abstractC10476cd0.f22651b, intent, bundle);
    }

    @Deprecated
    public LayoutInflater getLayoutInflater(Bundle bundle) {
        AbstractC10476cd0 abstractC10476cd0 = this.mHost;
        if (abstractC10476cd0 != null) {
            FragmentActivity fragmentActivity = ((C1826s) abstractC10476cd0).f21019e;
            LayoutInflater cloneInContext = fragmentActivity.getLayoutInflater().cloneInContext(fragmentActivity);
            cloneInContext.setFactory2(this.mChildFragmentManager.f21049f);
            return cloneInContext;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    @Deprecated
    public void onAttach(Activity activity) {
        this.mCalled = true;
    }

    @Deprecated
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
    }
}

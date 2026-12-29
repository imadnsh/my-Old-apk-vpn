package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.core.view.ScrollingView;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.AbstractC6925S;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import org.apache.commons.p027io.FilenameUtils;
import p000.AE1;
import p000.AbstractC10208aw1;
import p000.AbstractC12631pn2;
import p000.AbstractC12776qh2;
import p000.AbstractC12957rn2;
import p000.AbstractC13019s81;
import p000.AbstractC13525vE1;
import p000.AbstractC13935xn2;
import p000.AbstractC14013yE1;
import p000.AbstractC8323vk;
import p000.AbstractC9327Mm1;
import p000.BE1;
import p000.C1026PO;
import p000.C10456cU1;
import p000.C1074Q5;
import p000.C13851xE1;
import p000.C14259zn2;
import p000.C14262zo2;
import p000.C8069rw;
import p000.CE1;
import p000.D71;
import p000.DE1;
import p000.E71;
import p000.EE1;
import p000.FB1;
import p000.FE1;
import p000.GE1;
import p000.HE1;
import p000.InterfaceC13362uE1;
import p000.InterfaceC13688wE1;
import p000.InterpolatorC12710qE1;
import p000.JE1;
import p000.K71;
import p000.KE1;
import p000.Kn2;
import p000.LE1;
import p000.Lc2;
import p000.Ln2;
import p000.Mn2;
import p000.Q71;
import p000.T41;
import p000.Uv2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class RecyclerView extends ViewGroup implements ScrollingView, D71 {
    static final int DEFAULT_ORIENTATION = 1;
    static final boolean DISPATCH_TEMP_DETACH = false;
    private static final float FLING_DESTRETCH_FACTOR = 4.0f;
    static final long FOREVER_NS = Long.MAX_VALUE;
    public static final int HORIZONTAL = 0;
    private static final float INFLEXION = 0.35f;
    private static final int INVALID_POINTER = -1;
    public static final int INVALID_TYPE = -1;
    private static final Class<?>[] LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE;
    static final int MAX_SCROLL_DURATION = 2000;
    public static final long NO_ID = -1;
    public static final int NO_POSITION = -1;
    private static final float SCROLL_FRICTION = 0.015f;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    static final String TAG = "RecyclerView";
    public static final int TOUCH_SLOP_DEFAULT = 0;
    public static final int TOUCH_SLOP_PAGING = 1;
    static final String TRACE_BIND_VIEW_TAG = "RV OnBindView";
    static final String TRACE_CREATE_VIEW_TAG = "RV CreateView";
    private static final String TRACE_HANDLE_ADAPTER_UPDATES_TAG = "RV PartialInvalidate";
    static final String TRACE_NESTED_PREFETCH_TAG = "RV Nested Prefetch";
    private static final String TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG = "RV FullInvalidate";
    private static final String TRACE_ON_LAYOUT_TAG = "RV OnLayout";
    static final String TRACE_PREFETCH_TAG = "RV Prefetch";
    static final String TRACE_SCROLL_TAG = "RV Scroll";
    public static final int UNDEFINED_DURATION = Integer.MIN_VALUE;
    static final boolean VERBOSE_TRACING = false;
    public static final int VERTICAL = 1;
    static boolean sDebugAssertionsEnabled;
    static final KE1 sDefaultEdgeEffectFactory;
    static final Interpolator sQuinticInterpolator;
    static boolean sVerboseLoggingEnabled;
    C1907s mAccessibilityDelegate;
    private final AccessibilityManager mAccessibilityManager;
    AbstractC1898j mAdapter;
    C1889a mAdapterHelper;
    boolean mAdapterUpdateDuringMeasure;
    private EdgeEffect mBottomGlow;
    private InterfaceC13362uE1 mChildDrawingOrderCallback;
    C1890b mChildHelper;
    boolean mClipToPadding;
    boolean mDataSetHasChangedAfterLayout;
    boolean mDispatchItemsChangedEvent;
    private int mDispatchScrollCounter;
    private int mEatenAccessibilityChangeFlags;
    private AbstractC13525vE1 mEdgeEffectFactory;
    boolean mEnableFastScroller;
    boolean mFirstLayoutComplete;
    RunnableC1894f mGapWorker;
    boolean mHasFixedSize;
    private boolean mIgnoreMotionEventTillDown;
    private int mInitialTouchX;
    private int mInitialTouchY;
    private int mInterceptRequestLayoutDepth;
    private DE1 mInterceptingOnItemTouchListener;
    boolean mIsAttached;
    AbstractC1899k mItemAnimator;
    private InterfaceC13688wE1 mItemAnimatorListener;
    private Runnable mItemAnimatorRunner;
    final ArrayList<AbstractC14013yE1> mItemDecorations;
    boolean mItemsAddedOrRemoved;
    boolean mItemsChanged;
    private int mLastAutoMeasureNonExactMeasuredHeight;
    private int mLastAutoMeasureNonExactMeasuredWidth;
    private boolean mLastAutoMeasureSkippedDueToExact;
    private int mLastTouchX;
    private int mLastTouchY;
    AbstractC1900l mLayout;
    private int mLayoutOrScrollCounter;
    boolean mLayoutSuppressed;
    boolean mLayoutWasDefered;
    private EdgeEffect mLeftGlow;
    private final int mMaxFlingVelocity;
    private final int mMinFlingVelocity;
    private final int[] mMinMaxLayoutPositions;
    private final int[] mNestedOffsets;
    private final C1902n mObserver;
    private List<BE1> mOnChildAttachStateListeners;
    private CE1 mOnFlingListener;
    private final ArrayList<DE1> mOnItemTouchListeners;
    final List<AbstractC1905q> mPendingAccessibilityImportanceChange;
    HE1 mPendingSavedState;
    private final float mPhysicalCoef;
    boolean mPostedAnimatorRunner;
    C1893e mPrefetchRegistry;
    private boolean mPreserveFocusAfterLayout;
    final C1901m mRecycler;
    GE1 mRecyclerListener;
    final List<GE1> mRecyclerListeners;
    final int[] mReusableIntPair;
    private EdgeEffect mRightGlow;
    private float mScaledHorizontalScrollFactor;
    private float mScaledVerticalScrollFactor;
    private OnScrollListener mScrollListener;
    private List<OnScrollListener> mScrollListeners;
    private final int[] mScrollOffset;
    private int mScrollPointerId;
    private int mScrollState;
    private E71 mScrollingChildHelper;
    final JE1 mState;
    final Rect mTempRect;
    private final Rect mTempRect2;
    final RectF mTempRectF;
    private EdgeEffect mTopGlow;
    private int mTouchSlop;
    final Runnable mUpdateChildViewsRunnable;
    private VelocityTracker mVelocityTracker;
    final RunnableC1904p mViewFlinger;
    private final Ln2 mViewInfoProcessCallback;
    final Mn2 mViewInfoStore;
    private static final int[] NESTED_SCROLLING_ATTRS = {R.attr.nestedScrollingEnabled};
    private static final float DECELERATION_RATE = (float) (Math.log(0.78d) / Math.log(0.9d));
    static final boolean FORCE_INVALIDATE_DISPLAY_LIST = false;
    static final boolean ALLOW_SIZE_IN_UNSPECIFIED_SPEC = true;
    static final boolean POST_UPDATES_ON_ANIMATION = true;
    static final boolean ALLOW_THREAD_GAP_WORK = true;
    private static final boolean FORCE_ABS_FOCUS_SEARCH_DIRECTION = false;
    private static final boolean IGNORE_DETACHED_FOCUSED_CHILD = false;

    public static abstract class OnScrollListener {
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        }

        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        }
    }

    static {
        Class cls = Integer.TYPE;
        LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE = new Class[]{Context.class, AttributeSet.class, cls, cls};
        sQuinticInterpolator = new InterpolatorC12710qE1(0);
        sDefaultEdgeEffectFactory = new KE1();
    }

    public RecyclerView(Context context) {
        this(context, null);
    }

    private void addAnimatingView(AbstractC1905q abstractC1905q) {
        View view = abstractC1905q.itemView;
        boolean z = view.getParent() == this;
        this.mRecycler.m10447n(getChildViewHolder(view));
        if (abstractC1905q.isTmpDetached()) {
            this.mChildHelper.m10374b(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z) {
            this.mChildHelper.m10373a(view, -1, true);
            return;
        }
        C1890b c1890b = this.mChildHelper;
        int indexOfChild = ((RecyclerView) c1890b.f21373a.f7670b).indexOfChild(view);
        if (indexOfChild >= 0) {
            c1890b.f21374b.m34004k(indexOfChild);
            c1890b.m10381i(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    private void animateChange(AbstractC1905q abstractC1905q, AbstractC1905q abstractC1905q2, C13851xE1 c13851xE1, C13851xE1 c13851xE12, boolean z, boolean z2) {
        abstractC1905q.setIsRecyclable(false);
        if (z) {
            addAnimatingView(abstractC1905q);
        }
        if (abstractC1905q != abstractC1905q2) {
            if (z2) {
                addAnimatingView(abstractC1905q2);
            }
            abstractC1905q.mShadowedHolder = abstractC1905q2;
            addAnimatingView(abstractC1905q);
            this.mRecycler.m10447n(abstractC1905q);
            abstractC1905q2.setIsRecyclable(false);
            abstractC1905q2.mShadowingHolder = abstractC1905q;
        }
        if (this.mItemAnimator.mo5608a(abstractC1905q, abstractC1905q2, c13851xE1, c13851xE12)) {
            postAnimationRunner();
        }
    }

    private void cancelScroll() {
        resetScroll();
        setScrollState(0);
    }

    public static void clearNestedRecyclerViewIfNotNested(AbstractC1905q abstractC1905q) {
        WeakReference<RecyclerView> weakReference = abstractC1905q.mNestedRecyclerView;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == abstractC1905q.itemView) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            abstractC1905q.mNestedRecyclerView = null;
        }
    }

    private int consumeFlingInStretch(int i, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i2) {
        if (i > 0 && edgeEffect != null && AbstractC13019s81.m34062E(edgeEffect) != 0.0f) {
            int round = Math.round(AbstractC13019s81.m34083Z(edgeEffect, ((-i) * FLING_DESTRETCH_FACTOR) / i2, 0.5f) * ((-i2) / FLING_DESTRETCH_FACTOR));
            if (round != i) {
                edgeEffect.finish();
            }
            return i - round;
        }
        if (i >= 0 || edgeEffect2 == null || AbstractC13019s81.m34062E(edgeEffect2) == 0.0f) {
            return i;
        }
        float f = i2;
        int round2 = Math.round(AbstractC13019s81.m34083Z(edgeEffect2, (i * FLING_DESTRETCH_FACTOR) / f, 0.5f) * (f / FLING_DESTRETCH_FACTOR));
        if (round2 != i) {
            edgeEffect2.finish();
        }
        return i - round2;
    }

    private void createLayoutManager(Context context, String str, AttributeSet attributeSet, int i, int i2) {
        Object[] objArr;
        Constructor constructor;
        if (str != null) {
            String trim = str.trim();
            if (trim.isEmpty()) {
                return;
            }
            String fullClassName = getFullClassName(context, trim);
            try {
                Class<? extends U> asSubclass = Class.forName(fullClassName, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(AbstractC1900l.class);
                try {
                    constructor = asSubclass.getConstructor(LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i), Integer.valueOf(i2)};
                } catch (NoSuchMethodException e) {
                    objArr = null;
                    try {
                        constructor = asSubclass.getConstructor(null);
                    } catch (NoSuchMethodException e2) {
                        e2.initCause(e);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + fullClassName, e2);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((AbstractC1900l) constructor.newInstance(objArr));
            } catch (ClassCastException e3) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + fullClassName, e3);
            } catch (ClassNotFoundException e4) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + fullClassName, e4);
            } catch (IllegalAccessException e5) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + fullClassName, e5);
            } catch (InstantiationException e6) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + fullClassName, e6);
            } catch (InvocationTargetException e7) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + fullClassName, e7);
            }
        }
    }

    private boolean didChildRangeChange(int i, int i2) {
        findMinMaxChildLayoutPositions(this.mMinMaxLayoutPositions);
        int[] iArr = this.mMinMaxLayoutPositions;
        return (iArr[0] == i && iArr[1] == i2) ? false : true;
    }

    private void dispatchContentChangedIfNecessary() {
        int i = this.mEatenAccessibilityChangeFlags;
        this.mEatenAccessibilityChangeFlags = 0;
        if (i == 0 || !isAccessibilityEnabled()) {
            return;
        }
        AccessibilityEvent obtain = AccessibilityEvent.obtain();
        obtain.setEventType(2048);
        obtain.setContentChangeTypes(i);
        sendAccessibilityEventUnchecked(obtain);
    }

    private void dispatchLayoutStep1() {
        Kn2 kn2;
        this.mState.m3765a(1);
        fillRemainingScrollValues(this.mState);
        this.mState.f6982i = false;
        startInterceptRequestLayout();
        Mn2 mn2 = this.mViewInfoStore;
        mn2.f9635a.clear();
        mn2.f9636b.m6719a();
        onEnterLayoutOrScroll();
        processAdapterUpdatesAndSetAnimationFlags();
        saveFocusInfo();
        JE1 je1 = this.mState;
        je1.f6981h = je1.f6983j && this.mItemsChanged;
        this.mItemsChanged = false;
        this.mItemsAddedOrRemoved = false;
        je1.f6980g = je1.f6984k;
        je1.f6978e = this.mAdapter.getItemCount();
        findMinMaxChildLayoutPositions(this.mMinMaxLayoutPositions);
        if (this.mState.f6983j) {
            int m10377e = this.mChildHelper.m10377e();
            for (int i = 0; i < m10377e; i++) {
                AbstractC1905q childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m10376d(i));
                if (!childViewHolderInt.shouldIgnore() && (!childViewHolderInt.isInvalid() || this.mAdapter.hasStableIds())) {
                    AbstractC1899k abstractC1899k = this.mItemAnimator;
                    AbstractC1899k.m10398b(childViewHolderInt);
                    childViewHolderInt.getUnmodifiedPayloads();
                    abstractC1899k.getClass();
                    C13851xE1 c13851xE1 = new C13851xE1();
                    c13851xE1.m35706a(childViewHolderInt);
                    C10456cU1 c10456cU1 = this.mViewInfoStore.f9635a;
                    Kn2 kn22 = (Kn2) c10456cU1.get(childViewHolderInt);
                    if (kn22 == null) {
                        kn22 = Kn2.m4189a();
                        c10456cU1.put(childViewHolderInt, kn22);
                    }
                    kn22.f8198b = c13851xE1;
                    kn22.f8197a |= 4;
                    if (this.mState.f6981h && childViewHolderInt.isUpdated() && !childViewHolderInt.isRemoved() && !childViewHolderInt.shouldIgnore() && !childViewHolderInt.isInvalid()) {
                        this.mViewInfoStore.f9636b.m6723e(getChangedHolderKey(childViewHolderInt), childViewHolderInt);
                    }
                }
            }
        }
        if (this.mState.f6984k) {
            saveOldPositions();
            JE1 je12 = this.mState;
            boolean z = je12.f6979f;
            je12.f6979f = false;
            this.mLayout.mo10266d0(this.mRecycler, je12);
            this.mState.f6979f = z;
            for (int i2 = 0; i2 < this.mChildHelper.m10377e(); i2++) {
                AbstractC1905q childViewHolderInt2 = getChildViewHolderInt(this.mChildHelper.m10376d(i2));
                if (!childViewHolderInt2.shouldIgnore() && ((kn2 = (Kn2) this.mViewInfoStore.f9635a.get(childViewHolderInt2)) == null || (kn2.f8197a & 4) == 0)) {
                    AbstractC1899k.m10398b(childViewHolderInt2);
                    boolean hasAnyOfTheFlags = childViewHolderInt2.hasAnyOfTheFlags(8192);
                    AbstractC1899k abstractC1899k2 = this.mItemAnimator;
                    childViewHolderInt2.getUnmodifiedPayloads();
                    abstractC1899k2.getClass();
                    C13851xE1 c13851xE12 = new C13851xE1();
                    c13851xE12.m35706a(childViewHolderInt2);
                    if (hasAnyOfTheFlags) {
                        recordAnimationInfoIfBouncedHiddenView(childViewHolderInt2, c13851xE12);
                    } else {
                        C10456cU1 c10456cU12 = this.mViewInfoStore.f9635a;
                        Kn2 kn23 = (Kn2) c10456cU12.get(childViewHolderInt2);
                        if (kn23 == null) {
                            kn23 = Kn2.m4189a();
                            c10456cU12.put(childViewHolderInt2, kn23);
                        }
                        kn23.f8197a |= 2;
                        kn23.f8198b = c13851xE12;
                    }
                }
            }
            clearOldPositions();
        } else {
            clearOldPositions();
        }
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        this.mState.f6977d = 2;
    }

    private void dispatchLayoutStep2() {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        this.mState.m3765a(6);
        this.mAdapterHelper.m10363c();
        this.mState.f6978e = this.mAdapter.getItemCount();
        this.mState.f6976c = 0;
        if (this.mPendingSavedState != null && this.mAdapter.canRestoreState()) {
            Parcelable parcelable = this.mPendingSavedState.f5586c;
            if (parcelable != null) {
                this.mLayout.mo10318f0(parcelable);
            }
            this.mPendingSavedState = null;
        }
        JE1 je1 = this.mState;
        je1.f6980g = false;
        this.mLayout.mo10266d0(this.mRecycler, je1);
        JE1 je12 = this.mState;
        je12.f6979f = false;
        je12.f6983j = je12.f6983j && this.mItemAnimator != null;
        je12.f6977d = 4;
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ad A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void dispatchLayoutStep3() {
        /*
            Method dump skipped, instructions count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.dispatchLayoutStep3():void");
    }

    private boolean dispatchToOnItemTouchListeners(MotionEvent motionEvent) {
        DE1 de1 = this.mInterceptingOnItemTouchListener;
        if (de1 == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return findInterceptingOnItemTouchListener(motionEvent);
        }
        C1892d c1892d = (C1892d) de1;
        int i = c1892d.f21384b;
        if (c1892d.f21404v != 0) {
            if (motionEvent.getAction() == 0) {
                boolean m10385d = c1892d.m10385d(motionEvent.getX(), motionEvent.getY());
                boolean m10384c = c1892d.m10384c(motionEvent.getX(), motionEvent.getY());
                if (m10385d || m10384c) {
                    if (m10384c) {
                        c1892d.f21405w = 1;
                        c1892d.f21398p = (int) motionEvent.getX();
                    } else if (m10385d) {
                        c1892d.f21405w = 2;
                        c1892d.f21395m = (int) motionEvent.getY();
                    }
                    c1892d.m10386f(2);
                }
            } else if (motionEvent.getAction() == 1 && c1892d.f21404v == 2) {
                c1892d.f21395m = 0.0f;
                c1892d.f21398p = 0.0f;
                c1892d.m10386f(1);
                c1892d.f21405w = 0;
            } else if (motionEvent.getAction() == 2 && c1892d.f21404v == 2) {
                c1892d.m10387g();
                if (c1892d.f21405w == 1) {
                    float x = motionEvent.getX();
                    int[] iArr = c1892d.f21407y;
                    iArr[0] = i;
                    int i2 = c1892d.f21399q - i;
                    iArr[1] = i2;
                    float max = Math.max(i, Math.min(i2, x));
                    if (Math.abs(c1892d.f21397o - max) >= 2.0f) {
                        int m10383e = C1892d.m10383e(c1892d.f21398p, max, iArr, c1892d.f21401s.computeHorizontalScrollRange(), c1892d.f21401s.computeHorizontalScrollOffset(), c1892d.f21399q);
                        if (m10383e != 0) {
                            c1892d.f21401s.scrollBy(m10383e, 0);
                        }
                        c1892d.f21398p = max;
                    }
                }
                if (c1892d.f21405w == 2) {
                    float y = motionEvent.getY();
                    int[] iArr2 = c1892d.f21406x;
                    iArr2[0] = i;
                    int i3 = c1892d.f21400r - i;
                    iArr2[1] = i3;
                    float max2 = Math.max(i, Math.min(i3, y));
                    if (Math.abs(c1892d.f21394l - max2) >= 2.0f) {
                        int m10383e2 = C1892d.m10383e(c1892d.f21395m, max2, iArr2, c1892d.f21401s.computeVerticalScrollRange(), c1892d.f21401s.computeVerticalScrollOffset(), c1892d.f21400r);
                        if (m10383e2 != 0) {
                            c1892d.f21401s.scrollBy(0, m10383e2);
                        }
                        c1892d.f21395m = max2;
                    }
                }
            }
        }
        int action = motionEvent.getAction();
        if (action != 3 && action != 1) {
            return true;
        }
        this.mInterceptingOnItemTouchListener = null;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0063 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean findInterceptingOnItemTouchListener(android.view.MotionEvent r12) {
        /*
            r11 = this;
            int r0 = r12.getAction()
            java.util.ArrayList<DE1> r1 = r11.mOnItemTouchListeners
            int r1 = r1.size()
            r2 = 0
            r3 = r2
        Lc:
            if (r3 >= r1) goto L69
            java.util.ArrayList<DE1> r4 = r11.mOnItemTouchListeners
            java.lang.Object r4 = r4.get(r3)
            DE1 r4 = (p000.DE1) r4
            r5 = r4
            androidx.recyclerview.widget.d r5 = (androidx.recyclerview.widget.C1892d) r5
            int r6 = r5.f21404v
            r7 = 1
            r8 = 2
            if (r6 != r7) goto L5e
            float r6 = r12.getX()
            float r9 = r12.getY()
            boolean r6 = r5.m10385d(r6, r9)
            float r9 = r12.getX()
            float r10 = r12.getY()
            boolean r9 = r5.m10384c(r9, r10)
            int r10 = r12.getAction()
            if (r10 != 0) goto L66
            if (r6 != 0) goto L41
            if (r9 == 0) goto L66
        L41:
            if (r9 == 0) goto L4e
            r5.f21405w = r7
            float r6 = r12.getX()
            int r6 = (int) r6
            float r6 = (float) r6
            r5.f21398p = r6
            goto L5a
        L4e:
            if (r6 == 0) goto L5a
            r5.f21405w = r8
            float r6 = r12.getY()
            int r6 = (int) r6
            float r6 = (float) r6
            r5.f21395m = r6
        L5a:
            r5.m10386f(r8)
            goto L60
        L5e:
            if (r6 != r8) goto L66
        L60:
            r5 = 3
            if (r0 == r5) goto L66
            r11.mInterceptingOnItemTouchListener = r4
            return r7
        L66:
            int r3 = r3 + 1
            goto Lc
        L69:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.findInterceptingOnItemTouchListener(android.view.MotionEvent):boolean");
    }

    private void findMinMaxChildLayoutPositions(int[] iArr) {
        int m10377e = this.mChildHelper.m10377e();
        if (m10377e == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < m10377e; i3++) {
            AbstractC1905q childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m10376d(i3));
            if (!childViewHolderInt.shouldIgnore()) {
                int layoutPosition = childViewHolderInt.getLayoutPosition();
                if (layoutPosition < i) {
                    i = layoutPosition;
                }
                if (layoutPosition > i2) {
                    i2 = layoutPosition;
                }
            }
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    public static RecyclerView findNestedRecyclerView(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView findNestedRecyclerView = findNestedRecyclerView(viewGroup.getChildAt(i));
            if (findNestedRecyclerView != null) {
                return findNestedRecyclerView;
            }
        }
        return null;
    }

    private View findNextViewToFocus() {
        AbstractC1905q findViewHolderForAdapterPosition;
        JE1 je1 = this.mState;
        int i = je1.f6985l;
        if (i == -1) {
            i = 0;
        }
        int m3766b = je1.m3766b();
        for (int i2 = i; i2 < m3766b; i2++) {
            AbstractC1905q findViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(i2);
            if (findViewHolderForAdapterPosition2 == null) {
                break;
            }
            if (findViewHolderForAdapterPosition2.itemView.hasFocusable()) {
                return findViewHolderForAdapterPosition2.itemView;
            }
        }
        int min = Math.min(m3766b, i);
        do {
            min--;
            if (min < 0 || (findViewHolderForAdapterPosition = findViewHolderForAdapterPosition(min)) == null) {
                return null;
            }
        } while (!findViewHolderForAdapterPosition.itemView.hasFocusable());
        return findViewHolderForAdapterPosition.itemView;
    }

    public static AbstractC1905q getChildViewHolderInt(View view) {
        if (view == null) {
            return null;
        }
        return ((AE1) view.getLayoutParams()).f122a;
    }

    public static void getDecoratedBoundsWithMarginsInt(View view, Rect rect) {
        AE1 ae1 = (AE1) view.getLayoutParams();
        Rect rect2 = ae1.f123b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) ae1).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) ae1).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) ae1).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) ae1).bottomMargin);
    }

    private int getDeepestFocusedViewWithId(View view) {
        int id = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id = view.getId();
            }
        }
        return id;
    }

    private String getFullClassName(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + FilenameUtils.EXTENSION_SEPARATOR + str;
    }

    private E71 getScrollingChildHelper() {
        if (this.mScrollingChildHelper == null) {
            this.mScrollingChildHelper = new E71(this);
        }
        return this.mScrollingChildHelper;
    }

    private float getSplineFlingDistance(int i) {
        double log = Math.log((Math.abs(i) * INFLEXION) / (this.mPhysicalCoef * SCROLL_FRICTION));
        float f = DECELERATION_RATE;
        return (float) (Math.exp((f / (f - 1.0d)) * log) * this.mPhysicalCoef * SCROLL_FRICTION);
    }

    private void handleMissingPreInfoForChangeError(long j, AbstractC1905q abstractC1905q, AbstractC1905q abstractC1905q2) {
        int m10377e = this.mChildHelper.m10377e();
        for (int i = 0; i < m10377e; i++) {
            AbstractC1905q childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m10376d(i));
            if (childViewHolderInt != abstractC1905q && getChangedHolderKey(childViewHolderInt) == j) {
                AbstractC1898j abstractC1898j = this.mAdapter;
                if (abstractC1898j == null || !abstractC1898j.hasStableIds()) {
                    StringBuilder sb = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                    sb.append(childViewHolderInt);
                    sb.append(" \n View Holder 2:");
                    sb.append(abstractC1905q);
                    throw new IllegalStateException(AbstractC8323vk.m35200k(this, sb));
                }
                StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                sb2.append(childViewHolderInt);
                sb2.append(" \n View Holder 2:");
                sb2.append(abstractC1905q);
                throw new IllegalStateException(AbstractC8323vk.m35200k(this, sb2));
            }
        }
        AbstractC6925S.m30751h(TAG, "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + abstractC1905q2 + " cannot be found but it is necessary for " + abstractC1905q + exceptionLabel());
    }

    private boolean hasUpdatedView() {
        int m10377e = this.mChildHelper.m10377e();
        for (int i = 0; i < m10377e; i++) {
            AbstractC1905q childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m10376d(i));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && childViewHolderInt.isUpdated()) {
                return true;
            }
        }
        return false;
    }

    @SuppressLint({"InlinedApi"})
    private void initAutofill() {
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        if (AbstractC12957rn2.m33960a(this) == 0) {
            AbstractC12957rn2.m33961b(this, 8);
        }
    }

    private void initChildrenHelper() {
        this.mChildHelper = new C1890b(new K71(this, 26));
    }

    private boolean isPreferredNextFocus(View view, View view2, int i) {
        int i2;
        if (view2 == null || view2 == this || view2 == view || findContainingItemView(view2) == null) {
            return false;
        }
        if (view == null || findContainingItemView(view) == null) {
            return true;
        }
        this.mTempRect.set(0, 0, view.getWidth(), view.getHeight());
        this.mTempRect2.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.mTempRect);
        offsetDescendantRectToMyCoords(view2, this.mTempRect2);
        char c = 65535;
        int i3 = this.mLayout.m10410C() == 1 ? -1 : 1;
        Rect rect = this.mTempRect;
        int i4 = rect.left;
        Rect rect2 = this.mTempRect2;
        int i5 = rect2.left;
        if ((i4 < i5 || rect.right <= i5) && rect.right < rect2.right) {
            i2 = 1;
        } else {
            int i6 = rect.right;
            int i7 = rect2.right;
            i2 = ((i6 > i7 || i4 >= i7) && i4 > i5) ? -1 : 0;
        }
        int i8 = rect.top;
        int i9 = rect2.top;
        if ((i8 < i9 || rect.bottom <= i9) && rect.bottom < rect2.bottom) {
            c = 1;
        } else {
            int i10 = rect.bottom;
            int i11 = rect2.bottom;
            if ((i10 <= i11 && i8 < i11) || i8 <= i9) {
                c = 0;
            }
        }
        if (i == 1) {
            return c < 0 || (c == 0 && i2 * i3 < 0);
        }
        if (i == 2) {
            return c > 0 || (c == 0 && i2 * i3 > 0);
        }
        if (i == 17) {
            return i2 < 0;
        }
        if (i == 33) {
            return c < 0;
        }
        if (i == 66) {
            return i2 > 0;
        }
        if (i == 130) {
            return c > 0;
        }
        StringBuilder sb = new StringBuilder("Invalid direction: ");
        sb.append(i);
        throw new IllegalArgumentException(AbstractC8323vk.m35200k(this, sb));
    }

    private void nestedScrollByInternal(int i, int i2, MotionEvent motionEvent, int i3) {
        AbstractC1900l abstractC1900l = this.mLayout;
        if (abstractC1900l == null) {
            AbstractC6925S.m30751h(TAG, "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.mLayoutSuppressed) {
            return;
        }
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        boolean mo10315d = abstractC1900l.mo10315d();
        boolean mo10317e = this.mLayout.mo10317e();
        int i4 = mo10317e ? (mo10315d ? 1 : 0) | 2 : mo10315d ? 1 : 0;
        float height = motionEvent == null ? getHeight() / 2.0f : motionEvent.getY();
        float width = motionEvent == null ? getWidth() / 2.0f : motionEvent.getX();
        int releaseHorizontalGlow = i - releaseHorizontalGlow(i, height);
        int releaseVerticalGlow = i2 - releaseVerticalGlow(i2, width);
        startNestedScroll(i4, i3);
        if (dispatchNestedPreScroll(mo10315d ? releaseHorizontalGlow : 0, mo10317e ? releaseVerticalGlow : 0, this.mReusableIntPair, this.mScrollOffset, i3)) {
            int[] iArr2 = this.mReusableIntPair;
            releaseHorizontalGlow -= iArr2[0];
            releaseVerticalGlow -= iArr2[1];
        }
        scrollByInternal(mo10315d ? releaseHorizontalGlow : 0, mo10317e ? releaseVerticalGlow : 0, motionEvent, i3);
        RunnableC1894f runnableC1894f = this.mGapWorker;
        if (runnableC1894f != null && (releaseHorizontalGlow != 0 || releaseVerticalGlow != 0)) {
            runnableC1894f.m10391a(this, releaseHorizontalGlow, releaseVerticalGlow);
        }
        stopNestedScroll(i3);
    }

    private void onPointerUp(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mScrollPointerId) {
            int i = actionIndex == 0 ? 1 : 0;
            this.mScrollPointerId = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.mLastTouchX = x;
            this.mInitialTouchX = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.mLastTouchY = y;
            this.mInitialTouchY = y;
        }
    }

    private boolean predictiveItemAnimationsEnabled() {
        return this.mItemAnimator != null && this.mLayout.mo10254C0();
    }

    private void processAdapterUpdatesAndSetAnimationFlags() {
        boolean z;
        boolean z2 = false;
        if (this.mDataSetHasChangedAfterLayout) {
            C1889a c1889a = this.mAdapterHelper;
            c1889a.m10371k(c1889a.f21368b);
            c1889a.m10371k(c1889a.f21369c);
            c1889a.f21372f = 0;
            if (this.mDispatchItemsChangedEvent) {
                this.mLayout.mo10262Z();
            }
        }
        if (predictiveItemAnimationsEnabled()) {
            this.mAdapterHelper.m10370j();
        } else {
            this.mAdapterHelper.m10363c();
        }
        boolean z3 = this.mItemsAddedOrRemoved || this.mItemsChanged;
        this.mState.f6983j = this.mFirstLayoutComplete && this.mItemAnimator != null && ((z = this.mDataSetHasChangedAfterLayout) || z3 || this.mLayout.f21449f) && (!z || this.mAdapter.hasStableIds());
        JE1 je1 = this.mState;
        if (je1.f6983j && z3 && !this.mDataSetHasChangedAfterLayout && predictiveItemAnimationsEnabled()) {
            z2 = true;
        }
        je1.f6984k = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void pullGlows(float r7, float r8, float r9, float r10) {
        /*
            r6 = this;
            r0 = 0
            int r1 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 1
            if (r1 >= 0) goto L21
            r6.ensureLeftGlow()
            android.widget.EdgeEffect r1 = r6.mLeftGlow
            float r4 = -r8
            int r5 = r6.getWidth()
            float r5 = (float) r5
            float r4 = r4 / r5
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            float r9 = r2 - r9
            p000.AbstractC13019s81.m34083Z(r1, r4, r9)
        L1f:
            r9 = r3
            goto L3c
        L21:
            int r1 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r1 <= 0) goto L3b
            r6.ensureRightGlow()
            android.widget.EdgeEffect r1 = r6.mRightGlow
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r4 = r8 / r4
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            p000.AbstractC13019s81.m34083Z(r1, r4, r9)
            goto L1f
        L3b:
            r9 = 0
        L3c:
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r1 >= 0) goto L56
            r6.ensureTopGlow()
            android.widget.EdgeEffect r9 = r6.mTopGlow
            float r1 = -r10
            int r2 = r6.getHeight()
            float r2 = (float) r2
            float r1 = r1 / r2
            int r2 = r6.getWidth()
            float r2 = (float) r2
            float r7 = r7 / r2
            p000.AbstractC13019s81.m34083Z(r9, r1, r7)
            goto L72
        L56:
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r1 <= 0) goto L71
            r6.ensureBottomGlow()
            android.widget.EdgeEffect r9 = r6.mBottomGlow
            int r1 = r6.getHeight()
            float r1 = (float) r1
            float r1 = r10 / r1
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r7 = r7 / r4
            float r2 = r2 - r7
            p000.AbstractC13019s81.m34083Z(r9, r1, r2)
            goto L72
        L71:
            r3 = r9
        L72:
            if (r3 != 0) goto L7e
            int r7 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r7 != 0) goto L7e
            int r7 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r7 == 0) goto L7d
            goto L7e
        L7d:
            return
        L7e:
            java.util.WeakHashMap r7 = p000.AbstractC13935xn2.f60606a
            r6.postInvalidateOnAnimation()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.pullGlows(float, float, float, float):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void recoverFocusFromState() {
        /*
            r6 = this;
            boolean r0 = r6.mPreserveFocusAfterLayout
            if (r0 == 0) goto Lb5
            androidx.recyclerview.widget.j r0 = r6.mAdapter
            if (r0 == 0) goto Lb5
            boolean r0 = r6.hasFocus()
            if (r0 == 0) goto Lb5
            int r0 = r6.getDescendantFocusability()
            r1 = 393216(0x60000, float:5.51013E-40)
            if (r0 == r1) goto Lb5
            int r0 = r6.getDescendantFocusability()
            r1 = 131072(0x20000, float:1.83671E-40)
            if (r0 != r1) goto L26
            boolean r0 = r6.isFocused()
            if (r0 == 0) goto L26
            goto Lb5
        L26:
            boolean r0 = r6.isFocused()
            if (r0 != 0) goto L57
            android.view.View r0 = r6.getFocusedChild()
            boolean r1 = androidx.recyclerview.widget.RecyclerView.IGNORE_DETACHED_FOCUSED_CHILD
            if (r1 == 0) goto L4c
            android.view.ViewParent r1 = r0.getParent()
            if (r1 == 0) goto L40
            boolean r1 = r0.hasFocus()
            if (r1 != 0) goto L4c
        L40:
            androidx.recyclerview.widget.b r0 = r6.mChildHelper
            int r0 = r0.m10377e()
            if (r0 != 0) goto L57
            r6.requestFocus()
            return
        L4c:
            androidx.recyclerview.widget.b r1 = r6.mChildHelper
            java.util.ArrayList r1 = r1.f21375c
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L57
            goto Lb5
        L57:
            JE1 r0 = r6.mState
            long r0 = r0.f6986m
            r2 = -1
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            if (r0 == 0) goto L73
            androidx.recyclerview.widget.j r0 = r6.mAdapter
            boolean r0 = r0.hasStableIds()
            if (r0 == 0) goto L73
            JE1 r0 = r6.mState
            long r4 = r0.f6986m
            androidx.recyclerview.widget.q r0 = r6.findViewHolderForItemId(r4)
            goto L74
        L73:
            r0 = r1
        L74:
            if (r0 == 0) goto L8e
            androidx.recyclerview.widget.b r4 = r6.mChildHelper
            android.view.View r5 = r0.itemView
            java.util.ArrayList r4 = r4.f21375c
            boolean r4 = r4.contains(r5)
            if (r4 != 0) goto L8e
            android.view.View r4 = r0.itemView
            boolean r4 = r4.hasFocusable()
            if (r4 != 0) goto L8b
            goto L8e
        L8b:
            android.view.View r1 = r0.itemView
            goto L9a
        L8e:
            androidx.recyclerview.widget.b r0 = r6.mChildHelper
            int r0 = r0.m10377e()
            if (r0 <= 0) goto L9a
            android.view.View r1 = r6.findNextViewToFocus()
        L9a:
            if (r1 == 0) goto Lb5
            JE1 r0 = r6.mState
            int r0 = r0.f6987n
            long r4 = (long) r0
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 == 0) goto Lb2
            android.view.View r0 = r1.findViewById(r0)
            if (r0 == 0) goto Lb2
            boolean r2 = r0.isFocusable()
            if (r2 == 0) goto Lb2
            r1 = r0
        Lb2:
            r1.requestFocus()
        Lb5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.recoverFocusFromState():void");
    }

    private void releaseGlows() {
        boolean z;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = this.mLeftGlow.isFinished();
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = this.mTopGlow;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z |= this.mTopGlow.isFinished();
        }
        EdgeEffect edgeEffect3 = this.mRightGlow;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z |= this.mRightGlow.isFinished();
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z |= this.mBottomGlow.isFinished();
        }
        if (z) {
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            postInvalidateOnAnimation();
        }
    }

    private int releaseHorizontalGlow(int i, float f) {
        float height = f / getHeight();
        float width = i / getWidth();
        EdgeEffect edgeEffect = this.mLeftGlow;
        float f2 = 0.0f;
        if (edgeEffect == null || AbstractC13019s81.m34062E(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.mRightGlow;
            if (edgeEffect2 != null && AbstractC13019s81.m34062E(edgeEffect2) != 0.0f) {
                if (canScrollHorizontally(1)) {
                    this.mRightGlow.onRelease();
                } else {
                    float m34083Z = AbstractC13019s81.m34083Z(this.mRightGlow, width, height);
                    if (AbstractC13019s81.m34062E(this.mRightGlow) == 0.0f) {
                        this.mRightGlow.onRelease();
                    }
                    f2 = m34083Z;
                }
                invalidate();
            }
        } else {
            if (canScrollHorizontally(-1)) {
                this.mLeftGlow.onRelease();
            } else {
                float f3 = -AbstractC13019s81.m34083Z(this.mLeftGlow, -width, 1.0f - height);
                if (AbstractC13019s81.m34062E(this.mLeftGlow) == 0.0f) {
                    this.mLeftGlow.onRelease();
                }
                f2 = f3;
            }
            invalidate();
        }
        return Math.round(f2 * getWidth());
    }

    private int releaseVerticalGlow(int i, float f) {
        float width = f / getWidth();
        float height = i / getHeight();
        EdgeEffect edgeEffect = this.mTopGlow;
        float f2 = 0.0f;
        if (edgeEffect == null || AbstractC13019s81.m34062E(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.mBottomGlow;
            if (edgeEffect2 != null && AbstractC13019s81.m34062E(edgeEffect2) != 0.0f) {
                if (canScrollVertically(1)) {
                    this.mBottomGlow.onRelease();
                } else {
                    float m34083Z = AbstractC13019s81.m34083Z(this.mBottomGlow, height, 1.0f - width);
                    if (AbstractC13019s81.m34062E(this.mBottomGlow) == 0.0f) {
                        this.mBottomGlow.onRelease();
                    }
                    f2 = m34083Z;
                }
                invalidate();
            }
        } else {
            if (canScrollVertically(-1)) {
                this.mTopGlow.onRelease();
            } else {
                float f3 = -AbstractC13019s81.m34083Z(this.mTopGlow, -height, width);
                if (AbstractC13019s81.m34062E(this.mTopGlow) == 0.0f) {
                    this.mTopGlow.onRelease();
                }
                f2 = f3;
            }
            invalidate();
        }
        return Math.round(f2 * getHeight());
    }

    private void requestChildOnScreen(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.mTempRect.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof AE1) {
            AE1 ae1 = (AE1) layoutParams;
            if (!ae1.f124c) {
                Rect rect = ae1.f123b;
                Rect rect2 = this.mTempRect;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.mTempRect);
            offsetRectIntoDescendantCoords(view, this.mTempRect);
        }
        this.mLayout.mo320n0(this, view, this.mTempRect, !this.mFirstLayoutComplete, view2 == null);
    }

    private void resetFocusInfo() {
        JE1 je1 = this.mState;
        je1.f6986m = -1L;
        je1.f6985l = -1;
        je1.f6987n = -1;
    }

    private void resetScroll() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        stopNestedScroll(0);
        releaseGlows();
    }

    private void saveFocusInfo() {
        View focusedChild = (this.mPreserveFocusAfterLayout && hasFocus() && this.mAdapter != null) ? getFocusedChild() : null;
        AbstractC1905q findContainingViewHolder = focusedChild != null ? findContainingViewHolder(focusedChild) : null;
        if (findContainingViewHolder == null) {
            resetFocusInfo();
            return;
        }
        this.mState.f6986m = this.mAdapter.hasStableIds() ? findContainingViewHolder.getItemId() : -1L;
        this.mState.f6985l = this.mDataSetHasChangedAfterLayout ? -1 : findContainingViewHolder.isRemoved() ? findContainingViewHolder.mOldPosition : findContainingViewHolder.getAbsoluteAdapterPosition();
        this.mState.f6987n = getDeepestFocusedViewWithId(findContainingViewHolder.itemView);
    }

    private void setAdapterInternal(AbstractC1898j abstractC1898j, boolean z, boolean z2) {
        AbstractC1898j abstractC1898j2 = this.mAdapter;
        if (abstractC1898j2 != null) {
            abstractC1898j2.unregisterAdapterDataObserver(this.mObserver);
            this.mAdapter.onDetachedFromRecyclerView(this);
        }
        if (!z || z2) {
            removeAndRecycleViews();
        }
        C1889a c1889a = this.mAdapterHelper;
        c1889a.m10371k(c1889a.f21368b);
        c1889a.m10371k(c1889a.f21369c);
        c1889a.f21372f = 0;
        AbstractC1898j abstractC1898j3 = this.mAdapter;
        this.mAdapter = abstractC1898j;
        if (abstractC1898j != null) {
            abstractC1898j.registerAdapterDataObserver(this.mObserver);
            abstractC1898j.onAttachedToRecyclerView(this);
        }
        AbstractC1900l abstractC1900l = this.mLayout;
        if (abstractC1900l != null) {
            abstractC1900l.mo10346Q();
        }
        C1901m c1901m = this.mRecycler;
        AbstractC1898j abstractC1898j4 = this.mAdapter;
        c1901m.f21459a.clear();
        c1901m.m10441h();
        c1901m.m10440g(abstractC1898j3, true);
        FE1 m10437c = c1901m.m10437c();
        if (abstractC1898j3 != null) {
            m10437c.f4119b--;
        }
        if (!z && m10437c.f4119b == 0) {
            SparseArray sparseArray = m10437c.f4118a;
            for (int i = 0; i < sparseArray.size(); i++) {
                EE1 ee1 = (EE1) sparseArray.valueAt(i);
                Iterator it = ee1.f3251a.iterator();
                while (it.hasNext()) {
                    FB1.m2145Q(((AbstractC1905q) it.next()).itemView);
                }
                ee1.f3251a.clear();
            }
        }
        if (abstractC1898j4 != null) {
            m10437c.f4119b++;
        } else {
            m10437c.getClass();
        }
        c1901m.m10439f();
        this.mState.f6979f = true;
    }

    public static void setDebugAssertionsEnabled(boolean z) {
        sDebugAssertionsEnabled = z;
    }

    public static void setVerboseLoggingEnabled(boolean z) {
        sVerboseLoggingEnabled = z;
    }

    private boolean shouldAbsorb(EdgeEffect edgeEffect, int i, int i2) {
        if (i > 0) {
            return true;
        }
        return getSplineFlingDistance(-i) < AbstractC13019s81.m34062E(edgeEffect) * ((float) i2);
    }

    private boolean stopGlowAnimations(MotionEvent motionEvent) {
        boolean z;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || AbstractC13019s81.m34062E(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
            z = false;
        } else {
            AbstractC13019s81.m34083Z(this.mLeftGlow, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
            z = true;
        }
        EdgeEffect edgeEffect2 = this.mRightGlow;
        if (edgeEffect2 != null && AbstractC13019s81.m34062E(edgeEffect2) != 0.0f && !canScrollHorizontally(1)) {
            AbstractC13019s81.m34083Z(this.mRightGlow, 0.0f, motionEvent.getY() / getHeight());
            z = true;
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && AbstractC13019s81.m34062E(edgeEffect3) != 0.0f && !canScrollVertically(-1)) {
            AbstractC13019s81.m34083Z(this.mTopGlow, 0.0f, motionEvent.getX() / getWidth());
            z = true;
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 == null || AbstractC13019s81.m34062E(edgeEffect4) == 0.0f || canScrollVertically(1)) {
            return z;
        }
        AbstractC13019s81.m34083Z(this.mBottomGlow, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    private void stopScrollersInternal() {
        C1895g c1895g;
        RunnableC1904p runnableC1904p = this.mViewFlinger;
        runnableC1904p.f21481g.removeCallbacks(runnableC1904p);
        runnableC1904p.f21477c.abortAnimation();
        AbstractC1900l abstractC1900l = this.mLayout;
        if (abstractC1900l == null || (c1895g = abstractC1900l.f21448e) == null) {
            return;
        }
        c1895g.m10395i();
    }

    public void absorbGlows(int i, int i2) {
        if (i < 0) {
            ensureLeftGlow();
            if (this.mLeftGlow.isFinished()) {
                this.mLeftGlow.onAbsorb(-i);
            }
        } else if (i > 0) {
            ensureRightGlow();
            if (this.mRightGlow.isFinished()) {
                this.mRightGlow.onAbsorb(i);
            }
        }
        if (i2 < 0) {
            ensureTopGlow();
            if (this.mTopGlow.isFinished()) {
                this.mTopGlow.onAbsorb(-i2);
            }
        } else if (i2 > 0) {
            ensureBottomGlow();
            if (this.mBottomGlow.isFinished()) {
                this.mBottomGlow.onAbsorb(i2);
            }
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        postInvalidateOnAnimation();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        AbstractC1900l abstractC1900l = this.mLayout;
        if (abstractC1900l != null) {
            abstractC1900l.getClass();
        }
        super.addFocusables(arrayList, i, i2);
    }

    public void addItemDecoration(AbstractC14013yE1 abstractC14013yE1, int i) {
        AbstractC1900l abstractC1900l = this.mLayout;
        if (abstractC1900l != null) {
            abstractC1900l.mo10313c("Cannot add item decoration during a scroll  or layout");
        }
        if (this.mItemDecorations.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i < 0) {
            this.mItemDecorations.add(abstractC14013yE1);
        } else {
            this.mItemDecorations.add(i, abstractC14013yE1);
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public void addOnChildAttachStateChangeListener(BE1 be1) {
        if (this.mOnChildAttachStateListeners == null) {
            this.mOnChildAttachStateListeners = new ArrayList();
        }
        this.mOnChildAttachStateListeners.add(be1);
    }

    public void addOnItemTouchListener(DE1 de1) {
        this.mOnItemTouchListeners.add(de1);
    }

    public void addOnScrollListener(OnScrollListener onScrollListener) {
        if (this.mScrollListeners == null) {
            this.mScrollListeners = new ArrayList();
        }
        this.mScrollListeners.add(onScrollListener);
    }

    public void addRecyclerListener(GE1 ge1) {
        AbstractC12776qh2.m33651n(ge1 != null, "'listener' arg cannot be null.");
        this.mRecyclerListeners.add(ge1);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void animateAppearance(androidx.recyclerview.widget.AbstractC1905q r8, p000.C13851xE1 r9, p000.C13851xE1 r10) {
        /*
            r7 = this;
            r0 = 0
            r8.setIsRecyclable(r0)
            androidx.recyclerview.widget.k r0 = r7.mItemAnimator
            r1 = r0
            PO r1 = (p000.C1026PO) r1
            if (r9 == 0) goto L1b
            r1.getClass()
            int r3 = r9.f60237a
            int r5 = r10.f60237a
            if (r3 != r5) goto L1d
            int r0 = r9.f60238b
            int r2 = r10.f60238b
            if (r0 == r2) goto L1b
            goto L1d
        L1b:
            r2 = r8
            goto L27
        L1d:
            int r4 = r9.f60238b
            int r6 = r10.f60238b
            r2 = r8
            boolean r8 = r1.m5612g(r2, r3, r4, r5, r6)
            goto L36
        L27:
            r1.m5616l(r2)
            android.view.View r8 = r2.itemView
            r9 = 0
            r8.setAlpha(r9)
            java.util.ArrayList r8 = r1.f11539i
            r8.add(r2)
            r8 = 1
        L36:
            if (r8 == 0) goto L3b
            r7.postAnimationRunner()
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.animateAppearance(androidx.recyclerview.widget.q, xE1, xE1):void");
    }

    public void animateDisappearance(AbstractC1905q abstractC1905q, C13851xE1 c13851xE1, C13851xE1 c13851xE12) {
        boolean z;
        addAnimatingView(abstractC1905q);
        abstractC1905q.setIsRecyclable(false);
        C1026PO c1026po = (C1026PO) this.mItemAnimator;
        c1026po.getClass();
        int i = c13851xE1.f60237a;
        int i2 = c13851xE1.f60238b;
        View view = abstractC1905q.itemView;
        int left = c13851xE12 == null ? view.getLeft() : c13851xE12.f60237a;
        int top = c13851xE12 == null ? view.getTop() : c13851xE12.f60238b;
        if (abstractC1905q.isRemoved() || (i == left && i2 == top)) {
            c1026po.m5616l(abstractC1905q);
            c1026po.f11538h.add(abstractC1905q);
            z = true;
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            z = c1026po.m5612g(abstractC1905q, i, i2, left, top);
        }
        if (z) {
            postAnimationRunner();
        }
    }

    public void assertInLayoutOrScroll(String str) {
        if (isComputingLayout()) {
            return;
        }
        if (str != null) {
            throw new IllegalStateException(AbstractC8323vk.m35200k(this, AbstractC8323vk.m35205p(str)));
        }
        throw new IllegalStateException(AbstractC8323vk.m35200k(this, new StringBuilder("Cannot call this method unless RecyclerView is computing a layout or scrolling")));
    }

    public void assertNotInLayoutOrScroll(String str) {
        if (isComputingLayout()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException(AbstractC8323vk.m35200k(this, new StringBuilder("Cannot call this method while RecyclerView is computing a layout or scrolling")));
        }
        if (this.mDispatchScrollCounter > 0) {
            AbstractC6925S.m30742A(TAG, "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(AbstractC8323vk.m35200k(this, new StringBuilder(""))));
        }
    }

    public boolean canReuseUpdatedViewHolder(AbstractC1905q abstractC1905q) {
        AbstractC1899k abstractC1899k = this.mItemAnimator;
        if (abstractC1899k != null) {
            return (abstractC1905q.getUnmodifiedPayloads().isEmpty() && ((C1026PO) abstractC1899k).f11537g && !abstractC1905q.isInvalid()) ? false : true;
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof AE1) && this.mLayout.mo10269f((AE1) layoutParams);
    }

    public void clearOldPositions() {
        int m10380h = this.mChildHelper.m10380h();
        for (int i = 0; i < m10380h; i++) {
            AbstractC1905q childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m10379g(i));
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.clearOldPosition();
            }
        }
        C1901m c1901m = this.mRecycler;
        ArrayList arrayList = c1901m.f21459a;
        ArrayList arrayList2 = c1901m.f21461c;
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((AbstractC1905q) arrayList2.get(i2)).clearOldPosition();
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ((AbstractC1905q) arrayList.get(i3)).clearOldPosition();
        }
        ArrayList arrayList3 = c1901m.f21460b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i4 = 0; i4 < size3; i4++) {
                ((AbstractC1905q) c1901m.f21460b.get(i4)).clearOldPosition();
            }
        }
    }

    public void clearOnChildAttachStateChangeListeners() {
        List<BE1> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            list.clear();
        }
    }

    public void clearOnScrollListeners() {
        List<OnScrollListener> list = this.mScrollListeners;
        if (list != null) {
            list.clear();
        }
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeHorizontalScrollExtent() {
        AbstractC1900l abstractC1900l = this.mLayout;
        if (abstractC1900l != null && abstractC1900l.mo10315d()) {
            return this.mLayout.mo10325j(this.mState);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeHorizontalScrollOffset() {
        AbstractC1900l abstractC1900l = this.mLayout;
        if (abstractC1900l != null && abstractC1900l.mo10315d()) {
            return this.mLayout.mo10272k(this.mState);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeHorizontalScrollRange() {
        AbstractC1900l abstractC1900l = this.mLayout;
        if (abstractC1900l != null && abstractC1900l.mo10315d()) {
            return this.mLayout.mo10274l(this.mState);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollExtent() {
        AbstractC1900l abstractC1900l = this.mLayout;
        if (abstractC1900l != null && abstractC1900l.mo10317e()) {
            return this.mLayout.mo10326m(this.mState);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollOffset() {
        AbstractC1900l abstractC1900l = this.mLayout;
        if (abstractC1900l != null && abstractC1900l.mo10317e()) {
            return this.mLayout.mo10277n(this.mState);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollRange() {
        AbstractC1900l abstractC1900l = this.mLayout;
        if (abstractC1900l != null && abstractC1900l.mo10317e()) {
            return this.mLayout.mo10279o(this.mState);
        }
        return 0;
    }

    public void considerReleasingGlowsOnScroll(int i, int i2) {
        boolean z;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            z = false;
        } else {
            this.mLeftGlow.onRelease();
            z = this.mLeftGlow.isFinished();
        }
        EdgeEffect edgeEffect2 = this.mRightGlow;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.mRightGlow.onRelease();
            z |= this.mRightGlow.isFinished();
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.mTopGlow.onRelease();
            z |= this.mTopGlow.isFinished();
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.mBottomGlow.onRelease();
            z |= this.mBottomGlow.isFinished();
        }
        if (z) {
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            postInvalidateOnAnimation();
        }
    }

    public int consumeFlingInHorizontalStretch(int i) {
        return consumeFlingInStretch(i, this.mLeftGlow, this.mRightGlow, getWidth());
    }

    public int consumeFlingInVerticalStretch(int i) {
        return consumeFlingInStretch(i, this.mTopGlow, this.mBottomGlow, getHeight());
    }

    public void consumePendingUpdateOperations() {
        if (!this.mFirstLayoutComplete || this.mDataSetHasChangedAfterLayout) {
            int i = Lc2.f8789a;
            Trace.beginSection(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
            dispatchLayout();
            Trace.endSection();
            return;
        }
        if (this.mAdapterHelper.m10367g()) {
            C1889a c1889a = this.mAdapterHelper;
            int i2 = c1889a.f21372f;
            if ((i2 & 4) == 0 || (i2 & 11) != 0) {
                if (c1889a.m10367g()) {
                    int i3 = Lc2.f8789a;
                    Trace.beginSection(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
                    dispatchLayout();
                    Trace.endSection();
                    return;
                }
                return;
            }
            int i4 = Lc2.f8789a;
            Trace.beginSection(TRACE_HANDLE_ADAPTER_UPDATES_TAG);
            startInterceptRequestLayout();
            onEnterLayoutOrScroll();
            this.mAdapterHelper.m10370j();
            if (!this.mLayoutWasDefered) {
                if (hasUpdatedView()) {
                    dispatchLayout();
                } else {
                    this.mAdapterHelper.m10362b();
                }
            }
            stopInterceptRequestLayout(true);
            onExitLayoutOrScroll();
            Trace.endSection();
        }
    }

    public void defaultOnMeasure(int i, int i2) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        setMeasuredDimension(AbstractC1900l.m10405g(i, paddingRight, getMinimumWidth()), AbstractC1900l.m10405g(i2, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public void dispatchChildAttached(View view) {
        AbstractC1905q childViewHolderInt = getChildViewHolderInt(view);
        onChildAttachedToWindow(view);
        AbstractC1898j abstractC1898j = this.mAdapter;
        if (abstractC1898j != null && childViewHolderInt != null) {
            abstractC1898j.onViewAttachedToWindow(childViewHolderInt);
        }
        List<BE1> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((C14262zo2) this.mOnChildAttachStateListeners.get(size)).getClass();
                AE1 ae1 = (AE1) view.getLayoutParams();
                if (((ViewGroup.MarginLayoutParams) ae1).width != -1 || ((ViewGroup.MarginLayoutParams) ae1).height != -1) {
                    throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
                }
            }
        }
    }

    public void dispatchChildDetached(View view) {
        AbstractC1905q childViewHolderInt = getChildViewHolderInt(view);
        onChildDetachedFromWindow(view);
        AbstractC1898j abstractC1898j = this.mAdapter;
        if (abstractC1898j != null && childViewHolderInt != null) {
            abstractC1898j.onViewDetachedFromWindow(childViewHolderInt);
        }
        List<BE1> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mOnChildAttachStateListeners.get(size).getClass();
            }
        }
    }

    public void dispatchLayout() {
        if (this.mAdapter == null) {
            AbstractC6925S.m30769z(TAG, "No adapter attached; skipping layout");
            return;
        }
        if (this.mLayout == null) {
            AbstractC6925S.m30751h(TAG, "No layout manager attached; skipping layout");
            return;
        }
        this.mState.f6982i = false;
        boolean z = this.mLastAutoMeasureSkippedDueToExact && !(this.mLastAutoMeasureNonExactMeasuredWidth == getWidth() && this.mLastAutoMeasureNonExactMeasuredHeight == getHeight());
        this.mLastAutoMeasureNonExactMeasuredWidth = 0;
        this.mLastAutoMeasureNonExactMeasuredHeight = 0;
        this.mLastAutoMeasureSkippedDueToExact = false;
        if (this.mState.f6977d == 1) {
            dispatchLayoutStep1();
            this.mLayout.m10425s0(this);
            dispatchLayoutStep2();
        } else {
            C1889a c1889a = this.mAdapterHelper;
            if ((c1889a.f21369c.isEmpty() || c1889a.f21368b.isEmpty()) && !z && this.mLayout.f21457n == getWidth() && this.mLayout.f21458o == getHeight()) {
                this.mLayout.m10425s0(this);
            } else {
                this.mLayout.m10425s0(this);
                dispatchLayoutStep2();
            }
        }
        dispatchLayoutStep3();
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().m1784a(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().m1785b(f, f2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().m1786c(i, i2, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().m1787d(i, i2, i3, i4, iArr, 0, null);
    }

    public void dispatchOnScrollStateChanged(int i) {
        AbstractC1900l abstractC1900l = this.mLayout;
        if (abstractC1900l != null) {
            abstractC1900l.mo10360h0(i);
        }
        onScrollStateChanged(i);
        OnScrollListener onScrollListener = this.mScrollListener;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChanged(this, i);
        }
        List<OnScrollListener> list = this.mScrollListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).onScrollStateChanged(this, i);
            }
        }
    }

    public void dispatchOnScrolled(int i, int i2) {
        this.mDispatchScrollCounter++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        onScrolled(i, i2);
        OnScrollListener onScrollListener = this.mScrollListener;
        if (onScrollListener != null) {
            onScrollListener.onScrolled(this, i, i2);
        }
        List<OnScrollListener> list = this.mScrollListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).onScrolled(this, i, i2);
            }
        }
        this.mDispatchScrollCounter--;
    }

    public void dispatchPendingImportantForAccessibilityChanges() {
        int i;
        for (int size = this.mPendingAccessibilityImportanceChange.size() - 1; size >= 0; size--) {
            AbstractC1905q abstractC1905q = this.mPendingAccessibilityImportanceChange.get(size);
            if (abstractC1905q.itemView.getParent() == this && !abstractC1905q.shouldIgnore() && (i = abstractC1905q.mPendingAccessibilityState) != -1) {
                View view = abstractC1905q.itemView;
                WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                view.setImportantForAccessibility(i);
                abstractC1905q.mPendingAccessibilityState = -1;
            }
        }
        this.mPendingAccessibilityImportanceChange.clear();
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        super.draw(canvas);
        int size = this.mItemDecorations.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            this.mItemDecorations.get(i).mo4204b(canvas, this);
        }
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int save = canvas.save();
            int paddingBottom = this.mClipToPadding ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.mLeftGlow;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.mClipToPadding) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.mTopGlow;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.mRightGlow;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.mClipToPadding ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.mRightGlow;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.mBottomGlow;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.mClipToPadding) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.mBottomGlow;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(save4);
        }
        if ((z || this.mItemAnimator == null || this.mItemDecorations.size() <= 0 || !this.mItemAnimator.mo5611f()) ? z : true) {
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public void ensureBottomGlow() {
        if (this.mBottomGlow != null) {
            return;
        }
        ((KE1) this.mEdgeEffectFactory).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.mBottomGlow = edgeEffect;
        if (this.mClipToPadding) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void ensureLeftGlow() {
        if (this.mLeftGlow != null) {
            return;
        }
        ((KE1) this.mEdgeEffectFactory).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.mLeftGlow = edgeEffect;
        if (this.mClipToPadding) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public void ensureRightGlow() {
        if (this.mRightGlow != null) {
            return;
        }
        ((KE1) this.mEdgeEffectFactory).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.mRightGlow = edgeEffect;
        if (this.mClipToPadding) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public void ensureTopGlow() {
        if (this.mTopGlow != null) {
            return;
        }
        ((KE1) this.mEdgeEffectFactory).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.mTopGlow = edgeEffect;
        if (this.mClipToPadding) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public String exceptionLabel() {
        return " " + super.toString() + ", adapter:" + this.mAdapter + ", layout:" + this.mLayout + ", context:" + getContext();
    }

    public final void fillRemainingScrollValues(JE1 je1) {
        if (getScrollState() != 2) {
            je1.getClass();
            return;
        }
        OverScroller overScroller = this.mViewFlinger.f21477c;
        overScroller.getFinalX();
        overScroller.getCurrX();
        je1.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public View findChildViewUnder(float f, float f2) {
        for (int m10377e = this.mChildHelper.m10377e() - 1; m10377e >= 0; m10377e--) {
            View m10376d = this.mChildHelper.m10376d(m10377e);
            float translationX = m10376d.getTranslationX();
            float translationY = m10376d.getTranslationY();
            if (f >= m10376d.getLeft() + translationX && f <= m10376d.getRight() + translationX && f2 >= m10376d.getTop() + translationY && f2 <= m10376d.getBottom() + translationY) {
                return m10376d;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View findContainingItemView(android.view.View r3) {
        /*
            r2 = this;
            android.view.ViewParent r0 = r3.getParent()
        L4:
            if (r0 == 0) goto L14
            if (r0 == r2) goto L14
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto L14
            r3 = r0
            android.view.View r3 = (android.view.View) r3
            android.view.ViewParent r0 = r3.getParent()
            goto L4
        L14:
            if (r0 != r2) goto L17
            return r3
        L17:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.findContainingItemView(android.view.View):android.view.View");
    }

    public AbstractC1905q findContainingViewHolder(View view) {
        View findContainingItemView = findContainingItemView(view);
        if (findContainingItemView == null) {
            return null;
        }
        return getChildViewHolder(findContainingItemView);
    }

    public AbstractC1905q findViewHolderForAdapterPosition(int i) {
        AbstractC1905q abstractC1905q = null;
        if (this.mDataSetHasChangedAfterLayout) {
            return null;
        }
        int m10380h = this.mChildHelper.m10380h();
        for (int i2 = 0; i2 < m10380h; i2++) {
            AbstractC1905q childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m10379g(i2));
            if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && getAdapterPositionInRecyclerView(childViewHolderInt) == i) {
                C1890b c1890b = this.mChildHelper;
                if (!c1890b.f21375c.contains(childViewHolderInt.itemView)) {
                    return childViewHolderInt;
                }
                abstractC1905q = childViewHolderInt;
            }
        }
        return abstractC1905q;
    }

    public AbstractC1905q findViewHolderForItemId(long j) {
        AbstractC1898j abstractC1898j = this.mAdapter;
        AbstractC1905q abstractC1905q = null;
        if (abstractC1898j != null && abstractC1898j.hasStableIds()) {
            int m10380h = this.mChildHelper.m10380h();
            for (int i = 0; i < m10380h; i++) {
                AbstractC1905q childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m10379g(i));
                if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && childViewHolderInt.getItemId() == j) {
                    C1890b c1890b = this.mChildHelper;
                    if (!c1890b.f21375c.contains(childViewHolderInt.itemView)) {
                        return childViewHolderInt;
                    }
                    abstractC1905q = childViewHolderInt;
                }
            }
        }
        return abstractC1905q;
    }

    public AbstractC1905q findViewHolderForLayoutPosition(int i) {
        return findViewHolderForPosition(i, false);
    }

    @Deprecated
    public AbstractC1905q findViewHolderForPosition(int i) {
        return findViewHolderForPosition(i, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x0214, code lost:
    
        if (r1 < r14) goto L103;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ed A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean fling(int r22, int r23) {
        /*
            Method dump skipped, instructions count: 595
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.fling(int, int):boolean");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i) {
        View view2;
        boolean z;
        this.mLayout.getClass();
        boolean z2 = (this.mAdapter == null || this.mLayout == null || isComputingLayout() || this.mLayoutSuppressed) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z2 && (i == 2 || i == 1)) {
            if (this.mLayout.mo10317e()) {
                int i2 = i == 2 ? Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE : 33;
                z = focusFinder.findNextFocus(this, view, i2) == null;
                if (FORCE_ABS_FOCUS_SEARCH_DIRECTION) {
                    i = i2;
                }
            } else {
                z = false;
            }
            if (!z && this.mLayout.mo10315d()) {
                int i3 = (this.mLayout.m10410C() == 1) ^ (i == 2) ? 66 : 17;
                boolean z3 = focusFinder.findNextFocus(this, view, i3) == null;
                if (FORCE_ABS_FOCUS_SEARCH_DIRECTION) {
                    i = i3;
                }
                z = z3;
            }
            if (z) {
                consumePendingUpdateOperations();
                if (findContainingItemView(view) == null) {
                    return null;
                }
                startInterceptRequestLayout();
                this.mLayout.mo10258T(view, i, this.mRecycler, this.mState);
                stopInterceptRequestLayout(false);
            }
            view2 = focusFinder.findNextFocus(this, view, i);
        } else {
            View findNextFocus = focusFinder.findNextFocus(this, view, i);
            if (findNextFocus == null && z2) {
                consumePendingUpdateOperations();
                if (findContainingItemView(view) == null) {
                    return null;
                }
                startInterceptRequestLayout();
                view2 = this.mLayout.mo10258T(view, i, this.mRecycler, this.mState);
                stopInterceptRequestLayout(false);
            } else {
                view2 = findNextFocus;
            }
        }
        if (view2 == null || view2.hasFocusable()) {
            return isPreferredNextFocus(view, view2, i) ? view2 : super.focusSearch(view, i);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i);
        }
        requestChildOnScreen(view2, null);
        return view;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        AbstractC1900l abstractC1900l = this.mLayout;
        if (abstractC1900l != null) {
            return abstractC1900l.mo10284r();
        }
        throw new IllegalStateException(AbstractC8323vk.m35200k(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        AbstractC1900l abstractC1900l = this.mLayout;
        if (abstractC1900l != null) {
            return abstractC1900l.mo10286s(getContext(), attributeSet);
        }
        throw new IllegalStateException(AbstractC8323vk.m35200k(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public AbstractC1898j getAdapter() {
        return this.mAdapter;
    }

    public int getAdapterPositionInRecyclerView(AbstractC1905q abstractC1905q) {
        if (abstractC1905q.hasAnyOfTheFlags(IronSourceError.ERROR_PLACEMENT_CAPPED) || !abstractC1905q.isBound()) {
            return -1;
        }
        C1889a c1889a = this.mAdapterHelper;
        int i = abstractC1905q.mPosition;
        ArrayList arrayList = c1889a.f21368b;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C1074Q5 c1074q5 = (C1074Q5) arrayList.get(i2);
            int i3 = c1074q5.f12226a;
            if (i3 != 1) {
                if (i3 == 2) {
                    int i4 = c1074q5.f12227b;
                    if (i4 <= i) {
                        int i5 = c1074q5.f12229d;
                        if (i4 + i5 > i) {
                            return -1;
                        }
                        i -= i5;
                    } else {
                        continue;
                    }
                } else if (i3 == 8) {
                    int i6 = c1074q5.f12227b;
                    if (i6 == i) {
                        i = c1074q5.f12229d;
                    } else {
                        if (i6 < i) {
                            i--;
                        }
                        if (c1074q5.f12229d <= i) {
                            i++;
                        }
                    }
                }
            } else if (c1074q5.f12227b <= i) {
                i += c1074q5.f12229d;
            }
        }
        return i;
    }

    @Override // android.view.View
    public int getBaseline() {
        AbstractC1900l abstractC1900l = this.mLayout;
        if (abstractC1900l == null) {
            return super.getBaseline();
        }
        abstractC1900l.getClass();
        return -1;
    }

    public long getChangedHolderKey(AbstractC1905q abstractC1905q) {
        return this.mAdapter.hasStableIds() ? abstractC1905q.getItemId() : abstractC1905q.mPosition;
    }

    public int getChildAdapterPosition(View view) {
        AbstractC1905q childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            return childViewHolderInt.getAbsoluteAdapterPosition();
        }
        return -1;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        return super.getChildDrawingOrder(i, i2);
    }

    public long getChildItemId(View view) {
        AbstractC1905q childViewHolderInt;
        AbstractC1898j abstractC1898j = this.mAdapter;
        if (abstractC1898j == null || !abstractC1898j.hasStableIds() || (childViewHolderInt = getChildViewHolderInt(view)) == null) {
            return -1L;
        }
        return childViewHolderInt.getItemId();
    }

    public int getChildLayoutPosition(View view) {
        AbstractC1905q childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            return childViewHolderInt.getLayoutPosition();
        }
        return -1;
    }

    @Deprecated
    public int getChildPosition(View view) {
        return getChildAdapterPosition(view);
    }

    public AbstractC1905q getChildViewHolder(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return getChildViewHolderInt(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.mClipToPadding;
    }

    public C1907s getCompatAccessibilityDelegate() {
        return this.mAccessibilityDelegate;
    }

    public void getDecoratedBoundsWithMargins(View view, Rect rect) {
        getDecoratedBoundsWithMarginsInt(view, rect);
    }

    public AbstractC13525vE1 getEdgeEffectFactory() {
        return this.mEdgeEffectFactory;
    }

    public AbstractC1899k getItemAnimator() {
        return this.mItemAnimator;
    }

    public Rect getItemDecorInsetsForChild(View view) {
        AE1 ae1 = (AE1) view.getLayoutParams();
        boolean z = ae1.f124c;
        Rect rect = ae1.f123b;
        if (!z || (this.mState.f6980g && (ae1.f122a.isUpdated() || ae1.f122a.isInvalid()))) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        int size = this.mItemDecorations.size();
        for (int i = 0; i < size; i++) {
            this.mTempRect.set(0, 0, 0, 0);
            AbstractC14013yE1 abstractC14013yE1 = this.mItemDecorations.get(i);
            Rect rect2 = this.mTempRect;
            abstractC14013yE1.getClass();
            ((AE1) view.getLayoutParams()).f122a.getLayoutPosition();
            rect2.set(0, 0, 0, 0);
            int i2 = rect.left;
            Rect rect3 = this.mTempRect;
            rect.left = i2 + rect3.left;
            rect.top += rect3.top;
            rect.right += rect3.right;
            rect.bottom += rect3.bottom;
        }
        ae1.f124c = false;
        return rect;
    }

    public AbstractC14013yE1 getItemDecorationAt(int i) {
        int itemDecorationCount = getItemDecorationCount();
        if (i >= 0 && i < itemDecorationCount) {
            return this.mItemDecorations.get(i);
        }
        throw new IndexOutOfBoundsException(i + " is an invalid index for size " + itemDecorationCount);
    }

    public int getItemDecorationCount() {
        return this.mItemDecorations.size();
    }

    public AbstractC1900l getLayoutManager() {
        return this.mLayout;
    }

    public int getMaxFlingVelocity() {
        return this.mMaxFlingVelocity;
    }

    public int getMinFlingVelocity() {
        return this.mMinFlingVelocity;
    }

    public long getNanoTime() {
        if (ALLOW_THREAD_GAP_WORK) {
            return System.nanoTime();
        }
        return 0L;
    }

    public CE1 getOnFlingListener() {
        return this.mOnFlingListener;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.mPreserveFocusAfterLayout;
    }

    public FE1 getRecycledViewPool() {
        return this.mRecycler.m10437c();
    }

    public int getScrollState() {
        return this.mScrollState;
    }

    public boolean hasFixedSize() {
        return this.mHasFixedSize;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().m1789f(0);
    }

    public boolean hasPendingAdapterUpdates() {
        return !this.mFirstLayoutComplete || this.mDataSetHasChangedAfterLayout || this.mAdapterHelper.m10367g();
    }

    public void initAdapterManager() {
        this.mAdapterHelper = new C1889a(new C1897i(this));
    }

    public void initFastScroller(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
            throw new IllegalArgumentException(AbstractC8323vk.m35200k(this, new StringBuilder("Trying to set fast scroller without both required drawables.")));
        }
        Resources resources = getContext().getResources();
        new C1892d(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(2131165377), resources.getDimensionPixelSize(2131165379), resources.getDimensionPixelOffset(2131165378));
    }

    public void invalidateGlows() {
        this.mBottomGlow = null;
        this.mTopGlow = null;
        this.mRightGlow = null;
        this.mLeftGlow = null;
    }

    public void invalidateItemDecorations() {
        if (this.mItemDecorations.size() == 0) {
            return;
        }
        AbstractC1900l abstractC1900l = this.mLayout;
        if (abstractC1900l != null) {
            abstractC1900l.mo10313c("Cannot invalidate item decorations during a scroll or layout");
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public boolean isAccessibilityEnabled() {
        AccessibilityManager accessibilityManager = this.mAccessibilityManager;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    public boolean isAnimating() {
        AbstractC1899k abstractC1899k = this.mItemAnimator;
        return abstractC1899k != null && abstractC1899k.mo5611f();
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.mIsAttached;
    }

    public boolean isComputingLayout() {
        return this.mLayoutOrScrollCounter > 0;
    }

    @Deprecated
    public boolean isLayoutFrozen() {
        return isLayoutSuppressed();
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.mLayoutSuppressed;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f3146d;
    }

    public void jumpToPositionForSmoothScroller(int i) {
        if (this.mLayout == null) {
            return;
        }
        setScrollState(2);
        this.mLayout.mo10328q0(i);
        awakenScrollBars();
    }

    public void markItemDecorInsetsDirty() {
        int m10380h = this.mChildHelper.m10380h();
        for (int i = 0; i < m10380h; i++) {
            ((AE1) this.mChildHelper.m10379g(i).getLayoutParams()).f124c = true;
        }
        ArrayList arrayList = this.mRecycler.f21461c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            AE1 ae1 = (AE1) ((AbstractC1905q) arrayList.get(i2)).itemView.getLayoutParams();
            if (ae1 != null) {
                ae1.f124c = true;
            }
        }
    }

    public void markKnownViewsInvalid() {
        int m10380h = this.mChildHelper.m10380h();
        for (int i = 0; i < m10380h; i++) {
            AbstractC1905q childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m10379g(i));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.addFlags(6);
            }
        }
        markItemDecorInsetsDirty();
        C1901m c1901m = this.mRecycler;
        ArrayList arrayList = c1901m.f21461c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            AbstractC1905q abstractC1905q = (AbstractC1905q) arrayList.get(i2);
            if (abstractC1905q != null) {
                abstractC1905q.addFlags(6);
                abstractC1905q.addChangePayload(null);
            }
        }
        AbstractC1898j abstractC1898j = c1901m.f21466h.mAdapter;
        if (abstractC1898j == null || !abstractC1898j.hasStableIds()) {
            c1901m.m10441h();
        }
    }

    public void nestedScrollBy(int i, int i2) {
        nestedScrollByInternal(i, i2, null, 1);
    }

    public void offsetChildrenHorizontal(int i) {
        int m10377e = this.mChildHelper.m10377e();
        for (int i2 = 0; i2 < m10377e; i2++) {
            this.mChildHelper.m10376d(i2).offsetLeftAndRight(i);
        }
    }

    public void offsetChildrenVertical(int i) {
        int m10377e = this.mChildHelper.m10377e();
        for (int i2 = 0; i2 < m10377e; i2++) {
            this.mChildHelper.m10376d(i2).offsetTopAndBottom(i);
        }
    }

    public void offsetPositionRecordsForInsert(int i, int i2) {
        int m10380h = this.mChildHelper.m10380h();
        for (int i3 = 0; i3 < m10380h; i3++) {
            AbstractC1905q childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m10379g(i3));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && childViewHolderInt.mPosition >= i) {
                if (sVerboseLoggingEnabled) {
                    Log.d(TAG, "offsetPositionRecordsForInsert attached child " + i3 + " holder " + childViewHolderInt + " now at position " + (childViewHolderInt.mPosition + i2));
                }
                childViewHolderInt.offsetPosition(i2, false);
                this.mState.f6979f = true;
            }
        }
        ArrayList arrayList = this.mRecycler.f21461c;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            AbstractC1905q abstractC1905q = (AbstractC1905q) arrayList.get(i4);
            if (abstractC1905q != null && abstractC1905q.mPosition >= i) {
                if (sVerboseLoggingEnabled) {
                    Log.d(TAG, "offsetPositionRecordsForInsert cached " + i4 + " holder " + abstractC1905q + " now at position " + (abstractC1905q.mPosition + i2));
                }
                abstractC1905q.offsetPosition(i2, false);
            }
        }
        requestLayout();
    }

    public void offsetPositionRecordsForMove(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int m10380h = this.mChildHelper.m10380h();
        int i10 = -1;
        if (i < i2) {
            i4 = i;
            i3 = i2;
            i5 = -1;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i11 = 0; i11 < m10380h; i11++) {
            AbstractC1905q childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m10379g(i11));
            if (childViewHolderInt != null && (i9 = childViewHolderInt.mPosition) >= i4 && i9 <= i3) {
                if (sVerboseLoggingEnabled) {
                    Log.d(TAG, "offsetPositionRecordsForMove attached child " + i11 + " holder " + childViewHolderInt);
                }
                if (childViewHolderInt.mPosition == i) {
                    childViewHolderInt.offsetPosition(i2 - i, false);
                } else {
                    childViewHolderInt.offsetPosition(i5, false);
                }
                this.mState.f6979f = true;
            }
        }
        ArrayList arrayList = this.mRecycler.f21461c;
        if (i < i2) {
            i7 = i;
            i6 = i2;
        } else {
            i6 = i;
            i10 = 1;
            i7 = i2;
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            AbstractC1905q abstractC1905q = (AbstractC1905q) arrayList.get(i12);
            if (abstractC1905q != null && (i8 = abstractC1905q.mPosition) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    abstractC1905q.offsetPosition(i2 - i, false);
                } else {
                    abstractC1905q.offsetPosition(i10, false);
                }
                if (sVerboseLoggingEnabled) {
                    Log.d(TAG, "offsetPositionRecordsForMove cached child " + i12 + " holder " + abstractC1905q);
                }
            }
        }
        requestLayout();
    }

    public void offsetPositionRecordsForRemove(int i, int i2, boolean z) {
        int i3 = i + i2;
        int m10380h = this.mChildHelper.m10380h();
        for (int i4 = 0; i4 < m10380h; i4++) {
            AbstractC1905q childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m10379g(i4));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                int i5 = childViewHolderInt.mPosition;
                if (i5 >= i3) {
                    if (sVerboseLoggingEnabled) {
                        Log.d(TAG, "offsetPositionRecordsForRemove attached child " + i4 + " holder " + childViewHolderInt + " now at position " + (childViewHolderInt.mPosition - i2));
                    }
                    childViewHolderInt.offsetPosition(-i2, z);
                    this.mState.f6979f = true;
                } else if (i5 >= i) {
                    if (sVerboseLoggingEnabled) {
                        Log.d(TAG, "offsetPositionRecordsForRemove attached child " + i4 + " holder " + childViewHolderInt + " now REMOVED");
                    }
                    childViewHolderInt.flagRemovedAndOffsetPosition(i - 1, -i2, z);
                    this.mState.f6979f = true;
                }
            }
        }
        C1901m c1901m = this.mRecycler;
        ArrayList arrayList = c1901m.f21461c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            AbstractC1905q abstractC1905q = (AbstractC1905q) arrayList.get(size);
            if (abstractC1905q != null) {
                int i6 = abstractC1905q.mPosition;
                if (i6 >= i3) {
                    if (sVerboseLoggingEnabled) {
                        Log.d(TAG, "offsetPositionRecordsForRemove cached " + size + " holder " + abstractC1905q + " now at position " + (abstractC1905q.mPosition - i2));
                    }
                    abstractC1905q.offsetPosition(-i2, z);
                } else if (i6 >= i) {
                    abstractC1905q.addFlags(8);
                    c1901m.m10442i(size);
                }
            }
        }
        requestLayout();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0063, code lost:
    
        if (r1 >= 30.0f) goto L22;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            r0 = 0
            r5.mLayoutOrScrollCounter = r0
            r1 = 1
            r5.mIsAttached = r1
            boolean r2 = r5.mFirstLayoutComplete
            if (r2 == 0) goto L15
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L15
            r2 = r1
            goto L16
        L15:
            r2 = r0
        L16:
            r5.mFirstLayoutComplete = r2
            androidx.recyclerview.widget.m r2 = r5.mRecycler
            r2.m10439f()
            androidx.recyclerview.widget.l r2 = r5.mLayout
            if (r2 == 0) goto L26
            r2.f21450g = r1
            r2.mo10416R(r5)
        L26:
            r5.mPostedAnimatorRunner = r0
            boolean r0 = androidx.recyclerview.widget.RecyclerView.ALLOW_THREAD_GAP_WORK
            if (r0 == 0) goto L8e
            java.lang.ThreadLocal r0 = androidx.recyclerview.widget.RunnableC1894f.f21413e
            java.lang.Object r1 = r0.get()
            androidx.recyclerview.widget.f r1 = (androidx.recyclerview.widget.RunnableC1894f) r1
            r5.mGapWorker = r1
            if (r1 != 0) goto L74
            androidx.recyclerview.widget.f r1 = new androidx.recyclerview.widget.f
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f21415a = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f21418d = r2
            r5.mGapWorker = r1
            java.util.WeakHashMap r1 = p000.AbstractC13935xn2.f60606a
            android.view.Display r1 = r5.getDisplay()
            boolean r2 = r5.isInEditMode()
            if (r2 != 0) goto L66
            if (r1 == 0) goto L66
            float r1 = r1.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L66
            goto L68
        L66:
            r1 = 1114636288(0x42700000, float:60.0)
        L68:
            androidx.recyclerview.widget.f r2 = r5.mGapWorker
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.f21417c = r3
            r0.set(r2)
        L74:
            androidx.recyclerview.widget.f r0 = r5.mGapWorker
            java.util.ArrayList r0 = r0.f21415a
            boolean r1 = androidx.recyclerview.widget.RecyclerView.sDebugAssertionsEnabled
            if (r1 == 0) goto L8b
            boolean r1 = r0.contains(r5)
            if (r1 != 0) goto L83
            goto L8b
        L83:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "RecyclerView already present in worker list!"
            r0.<init>(r1)
            throw r0
        L8b:
            r0.add(r5)
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    public void onChildAttachedToWindow(View view) {
    }

    public void onChildDetachedFromWindow(View view) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        RunnableC1894f runnableC1894f;
        super.onDetachedFromWindow();
        AbstractC1899k abstractC1899k = this.mItemAnimator;
        if (abstractC1899k != null) {
            abstractC1899k.mo5610e();
        }
        stopScroll();
        int i = 0;
        this.mIsAttached = false;
        AbstractC1900l abstractC1900l = this.mLayout;
        if (abstractC1900l != null) {
            abstractC1900l.f21450g = false;
            abstractC1900l.mo10303S(this);
        }
        this.mPendingAccessibilityImportanceChange.clear();
        removeCallbacks(this.mItemAnimatorRunner);
        this.mViewInfoStore.getClass();
        while (Kn2.f8196d.mo3940b() != null) {
        }
        C1901m c1901m = this.mRecycler;
        ArrayList arrayList = c1901m.f21461c;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            FB1.m2145Q(((AbstractC1905q) arrayList.get(i2)).itemView);
        }
        c1901m.m10440g(c1901m.f21466h.mAdapter, false);
        while (i < getChildCount()) {
            int i3 = i + 1;
            View childAt = getChildAt(i);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            ArrayList arrayList2 = FB1.m2161k0(childAt).f57269a;
            for (int m7475H = Uv2.m7475H(arrayList2); -1 < m7475H; m7475H--) {
                ((C14259zn2) arrayList2.get(m7475H)).f62031a.disposeComposition();
            }
            i = i3;
        }
        if (!ALLOW_THREAD_GAP_WORK || (runnableC1894f = this.mGapWorker) == null) {
            return;
        }
        boolean remove = runnableC1894f.f21415a.remove(this);
        if (sDebugAssertionsEnabled && !remove) {
            throw new IllegalStateException("RecyclerView removal failed!");
        }
        this.mGapWorker = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.mItemDecorations.size();
        for (int i = 0; i < size; i++) {
            this.mItemDecorations.get(i).mo2301a(this);
        }
    }

    public void onEnterLayoutOrScroll() {
        this.mLayoutOrScrollCounter++;
    }

    public void onExitLayoutOrScroll() {
        onExitLayoutOrScroll(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0068  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onGenericMotionEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            androidx.recyclerview.widget.l r0 = r5.mLayout
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            boolean r0 = r5.mLayoutSuppressed
            if (r0 == 0) goto Lb
            return r1
        Lb:
            int r0 = r6.getAction()
            r2 = 8
            if (r0 != r2) goto L78
            int r0 = r6.getSource()
            r0 = r0 & 2
            r2 = 0
            if (r0 == 0) goto L3e
            androidx.recyclerview.widget.l r0 = r5.mLayout
            boolean r0 = r0.mo10317e()
            if (r0 == 0) goto L2c
            r0 = 9
            float r0 = r6.getAxisValue(r0)
            float r0 = -r0
            goto L2d
        L2c:
            r0 = r2
        L2d:
            androidx.recyclerview.widget.l r3 = r5.mLayout
            boolean r3 = r3.mo10315d()
            if (r3 == 0) goto L3c
            r3 = 10
            float r3 = r6.getAxisValue(r3)
            goto L64
        L3c:
            r3 = r2
            goto L64
        L3e:
            int r0 = r6.getSource()
            r3 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r3
            if (r0 == 0) goto L62
            r0 = 26
            float r0 = r6.getAxisValue(r0)
            androidx.recyclerview.widget.l r3 = r5.mLayout
            boolean r3 = r3.mo10317e()
            if (r3 == 0) goto L57
            float r0 = -r0
            goto L3c
        L57:
            androidx.recyclerview.widget.l r3 = r5.mLayout
            boolean r3 = r3.mo10315d()
            if (r3 == 0) goto L62
            r3 = r0
            r0 = r2
            goto L64
        L62:
            r0 = r2
            r3 = r0
        L64:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L6c
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 == 0) goto L78
        L6c:
            float r2 = r5.mScaledHorizontalScrollFactor
            float r3 = r3 * r2
            int r2 = (int) r3
            float r3 = r5.mScaledVerticalScrollFactor
            float r0 = r0 * r3
            int r0 = (int) r0
            r3 = 1
            r5.nestedScrollByInternal(r2, r0, r6, r3)
        L78:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.mLayoutSuppressed) {
            return false;
        }
        this.mInterceptingOnItemTouchListener = null;
        if (findInterceptingOnItemTouchListener(motionEvent)) {
            cancelScroll();
            return true;
        }
        AbstractC1900l abstractC1900l = this.mLayout;
        if (abstractC1900l == null) {
            return false;
        }
        boolean mo10315d = abstractC1900l.mo10315d();
        boolean mo10317e = this.mLayout.mo10317e();
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.mIgnoreMotionEventTillDown) {
                this.mIgnoreMotionEventTillDown = false;
            }
            this.mScrollPointerId = motionEvent.getPointerId(0);
            int x = (int) (motionEvent.getX() + 0.5f);
            this.mLastTouchX = x;
            this.mInitialTouchX = x;
            int y = (int) (motionEvent.getY() + 0.5f);
            this.mLastTouchY = y;
            this.mInitialTouchY = y;
            if (stopGlowAnimations(motionEvent) || this.mScrollState == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                stopNestedScroll(1);
            }
            int[] iArr = this.mNestedOffsets;
            iArr[1] = 0;
            iArr[0] = 0;
            int i = mo10315d;
            if (mo10317e) {
                i = (mo10315d ? 1 : 0) | 2;
            }
            startNestedScroll(i, 0);
        } else if (actionMasked == 1) {
            this.mVelocityTracker.clear();
            stopNestedScroll(0);
        } else if (actionMasked == 2) {
            int findPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
            if (findPointerIndex < 0) {
                AbstractC6925S.m30751h(TAG, "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x2 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
            int y2 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
            if (this.mScrollState != 1) {
                int i2 = x2 - this.mInitialTouchX;
                int i3 = y2 - this.mInitialTouchY;
                if (mo10315d == 0 || Math.abs(i2) <= this.mTouchSlop) {
                    z = false;
                } else {
                    this.mLastTouchX = x2;
                    z = true;
                }
                if (mo10317e && Math.abs(i3) > this.mTouchSlop) {
                    this.mLastTouchY = y2;
                    z = true;
                }
                if (z) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            cancelScroll();
        } else if (actionMasked == 5) {
            this.mScrollPointerId = motionEvent.getPointerId(actionIndex);
            int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.mLastTouchX = x3;
            this.mInitialTouchX = x3;
            int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.mLastTouchY = y3;
            this.mInitialTouchY = y3;
        } else if (actionMasked == 6) {
            onPointerUp(motionEvent);
        }
        return this.mScrollState == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = Lc2.f8789a;
        Trace.beginSection(TRACE_ON_LAYOUT_TAG);
        dispatchLayout();
        Trace.endSection();
        this.mFirstLayoutComplete = true;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        AbstractC1900l abstractC1900l = this.mLayout;
        if (abstractC1900l == null) {
            defaultOnMeasure(i, i2);
            return;
        }
        boolean z = false;
        if (abstractC1900l.mo10296L()) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.mLayout.f21445b.defaultOnMeasure(i, i2);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z = true;
            }
            this.mLastAutoMeasureSkippedDueToExact = z;
            if (z || this.mAdapter == null) {
                return;
            }
            if (this.mState.f6977d == 1) {
                dispatchLayoutStep1();
            }
            this.mLayout.m10426t0(i, i2);
            this.mState.f6982i = true;
            dispatchLayoutStep2();
            this.mLayout.m10429v0(i, i2);
            if (this.mLayout.mo10329y0()) {
                this.mLayout.m10426t0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.mState.f6982i = true;
                dispatchLayoutStep2();
                this.mLayout.m10429v0(i, i2);
            }
            this.mLastAutoMeasureNonExactMeasuredWidth = getMeasuredWidth();
            this.mLastAutoMeasureNonExactMeasuredHeight = getMeasuredHeight();
            return;
        }
        if (this.mHasFixedSize) {
            this.mLayout.f21445b.defaultOnMeasure(i, i2);
            return;
        }
        if (this.mAdapterUpdateDuringMeasure) {
            startInterceptRequestLayout();
            onEnterLayoutOrScroll();
            processAdapterUpdatesAndSetAnimationFlags();
            onExitLayoutOrScroll();
            JE1 je1 = this.mState;
            if (je1.f6984k) {
                je1.f6980g = true;
            } else {
                this.mAdapterHelper.m10363c();
                this.mState.f6980g = false;
            }
            this.mAdapterUpdateDuringMeasure = false;
            stopInterceptRequestLayout(false);
        } else if (this.mState.f6984k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        AbstractC1898j abstractC1898j = this.mAdapter;
        if (abstractC1898j != null) {
            this.mState.f6978e = abstractC1898j.getItemCount();
        } else {
            this.mState.f6978e = 0;
        }
        startInterceptRequestLayout();
        this.mLayout.f21445b.defaultOnMeasure(i, i2);
        stopInterceptRequestLayout(false);
        this.mState.f6980g = false;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (isComputingLayout()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof HE1)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        HE1 he1 = (HE1) parcelable;
        this.mPendingSavedState = he1;
        super.onRestoreInstanceState(he1.f58132a);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        HE1 he1 = new HE1(super.onSaveInstanceState());
        HE1 he12 = this.mPendingSavedState;
        if (he12 != null) {
            he1.f5586c = he12.f5586c;
            return he1;
        }
        AbstractC1900l abstractC1900l = this.mLayout;
        if (abstractC1900l != null) {
            he1.f5586c = abstractC1900l.mo10320g0();
            return he1;
        }
        he1.f5586c = null;
        return he1;
    }

    public void onScrollStateChanged(int i) {
    }

    public void onScrolled(int i, int i2) {
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        invalidateGlows();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f5  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void postAnimationRunner() {
        if (this.mPostedAnimatorRunner || !this.mIsAttached) {
            return;
        }
        Runnable runnable = this.mItemAnimatorRunner;
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        postOnAnimation(runnable);
        this.mPostedAnimatorRunner = true;
    }

    public void processDataSetCompletelyChanged(boolean z) {
        this.mDispatchItemsChangedEvent = z | this.mDispatchItemsChangedEvent;
        this.mDataSetHasChangedAfterLayout = true;
        markKnownViewsInvalid();
    }

    public void recordAnimationInfoIfBouncedHiddenView(AbstractC1905q abstractC1905q, C13851xE1 c13851xE1) {
        abstractC1905q.setFlags(0, 8192);
        if (this.mState.f6981h && abstractC1905q.isUpdated() && !abstractC1905q.isRemoved() && !abstractC1905q.shouldIgnore()) {
            this.mViewInfoStore.f9636b.m6723e(getChangedHolderKey(abstractC1905q), abstractC1905q);
        }
        C10456cU1 c10456cU1 = this.mViewInfoStore.f9635a;
        Kn2 kn2 = (Kn2) c10456cU1.get(abstractC1905q);
        if (kn2 == null) {
            kn2 = Kn2.m4189a();
            c10456cU1.put(abstractC1905q, kn2);
        }
        kn2.f8198b = c13851xE1;
        kn2.f8197a |= 4;
    }

    public void removeAndRecycleViews() {
        AbstractC1899k abstractC1899k = this.mItemAnimator;
        if (abstractC1899k != null) {
            abstractC1899k.mo5610e();
        }
        AbstractC1900l abstractC1900l = this.mLayout;
        if (abstractC1900l != null) {
            abstractC1900l.m10419j0(this.mRecycler);
            this.mLayout.m10420k0(this.mRecycler);
        }
        C1901m c1901m = this.mRecycler;
        c1901m.f21459a.clear();
        c1901m.m10441h();
    }

    public boolean removeAnimatingView(View view) {
        startInterceptRequestLayout();
        C1890b c1890b = this.mChildHelper;
        C8069rw c8069rw = c1890b.f21374b;
        K71 k71 = c1890b.f21373a;
        int i = c1890b.f21376d;
        boolean z = false;
        z = false;
        if (i == 1) {
            if (c1890b.f21377e != view) {
                throw new IllegalStateException("Cannot call removeViewIfHidden within removeView(At) for a different view");
            }
        } else {
            if (i == 2) {
                throw new IllegalStateException("Cannot call removeViewIfHidden within removeViewIfHidden");
            }
            try {
                c1890b.f21376d = 2;
                int indexOfChild = ((RecyclerView) k71.f7670b).indexOfChild(view);
                if (indexOfChild == -1) {
                    c1890b.m10382j(view);
                } else if (c8069rw.m33998e(indexOfChild)) {
                    c8069rw.m34002i(indexOfChild);
                    c1890b.m10382j(view);
                    k71.m3997y(indexOfChild);
                }
                c1890b.f21376d = 0;
                z = true;
            } finally {
                c1890b.f21376d = 0;
            }
        }
        if (z) {
            AbstractC1905q childViewHolderInt = getChildViewHolderInt(view);
            this.mRecycler.m10447n(childViewHolderInt);
            this.mRecycler.m10444k(childViewHolderInt);
            if (sVerboseLoggingEnabled) {
                Log.d(TAG, "after removing animated view: " + view + ", " + this);
            }
        }
        stopInterceptRequestLayout(!z);
        return z;
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z) {
        AbstractC1905q childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            if (childViewHolderInt.isTmpDetached()) {
                childViewHolderInt.clearTmpDetachFlag();
            } else if (!childViewHolderInt.shouldIgnore()) {
                StringBuilder sb = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb.append(childViewHolderInt);
                throw new IllegalArgumentException(AbstractC8323vk.m35200k(this, sb));
            }
        } else if (sDebugAssertionsEnabled) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            throw new IllegalArgumentException(AbstractC8323vk.m35200k(this, sb2));
        }
        view.clearAnimation();
        dispatchChildDetached(view);
        super.removeDetachedView(view, z);
    }

    public void removeItemDecoration(AbstractC14013yE1 abstractC14013yE1) {
        AbstractC1900l abstractC1900l = this.mLayout;
        if (abstractC1900l != null) {
            abstractC1900l.mo10313c("Cannot remove item decoration during a scroll  or layout");
        }
        this.mItemDecorations.remove(abstractC14013yE1);
        if (this.mItemDecorations.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public void removeItemDecorationAt(int i) {
        int itemDecorationCount = getItemDecorationCount();
        if (i >= 0 && i < itemDecorationCount) {
            removeItemDecoration(getItemDecorationAt(i));
            return;
        }
        throw new IndexOutOfBoundsException(i + " is an invalid index for size " + itemDecorationCount);
    }

    public void removeOnChildAttachStateChangeListener(BE1 be1) {
        List<BE1> list = this.mOnChildAttachStateListeners;
        if (list == null) {
            return;
        }
        list.remove(be1);
    }

    public void removeOnItemTouchListener(DE1 de1) {
        this.mOnItemTouchListeners.remove(de1);
        if (this.mInterceptingOnItemTouchListener == de1) {
            this.mInterceptingOnItemTouchListener = null;
        }
    }

    public void removeOnScrollListener(OnScrollListener onScrollListener) {
        List<OnScrollListener> list = this.mScrollListeners;
        if (list != null) {
            list.remove(onScrollListener);
        }
    }

    public void removeRecyclerListener(GE1 ge1) {
        this.mRecyclerListeners.remove(ge1);
    }

    public void repositionShadowingViews() {
        AbstractC1905q abstractC1905q;
        int m10377e = this.mChildHelper.m10377e();
        for (int i = 0; i < m10377e; i++) {
            View m10376d = this.mChildHelper.m10376d(i);
            AbstractC1905q childViewHolder = getChildViewHolder(m10376d);
            if (childViewHolder != null && (abstractC1905q = childViewHolder.mShadowingHolder) != null) {
                View view = abstractC1905q.itemView;
                int left = m10376d.getLeft();
                int top = m10376d.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        C1895g c1895g = this.mLayout.f21448e;
        if ((c1895g == null || !c1895g.f21423e) && !isComputingLayout() && view2 != null) {
            requestChildOnScreen(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.mLayout.mo320n0(this, view, rect, z, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        int size = this.mOnItemTouchListeners.size();
        for (int i = 0; i < size; i++) {
            this.mOnItemTouchListeners.get(i).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.mInterceptRequestLayoutDepth != 0 || this.mLayoutSuppressed) {
            this.mLayoutWasDefered = true;
        } else {
            super.requestLayout();
        }
    }

    public void saveOldPositions() {
        int m10380h = this.mChildHelper.m10380h();
        for (int i = 0; i < m10380h; i++) {
            AbstractC1905q childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m10379g(i));
            if (sDebugAssertionsEnabled && childViewHolderInt.mPosition == -1 && !childViewHolderInt.isRemoved()) {
                throw new IllegalStateException(AbstractC8323vk.m35200k(this, new StringBuilder("view holder cannot have position -1 unless it is removed")));
            }
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.saveOldPosition();
            }
        }
    }

    @Override // android.view.View
    public void scrollBy(int i, int i2) {
        AbstractC1900l abstractC1900l = this.mLayout;
        if (abstractC1900l == null) {
            AbstractC6925S.m30751h(TAG, "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.mLayoutSuppressed) {
            return;
        }
        boolean mo10315d = abstractC1900l.mo10315d();
        boolean mo10317e = this.mLayout.mo10317e();
        if (mo10315d || mo10317e) {
            if (!mo10315d) {
                i = 0;
            }
            if (!mo10317e) {
                i2 = 0;
            }
            scrollByInternal(i, i2, null, 0);
        }
    }

    public boolean scrollByInternal(int i, int i2, MotionEvent motionEvent, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        consumePendingUpdateOperations();
        if (this.mAdapter != null) {
            int[] iArr = this.mReusableIntPair;
            iArr[0] = 0;
            iArr[1] = 0;
            scrollStep(i, i2, iArr);
            int[] iArr2 = this.mReusableIntPair;
            int i8 = iArr2[0];
            int i9 = iArr2[1];
            i6 = i - i8;
            i7 = i2 - i9;
            i5 = i9;
            i4 = i8;
        } else {
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
        }
        if (!this.mItemDecorations.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.mReusableIntPair;
        iArr3[0] = 0;
        iArr3[1] = 0;
        dispatchNestedScroll(i4, i5, i6, i7, this.mScrollOffset, i3, iArr3);
        int[] iArr4 = this.mReusableIntPair;
        int i10 = iArr4[0];
        int i11 = i6 - i10;
        int i12 = iArr4[1];
        int i13 = i7 - i12;
        boolean z = (i10 == 0 && i12 == 0) ? false : true;
        int i14 = this.mLastTouchX;
        int[] iArr5 = this.mScrollOffset;
        int i15 = iArr5[0];
        this.mLastTouchX = i14 - i15;
        int i16 = this.mLastTouchY;
        int i17 = iArr5[1];
        this.mLastTouchY = i16 - i17;
        int[] iArr6 = this.mNestedOffsets;
        iArr6[0] = iArr6[0] + i15;
        iArr6[1] = iArr6[1] + i17;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && (motionEvent.getSource() & 8194) != 8194) {
                pullGlows(motionEvent.getX(), i11, motionEvent.getY(), i13);
            }
            considerReleasingGlowsOnScroll(i, i2);
        }
        if (i4 != 0 || i5 != 0) {
            dispatchOnScrolled(i4, i5);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z && i4 == 0 && i5 == 0) ? false : true;
    }

    public void scrollStep(int i, int i2, int[] iArr) {
        int i3;
        int i4;
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        int i5 = Lc2.f8789a;
        Trace.beginSection(TRACE_SCROLL_TAG);
        fillRemainingScrollValues(this.mState);
        if (i != 0) {
            i3 = this.mLayout.mo10281p0(i, this.mState, this.mRecycler);
        } else {
            i3 = 0;
        }
        if (i2 != 0) {
            i4 = this.mLayout.mo10285r0(i2, this.mState, this.mRecycler);
        } else {
            i4 = 0;
        }
        Trace.endSection();
        repositionShadowingViews();
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        if (iArr != null) {
            iArr[0] = i3;
            iArr[1] = i4;
        }
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        AbstractC6925S.m30769z(TAG, "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    public void scrollToPosition(int i) {
        if (this.mLayoutSuppressed) {
            return;
        }
        stopScroll();
        AbstractC1900l abstractC1900l = this.mLayout;
        if (abstractC1900l == null) {
            AbstractC6925S.m30751h(TAG, "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            abstractC1900l.mo10328q0(i);
            awakenScrollBars();
        }
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (shouldDeferAccessibilityEvent(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(C1907s c1907s) {
        this.mAccessibilityDelegate = c1907s;
        AbstractC13935xn2.m35857q(this, c1907s);
    }

    public void setAdapter(AbstractC1898j abstractC1898j) {
        setLayoutFrozen(false);
        setAdapterInternal(abstractC1898j, false, true);
        processDataSetCompletelyChanged(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(InterfaceC13362uE1 interfaceC13362uE1) {
        if (interfaceC13362uE1 == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    public boolean setChildImportantForAccessibilityInternal(AbstractC1905q abstractC1905q, int i) {
        if (isComputingLayout()) {
            abstractC1905q.mPendingAccessibilityState = i;
            this.mPendingAccessibilityImportanceChange.add(abstractC1905q);
            return false;
        }
        View view = abstractC1905q.itemView;
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        view.setImportantForAccessibility(i);
        return true;
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.mClipToPadding) {
            invalidateGlows();
        }
        this.mClipToPadding = z;
        super.setClipToPadding(z);
        if (this.mFirstLayoutComplete) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(AbstractC13525vE1 abstractC13525vE1) {
        abstractC13525vE1.getClass();
        this.mEdgeEffectFactory = abstractC13525vE1;
        invalidateGlows();
    }

    public void setHasFixedSize(boolean z) {
        this.mHasFixedSize = z;
    }

    public void setItemAnimator(AbstractC1899k abstractC1899k) {
        AbstractC1899k abstractC1899k2 = this.mItemAnimator;
        if (abstractC1899k2 != null) {
            abstractC1899k2.mo5610e();
            this.mItemAnimator.f21438a = null;
        }
        this.mItemAnimator = abstractC1899k;
        if (abstractC1899k != null) {
            abstractC1899k.f21438a = this.mItemAnimatorListener;
        }
    }

    public void setItemViewCacheSize(int i) {
        C1901m c1901m = this.mRecycler;
        c1901m.f21463e = i;
        c1901m.m10448o();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(AbstractC1900l abstractC1900l) {
        if (abstractC1900l == this.mLayout) {
            return;
        }
        stopScroll();
        if (this.mLayout != null) {
            AbstractC1899k abstractC1899k = this.mItemAnimator;
            if (abstractC1899k != null) {
                abstractC1899k.mo5610e();
            }
            this.mLayout.m10419j0(this.mRecycler);
            this.mLayout.m10420k0(this.mRecycler);
            C1901m c1901m = this.mRecycler;
            c1901m.f21459a.clear();
            c1901m.m10441h();
            if (this.mIsAttached) {
                AbstractC1900l abstractC1900l2 = this.mLayout;
                abstractC1900l2.f21450g = false;
                abstractC1900l2.mo10303S(this);
            }
            this.mLayout.m10430w0(null);
            this.mLayout = null;
        } else {
            C1901m c1901m2 = this.mRecycler;
            c1901m2.f21459a.clear();
            c1901m2.m10441h();
        }
        C1890b c1890b = this.mChildHelper;
        RecyclerView recyclerView = (RecyclerView) c1890b.f21373a.f7670b;
        c1890b.f21374b.m34003j();
        ArrayList arrayList = c1890b.f21375c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            AbstractC1905q childViewHolderInt = getChildViewHolderInt((View) arrayList.get(size));
            if (childViewHolderInt != null) {
                childViewHolderInt.onLeftHiddenState(recyclerView);
            }
            arrayList.remove(size);
        }
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            recyclerView.dispatchChildDetached(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.mLayout = abstractC1900l;
        if (abstractC1900l != null) {
            if (abstractC1900l.f21445b != null) {
                StringBuilder sb = new StringBuilder("LayoutManager ");
                sb.append(abstractC1900l);
                sb.append(" is already attached to a RecyclerView:");
                throw new IllegalArgumentException(AbstractC8323vk.m35200k(abstractC1900l.f21445b, sb));
            }
            abstractC1900l.m10430w0(this);
            if (this.mIsAttached) {
                AbstractC1900l abstractC1900l3 = this.mLayout;
                abstractC1900l3.f21450g = true;
                abstractC1900l3.mo10416R(this);
            }
        }
        this.mRecycler.m10448o();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        E71 scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.f3146d) {
            ViewGroup viewGroup = scrollingChildHelper.f3145c;
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            AbstractC12631pn2.m33426o(viewGroup);
        }
        scrollingChildHelper.f3146d = z;
    }

    public void setOnFlingListener(CE1 ce1) {
        this.mOnFlingListener = ce1;
    }

    @Deprecated
    public void setOnScrollListener(OnScrollListener onScrollListener) {
        this.mScrollListener = onScrollListener;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.mPreserveFocusAfterLayout = z;
    }

    public void setRecycledViewPool(FE1 fe1) {
        C1901m c1901m = this.mRecycler;
        RecyclerView recyclerView = c1901m.f21466h;
        c1901m.m10440g(recyclerView.mAdapter, false);
        if (c1901m.f21465g != null) {
            r2.f4119b--;
        }
        c1901m.f21465g = fe1;
        if (fe1 != null && recyclerView.getAdapter() != null) {
            c1901m.f21465g.f4119b++;
        }
        c1901m.m10439f();
    }

    @Deprecated
    public void setRecyclerListener(GE1 ge1) {
    }

    public void setScrollState(int i) {
        if (i == this.mScrollState) {
            return;
        }
        if (sVerboseLoggingEnabled) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "setting scroll state to ", " from ");
            m4814u.append(this.mScrollState);
            Log.d(TAG, m4814u.toString(), new Exception());
        }
        this.mScrollState = i;
        if (i != 2) {
            stopScrollersInternal();
        }
        dispatchOnScrollStateChanged(i);
    }

    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 0) {
            if (i == 1) {
                this.mTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            AbstractC6925S.m30769z(TAG, "setScrollingTouchSlop(): bad argument constant " + i + "; using default value");
        }
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(LE1 le1) {
        this.mRecycler.getClass();
    }

    public boolean shouldDeferAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (!isComputingLayout()) {
            return false;
        }
        int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
        this.mEatenAccessibilityChangeFlags |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        return true;
    }

    public void smoothScrollBy(int i, int i2) {
        smoothScrollBy(i, i2, null);
    }

    public void smoothScrollToPosition(int i) {
        if (this.mLayoutSuppressed) {
            return;
        }
        AbstractC1900l abstractC1900l = this.mLayout;
        if (abstractC1900l == null) {
            AbstractC6925S.m30751h(TAG, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            abstractC1900l.mo1900A0(this, i);
        }
    }

    public void startInterceptRequestLayout() {
        int i = this.mInterceptRequestLayoutDepth + 1;
        this.mInterceptRequestLayoutDepth = i;
        if (i != 1 || this.mLayoutSuppressed) {
            return;
        }
        this.mLayoutWasDefered = false;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return getScrollingChildHelper().m1790g(i, 0);
    }

    public void stopInterceptRequestLayout(boolean z) {
        if (this.mInterceptRequestLayoutDepth < 1) {
            if (sDebugAssertionsEnabled) {
                throw new IllegalStateException(AbstractC8323vk.m35200k(this, new StringBuilder("stopInterceptRequestLayout was called more times than startInterceptRequestLayout.")));
            }
            this.mInterceptRequestLayoutDepth = 1;
        }
        if (!z && !this.mLayoutSuppressed) {
            this.mLayoutWasDefered = false;
        }
        if (this.mInterceptRequestLayoutDepth == 1) {
            if (z && this.mLayoutWasDefered && !this.mLayoutSuppressed && this.mLayout != null && this.mAdapter != null) {
                dispatchLayout();
            }
            if (!this.mLayoutSuppressed) {
                this.mLayoutWasDefered = false;
            }
        }
        this.mInterceptRequestLayoutDepth--;
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().m1791h(0);
    }

    public void stopScroll() {
        setScrollState(0);
        stopScrollersInternal();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        if (z != this.mLayoutSuppressed) {
            assertNotInLayoutOrScroll("Do not suppressLayout in layout or scroll");
            if (z) {
                long uptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
                this.mLayoutSuppressed = true;
                this.mIgnoreMotionEventTillDown = true;
                stopScroll();
                return;
            }
            this.mLayoutSuppressed = false;
            if (this.mLayoutWasDefered && this.mLayout != null && this.mAdapter != null) {
                requestLayout();
            }
            this.mLayoutWasDefered = false;
        }
    }

    public void swapAdapter(AbstractC1898j abstractC1898j, boolean z) {
        setLayoutFrozen(false);
        setAdapterInternal(abstractC1898j, true, z);
        processDataSetCompletelyChanged(true);
        requestLayout();
    }

    public void viewRangeUpdate(int i, int i2, Object obj) {
        int i3;
        int i4;
        int m10380h = this.mChildHelper.m10380h();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < m10380h; i6++) {
            View m10379g = this.mChildHelper.m10379g(i6);
            AbstractC1905q childViewHolderInt = getChildViewHolderInt(m10379g);
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && (i4 = childViewHolderInt.mPosition) >= i && i4 < i5) {
                childViewHolderInt.addFlags(2);
                childViewHolderInt.addChangePayload(obj);
                ((AE1) m10379g.getLayoutParams()).f124c = true;
            }
        }
        C1901m c1901m = this.mRecycler;
        ArrayList arrayList = c1901m.f21461c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            AbstractC1905q abstractC1905q = (AbstractC1905q) arrayList.get(size);
            if (abstractC1905q != null && (i3 = abstractC1905q.mPosition) >= i && i3 < i5) {
                abstractC1905q.addFlags(2);
                c1901m.m10442i(size);
            }
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 2130969747);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0038 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.recyclerview.widget.AbstractC1905q findViewHolderForPosition(int r6, boolean r7) {
        /*
            r5 = this;
            androidx.recyclerview.widget.b r0 = r5.mChildHelper
            int r0 = r0.m10380h()
            r1 = 0
            r2 = 0
        L8:
            if (r2 >= r0) goto L3c
            androidx.recyclerview.widget.b r3 = r5.mChildHelper
            android.view.View r3 = r3.m10379g(r2)
            androidx.recyclerview.widget.q r3 = getChildViewHolderInt(r3)
            if (r3 == 0) goto L39
            boolean r4 = r3.isRemoved()
            if (r4 != 0) goto L39
            if (r7 == 0) goto L23
            int r4 = r3.mPosition
            if (r4 == r6) goto L2a
            goto L39
        L23:
            int r4 = r3.getLayoutPosition()
            if (r4 == r6) goto L2a
            goto L39
        L2a:
            androidx.recyclerview.widget.b r1 = r5.mChildHelper
            android.view.View r4 = r3.itemView
            java.util.ArrayList r1 = r1.f21375c
            boolean r1 = r1.contains(r4)
            if (r1 == 0) goto L38
            r1 = r3
            goto L39
        L38:
            return r3
        L39:
            int r2 = r2 + 1
            goto L8
        L3c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.findViewHolderForPosition(int, boolean):androidx.recyclerview.widget.q");
    }

    public void onExitLayoutOrScroll(boolean z) {
        int i = this.mLayoutOrScrollCounter - 1;
        this.mLayoutOrScrollCounter = i;
        if (i < 1) {
            if (sDebugAssertionsEnabled && i < 0) {
                throw new IllegalStateException(AbstractC8323vk.m35200k(this, new StringBuilder("layout or scroll counter cannot go below zero.Some calls are not matching")));
            }
            this.mLayoutOrScrollCounter = 0;
            if (z) {
                dispatchContentChangedIfNecessary();
                dispatchPendingImportantForAccessibilityChanges();
            }
        }
    }

    public void smoothScrollBy(int i, int i2, Interpolator interpolator) {
        smoothScrollBy(i, i2, interpolator, Integer.MIN_VALUE);
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mObserver = new C1902n(this);
        this.mRecycler = new C1901m(this);
        this.mViewInfoStore = new Mn2();
        this.mUpdateChildViewsRunnable = new RunnableC1896h(this, 0);
        this.mTempRect = new Rect();
        this.mTempRect2 = new Rect();
        this.mTempRectF = new RectF();
        this.mRecyclerListeners = new ArrayList();
        this.mItemDecorations = new ArrayList<>();
        this.mOnItemTouchListeners = new ArrayList<>();
        this.mInterceptRequestLayoutDepth = 0;
        this.mDataSetHasChangedAfterLayout = false;
        this.mDispatchItemsChangedEvent = false;
        this.mLayoutOrScrollCounter = 0;
        this.mDispatchScrollCounter = 0;
        this.mEdgeEffectFactory = sDefaultEdgeEffectFactory;
        C1026PO c1026po = new C1026PO();
        c1026po.f21438a = null;
        c1026po.f21439b = new ArrayList();
        c1026po.f21440c = 120L;
        c1026po.f21441d = 120L;
        c1026po.f21442e = 250L;
        c1026po.f21443f = 250L;
        int i2 = 1;
        c1026po.f11537g = true;
        c1026po.f11538h = new ArrayList();
        c1026po.f11539i = new ArrayList();
        c1026po.f11540j = new ArrayList();
        c1026po.f11541k = new ArrayList();
        c1026po.f11542l = new ArrayList();
        c1026po.f11543m = new ArrayList();
        c1026po.f11544n = new ArrayList();
        c1026po.f11545o = new ArrayList();
        c1026po.f11546p = new ArrayList();
        c1026po.f11547q = new ArrayList();
        c1026po.f11548r = new ArrayList();
        this.mItemAnimator = c1026po;
        this.mScrollState = 0;
        this.mScrollPointerId = -1;
        this.mScaledHorizontalScrollFactor = Float.MIN_VALUE;
        this.mScaledVerticalScrollFactor = Float.MIN_VALUE;
        this.mPreserveFocusAfterLayout = true;
        this.mViewFlinger = new RunnableC1904p(this);
        this.mPrefetchRegistry = ALLOW_THREAD_GAP_WORK ? new C1893e() : null;
        JE1 je1 = new JE1();
        je1.f6974a = -1;
        je1.f6975b = 0;
        je1.f6976c = 0;
        je1.f6977d = 1;
        je1.f6978e = 0;
        je1.f6979f = false;
        je1.f6980g = false;
        je1.f6981h = false;
        je1.f6982i = false;
        je1.f6983j = false;
        je1.f6984k = false;
        this.mState = je1;
        this.mItemsAddedOrRemoved = false;
        this.mItemsChanged = false;
        this.mItemAnimatorListener = new Q71(this);
        this.mPostedAnimatorRunner = false;
        this.mMinMaxLayoutPositions = new int[2];
        this.mScrollOffset = new int[2];
        this.mNestedOffsets = new int[2];
        this.mReusableIntPair = new int[2];
        this.mPendingAccessibilityImportanceChange = new ArrayList();
        this.mItemAnimatorRunner = new RunnableC1896h(this, i2);
        this.mLastAutoMeasureNonExactMeasuredWidth = 0;
        this.mLastAutoMeasureNonExactMeasuredHeight = 0;
        this.mViewInfoProcessCallback = new T41(this, 25);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mScaledHorizontalScrollFactor = viewConfiguration.getScaledHorizontalScrollFactor();
        this.mScaledVerticalScrollFactor = viewConfiguration.getScaledVerticalScrollFactor();
        this.mMinFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaxFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mPhysicalCoef = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.mItemAnimator.f21438a = this.mItemAnimatorListener;
        initAdapterManager();
        initChildrenHelper();
        initAutofill();
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.mAccessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new C1907s(this));
        int[] iArr = AbstractC10208aw1.f21582a;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        AbstractC13935xn2.m35856p(this, context, iArr, attributeSet, obtainStyledAttributes, i, 0);
        String string = obtainStyledAttributes.getString(8);
        if (obtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.mClipToPadding = obtainStyledAttributes.getBoolean(1, true);
        boolean z = obtainStyledAttributes.getBoolean(3, false);
        this.mEnableFastScroller = z;
        if (z) {
            initFastScroller((StateListDrawable) obtainStyledAttributes.getDrawable(6), obtainStyledAttributes.getDrawable(7), (StateListDrawable) obtainStyledAttributes.getDrawable(4), obtainStyledAttributes.getDrawable(5));
        }
        obtainStyledAttributes.recycle();
        createLayoutManager(context, string, attributeSet, i, 0);
        int[] iArr2 = NESTED_SCROLLING_ATTRS;
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
        AbstractC13935xn2.m35856p(this, context, iArr2, attributeSet, obtainStyledAttributes2, i, 0);
        boolean z2 = obtainStyledAttributes2.getBoolean(0, true);
        obtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z2);
        setTag(2131362279, Boolean.TRUE);
    }

    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return getScrollingChildHelper().m1786c(i, i2, iArr, iArr2, i3);
    }

    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return getScrollingChildHelper().m1787d(i, i2, i3, i4, iArr, i5, null);
    }

    public boolean hasNestedScrollingParent(int i) {
        return getScrollingChildHelper().m1789f(i);
    }

    public void smoothScrollBy(int i, int i2, Interpolator interpolator, int i3) {
        smoothScrollBy(i, i2, interpolator, i3, false);
    }

    public boolean startNestedScroll(int i, int i2) {
        return getScrollingChildHelper().m1790g(i, i2);
    }

    public void stopNestedScroll(int i) {
        getScrollingChildHelper().m1791h(i);
    }

    public void smoothScrollBy(int i, int i2, Interpolator interpolator, int i3, boolean z) {
        AbstractC1900l abstractC1900l = this.mLayout;
        if (abstractC1900l == null) {
            AbstractC6925S.m30751h(TAG, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.mLayoutSuppressed) {
            return;
        }
        if (!abstractC1900l.mo10315d()) {
            i = 0;
        }
        if (!this.mLayout.mo10317e()) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        if (i3 != Integer.MIN_VALUE && i3 <= 0) {
            scrollBy(i, i2);
            return;
        }
        if (z) {
            int i4 = i != 0 ? 1 : 0;
            if (i2 != 0) {
                i4 |= 2;
            }
            startNestedScroll(i4, 1);
        }
        this.mViewFlinger.m10453c(i, i2, interpolator, i3);
    }

    public final void dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        getScrollingChildHelper().m1787d(i, i2, i3, i4, iArr, i5, iArr2);
    }

    public void addItemDecoration(AbstractC14013yE1 abstractC14013yE1) {
        addItemDecoration(abstractC14013yE1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        AbstractC1900l abstractC1900l = this.mLayout;
        if (abstractC1900l != null) {
            return abstractC1900l.mo10287t(layoutParams);
        }
        throw new IllegalStateException(AbstractC8323vk.m35200k(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }
}

package p000;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Trace;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.bridge.SoftAssertions;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.NoSuchNativeViewException;
import com.facebook.react.uimanager.RootViewManager;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewManager;
import com.ironsource.C5126m4;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import org.apache.commons.p027io.IOUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class N61 {
    private static final String TAG;
    private final boolean DEBUG_MODE;
    private final RectF mBoundingBox;
    private final C9730Tz0 mJSResponderHandler;
    private volatile boolean mLayoutAnimationEnabled;
    private final QI0 mLayoutAnimator;
    private HashMap<Integer, Set<Integer>> mPendingDeletionsForTag;
    private final SparseBooleanArray mRootTags;
    private final RootViewManager mRootViewManager;
    private final SparseArray<ViewManager> mTagsToViewManagers;
    private final SparseArray<View> mTagsToViews;
    private final ComponentCallbacks2C10185ao2 mViewManagers;

    static {
        YM0[] ym0Arr = YM0.f18507a;
        TAG = N61.class.getSimpleName();
    }

    public N61(ComponentCallbacks2C10185ao2 componentCallbacks2C10185ao2) {
        RootViewManager rootViewManager = new RootViewManager();
        this.DEBUG_MODE = false;
        this.mJSResponderHandler = new C9730Tz0();
        this.mLayoutAnimator = new QI0();
        this.mBoundingBox = new RectF();
        this.mViewManagers = componentCallbacks2C10185ao2;
        this.mTagsToViews = new SparseArray<>();
        this.mTagsToViewManagers = new SparseArray<>();
        this.mRootTags = new SparseBooleanArray();
        this.mRootViewManager = rootViewManager;
    }

    /* renamed from: c */
    public static String m4897c(ViewGroup viewGroup, ViewGroupManager viewGroupManager, int[] iArr, C11487in2[] c11487in2Arr, int[] iArr2) {
        StringBuilder sb = new StringBuilder();
        if (viewGroup != null) {
            sb.append("View tag:" + viewGroup.getId() + " View Type:" + viewGroup.getClass().toString() + IOUtils.LINE_SEPARATOR_UNIX);
            StringBuilder sb2 = new StringBuilder("  children(");
            sb2.append(viewGroupManager.getChildCount((ViewGroupManager) viewGroup));
            sb2.append("): [\n");
            sb.append(sb2.toString());
            for (int i = 0; viewGroupManager.getChildAt((ViewGroupManager) viewGroup, i) != null; i += 16) {
                int i2 = 0;
                while (true) {
                    int i3 = i + i2;
                    if (viewGroupManager.getChildAt((ViewGroupManager) viewGroup, i3) != null && i2 < 16) {
                        sb.append(viewGroupManager.getChildAt((ViewGroupManager) viewGroup, i3).getId() + ",");
                        i2++;
                    }
                }
                sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            }
            sb.append(" ],\n");
        }
        if (iArr != null) {
            sb.append("  indicesToRemove(" + iArr.length + "): [\n");
            for (int i4 = 0; i4 < iArr.length; i4 += 16) {
                int i5 = 0;
                while (true) {
                    int i6 = i4 + i5;
                    if (i6 < iArr.length && i5 < 16) {
                        sb.append(iArr[i6] + ",");
                        i5++;
                    }
                }
                sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            }
            sb.append(" ],\n");
        }
        if (c11487in2Arr != null) {
            sb.append("  viewsToAdd(" + c11487in2Arr.length + "): [\n");
            for (int i7 = 0; i7 < c11487in2Arr.length; i7 += 16) {
                int i8 = 0;
                while (true) {
                    int i9 = i7 + i8;
                    if (i9 < c11487in2Arr.length && i8 < 16) {
                        sb.append(C5126m4.j.f36037d + c11487in2Arr[i9].f47333b + "," + c11487in2Arr[i9].f47332a + "],");
                        i8++;
                    }
                }
                sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            }
            sb.append(" ],\n");
        }
        if (iArr2 != null) {
            sb.append("  tagsToDelete(" + iArr2.length + "): [\n");
            for (int i10 = 0; i10 < iArr2.length; i10 += 16) {
                int i11 = 0;
                while (true) {
                    int i12 = i10 + i11;
                    if (i12 < iArr2.length && i11 < 16) {
                        sb.append(iArr2[i12] + ",");
                        i11++;
                    }
                }
                sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            }
            sb.append(" ]\n");
        }
        return sb.toString();
    }

    public synchronized void addRootView(int i, View view) {
        addRootViewGroup(i, view);
    }

    public final synchronized void addRootViewGroup(int i, View view) {
        try {
            if (this.DEBUG_MODE) {
                AbstractC13498v50.m35058d(TAG, "addRootViewGroup[%d]: %s", Integer.valueOf(i), view != null ? view.toString() : "<null>");
            }
            if (view.getId() != -1) {
                AbstractC13498v50.m35062h(TAG, "Trying to add a root view with an explicit id (" + view.getId() + ") already set. React Native uses the id field to track react tags and will overwrite this field. If that is fine, explicitly overwrite the id field to View.NO_ID before calling addRootView.");
            }
            this.mTagsToViews.put(i, view);
            this.mTagsToViewManagers.put(i, this.mRootViewManager);
            this.mRootTags.put(i, true);
            view.setId(i);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: b */
    public final void m4898b(View view, int[] iArr) {
        this.mBoundingBox.set(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, view.getWidth(), view.getHeight());
        RectF rectF = this.mBoundingBox;
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            matrix.mapRect(rectF);
        }
        rectF.offset(view.getLeft(), view.getTop());
        Object parent = view.getParent();
        while (parent instanceof View) {
            View view2 = (View) parent;
            rectF.offset(-view2.getScrollX(), -view2.getScrollY());
            Matrix matrix2 = view2.getMatrix();
            if (!matrix2.isIdentity()) {
                matrix2.mapRect(rectF);
            }
            rectF.offset(view2.getLeft(), view2.getTop());
            parent = view2.getParent();
        }
        iArr[0] = Math.round(this.mBoundingBox.left);
        iArr[1] = Math.round(this.mBoundingBox.top);
        RectF rectF2 = this.mBoundingBox;
        iArr[2] = Math.round(rectF2.right - rectF2.left);
        RectF rectF3 = this.mBoundingBox;
        iArr[3] = Math.round(rectF3.bottom - rectF3.top);
    }

    public synchronized void clearJSResponder() {
        C9730Tz0 c9730Tz0 = this.mJSResponderHandler;
        c9730Tz0.f15104a = -1;
        ViewParent viewParent = c9730Tz0.f15105b;
        if (viewParent != null) {
            viewParent.requestDisallowInterceptTouchEvent(false);
        }
        c9730Tz0.f15105b = null;
    }

    public synchronized void clearLayoutAnimation() {
        this.mLayoutAnimator.reset();
    }

    public synchronized void configureLayoutAnimation(ReadableMap readableMap, Callback callback) {
        this.mLayoutAnimator.initializeFromConfig(readableMap, callback);
    }

    public synchronized void createView(S92 s92, int i, String str, C11398iC1 c11398iC1) {
        try {
            if (this.DEBUG_MODE) {
                AbstractC13498v50.m35057c(TAG, "createView[%d]: %s %s", Integer.valueOf(i), str, c11398iC1 != null ? c11398iC1.toString() : "<null>");
            }
            UiThreadUtil.assertOnUiThread();
            ArrayList arrayList = new ArrayList();
            arrayList.add("tag: " + String.valueOf(i));
            AbstractC10379bz0.m10865q(str, "value");
            arrayList.add("className: " + str.toString());
            AbstractC11621je0.m31682i("NativeViewHierarchyManager_createView".concat(""));
            try {
                ViewManager m10469a = this.mViewManagers.m10469a(str);
                this.mTagsToViews.put(i, m10469a.createView(i, s92, c11398iC1, null, this.mJSResponderHandler));
                this.mTagsToViewManagers.put(i, m10469a);
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: d */
    public final Set m4899d(int i) {
        if (this.mPendingDeletionsForTag == null) {
            this.mPendingDeletionsForTag = new HashMap<>();
        }
        if (!this.mPendingDeletionsForTag.containsKey(Integer.valueOf(i))) {
            this.mPendingDeletionsForTag.put(Integer.valueOf(i), new HashSet());
        }
        return this.mPendingDeletionsForTag.get(Integer.valueOf(i));
    }

    @Deprecated
    public synchronized void dispatchCommand(int i, int i2, ReadableArray readableArray) {
        try {
            if (this.DEBUG_MODE) {
                AbstractC13498v50.m35057c(TAG, "dispatchCommand[%d]: %d %s", Integer.valueOf(i), Integer.valueOf(i2), readableArray != null ? readableArray.toString() : "<null>");
            }
            UiThreadUtil.assertOnUiThread();
            View view = this.mTagsToViews.get(i);
            if (view == null) {
                throw new RetryableMountingLayerException("Trying to send command to a non-existing view with tag [" + i + "] and command " + i2);
            }
            resolveViewManager(i).receiveCommand((ViewManager) view, i2, readableArray);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void dropView(View view) {
        try {
            if (this.DEBUG_MODE) {
                AbstractC13498v50.m35055a(Integer.valueOf(view != null ? view.getId() : -1), TAG, "dropView[%d]");
            }
            UiThreadUtil.assertOnUiThread();
            if (view == null) {
                return;
            }
            if (this.mTagsToViewManagers.get(view.getId()) == null) {
                return;
            }
            if (!this.mRootTags.get(view.getId())) {
                resolveViewManager(view.getId()).onDropViewInstance(view);
            }
            ViewManager viewManager = this.mTagsToViewManagers.get(view.getId());
            if ((view instanceof ViewGroup) && (viewManager instanceof ViewGroupManager)) {
                ViewGroup viewGroup = (ViewGroup) view;
                ViewGroupManager viewGroupManager = (ViewGroupManager) viewManager;
                for (int childCount = viewGroupManager.getChildCount((ViewGroupManager) viewGroup) - 1; childCount >= 0; childCount--) {
                    View childAt = viewGroupManager.getChildAt((ViewGroupManager) viewGroup, childCount);
                    if (childAt == null) {
                        AbstractC13498v50.m35062h(TAG, "Unable to drop null child view");
                    } else if (this.mTagsToViews.get(childAt.getId()) != null) {
                        dropView(childAt);
                    }
                }
                viewGroupManager.removeAllViews(viewGroup);
            }
            this.mTagsToViews.remove(view.getId());
            this.mTagsToViewManagers.remove(view.getId());
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized int findTargetTagForTouch(int i, float f, float f2) {
        View view;
        try {
            if (this.DEBUG_MODE) {
                AbstractC13498v50.m35057c(TAG, "findTargetTagForTouch[%d]: %f %f", Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
            }
            UiThreadUtil.assertOnUiThread();
            view = this.mTagsToViews.get(i);
            if (view == null) {
                throw new JSApplicationIllegalArgumentException("Could not find view with tag " + i);
            }
        } catch (Throwable th) {
            throw th;
        }
        return Jc2.m3849a(f, f2, (ViewGroup) view, Jc2.f7272a);
    }

    public synchronized long getInstanceHandle(int i) {
        Long l;
        View view = this.mTagsToViews.get(i);
        if (view == null) {
            throw new IllegalViewOperationException("Unable to find view for tag: " + i);
        }
        l = (Long) view.getTag(2131362648);
        if (l == null) {
            throw new IllegalViewOperationException("Unable to find instanceHandle for tag: " + i);
        }
        return l.longValue();
    }

    public synchronized int getRootViewNum() {
        return this.mRootTags.size();
    }

    public synchronized void manageChildren(int i, int[] iArr, C11487in2[] c11487in2Arr, int[] iArr2) {
        try {
            if (this.DEBUG_MODE) {
                String str = TAG;
                String obj = iArr != null ? iArr.toString() : "<null>";
                String obj2 = c11487in2Arr != null ? c11487in2Arr.toString() : "<null>";
                String obj3 = iArr2 != null ? iArr2.toString() : "<null>";
                W81 w81 = AbstractC13498v50.f58836a;
                if (w81.m7861m(3)) {
                    w81.getClass();
                    W81.m7858n(3, str, "createView[" + i + "]: " + obj + " " + obj2 + " " + obj3);
                }
            }
            UiThreadUtil.assertOnUiThread();
            Set m4899d = m4899d(i);
            ViewGroup viewGroup = (ViewGroup) this.mTagsToViews.get(i);
            ViewGroupManager viewGroupManager = (ViewGroupManager) resolveViewManager(i);
            if (viewGroup == null) {
                throw new IllegalViewOperationException("Trying to manageChildren view with tag " + i + " which doesn't exist\n detail: " + m4897c(viewGroup, viewGroupManager, iArr, c11487in2Arr, iArr2));
            }
            int childCount = viewGroupManager.getChildCount((ViewGroupManager) viewGroup);
            if (iArr != null) {
                int length = iArr.length - 1;
                while (length >= 0) {
                    int i2 = iArr[length];
                    if (i2 < 0) {
                        throw new IllegalViewOperationException("Trying to remove a negative view index:" + i2 + " view tag: " + i + "\n detail: " + m4897c(viewGroup, viewGroupManager, iArr, c11487in2Arr, iArr2));
                    }
                    if (viewGroupManager.getChildAt((ViewGroupManager) viewGroup, i2) == null) {
                        if (this.mRootTags.get(i) && viewGroupManager.getChildCount((ViewGroupManager) viewGroup) == 0) {
                            return;
                        }
                        throw new IllegalViewOperationException("Trying to remove a view index above child count " + i2 + " view tag: " + i + "\n detail: " + m4897c(viewGroup, viewGroupManager, iArr, c11487in2Arr, iArr2));
                    }
                    if (i2 >= childCount) {
                        throw new IllegalViewOperationException("Trying to remove an out of order view index:" + i2 + " view tag: " + i + "\n detail: " + m4897c(viewGroup, viewGroupManager, iArr, c11487in2Arr, iArr2));
                    }
                    View childAt = viewGroupManager.getChildAt((ViewGroupManager) viewGroup, i2);
                    if (this.mLayoutAnimationEnabled && this.mLayoutAnimator.shouldAnimateLayout(childAt)) {
                        int id = childAt.getId();
                        if (iArr2 != null) {
                            for (int i3 : iArr2) {
                                if (i3 == id) {
                                    break;
                                }
                            }
                        }
                    }
                    viewGroupManager.removeViewAt((ViewGroupManager) viewGroup, i2);
                    length--;
                    childCount = i2;
                }
            }
            if (iArr2 != null) {
                for (int i4 : iArr2) {
                    View view = this.mTagsToViews.get(i4);
                    if (view == null) {
                        throw new IllegalViewOperationException("Trying to destroy unknown view tag: " + i4 + "\n detail: " + m4897c(viewGroup, viewGroupManager, iArr, c11487in2Arr, iArr2));
                    }
                    if (this.mLayoutAnimationEnabled && this.mLayoutAnimator.shouldAnimateLayout(view)) {
                        m4899d.add(Integer.valueOf(i4));
                        QI0 qi0 = this.mLayoutAnimator;
                        C1306Te c1306Te = new C1306Te();
                        c1306Te.f14878f = this;
                        c1306Te.f14875c = viewGroupManager;
                        c1306Te.f14876d = viewGroup;
                        c1306Te.f14874b = view;
                        c1306Te.f14877e = m4899d;
                        c1306Te.f14873a = i;
                        qi0.deleteView(view, c1306Te);
                    } else {
                        dropView(view);
                    }
                }
            }
            if (c11487in2Arr != null) {
                for (C11487in2 c11487in2 : c11487in2Arr) {
                    View view2 = this.mTagsToViews.get(c11487in2.f47332a);
                    if (view2 == null) {
                        throw new IllegalViewOperationException("Trying to add unknown view tag: " + c11487in2.f47332a + "\n detail: " + m4897c(viewGroup, viewGroupManager, iArr, c11487in2Arr, iArr2));
                    }
                    int i5 = c11487in2.f47333b;
                    if (!m4899d.isEmpty()) {
                        i5 = 0;
                        int i6 = 0;
                        while (i5 < viewGroup.getChildCount() && i6 != c11487in2.f47333b) {
                            if (!m4899d.contains(Integer.valueOf(viewGroup.getChildAt(i5).getId()))) {
                                i6++;
                            }
                            i5++;
                        }
                    }
                    viewGroupManager.addView((ViewGroupManager) viewGroup, view2, i5);
                }
            }
            if (m4899d.isEmpty()) {
                this.mPendingDeletionsForTag.remove(Integer.valueOf(i));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void measure(int i, int[] iArr) {
        try {
            if (this.DEBUG_MODE) {
                AbstractC13498v50.m35055a(Integer.valueOf(i), TAG, "measure[%d]");
            }
            UiThreadUtil.assertOnUiThread();
            View view = this.mTagsToViews.get(i);
            if (view == null) {
                throw new NoSuchNativeViewException("No native view for " + i + " currently exists");
            }
            View view2 = (View) C10987fk0.m29539L(view);
            if (view2 == null) {
                throw new NoSuchNativeViewException("Native view " + i + " is no longer on screen");
            }
            m4898b(view2, iArr);
            int i2 = iArr[0];
            int i3 = iArr[1];
            m4898b(view, iArr);
            iArr[0] = iArr[0] - i2;
            iArr[1] = iArr[1] - i3;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void measureInWindow(int i, int[] iArr) {
        try {
            if (this.DEBUG_MODE) {
                AbstractC13498v50.m35055a(Integer.valueOf(i), TAG, "measureInWindow[%d]");
            }
            UiThreadUtil.assertOnUiThread();
            View view = this.mTagsToViews.get(i);
            if (view == null) {
                throw new NoSuchNativeViewException("No native view for " + i + " currently exists");
            }
            view.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            view.getWindowVisibleDisplayFrame(rect);
            iArr[0] = iArr[0] - rect.left;
            iArr[1] = iArr[1] - rect.top;
            iArr[2] = view.getWidth();
            iArr[3] = view.getHeight();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void removeRootView(int i) {
        try {
            if (this.DEBUG_MODE) {
                AbstractC13498v50.m35055a(Integer.valueOf(i), TAG, "removeRootView[%d]");
            }
            UiThreadUtil.assertOnUiThread();
            if (!this.mRootTags.get(i)) {
                SoftAssertions.assertUnreachable("View with tag " + i + " is not registered as a root view");
            }
            dropView(this.mTagsToViews.get(i));
            this.mRootTags.delete(i);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized View resolveView(int i) {
        View view;
        view = this.mTagsToViews.get(i);
        if (view == null) {
            throw new IllegalViewOperationException("Trying to resolve view with tag " + i + " which doesn't exist");
        }
        return view;
    }

    public final synchronized ViewManager resolveViewManager(int i) {
        ViewManager viewManager;
        viewManager = this.mTagsToViewManagers.get(i);
        if (viewManager == null) {
            throw new IllegalViewOperationException("ViewManager for tag " + i + " could not be found.\n");
        }
        return viewManager;
    }

    public synchronized void sendAccessibilityEvent(int i, int i2) {
        View view = this.mTagsToViews.get(i);
        if (view == null) {
            throw new RetryableMountingLayerException("Could not find view with tag " + i);
        }
        view.sendAccessibilityEvent(i2);
    }

    public synchronized void setChildren(int i, ReadableArray readableArray) {
        try {
            if (this.DEBUG_MODE) {
                AbstractC13498v50.m35058d(TAG, "setChildren[%d]: %s", Integer.valueOf(i), readableArray != null ? readableArray.toString() : "<null>");
            }
            UiThreadUtil.assertOnUiThread();
            ViewGroup viewGroup = (ViewGroup) this.mTagsToViews.get(i);
            ViewGroupManager viewGroupManager = (ViewGroupManager) resolveViewManager(i);
            for (int i2 = 0; i2 < readableArray.size(); i2++) {
                View view = this.mTagsToViews.get(readableArray.getInt(i2));
                if (view == null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Trying to add unknown view tag: ");
                    sb.append(readableArray.getInt(i2));
                    sb.append("\n detail: ");
                    C11487in2[] c11487in2Arr = new C11487in2[readableArray.size()];
                    for (int i3 = 0; i3 < readableArray.size(); i3++) {
                        c11487in2Arr[i3] = new C11487in2(readableArray.getInt(i3), i3);
                    }
                    sb.append(m4897c(viewGroup, viewGroupManager, null, c11487in2Arr, null));
                    throw new IllegalViewOperationException(sb.toString());
                }
                viewGroupManager.addView((ViewGroupManager) viewGroup, view, i2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized void setJSResponder(int i, int i2, boolean z) {
        if (!z) {
            this.mJSResponderHandler.m7205a(i2, null);
            return;
        }
        View view = this.mTagsToViews.get(i);
        if (i2 != i && (view instanceof ViewParent)) {
            this.mJSResponderHandler.m7205a(i2, (ViewParent) view);
            return;
        }
        if (this.mRootTags.get(i)) {
            SoftAssertions.assertUnreachable("Cannot block native responder on " + i + " that is a root view");
        }
        this.mJSResponderHandler.m7205a(i2, view.getParent());
    }

    public void setLayoutAnimationEnabled(boolean z) {
        this.mLayoutAnimationEnabled = z;
    }

    public synchronized void updateInstanceHandle(int i, long j) {
        UiThreadUtil.assertOnUiThread();
        try {
            View resolveView = resolveView(i);
            UiThreadUtil.assertOnUiThread();
            resolveView.setTag(2131362648, Long.valueOf(j));
        } catch (IllegalViewOperationException e) {
            AbstractC13498v50.m35063i(TAG, "Unable to update properties for view tag " + i, e);
        }
    }

    @Deprecated
    public void updateLayout(int i, int i2, int i3, int i4, int i5) {
        updateLayout(i, i, i2, i3, i4, i5, Zv2.f19704a);
    }

    public synchronized void updateProperties(int i, C11398iC1 c11398iC1) {
        try {
            if (this.DEBUG_MODE) {
                AbstractC13498v50.m35058d(TAG, "updateProperties[%d]: %s", Integer.valueOf(i), c11398iC1.toString());
            }
            UiThreadUtil.assertOnUiThread();
            try {
                ViewManager resolveViewManager = resolveViewManager(i);
                View resolveView = resolveView(i);
                if (c11398iC1 != null) {
                    resolveViewManager.updateProperties(resolveView, c11398iC1);
                }
            } catch (IllegalViewOperationException e) {
                AbstractC13498v50.m35063i(TAG, "Unable to update properties for view tag " + i, e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void updateViewExtraData(int i, Object obj) {
        try {
            if (this.DEBUG_MODE) {
                AbstractC13498v50.m35058d(TAG, "updateViewExtraData[%d]: %s", Integer.valueOf(i), obj.toString());
            }
            UiThreadUtil.assertOnUiThread();
            resolveViewManager(i).updateExtraData(resolveView(i), obj);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void updateLayout(int i, int i2, int i3, int i4, int i5, int i6, Zv2 zv2) {
        try {
            if (this.DEBUG_MODE) {
                String str = TAG;
                if (AbstractC13498v50.f58836a.m7861m(3)) {
                    AbstractC13498v50.m35056b(str, "updateLayout[" + i2 + "]->[" + i + "]: " + i3 + " " + i4 + " " + i5 + " " + i6);
                }
            }
            UiThreadUtil.assertOnUiThread();
            ArrayList arrayList = new ArrayList();
            arrayList.add("parentTag: " + String.valueOf(i));
            arrayList.add("tag: " + String.valueOf(i2));
            AbstractC11621je0.m31682i("NativeViewHierarchyManager_updateLayout".concat(""));
            try {
                View resolveView = resolveView(i2);
                int i7 = AbstractC10433cJ0.f22377a;
                AbstractC10379bz0.m10865q(zv2, "direction");
                int ordinal = zv2.ordinal();
                int i8 = 1;
                if (ordinal == 1) {
                    i8 = 0;
                } else if (ordinal != 2) {
                    i8 = 2;
                }
                resolveView.setLayoutDirection(i8);
                resolveView.measure(View.MeasureSpec.makeMeasureSpec(i5, 1073741824), View.MeasureSpec.makeMeasureSpec(i6, 1073741824));
                ViewParent parent = resolveView.getParent();
                if (parent instanceof DJ1) {
                    parent.requestLayout();
                }
                if (!this.mRootTags.get(i)) {
                    NativeModule nativeModule = (ViewManager) this.mTagsToViewManagers.get(i);
                    if (!(nativeModule instanceof InterfaceC12961rp0)) {
                        throw new IllegalViewOperationException("Trying to use view with tag " + i + " as a parent, but its Manager doesn't implement IViewManagerWithChildren");
                    }
                    InterfaceC12961rp0 interfaceC12961rp0 = (InterfaceC12961rp0) nativeModule;
                    if (interfaceC12961rp0 != null && !interfaceC12961rp0.needsCustomLayoutForChildren()) {
                        if (this.mLayoutAnimationEnabled && this.mLayoutAnimator.shouldAnimateLayout(resolveView)) {
                            this.mLayoutAnimator.applyLayoutUpdate(resolveView, i3, i4, i5, i6);
                        } else {
                            resolveView.layout(i3, i4, i3 + i5, i4 + i6);
                        }
                    }
                } else if (this.mLayoutAnimationEnabled && this.mLayoutAnimator.shouldAnimateLayout(resolveView)) {
                    this.mLayoutAnimator.applyLayoutUpdate(resolveView, i3, i4, i5, i6);
                } else {
                    resolveView.layout(i3, i4, i3 + i5, i4 + i6);
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void dispatchCommand(int i, String str, ReadableArray readableArray) {
        try {
            if (this.DEBUG_MODE) {
                AbstractC13498v50.m35057c(TAG, "dispatchCommand[%d]: %s %s", Integer.valueOf(i), str, readableArray != null ? readableArray.toString() : "<null>");
            }
            UiThreadUtil.assertOnUiThread();
            View view = this.mTagsToViews.get(i);
            if (view != null) {
                resolveViewManager(i).receiveCommand((ViewManager) view, str, readableArray);
            } else {
                throw new RetryableMountingLayerException("Trying to send command to a non-existing view with tag [" + i + "] and command " + str);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}

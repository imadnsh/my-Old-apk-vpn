package com.qmdeve.blurview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Insets;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import com.qmdeve.blurview.TabView;
import com.qmdeve.blurview.TabViewManager;
import com.qmdeve.blurview.base.BaseBlurView;
import com.qmdeve.blurview.bottomnavigation.C5497R;
import com.qmdeve.blurview.util.MenuUtils;
import com.qmdeve.blurview.util.Utils;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;
import p000.AbstractC13775wo2;
import p000.Bo2;
import p000.Go2;
import p000.Ho2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class BlurBottomNavigationView extends BaseBlurView {
    private int mCurrentSelected;
    private final int mFixedHeightPx;
    private float mIconSize;
    public boolean mIsObscuredByNavigationBar;
    private List<MenuUtils.MenuItem> mMenuItems;
    private int mMenuResId;
    public int mNavigationBarHeight;
    private OnTabSelectedListener mOnTabSelectedListener;
    private int mSelectedColor;
    private final TabViewManager mTabViewManager;
    private List<TabView> mTabViews;
    private boolean mTextBold;
    private float mTextSize;
    private int mUnselectedColor;
    private Ho2 mViewPager;
    private Go2 mViewPager2;

    public interface OnTabSelectedListener {
        void onTabSelected(int i, int i2);
    }

    public BlurBottomNavigationView(Context context) {
        this(context, null);
    }

    private static void checkObscuredByNavigationBar(BlurBottomNavigationView blurBottomNavigationView) {
        boolean z;
        int navigationBars;
        Insets insets;
        int i;
        boolean z2 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            WindowInsets rootWindowInsets = blurBottomNavigationView.getRootWindowInsets();
            if (rootWindowInsets != null) {
                navigationBars = WindowInsets.Type.navigationBars();
                insets = rootWindowInsets.getInsets(navigationBars);
                i = insets.bottom;
                z = i > 0;
                blurBottomNavigationView.mNavigationBarHeight = i;
                z2 = z;
            }
        } else {
            WindowInsets rootWindowInsets2 = blurBottomNavigationView.getRootWindowInsets();
            if (rootWindowInsets2 != null) {
                int systemWindowInsetBottom = rootWindowInsets2.getSystemWindowInsetBottom();
                z = systemWindowInsetBottom > 0;
                blurBottomNavigationView.mNavigationBarHeight = systemWindowInsetBottom;
                z2 = z;
            }
        }
        blurBottomNavigationView.mIsObscuredByNavigationBar = z2;
        if (z2) {
            blurBottomNavigationView.requestLayout();
        }
    }

    private void initMenu() {
        List<MenuUtils.MenuItem> parseMenu = MenuUtils.parseMenu(getContext(), this.mMenuResId);
        this.mMenuItems = parseMenu;
        if (parseMenu.isEmpty()) {
            return;
        }
        this.mTabViews.clear();
        for (int i = 0; i < this.mMenuItems.size(); i++) {
            this.mTabViews.add(new TabView(getContext(), this.mMenuItems.get(i), i, this.mIconSize));
        }
        setSelectedTab(0);
    }

    private void initMenuIfNeeded() {
        if (this.mMenuResId != 0) {
            List<MenuUtils.MenuItem> list = this.mMenuItems;
            if (list == null || list.isEmpty()) {
                initMenu();
            }
        }
    }

    private void setInitialSelectedTab(Object obj) {
        int i;
        int i2;
        if (obj instanceof Go2) {
            Go2 go2 = (Go2) obj;
            if (go2.getAdapter() != null) {
                i = go2.getCurrentItem();
                i2 = go2.getAdapter().getItemCount();
                if (i >= 0 || i2 <= 0) {
                }
                setSelectedTab(i);
                return;
            }
        }
        i = -1;
        i2 = 0;
        if (i >= 0) {
        }
    }

    private void setViewPager1Listener(Ho2 ho2) {
        new AbstractC13775wo2() { // from class: com.qmdeve.blurview.widget.BlurBottomNavigationView.1
            public void onPageSelected(int i) {
                BlurBottomNavigationView.this.setSelectedTab(i);
            }
        };
        throw null;
    }

    private void setViewPager2Listener(Go2 go2) {
        ((ArrayList) go2.f5261c.f61429b).add(new Bo2() { // from class: com.qmdeve.blurview.widget.BlurBottomNavigationView.2
            @Override // p000.Bo2
            public void onPageSelected(int i) {
                BlurBottomNavigationView.this.setSelectedTab(i);
            }
        });
    }

    public void bind(Object obj) {
        if (!(obj instanceof Go2)) {
            throw new IllegalArgumentException("Parameter must be instance of ViewPager or ViewPager2");
        }
        Go2 go2 = (Go2) obj;
        this.mViewPager2 = go2;
        setViewPager2Listener(go2);
        setInitialSelectedTab(obj);
    }

    public int getCurrentSelected() {
        return this.mCurrentSelected;
    }

    public int getSelectedColor() {
        return this.mSelectedColor;
    }

    public float getTextSize() {
        return this.mTextSize;
    }

    public int getUnselectedColor() {
        return this.mUnselectedColor;
    }

    @Override // com.qmdeve.blurview.base.BaseBlurView
    public void initAttributes(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5497R.styleable.BlurBottomNavigationView);
        this.mBlurRadius = obtainStyledAttributes.getDimension(C5497R.styleable.BlurBottomNavigationView_navBlurRadius, Utils.dp2px(getResources(), 25.0f));
        this.mCornerRadius = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.mOverlayColor = obtainStyledAttributes.getColor(C5497R.styleable.BlurBottomNavigationView_navOverlayColor, -1426063361);
        this.mMenuResId = obtainStyledAttributes.getResourceId(C5497R.styleable.BlurBottomNavigationView_menu, 0);
        this.mSelectedColor = obtainStyledAttributes.getColor(C5497R.styleable.BlurBottomNavigationView_navSelectedColor, -16776961);
        this.mUnselectedColor = obtainStyledAttributes.getColor(C5497R.styleable.BlurBottomNavigationView_navUnselectedColor, -7829368);
        this.mIconSize = obtainStyledAttributes.getDimension(C5497R.styleable.BlurBottomNavigationView_item_iconSize, TypedValue.applyDimension(1, 24.0f, getResources().getDisplayMetrics()));
        this.mTextSize = obtainStyledAttributes.getDimension(C5497R.styleable.BlurBottomNavigationView_item_textSize, TypedValue.applyDimension(1, 12.0f, getResources().getDisplayMetrics()));
        this.mTextBold = obtainStyledAttributes.getBoolean(C5497R.styleable.BlurBottomNavigationView_item_textBold, false);
        obtainStyledAttributes.recycle();
    }

    public boolean isTextBold() {
        return this.mTextBold;
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        int navigationBars;
        Insets insets;
        int i;
        if (Build.VERSION.SDK_INT >= 30) {
            navigationBars = WindowInsets.Type.navigationBars();
            insets = windowInsets.getInsets(navigationBars);
            i = insets.bottom;
            this.mNavigationBarHeight = i;
        } else {
            this.mNavigationBarHeight = windowInsets.getSystemWindowInsetBottom();
        }
        this.mIsObscuredByNavigationBar = this.mNavigationBarHeight > 0;
        requestLayout();
        return super.onApplyWindowInsets(windowInsets);
    }

    @Override // com.qmdeve.blurview.base.BaseBlurView, android.view.View
    public void onDraw(Canvas canvas) {
        initMenuIfNeeded();
        drawBlurredBitmap(canvas);
        if (this.mTabViews.isEmpty()) {
            drawPreviewBackground(canvas);
        } else {
            this.mTabViewManager.drawTabs(canvas, this.mTabViews, this.mCurrentSelected, this.mFixedHeightPx);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3 = this.mFixedHeightPx + this.mNavigationBarHeight;
        int mode = View.MeasureSpec.getMode(i2);
        super.onMeasure(i, (mode == Integer.MIN_VALUE || mode == 0) ? View.MeasureSpec.makeMeasureSpec(i3, 1073741824) : View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) + this.mNavigationBarHeight, 1073741824));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        initMenuIfNeeded();
        checkObscuredByNavigationBar(this);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.mTabViewManager.handleTouchEvent(motionEvent, this.mTabViews, this.mFixedHeightPx);
    }

    @Override // com.qmdeve.blurview.base.BaseBlurView
    public void release() {
        super.release();
        List<TabView> list = this.mTabViews;
        if (list != null) {
            list.clear();
        }
        List<MenuUtils.MenuItem> list2 = this.mMenuItems;
        if (list2 != null) {
            list2.clear();
        }
    }

    public void setIconSize(float f) {
        this.mIconSize = f;
        invalidate();
    }

    public void setMenu(int i) {
        this.mMenuResId = i;
        initMenu();
        invalidate();
    }

    public void setOnTabSelectedListener(OnTabSelectedListener onTabSelectedListener) {
        this.mOnTabSelectedListener = onTabSelectedListener;
    }

    public void setSelectedColor(int i) {
        this.mSelectedColor = i;
        invalidate();
    }

    public void setSelectedTab(int i) {
        int i2;
        if (i < 0 || i >= this.mTabViews.size() || i == (i2 = this.mCurrentSelected)) {
            return;
        }
        this.mCurrentSelected = i;
        Go2 go2 = this.mViewPager2;
        if (go2 != null) {
            go2.m2793b(i, true);
        }
        OnTabSelectedListener onTabSelectedListener = this.mOnTabSelectedListener;
        if (onTabSelectedListener != null) {
            onTabSelectedListener.onTabSelected(i, i2);
        }
        invalidate();
    }

    public void setTextBold(boolean z) {
        this.mTextBold = z;
        invalidate();
    }

    public void setTextSize(float f) {
        this.mTextSize = f;
        invalidate();
    }

    public void setUnselectedColor(int i) {
        this.mUnselectedColor = i;
        invalidate();
    }

    public BlurBottomNavigationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mCurrentSelected = 0;
        this.mNavigationBarHeight = 0;
        this.mIsObscuredByNavigationBar = false;
        this.mFixedHeightPx = (int) Utils.dp2px(getResources(), 60.0f);
        this.mTabViews = new ArrayList();
        this.mTabViewManager = new TabViewManager(this);
    }
}

package p000;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.lang.reflect.InvocationTargetException;

/* renamed from: EX */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C0297EX extends ListView {

    /* renamed from: a */
    public final Rect f3442a;

    /* renamed from: b */
    public int f3443b;

    /* renamed from: c */
    public int f3444c;

    /* renamed from: d */
    public int f3445d;

    /* renamed from: e */
    public int f3446e;

    /* renamed from: f */
    public int f3447f;

    /* renamed from: g */
    public C0168CX f3448g;

    /* renamed from: h */
    public boolean f3449h;

    /* renamed from: i */
    public final boolean f3450i;

    /* renamed from: j */
    public boolean f3451j;

    /* renamed from: k */
    public ViewOnTouchListenerC13383uP0 f3452k;

    /* renamed from: l */
    public RunnableC1464W3 f3453l;

    public C0297EX(Context context, boolean z) {
        super(context, null, 2130969067);
        this.f3442a = new Rect();
        this.f3443b = 0;
        this.f3444c = 0;
        this.f3445d = 0;
        this.f3446e = 0;
        this.f3450i = z;
        setCacheColorHint(0);
    }

    /* renamed from: a */
    public final int m1901a(int i, int i2) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int i3 = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i4 = 0;
        View view = null;
        for (int i5 = 0; i5 < count; i5++) {
            int itemViewType = adapter.getItemViewType(i5);
            if (itemViewType != i4) {
                view = null;
                i4 = itemViewType;
            }
            view = adapter.getView(i5, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i6 = layoutParams.height;
            view.measure(i, i6 > 0 ? View.MeasureSpec.makeMeasureSpec(i6, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i5 > 0) {
                i3 += dividerHeight;
            }
            i3 += view.getMeasuredHeight();
            if (i3 >= i2) {
                return i2;
            }
        }
        return i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x014a A[ADDED_TO_REGION] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m1902b(android.view.MotionEvent r18, int r19) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0297EX.m1902b(android.view.MotionEvent, int):boolean");
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f3442a;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f3453l != null) {
            return;
        }
        super.drawableStateChanged();
        C0168CX c0168cx = this.f3448g;
        if (c0168cx != null) {
            c0168cx.f1980b = true;
        }
        Drawable selector = getSelector();
        if (selector != null && this.f3451j && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.f3450i || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.f3450i || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.f3450i || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.f3450i && this.f3449h) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f3453l = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i = Build.VERSION.SDK_INT;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f3453l == null) {
            RunnableC1464W3 runnableC1464W3 = new RunnableC1464W3(this, 13);
            this.f3453l = runnableC1464W3;
            post(runnableC1464W3);
        }
        boolean onHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return onHoverEvent;
        }
        int pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (pointToPosition != -1 && pointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(pointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (i < 30 || !AbstractC0035AX.f269d) {
                    setSelectionFromTop(pointToPosition, childAt.getTop() - getTop());
                } else {
                    try {
                        AbstractC0035AX.f266a.invoke(this, Integer.valueOf(pointToPosition), childAt, Boolean.FALSE, -1, -1);
                        AbstractC0035AX.f267b.invoke(this, Integer.valueOf(pointToPosition));
                        AbstractC0035AX.f268c.invoke(this, Integer.valueOf(pointToPosition));
                    } catch (IllegalAccessException e) {
                        e.printStackTrace();
                    } catch (InvocationTargetException e2) {
                        e2.printStackTrace();
                    }
                }
            }
            Drawable selector = getSelector();
            if (selector != null && this.f3451j && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
        return onHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f3447f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        RunnableC1464W3 runnableC1464W3 = this.f3453l;
        if (runnableC1464W3 != null) {
            C0297EX c0297ex = (C0297EX) runnableC1464W3.f16682b;
            c0297ex.f3453l = null;
            c0297ex.removeCallbacks(runnableC1464W3);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z) {
        this.f3449h = z;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        C0168CX c0168cx;
        if (drawable != null) {
            c0168cx = new C0168CX();
            Drawable drawable2 = c0168cx.f1979a;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            c0168cx.f1979a = drawable;
            if (drawable != null) {
                drawable.setCallback(c0168cx);
            }
            c0168cx.f1980b = true;
        } else {
            c0168cx = null;
        }
        this.f3448g = c0168cx;
        super.setSelector(c0168cx);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f3443b = rect.left;
        this.f3444c = rect.top;
        this.f3445d = rect.right;
        this.f3446e = rect.bottom;
    }
}

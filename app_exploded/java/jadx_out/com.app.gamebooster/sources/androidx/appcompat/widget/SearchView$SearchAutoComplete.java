package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import java.lang.reflect.Method;
import p000.BO1;
import p000.C1242Se;
import p000.C14138z11;
import p000.HO1;
import p000.RunnableC1464W3;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class SearchView$SearchAutoComplete extends C1242Se {

    /* renamed from: e */
    public int f20500e;

    /* renamed from: f */
    public HO1 f20501f;

    /* renamed from: g */
    public boolean f20502g;

    /* renamed from: h */
    public final RunnableC1464W3 f20503h;

    public SearchView$SearchAutoComplete(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20503h = new RunnableC1464W3(this, 28);
        this.f20500e = getThreshold();
    }

    private int getSearchViewTextMinWidthDp() {
        Configuration configuration = getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        int i2 = configuration.screenHeightDp;
        if (i >= 960 && i2 >= 720 && configuration.orientation == 2) {
            return 256;
        }
        if (i < 600) {
            return (i < 640 || i2 < 480) ? 160 : 192;
        }
        return 192;
    }

    /* renamed from: a */
    public final void m9398a() {
        if (Build.VERSION.SDK_INT >= 29) {
            BO1.m537b(this, 1);
            if (enoughToFilter()) {
                showDropDown();
                return;
            }
            return;
        }
        C14138z11 c14138z11 = HO1.f5697j0;
        c14138z11.getClass();
        C14138z11.m36268a();
        Method method = c14138z11.f61601c;
        if (method != null) {
            try {
                method.invoke(this, Boolean.TRUE);
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public final boolean enoughToFilter() {
        return this.f20500e <= 0 || super.enoughToFilter();
    }

    @Override // p000.C1242Se, android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (this.f20502g) {
            RunnableC1464W3 runnableC1464W3 = this.f20503h;
            removeCallbacks(runnableC1464W3);
            post(runnableC1464W3);
        }
        return onCreateInputConnection;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        HO1 ho1 = this.f20501f;
        ho1.m3096x(ho1.f5713P);
        ho1.post(ho1.f5727g0);
        if (ho1.f5730p.hasFocus()) {
            ho1.m3084l();
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final boolean onKeyPreIme(int i, KeyEvent keyEvent) {
        if (i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                if (keyDispatcherState != null) {
                    keyDispatcherState.startTracking(keyEvent, this);
                }
                return true;
            }
            if (keyEvent.getAction() == 1) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.handleUpEvent(keyEvent);
                }
                if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                    this.f20501f.clearFocus();
                    setImeVisibility(false);
                    return true;
                }
            }
        }
        return super.onKeyPreIme(i, keyEvent);
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z && this.f20501f.hasFocus() && getVisibility() == 0) {
            this.f20502g = true;
            Context context = getContext();
            C14138z11 c14138z11 = HO1.f5697j0;
            if (context.getResources().getConfiguration().orientation == 2) {
                m9398a();
            }
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public final void performCompletion() {
    }

    @Override // android.widget.AutoCompleteTextView
    public final void replaceText(CharSequence charSequence) {
    }

    public void setImeVisibility(boolean z) {
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        RunnableC1464W3 runnableC1464W3 = this.f20503h;
        if (!z) {
            this.f20502g = false;
            removeCallbacks(runnableC1464W3);
            inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
        } else {
            if (!inputMethodManager.isActive(this)) {
                this.f20502g = true;
                return;
            }
            this.f20502g = false;
            removeCallbacks(runnableC1464W3);
            inputMethodManager.showSoftInput(this, 0);
        }
    }

    public void setSearchView(HO1 ho1) {
        this.f20501f = ho1;
    }

    @Override // android.widget.AutoCompleteTextView
    public void setThreshold(int i) {
        super.setThreshold(i);
        this.f20500e = i;
    }
}

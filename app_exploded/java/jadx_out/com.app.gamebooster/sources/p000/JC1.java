package p000;

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.views.text.PreparedLayout;
import com.facebook.react.views.text.PreparedLayoutTextView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class JC1 extends C13641vy1 {

    /* renamed from: y */
    public static final /* synthetic */ int f6956y = 0;

    /* renamed from: x */
    public final IC1 f6957x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JC1(View view, int i, boolean z) {
        super(view, i, z);
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        this.f6957x = (IC1) this.f59428q.getTag(2131361846);
    }

    /* renamed from: D */
    public final Object m3757D(int i, int i2) {
        Spanned m3759F = m3759F();
        if (m3759F == null) {
            return null;
        }
        Object[] spans = m3759F.getSpans(i, i2, ClickableSpan.class);
        AbstractC10379bz0.m10862n(spans);
        if (spans.length == 0) {
            return null;
        }
        return spans[0];
    }

    /* renamed from: E */
    public final Layout m3758E() {
        View view = this.f59428q;
        if (!(view instanceof PreparedLayoutTextView)) {
            if (!(view instanceof TextView)) {
                return null;
            }
            AbstractC10379bz0.m10863o(view, "null cannot be cast to non-null type android.widget.TextView");
            return ((TextView) view).getLayout();
        }
        AbstractC10379bz0.m10863o(view, "null cannot be cast to non-null type com.facebook.react.views.text.PreparedLayoutTextView");
        PreparedLayout preparedLayout = ((PreparedLayoutTextView) view).getPreparedLayout();
        if (preparedLayout != null) {
            return preparedLayout.f26852a;
        }
        return null;
    }

    /* renamed from: F */
    public final Spanned m3759F() {
        Layout layout;
        View view = this.f59428q;
        if (view instanceof PreparedLayoutTextView) {
            PreparedLayout preparedLayout = ((PreparedLayoutTextView) view).getPreparedLayout();
            CharSequence text = (preparedLayout == null || (layout = preparedLayout.f26852a) == null) ? null : layout.getText();
            if (text instanceof Spanned) {
                return (Spanned) text;
            }
            return null;
        }
        if (view instanceof TextView) {
            CharSequence text2 = ((TextView) view).getText();
            if (text2 instanceof Spanned) {
                return (Spanned) text2;
            }
        }
        return null;
    }

    @Override // p000.C13641vy1, p000.AbstractC13332u40, p000.C0134C2
    /* renamed from: b */
    public final C0941O5 mo988b(View view) {
        AbstractC10379bz0.m10865q(view, "host");
        if (this.f6957x != null) {
            return m35253C(view);
        }
        return null;
    }

    @Override // p000.C13641vy1, p000.AbstractC13332u40, p000.C0134C2
    /* renamed from: d */
    public final void mo990d(C1592Y2 c1592y2, View view) {
        AbstractC10379bz0.m10865q(view, "host");
        super.mo990d(c1592y2, view);
        if (view instanceof PreparedLayoutTextView) {
            c1592y2.m8379v(((PreparedLayoutTextView) view).getText());
        }
    }

    @Override // p000.C13641vy1, p000.AbstractC13332u40
    /* renamed from: n */
    public final int mo3760n(float f, float f2) {
        Spanned m3759F;
        HC1 hc1;
        IC1 ic1 = this.f6957x;
        if (ic1 == null) {
            return Integer.MIN_VALUE;
        }
        ArrayList arrayList = ic1.f6236a;
        if (arrayList.size() == 0) {
            return Integer.MIN_VALUE;
        }
        View view = this.f59428q;
        if (!(view instanceof TextView) && !(view instanceof PreparedLayoutTextView)) {
            return Integer.MIN_VALUE;
        }
        float paddingLeft = (f - view.getPaddingLeft()) + view.getScrollX();
        float paddingTop = (f2 - view.getPaddingTop()) + view.getScrollY();
        Layout m3758E = m3758E();
        if (m3758E == null) {
            return Integer.MIN_VALUE;
        }
        int offsetForHorizontal = m3758E.getOffsetForHorizontal(m3758E.getLineForVertical((int) paddingTop), paddingLeft);
        ClickableSpan clickableSpan = (ClickableSpan) m3757D(offsetForHorizontal, offsetForHorizontal);
        if (clickableSpan == null || (m3759F = m3759F()) == null) {
            return Integer.MIN_VALUE;
        }
        int spanStart = m3759F.getSpanStart(clickableSpan);
        int spanEnd = m3759F.getSpanEnd(clickableSpan);
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                hc1 = null;
                break;
            }
            hc1 = (HC1) it.next();
            if (hc1.f5566b == spanStart && hc1.f5567c == spanEnd) {
                break;
            }
        }
        if (hc1 != null) {
            return hc1.f5568d;
        }
        return Integer.MIN_VALUE;
    }

    @Override // p000.C13641vy1, p000.AbstractC13332u40
    /* renamed from: o */
    public final void mo3761o(ArrayList arrayList) {
        IC1 ic1 = this.f6957x;
        if (ic1 == null) {
            return;
        }
        int size = ic1.f6236a.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(Integer.valueOf(i));
        }
    }

    @Override // p000.C13641vy1, p000.AbstractC13332u40
    /* renamed from: s */
    public final boolean mo3762s(int i, int i2) {
        HC1 m3434a;
        ClickableSpan clickableSpan;
        IC1 ic1 = this.f6957x;
        if (ic1 == null || (m3434a = ic1.m3434a(i)) == null || (clickableSpan = (ClickableSpan) m3757D(m3434a.f5566b, m3434a.f5567c)) == null || i2 != 16) {
            return false;
        }
        clickableSpan.onClick(this.f59428q);
        return true;
    }

    @Override // p000.C13641vy1, p000.AbstractC13332u40
    /* renamed from: u */
    public final void mo3763u(int i, C1592Y2 c1592y2) {
        Rect rect;
        IC1 ic1 = this.f6957x;
        if (ic1 == null) {
            c1592y2.m8375r("");
            c1592y2.m8368k(new Rect(0, 0, 1, 1));
            return;
        }
        HC1 m3434a = ic1.m3434a(i);
        if (m3434a == null) {
            c1592y2.m8375r("");
            c1592y2.m8368k(new Rect(0, 0, 1, 1));
            return;
        }
        View view = this.f59428q;
        if ((view instanceof TextView) || (view instanceof PreparedLayoutTextView)) {
            Layout m3758E = m3758E();
            if (m3758E == null) {
                rect = new Rect(0, 0, view.getWidth(), view.getHeight());
            } else {
                int i2 = m3434a.f5566b;
                int i3 = m3434a.f5567c;
                int lineForOffset = m3758E.getLineForOffset(i2);
                int lineEnd = m3758E.getLineEnd(lineForOffset);
                int lineForOffset2 = m3758E.getLineForOffset(i3);
                int lineEnd2 = m3758E.getLineEnd(lineForOffset2);
                if (i2 > lineEnd || i3 > lineEnd2) {
                    rect = null;
                } else {
                    Rect rect2 = new Rect();
                    double primaryHorizontal = m3758E.getPrimaryHorizontal(i2);
                    boolean z = lineForOffset != lineForOffset2;
                    m3758E.getLineBounds(lineForOffset, rect2);
                    int paddingTop = view.getPaddingTop() + view.getScrollY();
                    rect2.top += paddingTop;
                    rect2.bottom += paddingTop;
                    rect2.left = (int) (((primaryHorizontal + view.getPaddingLeft()) - view.getScrollX()) + rect2.left);
                    rect = z ? new Rect(rect2.left, rect2.top, rect2.right, rect2.bottom) : new Rect(rect2.left, rect2.top, (int) m3758E.getPrimaryHorizontal(i3), rect2.bottom);
                }
            }
        } else {
            rect = new Rect(0, 0, view.getWidth(), view.getHeight());
        }
        if (rect == null) {
            c1592y2.m8375r("");
            c1592y2.m8368k(new Rect(0, 0, 1, 1));
            return;
        }
        c1592y2.m8375r(m3434a.f5565a);
        c1592y2.m8360a(16);
        c1592y2.m8368k(rect);
        c1592y2.m8377t(view.getResources().getString(2131951919));
        c1592y2.m8371n(EnumC13315ty1.m34774c(EnumC13315ty1.f58098b));
    }

    @Override // p000.AbstractC13332u40
    /* renamed from: v */
    public final void mo3764v(int i, boolean z) {
        HC1 m3434a;
        ClickableSpan clickableSpan;
        IC1 ic1 = this.f6957x;
        if (ic1 == null || (m3434a = ic1.m3434a(i)) == null || (clickableSpan = (ClickableSpan) m3757D(m3434a.f5566b, m3434a.f5567c)) == null) {
            return;
        }
        boolean z2 = clickableSpan instanceof C10053Zy1;
        View view = this.f59428q;
        if (z2 && (view instanceof TextView)) {
            C10053Zy1 c10053Zy1 = (C10053Zy1) clickableSpan;
            c10053Zy1.f19729b = z;
            AbstractC10379bz0.m10863o(view, "null cannot be cast to non-null type android.widget.TextView");
            c10053Zy1.f19730c = ((TextView) view).getHighlightColor();
            view.invalidate();
            return;
        }
        if (view instanceof PreparedLayoutTextView) {
            if (z) {
                AbstractC10379bz0.m10863o(view, "null cannot be cast to non-null type com.facebook.react.views.text.PreparedLayoutTextView");
                ((PreparedLayoutTextView) view).m16257c(m3434a.f5566b, m3434a.f5567c);
            } else {
                AbstractC10379bz0.m10863o(view, "null cannot be cast to non-null type com.facebook.react.views.text.PreparedLayoutTextView");
                ((PreparedLayoutTextView) view).m16255a();
            }
        }
    }
}

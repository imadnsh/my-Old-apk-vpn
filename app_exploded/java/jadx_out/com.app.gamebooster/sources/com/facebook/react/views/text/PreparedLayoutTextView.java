package com.facebook.react.views.text;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC12586pY0;
import p000.AbstractC13019s81;
import p000.AbstractC13935xn2;
import p000.AbstractC8539yz;
import p000.AbstractC8978Ga2;
import p000.C0134C2;
import p000.C10987fk0;
import p000.C12994s00;
import p000.C13031sC1;
import p000.C14108yr1;
import p000.C6732i1;
import p000.C8661Ad1;
import p000.EnumC9749Uh1;
import p000.GD0;
import p000.InterfaceC10544cz1;
import p000.InterfaceC7539kV;
import p000.JC1;

@InterfaceC7539kV
@Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002:\u0002 !R.\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR*\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u001c8G¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, m32050d2 = {"Lcom/facebook/react/views/text/PreparedLayoutTextView;", "Landroid/view/ViewGroup;", "Lcz1;", "Lcom/facebook/react/views/text/PreparedLayout;", "value", "c", "Lcom/facebook/react/views/text/PreparedLayout;", "getPreparedLayout", "()Lcom/facebook/react/views/text/PreparedLayout;", "setPreparedLayout", "(Lcom/facebook/react/views/text/PreparedLayout;)V", "preparedLayout", "LUh1;", "d", "LUh1;", "getOverflow", "()LUh1;", "setOverflow", "(LUh1;)V", "overflow", "", "e", "Ljava/lang/Integer;", "getSelectionColor", "()Ljava/lang/Integer;", "setSelectionColor", "(Ljava/lang/Integer;)V", "selectionColor", "", "getText", "()Ljava/lang/CharSequence;", "text", "yr1", "Ad1", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class PreparedLayoutTextView extends ViewGroup implements InterfaceC10544cz1 {

    /* renamed from: f */
    public static final Paint f26855f = new Paint();

    /* renamed from: a */
    public Object f26856a;

    /* renamed from: b */
    public C8661Ad1 f26857b;

    /* renamed from: c, reason: from kotlin metadata */
    public PreparedLayout preparedLayout;

    /* renamed from: d, reason: from kotlin metadata */
    public EnumC9749Uh1 overflow;

    /* renamed from: e, reason: from kotlin metadata */
    public Integer selectionColor;

    /* renamed from: a */
    public final void m16255a() {
        this.f26857b = null;
        invalidate();
    }

    /* renamed from: b */
    public final Object m16256b(int i, int i2, Class cls) {
        float paragraphRight;
        float f;
        int paddingLeft = i - getPaddingLeft();
        int paddingTop = getPaddingTop();
        PreparedLayout preparedLayout = this.preparedLayout;
        int m29576l0 = i2 - (paddingTop + (preparedLayout != null ? C10987fk0.m29576l0(preparedLayout.f26854c) : 0));
        PreparedLayout preparedLayout2 = this.preparedLayout;
        int i3 = -1;
        if (preparedLayout2 != null) {
            Layout layout = preparedLayout2.f26852a;
            int lineForVertical = layout.getLineForVertical(m29576l0);
            if (layout.getAlignment() == Layout.Alignment.ALIGN_CENTER) {
                f = layout.getLineLeft(lineForVertical);
                paragraphRight = layout.getLineRight(lineForVertical);
            } else {
                boolean z = layout.getParagraphDirection(lineForVertical) == -1;
                float width = z ? layout.getWidth() - layout.getLineMax(lineForVertical) : layout.getParagraphLeft(lineForVertical);
                paragraphRight = z ? layout.getParagraphRight(lineForVertical) : layout.getLineMax(lineForVertical);
                f = width;
            }
            float f2 = paddingLeft;
            if (f2 >= f && f2 <= paragraphRight) {
                try {
                    i3 = layout.getOffsetForHorizontal(lineForVertical, f2);
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            }
        }
        if (i3 >= 0) {
            CharSequence text = getText();
            Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
            if (spanned != null) {
                Object[] spans = spanned.getSpans(i3, i3, cls);
                AbstractC10379bz0.m10862n(spans);
                if (spans.length != 0) {
                    if (spans.length > 2) {
                        throw new IllegalStateException("Check failed.");
                    }
                    C6732i1 m33297y = AbstractC12586pY0.m33297y(spans);
                    while (m33297y.hasNext()) {
                        Object next = m33297y.next();
                        int spanFlags = spanned.getSpanFlags(next);
                        int i4 = spanFlags & 18;
                        int spanStart = (i4 == 0 && (spanFlags & 17) == 0) ? spanned.getSpanStart(next) + 1 : spanned.getSpanStart(next);
                        int spanEnd = (i4 == 0 && (spanFlags & 34) == 0) ? spanned.getSpanEnd(next) - 1 : spanned.getSpanEnd(next);
                        if (i3 >= spanStart && i3 <= spanEnd) {
                            return next;
                        }
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: c */
    public final void m16257c(int i, int i2) {
        PreparedLayout preparedLayout = this.preparedLayout;
        if (preparedLayout == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Layout layout = preparedLayout.f26852a;
        if (i < 0 || i2 > layout.getText().length() || i >= i2) {
            int length = layout.getText().length();
            StringBuilder m2533o = GD0.m2533o(i, "setSelection start and end are not in valid range. start: ", i2, ", end: ", ", text length: ");
            m2533o.append(length);
            throw new IllegalArgumentException(m2533o.toString());
        }
        C8661Ad1 c8661Ad1 = this.f26857b;
        if (c8661Ad1 == null) {
            Path path = new Path();
            layout.getSelectionPath(i, i2, path);
            C8661Ad1 c8661Ad12 = new C8661Ad1();
            c8661Ad12.f373a = i;
            c8661Ad12.f374b = i2;
            c8661Ad12.f375c = path;
            this.f26857b = c8661Ad12;
        } else {
            c8661Ad1.f373a = i;
            c8661Ad1.f374b = i2;
            layout.getSelectionPath(i, i2, (Path) c8661Ad1.f375c);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        AbstractC10379bz0.m10865q(motionEvent, "event");
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        AbstractC10379bz0.m10865q(keyEvent, "event");
        C0134C2 m35845e = AbstractC13935xn2.m35845e(this);
        return ((m35845e instanceof JC1) && ((JC1) m35845e).m34842m(keyEvent)) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.facebook.react", this, me);
        return super.dispatchTouchEvent(me);
    }

    public final EnumC9749Uh1 getOverflow() {
        return this.overflow;
    }

    public final PreparedLayout getPreparedLayout() {
        return this.preparedLayout;
    }

    public final Integer getSelectionColor() {
        return this.selectionColor;
    }

    @InterfaceC7539kV
    public final CharSequence getText() {
        Layout layout;
        PreparedLayout preparedLayout = this.preparedLayout;
        if (preparedLayout == null || (layout = preparedLayout.f26852a) == null) {
            return null;
        }
        return layout.getText();
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int m34061D;
        AbstractC10379bz0.m10865q(canvas, "canvas");
        if (this.overflow != EnumC9749Uh1.f15649b) {
            AbstractC8978Ga2.m2712p(this, canvas);
        }
        super.onDraw(canvas);
        float paddingLeft = getPaddingLeft();
        float paddingTop = getPaddingTop();
        PreparedLayout preparedLayout = this.preparedLayout;
        canvas.translate(paddingLeft, paddingTop + (preparedLayout != null ? preparedLayout.f26854c : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        PreparedLayout preparedLayout2 = this.preparedLayout;
        Layout layout = preparedLayout2 != null ? preparedLayout2.f26852a : null;
        if (layout != null) {
            C8661Ad1 c8661Ad1 = this.f26857b;
            Paint paint = f26855f;
            if (c8661Ad1 != null) {
                Integer num = this.selectionColor;
                if (num != null) {
                    m34061D = num.intValue();
                } else {
                    Context context = getContext();
                    AbstractC10379bz0.m10864p(context, "getContext(...)");
                    m34061D = AbstractC13019s81.m34061D(context);
                }
                paint.setColor(m34061D);
            }
            if (Build.VERSION.SDK_INT >= 34) {
                C8661Ad1 c8661Ad12 = this.f26857b;
                C14108yr1.f61450a.m36220a(layout, canvas, c8661Ad12 != null ? (Path) c8661Ad12.f375c : null, paint);
            } else {
                C8661Ad1 c8661Ad13 = this.f26857b;
                layout.draw(canvas, c8661Ad13 != null ? (Path) c8661Ad13.f375c : null, paint, 0);
            }
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        if (!((Collection) this.f26856a).isEmpty() && !z) {
            m16255a();
        }
        super.onFocusChanged(z, i, rect);
        C0134C2 m35845e = AbstractC13935xn2.m35845e(this);
        if (m35845e == null || !(m35845e instanceof JC1)) {
            return;
        }
        ((JC1) m35845e).m34845r(z, i, rect);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.List] */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC10379bz0.m10865q(motionEvent, "event");
        if (!isEnabled() || this.f26856a.isEmpty()) {
            return super.onTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 3) {
            m16255a();
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) m16256b((int) motionEvent.getX(), (int) motionEvent.getY(), ClickableSpan.class);
        if (clickableSpan == null) {
            m16255a();
            return super.onTouchEvent(motionEvent);
        }
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                return true;
            }
            m16255a();
            clickableSpan.onClick(this);
            return true;
        }
        PreparedLayout preparedLayout = this.preparedLayout;
        if (preparedLayout == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Layout layout = preparedLayout.f26852a;
        CharSequence text = layout.getText();
        AbstractC10379bz0.m10863o(text, "null cannot be cast to non-null type android.text.Spanned");
        int spanStart = ((Spanned) text).getSpanStart(clickableSpan);
        CharSequence text2 = layout.getText();
        AbstractC10379bz0.m10863o(text2, "null cannot be cast to non-null type android.text.Spanned");
        m16257c(spanStart, ((Spanned) text2).getSpanEnd(clickableSpan));
        return true;
    }

    @Override // p000.InterfaceC10544cz1
    public final int reactTagForTouch(float f, float f2) {
        C13031sC1 c13031sC1 = (C13031sC1) m16256b(C10987fk0.m29576l0(f), C10987fk0.m29576l0(f2), C13031sC1.class);
        return c13031sC1 != null ? c13031sC1.f56796a : getId();
    }

    public final void setOverflow(EnumC9749Uh1 enumC9749Uh1) {
        AbstractC10379bz0.m10865q(enumC9749Uh1, "value");
        if (this.overflow != enumC9749Uh1) {
            this.overflow = enumC9749Uh1;
            invalidate();
        }
    }

    public final void setPreparedLayout(PreparedLayout preparedLayout) {
        CharSequence text;
        if (AbstractC10379bz0.m10859k(this.preparedLayout, preparedLayout)) {
            return;
        }
        C8661Ad1 c8661Ad1 = this.f26857b;
        if (c8661Ad1 != null) {
            if (preparedLayout != null) {
                Layout layout = preparedLayout.f26852a;
                PreparedLayout preparedLayout2 = this.preparedLayout;
                if (String.valueOf(preparedLayout2 != null ? preparedLayout2.f26852a.getText() : null).equals(layout.getText().toString())) {
                    layout.getSelectionPath(c8661Ad1.f373a, c8661Ad1.f374b, (Path) c8661Ad1.f375c);
                }
            }
            m16255a();
        }
        List list = C12994s00.f56619a;
        if (preparedLayout != null && (text = preparedLayout.f26852a.getText()) != null && (text instanceof Spanned)) {
            list = new ArrayList();
            int i = 0;
            while (i < text.length()) {
                Spanned spanned = (Spanned) text;
                int nextSpanTransition = spanned.nextSpanTransition(i, text.length(), ClickableSpan.class);
                Object[] spans = spanned.getSpans(i, nextSpanTransition, ClickableSpan.class);
                AbstractC10379bz0.m10864p(spans, "getSpans(...)");
                AbstractC8539yz.m36253y0(list, spans);
                i = nextSpanTransition;
            }
        }
        this.f26856a = list;
        this.preparedLayout = preparedLayout;
        invalidate();
    }

    public final void setSelectionColor(Integer num) {
        this.selectionColor = num;
    }
}

package androidx.media3.p004ui;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import androidx.media3.common.text.Cue;
import androidx.media3.common.text.LanguageFeatureSpan;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p000.AbstractC10393c32;
import p000.C12483os2;
import p000.C8466xu;
import p000.C8534yu;
import p000.InterfaceC10230b32;

@UnstableApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class SubtitleView extends FrameLayout {

    /* renamed from: a */
    public List f21301a;

    /* renamed from: b */
    public C8534yu f21302b;

    /* renamed from: c */
    public float f21303c;

    /* renamed from: d */
    public float f21304d;

    /* renamed from: e */
    public boolean f21305e;

    /* renamed from: f */
    public boolean f21306f;

    /* renamed from: g */
    public int f21307g;

    /* renamed from: h */
    public InterfaceC10230b32 f21308h;

    /* renamed from: i */
    public View f21309i;

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21301a = Collections.EMPTY_LIST;
        this.f21302b = C8534yu.f61484g;
        this.f21303c = 0.0533f;
        this.f21304d = 0.08f;
        this.f21305e = true;
        this.f21306f = true;
        C8466xu c8466xu = new C8466xu(context, 0);
        this.f21308h = c8466xu;
        this.f21309i = c8466xu;
        addView(c8466xu);
        this.f21307g = 1;
    }

    private List<Cue> getCuesWithStylingPreferencesApplied() {
        if (this.f21305e && this.f21306f) {
            return this.f21301a;
        }
        ArrayList arrayList = new ArrayList(this.f21301a.size());
        for (int i = 0; i < this.f21301a.size(); i++) {
            Cue.Builder buildUpon = ((Cue) this.f21301a.get(i)).buildUpon();
            if (!this.f21305e) {
                buildUpon.clearWindowColor();
                if (buildUpon.getText() instanceof Spanned) {
                    if (!(buildUpon.getText() instanceof Spannable)) {
                        buildUpon.setText(SpannableString.valueOf(buildUpon.getText()));
                    }
                    Spannable spannable = (Spannable) Assertions.checkNotNull(buildUpon.getText());
                    for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                        if (!(obj instanceof LanguageFeatureSpan)) {
                            spannable.removeSpan(obj);
                        }
                    }
                }
                AbstractC10393c32.m10943a(buildUpon);
            } else if (!this.f21306f) {
                AbstractC10393c32.m10943a(buildUpon);
            }
            arrayList.add(buildUpon.build());
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private C8534yu getUserCaptionStyle() {
        CaptioningManager captioningManager;
        boolean isInEditMode = isInEditMode();
        C8534yu c8534yu = C8534yu.f61484g;
        if (isInEditMode || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return c8534yu;
        }
        CaptioningManager.CaptionStyle userStyle = captioningManager.getUserStyle();
        if (Util.SDK_INT >= 21) {
            return new C8534yu(userStyle.hasForegroundColor() ? userStyle.foregroundColor : -1, userStyle.hasBackgroundColor() ? userStyle.backgroundColor : -16777216, userStyle.hasWindowColor() ? userStyle.windowColor : 0, userStyle.hasEdgeType() ? userStyle.edgeType : 0, userStyle.hasEdgeColor() ? userStyle.edgeColor : -1, userStyle.getTypeface());
        }
        return new C8534yu(userStyle.foregroundColor, userStyle.backgroundColor, 0, userStyle.edgeType, userStyle.edgeColor, userStyle.getTypeface());
    }

    private <T extends View & InterfaceC10230b32> void setView(T t) {
        removeView(this.f21309i);
        View view = this.f21309i;
        if (view instanceof C12483os2) {
            ((C12483os2) view).f54369b.destroy();
        }
        this.f21309i = t;
        this.f21308h = t;
        addView(t);
    }

    /* renamed from: a */
    public final void m10249a() {
        setStyle(getUserCaptionStyle());
    }

    /* renamed from: b */
    public final void m10250b() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    /* renamed from: c */
    public final void m10251c() {
        this.f21308h.mo10541a(getCuesWithStylingPreferencesApplied(), this.f21302b, this.f21303c, this.f21304d);
    }

    public void setApplyEmbeddedFontSizes(boolean z) {
        this.f21306f = z;
        m10251c();
    }

    public void setApplyEmbeddedStyles(boolean z) {
        this.f21305e = z;
        m10251c();
    }

    public void setBottomPaddingFraction(float f) {
        this.f21304d = f;
        m10251c();
    }

    public void setCues(List<Cue> list) {
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        this.f21301a = list;
        m10251c();
    }

    public void setFractionalTextSize(float f) {
        this.f21303c = f;
        m10251c();
    }

    public void setStyle(C8534yu c8534yu) {
        this.f21302b = c8534yu;
        m10251c();
    }

    public void setViewType(int i) {
        if (this.f21307g == i) {
            return;
        }
        if (i == 1) {
            setView(new C8466xu(getContext(), 0));
        } else {
            if (i != 2) {
                throw new IllegalArgumentException();
            }
            setView(new C12483os2(getContext()));
        }
        this.f21307g = i;
    }
}

package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.ImageView;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;

/* renamed from: vO1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13545vO1 extends TC1 {

    /* renamed from: a */
    public EnumC13382uO1 f59032a;

    /* renamed from: b */
    public EnumC12567pO1 f59033b;

    /* renamed from: c */
    public Integer f59034c;

    /* renamed from: d */
    public Integer f59035d;

    /* renamed from: e */
    public Integer f59036e;

    /* renamed from: f */
    public Integer f59037f;

    /* renamed from: g */
    public String f59038g;

    /* renamed from: h */
    public boolean f59039h;

    /* renamed from: i */
    public boolean f59040i;

    /* renamed from: j */
    public boolean f59041j;

    /* renamed from: k */
    public C12555pI1 f59042k;

    /* renamed from: l */
    public boolean f59043l;

    /* renamed from: m */
    public final int f59044m;

    public C13545vO1(S92 s92) {
        super(s92);
        this.f59032a = EnumC13382uO1.f58407a;
        this.f59033b = EnumC12567pO1.f54791a;
        this.f59038g = "";
        this.f59039h = true;
        this.f59041j = true;
        this.f59044m = LV1.m4350F(this);
    }

    private final C10442cN1 getHeaderConfig() {
        ViewParent parent = getParent();
        if (parent instanceof C11258hN1) {
            return ((C11258hN1) parent).getConfig();
        }
        return null;
    }

    private final C10116aN1 getScreenStackFragment() {
        C10442cN1 headerConfig = getHeaderConfig();
        if (headerConfig != null) {
            return headerConfig.getScreenFragment();
        }
        return null;
    }

    /* renamed from: i */
    public static void m35125i(C13545vO1 c13545vO1, C8359wI c8359wI) {
        C10116aN1 screenStackFragment;
        C8359wI c8359wI2;
        AbstractC10379bz0.m10865q(c8359wI, "newSearchView");
        if (c13545vO1.f59042k == null) {
            C12555pI1 c12555pI1 = new C12555pI1(3, false);
            c12555pI1.f54706b = c8359wI;
            c13545vO1.f59042k = c12555pI1;
        }
        c13545vO1.m35134s();
        if (!c13545vO1.f59040i || (screenStackFragment = c13545vO1.getScreenStackFragment()) == null || (c8359wI2 = screenStackFragment.f20000n) == null) {
            return;
        }
        c8359wI2.setIconified(false);
        c8359wI2.requestFocusFromTouch();
    }

    /* renamed from: k */
    public static void m35126k(C13545vO1 c13545vO1) {
        c13545vO1.m35133r(new C12848r52(c13545vO1.f59044m, c13545vO1.getId(), 20));
        c13545vO1.setToolbarElementsVisibility(0);
    }

    /* renamed from: l */
    public static void m35127l(C13545vO1 c13545vO1) {
        c13545vO1.m35133r(new C12848r52(c13545vO1.f59044m, c13545vO1.getId(), 22));
        c13545vO1.setToolbarElementsVisibility(8);
    }

    private final void setSearchViewListeners(HO1 ho1) {
        ho1.setOnQueryTextListener(new C0941O5(this, 28));
        ho1.setOnQueryTextFocusChangeListener(new ViewOnFocusChangeListenerC0389Fx(this, 2));
        ho1.setOnCloseListener(new WX0(this, 13));
        ho1.setOnSearchClickListener(new ViewOnClickListenerC7924pv(this, 19));
    }

    private final void setToolbarElementsVisibility(int i) {
        C11258hN1 c11258hN1;
        int i2 = 0;
        int configSubviewsCount = getHeaderConfig() != null ? r0.getConfigSubviewsCount() - 1 : 0;
        if (configSubviewsCount < 0) {
            return;
        }
        while (true) {
            C10442cN1 headerConfig = getHeaderConfig();
            if (headerConfig != null) {
                Object obj = headerConfig.f22454g.get(i2);
                AbstractC10379bz0.m10864p(obj, "get(...)");
                c11258hN1 = (C11258hN1) obj;
            } else {
                c11258hN1 = null;
            }
            if ((c11258hN1 != null ? c11258hN1.getType() : null) != EnumC11095gN1.f45568e && c11258hN1 != null) {
                c11258hN1.setVisibility(i);
            }
            if (i2 == configSubviewsCount) {
                return;
            } else {
                i2++;
            }
        }
    }

    public final EnumC12567pO1 getAutoCapitalize() {
        return this.f59033b;
    }

    public final boolean getAutoFocus() {
        return this.f59040i;
    }

    public final Integer getHeaderIconColor() {
        return this.f59036e;
    }

    public final Integer getHintTextColor() {
        return this.f59037f;
    }

    public final EnumC13382uO1 getInputType() {
        return this.f59032a;
    }

    public final String getPlaceholder() {
        return this.f59038g;
    }

    public final boolean getShouldOverrideBackButton() {
        return this.f59039h;
    }

    public final boolean getShouldShowHintSearchIcon() {
        return this.f59041j;
    }

    public final Integer getTextColor() {
        return this.f59034c;
    }

    public final Integer getTintColor() {
        return this.f59035d;
    }

    /* renamed from: m */
    public final void m35128m() {
        C8359wI c8359wI;
        C10116aN1 screenStackFragment = getScreenStackFragment();
        if (screenStackFragment == null || (c8359wI = screenStackFragment.f20000n) == null) {
            return;
        }
        c8359wI.clearFocus();
    }

    /* renamed from: n */
    public final void m35129n() {
        C8359wI c8359wI;
        C10116aN1 screenStackFragment = getScreenStackFragment();
        if (screenStackFragment == null || (c8359wI = screenStackFragment.f20000n) == null) {
            return;
        }
        c8359wI.m3090r("");
        c8359wI.setIconified(true);
    }

    /* renamed from: o */
    public final void m35130o() {
        C8359wI c8359wI;
        C10116aN1 screenStackFragment = getScreenStackFragment();
        if (screenStackFragment == null || (c8359wI = screenStackFragment.f20000n) == null) {
            return;
        }
        c8359wI.m3090r("");
    }

    @Override // p000.TC1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C10116aN1 screenStackFragment = getScreenStackFragment();
        if (screenStackFragment != null) {
            screenStackFragment.f20001o = new C11599jV0(this, 26);
        }
    }

    /* renamed from: p */
    public final void m35131p() {
        C8359wI c8359wI;
        C10116aN1 screenStackFragment = getScreenStackFragment();
        if (screenStackFragment == null || (c8359wI = screenStackFragment.f20000n) == null) {
            return;
        }
        c8359wI.setIconified(false);
        c8359wI.requestFocusFromTouch();
    }

    /* renamed from: q */
    public final void m35132q(String str) {
        C10116aN1 screenStackFragment;
        C8359wI c8359wI;
        if (str == null || (screenStackFragment = getScreenStackFragment()) == null || (c8359wI = screenStackFragment.f20000n) == null) {
            return;
        }
        c8359wI.setText(str);
    }

    /* renamed from: r */
    public final void m35133r(AbstractC10552d20 abstractC10552d20) {
        Context context = getContext();
        AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher m4412z = LV1.m4412z((ReactContext) context, getId());
        if (m4412z != null) {
            m4412z.mo85g(abstractC10552d20);
        }
    }

    /* renamed from: s */
    public final void m35134s() {
        Integer num;
        EditText m33200k;
        ColorStateList textColors;
        C10116aN1 screenStackFragment = getScreenStackFragment();
        Integer num2 = null;
        C8359wI c8359wI = screenStackFragment != null ? screenStackFragment.f20000n : null;
        if (c8359wI != null) {
            if (!this.f59043l) {
                setSearchViewListeners(c8359wI);
                this.f59043l = true;
            }
            c8359wI.setInputType(this.f59032a.mo33530a(this.f59033b));
            C12555pI1 c12555pI1 = this.f59042k;
            if (c12555pI1 != null) {
                Integer num3 = this.f59034c;
                Integer num4 = (Integer) c12555pI1.f54707c;
                if (num3 != null) {
                    if (num4 == null) {
                        EditText m33200k2 = c12555pI1.m33200k();
                        if (m33200k2 != null && (textColors = m33200k2.getTextColors()) != null) {
                            num2 = Integer.valueOf(textColors.getDefaultColor());
                        }
                        c12555pI1.f54707c = num2;
                    }
                    EditText m33200k3 = c12555pI1.m33200k();
                    if (m33200k3 != null) {
                        m33200k3.setTextColor(num3.intValue());
                    }
                } else if (num4 != null && (m33200k = c12555pI1.m33200k()) != null) {
                    m33200k.setTextColor(num4.intValue());
                }
            }
            C12555pI1 c12555pI12 = this.f59042k;
            if (c12555pI12 != null) {
                Integer num5 = this.f59035d;
                Drawable drawable = (Drawable) c12555pI12.f54708d;
                if (num5 != null) {
                    if (drawable == null) {
                        c12555pI12.f54708d = ((C8359wI) c12555pI12.f54706b).findViewById(2131362506).getBackground();
                    }
                    ((C8359wI) c12555pI12.f54706b).findViewById(2131362506).setBackgroundColor(num5.intValue());
                } else if (drawable != null) {
                    ((C8359wI) c12555pI12.f54706b).findViewById(2131362506).setBackground(drawable);
                }
            }
            C12555pI1 c12555pI13 = this.f59042k;
            if (c12555pI13 != null) {
                Integer num6 = this.f59036e;
                C8359wI c8359wI2 = (C8359wI) c12555pI13.f54706b;
                if (num6 != null) {
                    int intValue = num6.intValue();
                    ((ImageView) c8359wI2.findViewById(2131362501)).setColorFilter(intValue);
                    ((ImageView) c8359wI2.findViewById(2131362502)).setColorFilter(intValue);
                }
            }
            C12555pI1 c12555pI14 = this.f59042k;
            if (c12555pI14 != null && (num = this.f59037f) != null) {
                int intValue2 = num.intValue();
                EditText m33200k4 = c12555pI14.m33200k();
                if (m33200k4 != null) {
                    m33200k4.setHintTextColor(intValue2);
                }
            }
            C12555pI1 c12555pI15 = this.f59042k;
            if (c12555pI15 != null) {
                String str = this.f59038g;
                boolean z = this.f59041j;
                AbstractC10379bz0.m10865q(str, "placeholder");
                if (z) {
                    ((C8359wI) c12555pI15.f54706b).setQueryHint(str);
                } else {
                    EditText m33200k5 = c12555pI15.m33200k();
                    if (m33200k5 != null) {
                        m33200k5.setHint(str);
                    }
                }
            }
            c8359wI.setOverrideBackAction(this.f59039h);
        }
    }

    public final void setAutoCapitalize(EnumC12567pO1 enumC12567pO1) {
        AbstractC10379bz0.m10865q(enumC12567pO1, "<set-?>");
        this.f59033b = enumC12567pO1;
    }

    public final void setAutoFocus(boolean z) {
        this.f59040i = z;
    }

    public final void setHeaderIconColor(Integer num) {
        this.f59036e = num;
    }

    public final void setHintTextColor(Integer num) {
        this.f59037f = num;
    }

    public final void setInputType(EnumC13382uO1 enumC13382uO1) {
        AbstractC10379bz0.m10865q(enumC13382uO1, "<set-?>");
        this.f59032a = enumC13382uO1;
    }

    public final void setPlaceholder(String str) {
        AbstractC10379bz0.m10865q(str, "<set-?>");
        this.f59038g = str;
    }

    public final void setShouldOverrideBackButton(boolean z) {
        this.f59039h = z;
    }

    public final void setShouldShowHintSearchIcon(boolean z) {
        this.f59041j = z;
    }

    public final void setTextColor(Integer num) {
        this.f59034c = num;
    }

    public final void setTintColor(Integer num) {
        this.f59035d = num;
    }
}

package p000;

import android.R;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.text.method.QwertyKeyListener;
import android.view.DragEvent;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.mediationsdk.C5142d;
import com.ironsource.mediationsdk.demandOnly.InterfaceC5145b;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: sz1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13155sz1 extends C8115sf {

    /* renamed from: O */
    public static final QwertyKeyListener f57456O;

    /* renamed from: A */
    public String f57457A;

    /* renamed from: B */
    public int f57458B;

    /* renamed from: C */
    public int f57459C;

    /* renamed from: D */
    public boolean f57460D;

    /* renamed from: E */
    public boolean f57461E;

    /* renamed from: F */
    public boolean f57462F;

    /* renamed from: G */
    public boolean f57463G;

    /* renamed from: H */
    public String f57464H;

    /* renamed from: I */
    public EnumC9749Uh1 f57465I;

    /* renamed from: J */
    public InterfaceC13159t02 f57466J;

    /* renamed from: K */
    public boolean f57467K;

    /* renamed from: L */
    public EventDispatcher f57468L;

    /* renamed from: M */
    public C12666pz1 f57469M;

    /* renamed from: N */
    public String f57470N;

    /* renamed from: g */
    public final InputMethodManager f57471g;

    /* renamed from: h */
    public final String f57472h;

    /* renamed from: i */
    public boolean f57473i;

    /* renamed from: j */
    public final int f57474j;

    /* renamed from: k */
    public final int f57475k;

    /* renamed from: l */
    public int f57476l;

    /* renamed from: m */
    public CopyOnWriteArrayList f57477m;

    /* renamed from: n */
    public int f57478n;

    /* renamed from: o */
    public boolean f57479o;

    /* renamed from: p */
    public String f57480p;

    /* renamed from: q */
    public List f57481q;

    /* renamed from: r */
    public boolean f57482r;

    /* renamed from: s */
    public IP1 f57483s;

    /* renamed from: t */
    public InterfaceC6483eF f57484t;

    /* renamed from: u */
    public IN1 f57485u;

    /* renamed from: v */
    public C12503oz1 f57486v;

    /* renamed from: w */
    public boolean f57487w;

    /* renamed from: x */
    public boolean f57488x;

    /* renamed from: y */
    public final U62 f57489y;

    /* renamed from: z */
    public boolean f57490z;

    static {
        QwertyKeyListener instanceForFullKeyboard = QwertyKeyListener.getInstanceForFullKeyboard();
        AbstractC10379bz0.m10864p(instanceForFullKeyboard, "getInstanceForFullKeyboard(...)");
        f57456O = instanceForFullKeyboard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13155sz1(S92 s92) {
        super(s92, null, 0);
        AbstractC10379bz0.m10865q(s92, "context");
        this.f57472h = C13155sz1.class.getSimpleName();
        this.f57458B = -1;
        this.f57459C = -1;
        this.f57465I = EnumC9749Uh1.f15649b;
        Object systemService = s92.getSystemService("input_method");
        AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        this.f57471g = (InputMethodManager) systemService;
        this.f57474j = getGravity() & 8388615;
        this.f57475k = getGravity() & 112;
        this.f57476l = 0;
        this.f57473i = false;
        this.f57482r = false;
        this.f57477m = null;
        this.f57478n = getInputType();
        if (this.f57486v == null) {
            this.f57486v = new C12503oz1();
        }
        this.f57485u = null;
        this.f57489y = new U62();
        m34519b();
        if (Build.VERSION.SDK_INT <= 27) {
            setLayerType(1, null);
        }
        AbstractC13935xn2.m35857q(this, new C12992rz1(this, isFocusable(), getImportantForAccessibility()));
        ActionModeCallbackC12829qz1 actionModeCallbackC12829qz1 = new ActionModeCallbackC12829qz1(this);
        setCustomSelectionActionModeCallback(actionModeCallbackC12829qz1);
        setCustomInsertionActionModeCallback(actionModeCallbackC12829qz1);
    }

    private final C12666pz1 getTextWatcherDelegator() {
        if (this.f57469M == null) {
            this.f57469M = new C12666pz1(this);
        }
        return this.f57469M;
    }

    @Override // android.widget.TextView
    public final void addTextChangedListener(TextWatcher textWatcher) {
        AbstractC10379bz0.m10865q(textWatcher, "watcher");
        if (this.f57477m == null) {
            this.f57477m = new CopyOnWriteArrayList();
            super.addTextChangedListener(getTextWatcherDelegator());
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f57477m;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(textWatcher);
        }
    }

    /* renamed from: b */
    public final void m34519b() {
        U62 u62 = this.f57489y;
        setTextSize(0, u62.m7268a());
        float m7269b = u62.m7269b();
        if (Float.isNaN(m7269b)) {
            return;
        }
        setLetterSpacing(m7269b);
    }

    /* renamed from: c */
    public final int m34520c(int i) {
        int length;
        if (getText() == null) {
            length = 0;
        } else {
            Editable text = getText();
            if (text == null) {
                throw new IllegalStateException("Required value was null.");
            }
            length = text.length();
        }
        return (int) Math.max(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, Math.min(i, length));
    }

    /* renamed from: d */
    public final void m34521d() {
        if (Build.VERSION.SDK_INT > 28 || !isInTouchMode()) {
            clearFocus();
        } else {
            View rootView = getRootView();
            AbstractC10379bz0.m10863o(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) rootView;
            int descendantFocusability = viewGroup.getDescendantFocusability();
            viewGroup.setDescendantFocusability(393216);
            clearFocus();
            viewGroup.setDescendantFocusability(descendantFocusability);
        }
        this.f57471g.hideSoftInputFromWindow(getWindowToken(), 0);
    }

    /* renamed from: e */
    public final boolean m34522e() {
        return (getInputType() & 131072) != 0;
    }

    /* renamed from: f */
    public final void m34523f(int i, int i2) {
        if (i == -1 || i2 == -1) {
            return;
        }
        super.setSelection(m34520c(i), m34520c(i2));
    }

    public final void finalize() {
        C6769ib c6769ib = AbstractC10575d92.f43181a;
        AbstractC10575d92.f43182b.remove(Integer.valueOf(getId()));
    }

    /* renamed from: g */
    public final void m34524g(FC1 fc1) {
        U62 u62;
        boolean z;
        if ((getInputType() & 144) == 0 || !AbstractC10379bz0.m10859k(getText(), fc1.f4089a)) {
            int i = fc1.f4090b;
            Spannable spannable = fc1.f4089a;
            if (i >= this.f57476l) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannable);
                Editable text = getText();
                if (text == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                boolean z2 = false;
                Object[] spans = text.getSpans(0, length(), Object.class);
                int length = spans.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    Object obj = spans[i2];
                    int spanFlags = text.getSpanFlags(obj);
                    boolean z3 = (spanFlags & 33) != 33 ? z2 : true;
                    if (obj instanceof InterfaceC11072gC1) {
                        text.removeSpan(obj);
                    }
                    if (z3) {
                        int spanStart = text.getSpanStart(obj);
                        int spanEnd = text.getSpanEnd(obj);
                        text.removeSpan(obj);
                        if (spanStart <= spannableStringBuilder.length() && spanEnd <= spannableStringBuilder.length()) {
                            int i3 = spanStart;
                            while (true) {
                                if (i3 >= spanEnd) {
                                    spannableStringBuilder.setSpan(obj, spanStart, spanEnd, spanFlags);
                                    break;
                                } else if (text.charAt(i3) != spannableStringBuilder.charAt(i3)) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                        }
                    }
                    i2++;
                    z2 = false;
                }
                C6732i1 m33297y = AbstractC12586pY0.m33297y(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C12826qy1.class));
                while (true) {
                    boolean hasNext = m33297y.hasNext();
                    u62 = this.f57489y;
                    if (!hasNext) {
                        break;
                    }
                    Object next = m33297y.next();
                    C12826qy1 c12826qy1 = (C12826qy1) next;
                    AbstractC10379bz0.m10865q(c12826qy1, "span");
                    if (c12826qy1.getSize() == u62.m7268a()) {
                        spannableStringBuilder.removeSpan(next);
                    }
                }
                C6732i1 m33297y2 = AbstractC12586pY0.m33297y(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C9729Ty1.class));
                while (m33297y2.hasNext()) {
                    Object next2 = m33297y2.next();
                    C9729Ty1 c9729Ty1 = (C9729Ty1) next2;
                    AbstractC10379bz0.m10865q(c9729Ty1, "span");
                    int backgroundColor = c9729Ty1.getBackgroundColor();
                    Integer m2672E = AbstractC8978Ga2.m2672E(this);
                    if (m2672E != null && backgroundColor == m2672E.intValue()) {
                        spannableStringBuilder.removeSpan(next2);
                    }
                }
                C6732i1 m33297y3 = AbstractC12586pY0.m33297y(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C14132yz1.class));
                while (m33297y3.hasNext()) {
                    Object next3 = m33297y3.next();
                    C14132yz1 c14132yz1 = (C14132yz1) next3;
                    AbstractC10379bz0.m10865q(c14132yz1, "span");
                    if (c14132yz1.getForegroundColor() == getCurrentTextColor()) {
                        spannableStringBuilder.removeSpan(next3);
                    }
                }
                C6732i1 m33297y4 = AbstractC12586pY0.m33297y(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C11235hC1.class));
                while (m33297y4.hasNext()) {
                    Object next4 = m33297y4.next();
                    if ((getPaintFlags() & 16) != 0) {
                        spannableStringBuilder.removeSpan(next4);
                    }
                }
                C6732i1 m33297y5 = AbstractC12586pY0.m33297y(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), MC1.class));
                while (m33297y5.hasNext()) {
                    Object next5 = m33297y5.next();
                    if ((getPaintFlags() & 8) != 0) {
                        spannableStringBuilder.removeSpan(next5);
                    }
                }
                C6732i1 m33297y6 = AbstractC12586pY0.m33297y(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C8162tI.class));
                while (m33297y6.hasNext()) {
                    Object next6 = m33297y6.next();
                    C8162tI c8162tI = (C8162tI) next6;
                    AbstractC10379bz0.m10865q(c8162tI, "span");
                    if (c8162tI.f57641a == u62.m7269b()) {
                        spannableStringBuilder.removeSpan(next6);
                    }
                }
                C6732i1 m33297y7 = AbstractC12586pY0.m33297y(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C8428xI.class));
                while (m33297y7.hasNext()) {
                    Object next7 = m33297y7.next();
                    C8428xI c8428xI = (C8428xI) next7;
                    AbstractC10379bz0.m10865q(c8428xI, "span");
                    int i4 = c8428xI.f60267a;
                    if (i4 == -1) {
                        i4 = 0;
                    }
                    if (i4 == this.f57459C && AbstractC10379bz0.m10859k(c8428xI.f60270d, this.f57457A)) {
                        int i5 = c8428xI.f60268b;
                        if (i5 == -1) {
                            i5 = 400;
                        }
                        if (i5 == this.f57458B && AbstractC10379bz0.m10859k(c8428xI.f60269c, getFontFeatureSettings())) {
                            spannableStringBuilder.removeSpan(next7);
                        }
                    }
                }
                this.f57479o = fc1.f4091c;
                this.f57467K = true;
                if (spannable.length() == 0) {
                    setText((CharSequence) null);
                    z = false;
                } else {
                    Editable text2 = getText();
                    if (text2 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    z = false;
                    text2.replace(0, length(), spannableStringBuilder);
                }
                this.f57467K = z;
                int breakStrategy = getBreakStrategy();
                int i6 = fc1.f4097i;
                if (breakStrategy != i6) {
                    setBreakStrategy(i6);
                }
                m34528k();
            }
        }
    }

    public final boolean getContainsImages() {
        return this.f57479o;
    }

    public final boolean getDisableFullscreenUI() {
        return this.f57482r;
    }

    public final boolean getDisableTextDiffing$ReactAndroid_release() {
        return this.f57467K;
    }

    public final List<String> getDragAndDropFilter() {
        return this.f57481q;
    }

    public final int getGravityHorizontal$ReactAndroid_release() {
        return getGravity() & 8388615;
    }

    public final int getGravityVertical$ReactAndroid_release() {
        return getGravity() & 112;
    }

    public final int getNativeEventCount() {
        return this.f57476l;
    }

    public final String getReturnKeyType() {
        return this.f57470N;
    }

    public final int getStagedInputType() {
        return this.f57478n;
    }

    public final InterfaceC13159t02 getStateWrapper() {
        return this.f57466J;
    }

    public final String getSubmitBehavior() {
        return this.f57480p;
    }

    /* renamed from: h */
    public final void m34525h() {
        InterfaceC6483eF interfaceC6483eF = this.f57484t;
        if (interfaceC6483eF != null) {
            C13357uC1 c13357uC1 = (C13357uC1) interfaceC6483eF;
            C13155sz1 c13155sz1 = c13357uC1.f58278a;
            int width = c13155sz1.getWidth();
            int height = c13155sz1.getHeight();
            if (c13155sz1.getLayout() != null) {
                width = c13155sz1.getCompoundPaddingRight() + c13155sz1.getLayout().getWidth() + c13155sz1.getCompoundPaddingLeft();
                height = c13155sz1.getCompoundPaddingBottom() + c13155sz1.getLayout().getHeight() + c13155sz1.getCompoundPaddingTop();
            }
            if (width != c13357uC1.f58281d || height != c13357uC1.f58282e) {
                c13357uC1.f58282e = height;
                c13357uC1.f58281d = width;
                EventDispatcher eventDispatcher = c13357uC1.f58279b;
                if (eventDispatcher != null) {
                    eventDispatcher.mo85g(new C10870ez1(AbstractC13263th0.m34702W(width), c13357uC1.f58280c, AbstractC13263th0.m34702W(height), c13155sz1.getId()));
                }
            }
        }
        ReactContext m4347C = LV1.m4347C(this);
        if (this.f57466J != null || m4347C.isBridgeless()) {
            return;
        }
        C13683wC1 c13683wC1 = new C13683wC1(this);
        UIManagerModule uIManagerModule = (UIManagerModule) m4347C.getNativeModule(UIManagerModule.class);
        if (uIManagerModule != null) {
            uIManagerModule.setViewLocalData(getId(), c13683wC1);
        }
    }

    /* renamed from: i */
    public final boolean m34526i() {
        boolean requestFocus = requestFocus(Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE, null);
        if (isInTouchMode() && getShowSoftInputOnFocus()) {
            this.f57471g.showSoftInput(this, 0);
        }
        return requestFocus;
    }

    @Override // android.widget.TextView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        AbstractC10379bz0.m10865q(drawable, "drawable");
        if (this.f57479o) {
            Editable text = getText();
            if (text == null) {
                throw new IllegalStateException("Required value was null.");
            }
            C6732i1 m33297y = AbstractC12586pY0.m33297y((H82[]) text.getSpans(0, text.length(), H82.class));
            while (m33297y.hasNext()) {
                if (((C11947le0) ((H82) m33297y.next())).f51688l == drawable) {
                    invalidate();
                }
            }
        }
        super.invalidateDrawable(drawable);
    }

    @Override // android.view.View
    public final boolean isLayoutRequested() {
        return false;
    }

    /* renamed from: j */
    public final boolean m34527j() {
        String str = this.f57480p;
        return str == null ? !m34522e() : str.equals("submit") || str.equals("blurAndSubmit");
    }

    /* renamed from: k */
    public final void m34528k() {
        if (this.f57466J == null || getId() == -1) {
            return;
        }
        Editable text = getText();
        boolean z = text == null || text.length() == 0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (text != null && !z) {
            try {
                spannableStringBuilder.append(text.subSequence(0, text.length()));
            } catch (IndexOutOfBoundsException e) {
                ReactSoftExceptionLogger.logSoftException(this.f57472h, e);
            }
        }
        if (z) {
            if (getHint() != null) {
                CharSequence hint = getHint();
                AbstractC10379bz0.m10864p(hint, "getHint(...)");
                if (hint.length() > 0) {
                    spannableStringBuilder.append(getHint());
                }
            }
            if (AbstractC10351bp2.m10730b(this) != 2) {
                spannableStringBuilder.append((CharSequence) "I");
            }
        }
        U62 u62 = this.f57489y;
        spannableStringBuilder.setSpan(new C12826qy1(u62.m7268a()), 0, spannableStringBuilder.length(), 16711698);
        spannableStringBuilder.setSpan(new C14132yz1(getCurrentTextColor()), 0, spannableStringBuilder.length(), 16711698);
        Integer m2672E = AbstractC8978Ga2.m2672E(this);
        if (m2672E != null && m2672E.intValue() != 0) {
            spannableStringBuilder.setSpan(new C9729Ty1(m2672E.intValue()), 0, spannableStringBuilder.length(), 16711698);
        }
        if ((getPaintFlags() & 16) != 0) {
            spannableStringBuilder.setSpan(new C11235hC1(), 0, spannableStringBuilder.length(), 16711698);
        }
        if ((getPaintFlags() & 8) != 0) {
            spannableStringBuilder.setSpan(new MC1(), 0, spannableStringBuilder.length(), 16711698);
        }
        float m7269b = u62.m7269b();
        if (!Float.isNaN(m7269b)) {
            spannableStringBuilder.setSpan(new C8162tI(m7269b), 0, spannableStringBuilder.length(), 16711698);
        }
        if (this.f57459C != -1 || this.f57458B != -1 || this.f57457A != null || getFontFeatureSettings() != null) {
            int i = this.f57459C;
            int i2 = this.f57458B;
            String fontFeatureSettings = getFontFeatureSettings();
            String str = this.f57457A;
            AssetManager assets = getContext().getAssets();
            AbstractC10379bz0.m10864p(assets, "getAssets(...)");
            spannableStringBuilder.setSpan(new C8428xI(i, i2, fontFeatureSettings, str, assets), 0, spannableStringBuilder.length(), 16711698);
        }
        float m7270c = u62.m7270c();
        if (!Float.isNaN(m7270c)) {
            spannableStringBuilder.setSpan(new C8227uI(m7270c), 0, spannableStringBuilder.length(), 16711698);
        }
        spannableStringBuilder.setSpan(new CC1(new TextPaint(getPaint())), 0, spannableStringBuilder.length(), 18);
        C6769ib c6769ib = AbstractC10575d92.f43181a;
        AbstractC10575d92.f43182b.put(Integer.valueOf(getId()), spannableStringBuilder);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: l */
    public final void m34529l() {
        String str = this.f57470N;
        int i = 6;
        if (str != null) {
            switch (str.hashCode()) {
                case -1273775369:
                    if (str.equals("previous")) {
                        i = 7;
                        break;
                    }
                    break;
                case -906336856:
                    if (str.equals("search")) {
                        i = 3;
                        break;
                    }
                    break;
                case InterfaceC5145b.b.f36250g /* 3304 */:
                    if (str.equals("go")) {
                        i = 2;
                        break;
                    }
                    break;
                case 3089282:
                    str.equals("done");
                    break;
                case 3377907:
                    if (str.equals(C5142d.f36182D)) {
                        i = 5;
                        break;
                    }
                    break;
                case 3387192:
                    if (str.equals("none")) {
                        i = 1;
                        break;
                    }
                    break;
                case 3526536:
                    if (str.equals("send")) {
                        i = 4;
                        break;
                    }
                    break;
            }
        }
        if (this.f57482r) {
            i |= 33554432;
        }
        setImeOptions(i);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        setTextIsSelectable(true);
        m34523f(selectionStart, selectionEnd);
        if (this.f57479o) {
            Editable text = getText();
            if (text == null) {
                throw new IllegalStateException("Required value was null.");
            }
            C6732i1 m33297y = AbstractC12586pY0.m33297y((H82[]) text.getSpans(0, text.length(), H82.class));
            while (m33297y.hasNext()) {
                C1631Ye c1631Ye = ((C11947le0) ((H82) m33297y.next())).f51687k;
                ((C1757aX) c1631Ye.f18707c).m9276a(EnumC1690ZW.f19323o);
                c1631Ye.f18709e = true;
                c1631Ye.m8650d();
            }
        }
        if (this.f57460D && !this.f57462F) {
            m34526i();
        }
        this.f57462F = true;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        AbstractC10379bz0.m10865q(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        if (AbstractC1676ZI.m8939r() && ((JA1) AbstractC1676ZI.f19141f).enableFontScaleChangesUpdatingLayout()) {
            m34519b();
        }
    }

    @Override // p000.C8115sf, android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        AbstractC10379bz0.m10865q(editorInfo, "outAttrs");
        ReactContext m4347C = LV1.m4347C(this);
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (onCreateInputConnection != null && this.f57488x) {
            EventDispatcher eventDispatcher = this.f57468L;
            if (eventDispatcher == null) {
                throw new IllegalStateException("Required value was null.");
            }
            onCreateInputConnection = new C13318tz1((C1427VZ) onCreateInputConnection, m4347C, this, eventDispatcher);
        }
        if (m34522e()) {
            String str = this.f57480p;
            if ((str == null ? !m34522e() : str.equals("blurAndSubmit")) || m34527j()) {
                editorInfo.imeOptions &= -1073741825;
            }
        }
        return onCreateInputConnection;
    }

    @Override // p000.C8115sf, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f57479o) {
            Editable text = getText();
            if (text == null) {
                throw new IllegalStateException("Required value was null.");
            }
            C6732i1 m33297y = AbstractC12586pY0.m33297y((H82[]) text.getSpans(0, text.length(), H82.class));
            while (m33297y.hasNext()) {
                C1631Ye c1631Ye = ((C11947le0) ((H82) m33297y.next())).f51687k;
                ((C1757aX) c1631Ye.f18707c).m9276a(EnumC1690ZW.f19324p);
                c1631Ye.f18709e = false;
                c1631Ye.m8650d();
            }
        }
    }

    @Override // p000.C8115sf, android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        AbstractC10379bz0.m10865q(dragEvent, "event");
        List list = this.f57481q;
        if (list != null && dragEvent.getAction() == 1) {
            List list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (dragEvent.getClipDescription().hasMimeType((String) it.next())) {
                }
            }
            return false;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        AbstractC10379bz0.m10865q(canvas, "canvas");
        if (this.f57465I != EnumC9749Uh1.f15649b) {
            AbstractC8978Ga2.m2712p(this, canvas);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        if (this.f57479o) {
            Editable text = getText();
            if (text == null) {
                throw new IllegalStateException("Required value was null.");
            }
            C6732i1 m33297y = AbstractC12586pY0.m33297y((H82[]) text.getSpans(0, text.length(), H82.class));
            while (m33297y.hasNext()) {
                C1631Ye c1631Ye = ((C11947le0) ((H82) m33297y.next())).f51687k;
                ((C1757aX) c1631Ye.f18707c).m9276a(EnumC1690ZW.f19323o);
                c1631Ye.f18709e = true;
                c1631Ye.m8650d();
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        IP1 ip1;
        super.onFocusChanged(z, i, rect);
        if (!z || (ip1 = this.f57483s) == null || ip1 == null) {
            return;
        }
        ((C13357uC1) ip1).m34854a(getSelectionStart(), getSelectionEnd());
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        AbstractC10379bz0.m10865q(keyEvent, "event");
        if (i != 66 || m34522e()) {
            return super.onKeyUp(i, keyEvent);
        }
        this.f57471g.hideSoftInputFromWindow(getWindowToken(), 0);
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        m34525h();
        if (this.f57463G && isFocused()) {
            selectAll();
            this.f57463G = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        IN1 in1 = this.f57485u;
        if (in1 != null) {
            C13357uC1 c13357uC1 = (C13357uC1) in1;
            C13155sz1 c13155sz1 = c13357uC1.f58278a;
            if (c13357uC1.f58281d == i && c13357uC1.f58282e == i2) {
                return;
            }
            C13454uq1 c13454uq1 = C13054sN1.f56943k;
            C13054sN1 m8493B = AbstractC1609YI.m8493B(c13357uC1.f58280c, c13155sz1.getId(), EnumC13543vN1.f59026d, i, i2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0, c13155sz1.getWidth(), c13155sz1.getHeight());
            EventDispatcher eventDispatcher = c13357uC1.f58279b;
            if (eventDispatcher != null) {
                eventDispatcher.mo85g(m8493B);
            }
            c13357uC1.f58281d = i;
            c13357uC1.f58282e = i2;
        }
    }

    @Override // android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        IP1 ip1;
        super.onSelectionChanged(i, i2);
        if (this.f57483s == null || !hasFocus() || (ip1 = this.f57483s) == null) {
            return;
        }
        ((C13357uC1) ip1).m34854a(i, i2);
    }

    @Override // android.view.View
    public final void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        if (this.f57479o) {
            Editable text = getText();
            if (text == null) {
                throw new IllegalStateException("Required value was null.");
            }
            C6732i1 m33297y = AbstractC12586pY0.m33297y((H82[]) text.getSpans(0, text.length(), H82.class));
            while (m33297y.hasNext()) {
                C1631Ye c1631Ye = ((C11947le0) ((H82) m33297y.next())).f51687k;
                ((C1757aX) c1631Ye.f18707c).m9276a(EnumC1690ZW.f19324p);
                c1631Ye.f18709e = false;
                c1631Ye.m8650d();
            }
        }
    }

    @Override // p000.C8115sf, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            i = R.id.pasteAsPlainText;
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC10379bz0.m10865q(motionEvent, "ev");
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f57487w = true;
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (action == 2 && this.f57487w) {
            if (!canScrollVertically(-1) && !canScrollVertically(1) && !canScrollHorizontally(-1) && !canScrollHorizontally(1)) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            this.f57487w = false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public final void removeTextChangedListener(TextWatcher textWatcher) {
        AbstractC10379bz0.m10865q(textWatcher, "watcher");
        CopyOnWriteArrayList copyOnWriteArrayList = this.f57477m;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.remove(textWatcher);
            if (copyOnWriteArrayList.isEmpty()) {
                this.f57477m = null;
                super.removeTextChangedListener(getTextWatcherDelegator());
            }
        }
    }

    public final void setAllowFontScaling(boolean z) {
        U62 u62 = this.f57489y;
        if (u62.f15201a != z) {
            u62.f15201a = z;
            m34519b();
        }
    }

    public final void setAutoFocus(boolean z) {
        this.f57460D = z;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        AbstractC8978Ga2.m2699h0(this, Integer.valueOf(i));
    }

    public final void setBorderRadius(float f) {
        EnumC0252Dp enumC0252Dp = EnumC0252Dp.f2938a;
        AbstractC8978Ga2.m2703k0(this, (EnumC0252Dp) EnumC0252Dp.f2944g.get(0), Float.isNaN(f) ? null : new C11257hN0(AbstractC13263th0.m34702W(f), EnumC11420iN0.f47086a));
    }

    public final void setBorderStyle(String str) {
        EnumC0452Gp m7857l;
        if (str == null) {
            m7857l = null;
        } else {
            EnumC0452Gp.f5279a.getClass();
            m7857l = W81.m7857l(str);
        }
        AbstractC8978Ga2.m2705l0(this, m7857l);
    }

    public final void setContainsImages(boolean z) {
        this.f57479o = z;
    }

    public final void setContentSizeWatcher(InterfaceC6483eF interfaceC6483eF) {
        this.f57484t = interfaceC6483eF;
    }

    public final void setContextMenuHidden(boolean z) {
        this.f57461E = z;
    }

    public final void setDisableFullscreenUI(boolean z) {
        this.f57482r = z;
        m34529l();
    }

    public final void setDisableTextDiffing$ReactAndroid_release(boolean z) {
        this.f57467K = z;
    }

    public final void setDragAndDropFilter(List<String> list) {
        this.f57481q = list;
    }

    public final void setEventDispatcher(EventDispatcher eventDispatcher) {
        this.f57468L = eventDispatcher;
    }

    public final void setFontFamily(String str) {
        this.f57457A = str;
        this.f57490z = true;
    }

    @Override // android.widget.TextView
    public void setFontFeatureSettings(String str) {
        if (AbstractC10379bz0.m10859k(str, getFontFeatureSettings())) {
            return;
        }
        super.setFontFeatureSettings(str);
        this.f57490z = true;
    }

    public final void setFontSize(float f) {
        this.f57489y.f15202b = f;
        m34519b();
    }

    public final void setFontStyle(String str) {
        int m2166p0 = FB1.m2166p0(str);
        if (m2166p0 != this.f57459C) {
            this.f57459C = m2166p0;
            this.f57490z = true;
        }
    }

    public final void setFontWeight(String str) {
        int m2168r0 = FB1.m2168r0(str);
        if (m2168r0 != this.f57458B) {
            this.f57458B = m2168r0;
            this.f57490z = true;
        }
    }

    public final void setGravityHorizontal$ReactAndroid_release(int i) {
        if (i == 0) {
            i = this.f57474j;
        }
        setGravity(i | (getGravity() & (-8388616)));
    }

    public final void setGravityVertical$ReactAndroid_release(int i) {
        if (i == 0) {
            i = this.f57475k;
        }
        setGravity(i | (getGravity() & (-113)));
    }

    @Override // android.widget.TextView
    public void setInputType(int i) {
        Typeface typeface = getTypeface();
        super.setInputType(i);
        this.f57478n = i;
        setTypeface(typeface);
        if (m34522e()) {
            setSingleLine(false);
        }
        if (this.f57486v == null) {
            this.f57486v = new C12503oz1();
        }
        C12503oz1 c12503oz1 = this.f57486v;
        if (c12503oz1 != null) {
            c12503oz1.f54514a = i;
        }
        super.setKeyListener(c12503oz1);
    }

    public final void setLetterSpacingPt(float f) {
        this.f57489y.f15204d = f;
        m34519b();
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        this.f57489y.f15203c = i;
    }

    public final void setMaxFontSizeMultiplier(float f) {
        U62 u62 = this.f57489y;
        if (f == u62.f15207g) {
            return;
        }
        u62.m7272e(f);
        m34519b();
    }

    public final void setNativeEventCount(int i) {
        this.f57476l = i;
    }

    public final void setOnKeyPress(boolean z) {
        this.f57488x = z;
    }

    public final void setOverflow(String str) {
        if (str == null) {
            this.f57465I = EnumC9749Uh1.f15649b;
        } else {
            EnumC9749Uh1.f15648a.getClass();
            EnumC9749Uh1 m7067d = C9695Th1.m7067d(str);
            if (m7067d == null) {
                m7067d = EnumC9749Uh1.f15649b;
            }
            this.f57465I = m7067d;
        }
        invalidate();
    }

    public final void setPlaceholder(String str) {
        if (AbstractC10379bz0.m10859k(str, this.f57464H)) {
            return;
        }
        this.f57464H = str;
        setHint(str);
    }

    public final void setReturnKeyType(String str) {
        this.f57470N = str;
        m34529l();
    }

    public final void setScrollWatcher(IN1 in1) {
        this.f57485u = in1;
    }

    public final void setSelectTextOnFocus(boolean z) {
        setSelectAllOnFocus(z);
        this.f57463G = z;
    }

    public final void setSelectionWatcher$ReactAndroid_release(IP1 ip1) {
        this.f57483s = ip1;
    }

    public final void setSettingTextFromJS(boolean z) {
        this.f57473i = z;
    }

    public final void setSettingTextFromState(boolean z) {
    }

    public final void setStagedInputType(int i) {
        this.f57478n = i;
    }

    public final void setStateWrapper(InterfaceC13159t02 interfaceC13159t02) {
        this.f57466J = interfaceC13159t02;
    }

    public final void setSubmitBehavior(String str) {
        this.f57480p = str;
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        AbstractC10379bz0.m10865q(drawable, "drawable");
        if (this.f57479o) {
            Editable text = getText();
            if (text == null) {
                throw new IllegalStateException("Required value was null.");
            }
            C6732i1 m33297y = AbstractC12586pY0.m33297y((H82[]) text.getSpans(0, text.length(), H82.class));
            while (m33297y.hasNext()) {
                if (((C11947le0) ((H82) m33297y.next())).f51688l == drawable) {
                    return true;
                }
            }
        }
        return super.verifyDrawable(drawable);
    }
}

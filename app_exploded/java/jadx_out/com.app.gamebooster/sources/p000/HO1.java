package p000;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;
import com.safedk.android.utils.Logger;
import io.sentry.android.core.AbstractC6925S;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class HO1 extends BO0 implements InterfaceC7775nz {

    /* renamed from: j0 */
    public static final C14138z11 f5697j0;

    /* renamed from: A */
    public final Rect f5698A;

    /* renamed from: B */
    public final int[] f5699B;

    /* renamed from: C */
    public final int[] f5700C;

    /* renamed from: D */
    public final ImageView f5701D;

    /* renamed from: E */
    public final Drawable f5702E;

    /* renamed from: F */
    public final int f5703F;

    /* renamed from: G */
    public final int f5704G;

    /* renamed from: H */
    public final Intent f5705H;

    /* renamed from: I */
    public final Intent f5706I;

    /* renamed from: J */
    public final CharSequence f5707J;

    /* renamed from: K */
    public DO1 f5708K;

    /* renamed from: L */
    public CO1 f5709L;

    /* renamed from: M */
    public View.OnFocusChangeListener f5710M;

    /* renamed from: N */
    public View.OnClickListener f5711N;

    /* renamed from: O */
    public boolean f5712O;

    /* renamed from: P */
    public boolean f5713P;

    /* renamed from: Q */
    public AbstractC1608YH f5714Q;

    /* renamed from: R */
    public boolean f5715R;

    /* renamed from: S */
    public CharSequence f5716S;

    /* renamed from: T */
    public boolean f5717T;

    /* renamed from: U */
    public boolean f5718U;

    /* renamed from: V */
    public int f5719V;

    /* renamed from: W */
    public boolean f5720W;

    /* renamed from: a0 */
    public String f5721a0;

    /* renamed from: b0 */
    public CharSequence f5722b0;

    /* renamed from: c0 */
    public boolean f5723c0;

    /* renamed from: d0 */
    public int f5724d0;

    /* renamed from: e0 */
    public SearchableInfo f5725e0;

    /* renamed from: f0 */
    public Bundle f5726f0;

    /* renamed from: g0 */
    public final RunnableC13871xO1 f5727g0;

    /* renamed from: h0 */
    public final RunnableC13871xO1 f5728h0;

    /* renamed from: i0 */
    public final WeakHashMap f5729i0;

    /* renamed from: p */
    public final SearchView$SearchAutoComplete f5730p;

    /* renamed from: q */
    public final View f5731q;

    /* renamed from: r */
    public final View f5732r;

    /* renamed from: s */
    public final View f5733s;

    /* renamed from: t */
    public final ImageView f5734t;

    /* renamed from: u */
    public final ImageView f5735u;

    /* renamed from: v */
    public final ImageView f5736v;

    /* renamed from: w */
    public final ImageView f5737w;

    /* renamed from: x */
    public final View f5738x;

    /* renamed from: y */
    public GO1 f5739y;

    /* renamed from: z */
    public final Rect f5740z;

    static {
        C14138z11 c14138z11 = null;
        if (Build.VERSION.SDK_INT < 29) {
            C14138z11 c14138z112 = new C14138z11();
            c14138z112.f61599a = null;
            c14138z112.f61600b = null;
            c14138z112.f61601c = null;
            C14138z11.m36268a();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
                c14138z112.f61599a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
                c14138z112.f61600b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                c14138z112.f61601c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
            c14138z11 = c14138z112;
        }
        f5697j0 = c14138z11;
    }

    public HO1(Context context) {
        super(context, null, 2130969795);
        this.f5740z = new Rect();
        this.f5698A = new Rect();
        this.f5699B = new int[2];
        this.f5700C = new int[2];
        C8359wI c8359wI = (C8359wI) this;
        this.f5727g0 = new RunnableC13871xO1(c8359wI, 0);
        this.f5728h0 = new RunnableC13871xO1(c8359wI, 1);
        this.f5729i0 = new WeakHashMap();
        ViewOnClickListenerC8212u3 viewOnClickListenerC8212u3 = new ViewOnClickListenerC8212u3(c8359wI, 4);
        ViewOnKeyListenerC14195zO1 viewOnKeyListenerC14195zO1 = new ViewOnKeyListenerC14195zO1(c8359wI);
        AO1 ao1 = new AO1(c8359wI);
        C0571If c0571If = new C0571If(c8359wI, 2);
        C11913lP0 c11913lP0 = new C11913lP0(c8359wI, 1);
        C13708wO1 c13708wO1 = new C13708wO1(c8359wI);
        int[] iArr = AbstractC10535cw1.f42939u;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, iArr, 2130969795, 0);
        C12555pI1 c12555pI1 = new C12555pI1(context, obtainStyledAttributes);
        AbstractC13935xn2.m35856p(this, context, iArr, null, obtainStyledAttributes, 2130969795, 0);
        LayoutInflater.from(context).inflate(obtainStyledAttributes.getResourceId(20, 2131558425), (ViewGroup) this, true);
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = (SearchView$SearchAutoComplete) findViewById(2131362507);
        this.f5730p = searchView$SearchAutoComplete;
        searchView$SearchAutoComplete.setSearchView(this);
        this.f5731q = findViewById(2131362503);
        View findViewById = findViewById(2131362506);
        this.f5732r = findViewById;
        View findViewById2 = findViewById(2131362573);
        this.f5733s = findViewById2;
        ImageView imageView = (ImageView) findViewById(2131362501);
        this.f5734t = imageView;
        ImageView imageView2 = (ImageView) findViewById(2131362504);
        this.f5735u = imageView2;
        ImageView imageView3 = (ImageView) findViewById(2131362502);
        this.f5736v = imageView3;
        ImageView imageView4 = (ImageView) findViewById(2131362508);
        this.f5737w = imageView4;
        ImageView imageView5 = (ImageView) findViewById(2131362505);
        this.f5701D = imageView5;
        findViewById.setBackground(c12555pI1.m33197h(21));
        findViewById2.setBackground(c12555pI1.m33197h(26));
        imageView.setImageDrawable(c12555pI1.m33197h(24));
        imageView2.setImageDrawable(c12555pI1.m33197h(16));
        imageView3.setImageDrawable(c12555pI1.m33197h(12));
        imageView4.setImageDrawable(c12555pI1.m33197h(29));
        imageView5.setImageDrawable(c12555pI1.m33197h(24));
        this.f5702E = c12555pI1.m33197h(23);
        AbstractC13739wc2.m35482a(imageView, getResources().getString(2131951667));
        this.f5703F = obtainStyledAttributes.getResourceId(27, 2131558424);
        this.f5704G = obtainStyledAttributes.getResourceId(13, 0);
        imageView.setOnClickListener(viewOnClickListenerC8212u3);
        imageView3.setOnClickListener(viewOnClickListenerC8212u3);
        imageView2.setOnClickListener(viewOnClickListenerC8212u3);
        imageView4.setOnClickListener(viewOnClickListenerC8212u3);
        searchView$SearchAutoComplete.setOnClickListener(viewOnClickListenerC8212u3);
        searchView$SearchAutoComplete.addTextChangedListener(c13708wO1);
        searchView$SearchAutoComplete.setOnEditorActionListener(ao1);
        searchView$SearchAutoComplete.setOnItemClickListener(c0571If);
        searchView$SearchAutoComplete.setOnItemSelectedListener(c11913lP0);
        searchView$SearchAutoComplete.setOnKeyListener(viewOnKeyListenerC14195zO1);
        searchView$SearchAutoComplete.setOnFocusChangeListener(new ViewOnFocusChangeListenerC14033yO1(c8359wI));
        setIconifiedByDefault(obtainStyledAttributes.getBoolean(19, true));
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(2, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.f5707J = obtainStyledAttributes.getText(14);
        this.f5716S = obtainStyledAttributes.getText(22);
        int i = obtainStyledAttributes.getInt(6, -1);
        if (i != -1) {
            setImeOptions(i);
        }
        int i2 = obtainStyledAttributes.getInt(5, -1);
        if (i2 != -1) {
            setInputType(i2);
        }
        setFocusable(obtainStyledAttributes.getBoolean(1, true));
        c12555pI1.m33204p();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f5705H = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f5706I = intent2;
        intent2.addFlags(268435456);
        View findViewById3 = findViewById(searchView$SearchAutoComplete.getDropDownAnchor());
        this.f5738x = findViewById3;
        if (findViewById3 != null) {
            findViewById3.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC0518Hp(c8359wI, 1));
        }
        m3096x(this.f5712O);
        m3093u();
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(2131165238);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(2131165239);
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    private void setQuery(CharSequence charSequence) {
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.f5730p;
        searchView$SearchAutoComplete.setText(charSequence);
        searchView$SearchAutoComplete.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.f5718U = true;
        super.clearFocus();
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.f5730p;
        searchView$SearchAutoComplete.clearFocus();
        searchView$SearchAutoComplete.setImeVisibility(false);
        this.f5718U = false;
    }

    public int getImeOptions() {
        return this.f5730p.getImeOptions();
    }

    public int getInputType() {
        return this.f5730p.getInputType();
    }

    public int getMaxWidth() {
        return this.f5719V;
    }

    public CharSequence getQuery() {
        return this.f5730p.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f5716S;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f5725e0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f5707J : getContext().getText(this.f5725e0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.f5704G;
    }

    public int getSuggestionRowLayout() {
        return this.f5703F;
    }

    public AbstractC1608YH getSuggestionsAdapter() {
        return this.f5714Q;
    }

    /* renamed from: j */
    public final Intent m3082j(Uri uri, String str, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f5722b0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f5726f0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.f5725e0.getSearchActivity());
        return intent;
    }

    /* renamed from: k */
    public final Intent m3083k(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f5726f0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    /* renamed from: l */
    public final void m3084l() {
        int i = Build.VERSION.SDK_INT;
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.f5730p;
        if (i >= 29) {
            BO1.m536a(searchView$SearchAutoComplete);
            return;
        }
        C14138z11 c14138z11 = f5697j0;
        c14138z11.getClass();
        C14138z11.m36268a();
        Method method = c14138z11.f61599a;
        if (method != null) {
            try {
                method.invoke(searchView$SearchAutoComplete, null);
            } catch (Exception unused) {
            }
        }
        c14138z11.getClass();
        C14138z11.m36268a();
        Method method2 = c14138z11.f61600b;
        if (method2 != null) {
            try {
                method2.invoke(searchView$SearchAutoComplete, null);
            } catch (Exception unused2) {
            }
        }
    }

    /* renamed from: m */
    public final void m3085m() {
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.f5730p;
        if (!TextUtils.isEmpty(searchView$SearchAutoComplete.getText())) {
            searchView$SearchAutoComplete.setText("");
            searchView$SearchAutoComplete.requestFocus();
            searchView$SearchAutoComplete.setImeVisibility(true);
        } else if (this.f5712O) {
            CO1 co1 = this.f5709L;
            if (co1 == null || !co1.mo1176c()) {
                clearFocus();
                m3096x(true);
            }
        }
    }

    /* renamed from: n */
    public final void m3086n(int i) {
        int i2;
        String m29289h;
        Cursor cursor = this.f5714Q.f18444c;
        if (cursor != null && cursor.moveToPosition(i)) {
            Intent intent = null;
            try {
                int i3 = ViewOnClickListenerC10883f32.f44612x;
                String m29289h2 = ViewOnClickListenerC10883f32.m29289h(cursor, cursor.getColumnIndex("suggest_intent_action"));
                if (m29289h2 == null) {
                    m29289h2 = this.f5725e0.getSuggestIntentAction();
                }
                if (m29289h2 == null) {
                    m29289h2 = "android.intent.action.SEARCH";
                }
                String m29289h3 = ViewOnClickListenerC10883f32.m29289h(cursor, cursor.getColumnIndex("suggest_intent_data"));
                if (m29289h3 == null) {
                    m29289h3 = this.f5725e0.getSuggestIntentData();
                }
                if (m29289h3 != null && (m29289h = ViewOnClickListenerC10883f32.m29289h(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                    m29289h3 = m29289h3 + "/" + Uri.encode(m29289h);
                }
                intent = m3082j(m29289h3 == null ? null : Uri.parse(m29289h3), m29289h2, ViewOnClickListenerC10883f32.m29289h(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), ViewOnClickListenerC10883f32.m29289h(cursor, cursor.getColumnIndex("suggest_intent_query")));
            } catch (RuntimeException e) {
                try {
                    i2 = cursor.getPosition();
                } catch (RuntimeException unused) {
                    i2 = -1;
                }
                AbstractC6925S.m30742A("SearchView", "Search suggestions cursor at row " + i2 + " returned exception.", e);
            }
            if (intent != null) {
                try {
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(getContext(), intent);
                } catch (RuntimeException e2) {
                    AbstractC6925S.m30752i("SearchView", "Failed launch activity: " + intent, e2);
                }
            }
        }
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.f5730p;
        searchView$SearchAutoComplete.setImeVisibility(false);
        searchView$SearchAutoComplete.dismissDropDown();
    }

    /* renamed from: o */
    public final void m3087o(int i) {
        Editable text = this.f5730p.getText();
        Cursor cursor = this.f5714Q.f18444c;
        if (cursor == null) {
            return;
        }
        if (!cursor.moveToPosition(i)) {
            setQuery(text);
            return;
        }
        String mo8490c = this.f5714Q.mo8490c(cursor);
        if (mo8490c != null) {
            setQuery(mo8490c);
        } else {
            setQuery(text);
        }
    }

    @Override // p000.InterfaceC7775nz
    public final void onActionViewCollapsed() {
        m3090r("");
        clearFocus();
        m3096x(true);
        this.f5730p.setImeOptions(this.f5724d0);
        this.f5723c0 = false;
    }

    @Override // p000.InterfaceC7775nz
    public final void onActionViewExpanded() {
        if (this.f5723c0) {
            return;
        }
        this.f5723c0 = true;
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.f5730p;
        int imeOptions = searchView$SearchAutoComplete.getImeOptions();
        this.f5724d0 = imeOptions;
        searchView$SearchAutoComplete.setImeOptions(imeOptions | 33554432);
        searchView$SearchAutoComplete.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f5727g0);
        post(this.f5728h0);
        super.onDetachedFromWindow();
    }

    @Override // p000.BO0, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.f5730p;
            int[] iArr = this.f5699B;
            searchView$SearchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.f5700C;
            getLocationInWindow(iArr2);
            int i5 = iArr[1] - iArr2[1];
            int i6 = iArr[0] - iArr2[0];
            int width = searchView$SearchAutoComplete.getWidth() + i6;
            int height = searchView$SearchAutoComplete.getHeight() + i5;
            Rect rect = this.f5740z;
            rect.set(i6, i5, width, height);
            int i7 = rect.left;
            int i8 = rect.right;
            int i9 = i4 - i2;
            Rect rect2 = this.f5698A;
            rect2.set(i7, 0, i8, i9);
            GO1 go1 = this.f5739y;
            if (go1 == null) {
                GO1 go12 = new GO1(searchView$SearchAutoComplete, rect2, rect);
                this.f5739y = go12;
                setTouchDelegate(go12);
            } else {
                go1.f4948b.set(rect2);
                Rect rect3 = go1.f4950d;
                rect3.set(rect2);
                int i10 = -go1.f4951e;
                rect3.inset(i10, i10);
                go1.f4949c.set(rect);
            }
        }
    }

    @Override // p000.BO0, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.f5713P) {
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            int i4 = this.f5719V;
            size = i4 > 0 ? Math.min(i4, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f5719V;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i3 = this.f5719V) > 0) {
            size = Math.min(i3, size);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof FO1)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        FO1 fo1 = (FO1) parcelable;
        super.onRestoreInstanceState(fo1.f58132a);
        m3096x(fo1.f4200c);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        FO1 fo1 = new FO1(super.onSaveInstanceState());
        fo1.f4200c = this.f5713P;
        return fo1;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        post(this.f5727g0);
    }

    /* renamed from: p */
    public final void m3088p(CharSequence charSequence) {
        setQuery(charSequence);
    }

    /* renamed from: q */
    public final void m3089q() {
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.f5730p;
        Editable text = searchView$SearchAutoComplete.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        DO1 do1 = this.f5708K;
        if (do1 != null) {
            String charSequence = text.toString();
            C13545vO1 c13545vO1 = (C13545vO1) ((C0941O5) do1).f10640b;
            c13545vO1.m35133r(new C14059yb0(charSequence, c13545vO1.f59044m, c13545vO1.getId(), 6, false));
        } else {
            if (this.f5725e0 != null) {
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(getContext(), m3082j(null, "android.intent.action.SEARCH", null, text.toString()));
            }
            searchView$SearchAutoComplete.setImeVisibility(false);
            searchView$SearchAutoComplete.dismissDropDown();
        }
    }

    /* renamed from: r */
    public final void m3090r(String str) {
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.f5730p;
        searchView$SearchAutoComplete.setText(str);
        if (str != null) {
            searchView$SearchAutoComplete.setSelection(searchView$SearchAutoComplete.length());
            this.f5722b0 = str;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        if (this.f5718U || !isFocusable()) {
            return false;
        }
        if (this.f5713P) {
            return super.requestFocus(i, rect);
        }
        boolean requestFocus = this.f5730p.requestFocus(i, rect);
        if (requestFocus) {
            m3096x(false);
        }
        return requestFocus;
    }

    /* renamed from: s */
    public final void m3091s() {
        boolean isEmpty = TextUtils.isEmpty(this.f5730p.getText());
        int i = (!isEmpty || (this.f5712O && !this.f5723c0)) ? 0 : 8;
        ImageView imageView = this.f5736v;
        imageView.setVisibility(i);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setState(!isEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    public void setAppSearchData(Bundle bundle) {
        this.f5726f0 = bundle;
    }

    public void setIconified(boolean z) {
        if (z) {
            m3085m();
            return;
        }
        m3096x(false);
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.f5730p;
        searchView$SearchAutoComplete.requestFocus();
        searchView$SearchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f5711N;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z) {
        if (this.f5712O == z) {
            return;
        }
        this.f5712O = z;
        m3096x(z);
        m3093u();
    }

    public void setImeOptions(int i) {
        this.f5730p.setImeOptions(i);
    }

    public void setInputType(int i) {
        this.f5730p.setInputType(i);
    }

    public void setMaxWidth(int i) {
        this.f5719V = i;
        requestLayout();
    }

    public void setOnCloseListener(CO1 co1) {
        this.f5709L = co1;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f5710M = onFocusChangeListener;
    }

    public void setOnQueryTextListener(DO1 do1) {
        this.f5708K = do1;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f5711N = onClickListener;
    }

    public void setOnSuggestionListener(EO1 eo1) {
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f5716S = charSequence;
        m3093u();
    }

    public void setQueryRefinementEnabled(boolean z) {
        this.f5717T = z;
        AbstractC1608YH abstractC1608YH = this.f5714Q;
        if (abstractC1608YH instanceof ViewOnClickListenerC10883f32) {
            ((ViewOnClickListenerC10883f32) abstractC1608YH).f44621p = z ? 2 : 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0095, code lost:
    
        if (getContext().getPackageManager().resolveActivity(r0, androidx.media3.common.C1848C.DEFAULT_BUFFER_SEGMENT_SIZE) != null) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setSearchableInfo(android.app.SearchableInfo r7) {
        /*
            r6 = this;
            r6.f5725e0 = r7
            r0 = 0
            r1 = 1
            androidx.appcompat.widget.SearchView$SearchAutoComplete r2 = r6.f5730p
            if (r7 == 0) goto L65
            int r7 = r7.getSuggestThreshold()
            r2.setThreshold(r7)
            android.app.SearchableInfo r7 = r6.f5725e0
            int r7 = r7.getImeOptions()
            r2.setImeOptions(r7)
            android.app.SearchableInfo r7 = r6.f5725e0
            int r7 = r7.getInputType()
            r3 = r7 & 15
            if (r3 != r1) goto L31
            r3 = -65537(0xfffffffffffeffff, float:NaN)
            r7 = r7 & r3
            android.app.SearchableInfo r3 = r6.f5725e0
            java.lang.String r3 = r3.getSuggestAuthority()
            if (r3 == 0) goto L31
            r3 = 589824(0x90000, float:8.2652E-40)
            r7 = r7 | r3
        L31:
            r2.setInputType(r7)
            YH r7 = r6.f5714Q
            if (r7 == 0) goto L3b
            r7.mo8489b(r0)
        L3b:
            android.app.SearchableInfo r7 = r6.f5725e0
            java.lang.String r7 = r7.getSuggestAuthority()
            if (r7 == 0) goto L62
            f32 r7 = new f32
            android.content.Context r3 = r6.getContext()
            android.app.SearchableInfo r4 = r6.f5725e0
            java.util.WeakHashMap r5 = r6.f5729i0
            r7.<init>(r3, r6, r4, r5)
            r6.f5714Q = r7
            r2.setAdapter(r7)
            YH r7 = r6.f5714Q
            f32 r7 = (p000.ViewOnClickListenerC10883f32) r7
            boolean r3 = r6.f5717T
            if (r3 == 0) goto L5f
            r3 = 2
            goto L60
        L5f:
            r3 = r1
        L60:
            r7.f44621p = r3
        L62:
            r6.m3093u()
        L65:
            android.app.SearchableInfo r7 = r6.f5725e0
            r3 = 0
            if (r7 == 0) goto L98
            boolean r7 = r7.getVoiceSearchEnabled()
            if (r7 == 0) goto L98
            android.app.SearchableInfo r7 = r6.f5725e0
            boolean r7 = r7.getVoiceSearchLaunchWebSearch()
            if (r7 == 0) goto L7b
            android.content.Intent r0 = r6.f5705H
            goto L85
        L7b:
            android.app.SearchableInfo r7 = r6.f5725e0
            boolean r7 = r7.getVoiceSearchLaunchRecognizer()
            if (r7 == 0) goto L85
            android.content.Intent r0 = r6.f5706I
        L85:
            if (r0 == 0) goto L98
            android.content.Context r7 = r6.getContext()
            android.content.pm.PackageManager r7 = r7.getPackageManager()
            r4 = 65536(0x10000, float:9.18355E-41)
            android.content.pm.ResolveInfo r7 = r7.resolveActivity(r0, r4)
            if (r7 == 0) goto L98
            goto L99
        L98:
            r1 = r3
        L99:
            r6.f5720W = r1
            if (r1 == 0) goto La2
            java.lang.String r7 = "nm"
            r2.setPrivateImeOptions(r7)
        La2:
            boolean r7 = r6.f5713P
            r6.m3096x(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.HO1.setSearchableInfo(android.app.SearchableInfo):void");
    }

    public void setSubmitButtonEnabled(boolean z) {
        this.f5715R = z;
        m3096x(this.f5713P);
    }

    public void setSuggestionsAdapter(AbstractC1608YH abstractC1608YH) {
        this.f5714Q = abstractC1608YH;
        this.f5730p.setAdapter(abstractC1608YH);
    }

    /* renamed from: t */
    public final void m3092t() {
        int[] iArr = this.f5730p.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f5732r.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f5733s.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    /* renamed from: u */
    public final void m3093u() {
        Drawable drawable;
        CharSequence queryHint = getQueryHint();
        if (queryHint == null) {
            queryHint = "";
        }
        boolean z = this.f5712O;
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.f5730p;
        if (z && (drawable = this.f5702E) != null) {
            int textSize = (int) (searchView$SearchAutoComplete.getTextSize() * 1.25d);
            drawable.setBounds(0, 0, textSize, textSize);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
            spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
            spannableStringBuilder.append(queryHint);
            queryHint = spannableStringBuilder;
        }
        searchView$SearchAutoComplete.setHint(queryHint);
    }

    /* renamed from: v */
    public final void m3094v() {
        this.f5733s.setVisibility(((this.f5715R || this.f5720W) && !this.f5713P && (this.f5735u.getVisibility() == 0 || this.f5737w.getVisibility() == 0)) ? 0 : 8);
    }

    /* renamed from: w */
    public final void m3095w(boolean z) {
        boolean z2 = this.f5715R;
        this.f5735u.setVisibility((!z2 || !(z2 || this.f5720W) || this.f5713P || !hasFocus() || (!z && this.f5720W)) ? 8 : 0);
    }

    /* renamed from: x */
    public final void m3096x(boolean z) {
        this.f5713P = z;
        int i = 8;
        int i2 = z ? 0 : 8;
        boolean isEmpty = TextUtils.isEmpty(this.f5730p.getText());
        this.f5734t.setVisibility(i2);
        m3095w(!isEmpty);
        this.f5731q.setVisibility(z ? 8 : 0);
        ImageView imageView = this.f5701D;
        imageView.setVisibility((imageView.getDrawable() == null || this.f5712O) ? 8 : 0);
        m3091s();
        if (this.f5720W && !this.f5713P && isEmpty) {
            this.f5735u.setVisibility(8);
            i = 0;
        }
        this.f5737w.setVisibility(i);
        m3094v();
    }
}

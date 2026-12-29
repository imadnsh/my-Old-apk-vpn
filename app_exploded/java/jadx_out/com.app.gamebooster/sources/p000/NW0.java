package p000;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1816i;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import org.apache.commons.p027io.IOUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class NW0<S> extends DialogInterfaceOnCancelListenerC1816i {

    /* renamed from: a */
    public final LinkedHashSet f10208a;

    /* renamed from: b */
    public final LinkedHashSet f10209b;

    /* renamed from: c */
    public int f10210c;

    /* renamed from: d */
    public AbstractC9221Kn1 f10211d;

    /* renamed from: e */
    public C6460dt f10212e;

    /* renamed from: f */
    public HW0 f10213f;

    /* renamed from: g */
    public int f10214g;

    /* renamed from: h */
    public CharSequence f10215h;

    /* renamed from: i */
    public boolean f10216i;

    /* renamed from: j */
    public int f10217j;

    /* renamed from: k */
    public int f10218k;

    /* renamed from: l */
    public CharSequence f10219l;

    /* renamed from: m */
    public int f10220m;

    /* renamed from: n */
    public CharSequence f10221n;

    /* renamed from: o */
    public int f10222o;

    /* renamed from: p */
    public CharSequence f10223p;

    /* renamed from: q */
    public int f10224q;

    /* renamed from: r */
    public CharSequence f10225r;

    /* renamed from: s */
    public TextView f10226s;

    /* renamed from: t */
    public TextView f10227t;

    /* renamed from: u */
    public CheckableImageButton f10228u;

    /* renamed from: v */
    public RW0 f10229v;

    /* renamed from: w */
    public boolean f10230w;

    /* renamed from: x */
    public CharSequence f10231x;

    /* renamed from: y */
    public CharSequence f10232y;

    public NW0() {
        new LinkedHashSet();
        new LinkedHashSet();
        this.f10208a = new LinkedHashSet();
        this.f10209b = new LinkedHashSet();
    }

    /* renamed from: j */
    public static int m4991j(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(2131166118);
        Calendar m6775b = Sk2.m6775b();
        m6775b.set(5, 1);
        Calendar m6774a = Sk2.m6774a(m6775b);
        m6774a.get(2);
        m6774a.get(1);
        int maximum = m6774a.getMaximum(7);
        m6774a.getActualMaximum(5);
        m6774a.getTimeInMillis();
        int dimensionPixelSize = resources.getDimensionPixelSize(2131166124) * maximum;
        return ((maximum - 1) * resources.getDimensionPixelOffset(2131166138)) + dimensionPixelSize + (dimensionPixelOffset * 2);
    }

    /* renamed from: k */
    public static boolean m4992k(int i, Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(AbstractC0677K8.m4035k0(context, 2130969520, HW0.class.getCanonicalName()).data, new int[]{i});
        boolean z = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return z;
    }

    /* renamed from: i */
    public final void m4993i() {
        if (getArguments().getParcelable("DATE_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1816i, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f10208a.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1816i, androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f10210c = bundle.getInt("OVERRIDE_THEME_RES_ID");
        if (bundle.getParcelable("DATE_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f10212e = (C6460dt) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        if (bundle.getParcelable("DAY_VIEW_DECORATOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f10214g = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f10215h = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f10217j = bundle.getInt("INPUT_MODE_KEY");
        this.f10218k = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f10219l = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f10220m = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f10221n = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.f10222o = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f10223p = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.f10224q = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f10225r = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence charSequence = this.f10215h;
        if (charSequence == null) {
            charSequence = requireContext().getResources().getText(this.f10214g);
        }
        this.f10231x = charSequence;
        if (charSequence != null) {
            CharSequence[] split = TextUtils.split(String.valueOf(charSequence), IOUtils.LINE_SEPARATOR_UNIX);
            if (split.length > 1) {
                charSequence = split[0];
            }
        } else {
            charSequence = null;
        }
        this.f10232y = charSequence;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1816i
    public final Dialog onCreateDialog(Bundle bundle) {
        Context requireContext = requireContext();
        requireContext();
        int i = this.f10210c;
        if (i == 0) {
            m4993i();
            throw null;
        }
        Dialog dialog = new Dialog(requireContext, i);
        Context context = dialog.getContext();
        this.f10216i = m4992k(R.attr.windowFullscreen, context);
        this.f10229v = new RW0(context, null, 2130969520, 2132018648);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC9615Rv1.f13497r, 2130969520, 2132018648);
        int color = obtainStyledAttributes.getColor(1, 0);
        obtainStyledAttributes.recycle();
        this.f10229v.m6413m(context);
        this.f10229v.m6417q(ColorStateList.valueOf(color));
        this.f10229v.m6416p(dialog.getWindow().getDecorView().getElevation());
        return dialog;
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(this.f10216i ? 2131559125 : 2131559124, viewGroup);
        Context context = inflate.getContext();
        if (this.f10216i) {
            inflate.findViewById(2131362346).setLayoutParams(new LinearLayout.LayoutParams(m4991j(context), -2));
        } else {
            inflate.findViewById(2131362347).setLayoutParams(new LinearLayout.LayoutParams(m4991j(context), -1));
        }
        TextView textView = (TextView) inflate.findViewById(2131362361);
        this.f10227t = textView;
        textView.setAccessibilityLiveRegion(1);
        this.f10228u = (CheckableImageButton) inflate.findViewById(2131362363);
        this.f10226s = (TextView) inflate.findViewById(2131362367);
        this.f10228u.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.f10228u;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, AbstractC12602pe0.m33386y(2131231184, context));
        stateListDrawable.addState(new int[0], AbstractC12602pe0.m33386y(2131231186, context));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.f10228u.setChecked(this.f10217j != 0);
        AbstractC13935xn2.m35857q(this.f10228u, null);
        CheckableImageButton checkableImageButton2 = this.f10228u;
        this.f10228u.setContentDescription(this.f10217j == 1 ? checkableImageButton2.getContext().getString(2131952099) : checkableImageButton2.getContext().getString(2131952102));
        CheckableImageButton checkableImageButton3 = this.f10228u;
        AbstractC13739wc2.m35482a(this.f10228u, this.f10217j == 1 ? checkableImageButton3.getContext().getString(2131952100) : checkableImageButton3.getContext().getString(2131952103));
        this.f10228u.setOnClickListener(new ViewOnClickListenerC7924pv(this, 7));
        m4993i();
        throw null;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1816i, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.f10209b.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1816i, androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f10210c);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        C6460dt c6460dt = this.f10212e;
        C6394ct c6394ct = new C6394ct();
        int i = C6394ct.f42866b;
        int i2 = C6394ct.f42866b;
        long j = c6460dt.f43678a.f12157f;
        long j2 = c6460dt.f43679b.f12157f;
        c6394ct.f42867a = Long.valueOf(c6460dt.f43681d.f12157f);
        int i3 = c6460dt.f43682e;
        C1286TL c1286tl = c6460dt.f43680c;
        HW0 hw0 = this.f10213f;
        Q11 q11 = hw0 == null ? null : hw0.f5813d;
        if (q11 != null) {
            c6394ct.f42867a = Long.valueOf(q11.f12157f);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", c1286tl);
        Q11 m5853b = Q11.m5853b(j);
        Q11 m5853b2 = Q11.m5853b(j2);
        C1286TL c1286tl2 = (C1286TL) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l = c6394ct.f42867a;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new C6460dt(m5853b, m5853b2, c1286tl2, l == null ? null : Q11.m5853b(l.longValue()), i3));
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f10214g);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f10215h);
        bundle.putInt("INPUT_MODE_KEY", this.f10217j);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f10218k);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f10219l);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f10220m);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f10221n);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f10222o);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f10223p);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f10224q);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f10225r);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1816i, androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final void onStart() {
        AbstractC9221Kn1 abstractC9221Kn1;
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.f10216i) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f10229v);
            if (!this.f10230w) {
                View findViewById = requireView().findViewById(2131362232);
                ColorStateList m29538K = C10987fk0.m29538K(findViewById.getBackground());
                Integer valueOf = m29538K != null ? Integer.valueOf(m29538K.getDefaultColor()) : null;
                boolean z = valueOf == null || valueOf.intValue() == 0;
                Context context = window.getContext();
                TypedValue m4026f0 = AbstractC0677K8.m4026f0(R.attr.colorBackground, context);
                Integer valueOf2 = m4026f0 != null ? Integer.valueOf(LV1.m4369Y(context, m4026f0)) : null;
                int intValue = valueOf2 != null ? valueOf2.intValue() : -16777216;
                if (z) {
                    valueOf = Integer.valueOf(intValue);
                }
                AbstractC10853et2.m29216b(window, false);
                window.getContext();
                window.getContext();
                int i = Build.VERSION.SDK_INT;
                if (i < 35) {
                    window.setStatusBarColor(0);
                }
                if (i < 35) {
                    window.setNavigationBarColor(0);
                }
                boolean z2 = LV1.m4355K(0) || LV1.m4355K(valueOf.intValue());
                C14213zX1 c14213zX1 = new C14213zX1(window.getDecorView());
                int i2 = Build.VERSION.SDK_INT;
                (i2 >= 35 ? new Ut2(window, c14213zX1) : i2 >= 30 ? new Tt2(window, c14213zX1) : new Rt2(window, c14213zX1)).mo6492m(z2);
                boolean z3 = LV1.m4355K(0) || LV1.m4355K(intValue);
                C14213zX1 c14213zX12 = new C14213zX1(window.getDecorView());
                int i3 = Build.VERSION.SDK_INT;
                (i3 >= 35 ? new Ut2(window, c14213zX12) : i3 >= 30 ? new Tt2(window, c14213zX12) : new Rt2(window, c14213zX12)).mo6491l(z3);
                MW0 mw0 = new MW0(findViewById, findViewById.getLayoutParams().height, findViewById.getPaddingLeft(), findViewById.getPaddingTop(), findViewById.getPaddingRight());
                WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                AbstractC12631pn2.m33424m(findViewById, mw0);
                this.f10230w = true;
            }
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(2131166126);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f10229v, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new ViewOnTouchListenerC9562Qw0(requireDialog(), rect));
        }
        requireContext();
        int i4 = this.f10210c;
        if (i4 == 0) {
            m4993i();
            throw null;
        }
        AbstractComponentCallbacksC1822o m9848E = getChildFragmentManager().m9848E(this.f10217j == 1 ? "TEXT_INPUT_FRAGMENT_TAG" : "CALENDAR_FRAGMENT_TAG");
        AbstractC9221Kn1 abstractC9221Kn12 = m9848E instanceof AbstractC9221Kn1 ? (AbstractC9221Kn1) m9848E : null;
        if (abstractC9221Kn12 == null) {
            if (this.f10217j == 1) {
                m4993i();
                C6460dt c6460dt = this.f10212e;
                SW0 sw0 = new SW0();
                Bundle bundle = new Bundle();
                bundle.putInt("THEME_RES_ID_KEY", i4);
                bundle.putParcelable("DATE_SELECTOR_KEY", null);
                bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c6460dt);
                sw0.setArguments(bundle);
                abstractC9221Kn1 = sw0;
            } else {
                m4993i();
                C6460dt c6460dt2 = this.f10212e;
                HW0 hw0 = new HW0();
                Bundle bundle2 = new Bundle();
                bundle2.putInt("THEME_RES_ID_KEY", i4);
                bundle2.putParcelable("GRID_SELECTOR_KEY", null);
                bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", c6460dt2);
                bundle2.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
                bundle2.putParcelable("CURRENT_MONTH_KEY", c6460dt2.f43681d);
                hw0.setArguments(bundle2);
                this.f10213f = hw0;
                abstractC9221Kn1 = hw0;
            }
            abstractC9221Kn12 = abstractC9221Kn1;
        }
        this.f10211d = abstractC9221Kn12;
        abstractC9221Kn12.mo3215h(new U81(28));
        this.f10226s.setText((this.f10217j == 1 && getResources().getConfiguration().orientation == 2) ? this.f10232y : this.f10231x);
        m4993i();
        getContext();
        throw null;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1816i, androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final void onStop() {
        this.f10211d.f8195a.clear();
        super.onStop();
    }
}

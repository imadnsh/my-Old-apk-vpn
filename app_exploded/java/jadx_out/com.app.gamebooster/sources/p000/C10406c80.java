package p000;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1816i;
import androidx.fragment.app.FragmentActivity;
import com.ironsource.C5126m4;
import io.sentry.android.core.AbstractC6925S;

/* renamed from: c80, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C10406c80 extends DialogInterfaceOnCancelListenerC1816i {

    /* renamed from: a */
    public final Handler f22276a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    public final RunnableC1464W3 f22277b = new RunnableC1464W3(this, 17);

    /* renamed from: c */
    public C7914po f22278c;

    /* renamed from: d */
    public int f22279d;

    /* renamed from: e */
    public int f22280e;

    /* renamed from: f */
    public ImageView f22281f;

    /* renamed from: g */
    public TextView f22282g;

    /* renamed from: i */
    public final int m10995i(int i) {
        Context context = getContext();
        FragmentActivity activity = getActivity();
        if (context == null || activity == null) {
            AbstractC6925S.m30769z("FingerprintFragment", "Unable to get themed color. Context or activity is null.");
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        TypedArray obtainStyledAttributes = activity.obtainStyledAttributes(typedValue.data, new int[]{i});
        int color = obtainStyledAttributes.getColor(0, 0);
        obtainStyledAttributes.recycle();
        return color;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1816i, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        C7914po c7914po = this.f22278c;
        if (c7914po.f55102u == null) {
            c7914po.f55102u = new C13330u31();
        }
        C7914po.m33427f(c7914po.f55102u, Boolean.TRUE);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1816i, androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C13286to2 viewModelStore = activity.getViewModelStore();
            InterfaceC12960ro2 defaultViewModelProviderFactory = activity.getDefaultViewModelProviderFactory();
            AbstractC8161tH defaultViewModelCreationExtras = activity.getDefaultViewModelCreationExtras();
            AbstractC10379bz0.m10865q(viewModelStore, C5126m4.i.f35951X);
            AbstractC10379bz0.m10865q(defaultViewModelProviderFactory, "factory");
            AbstractC10379bz0.m10865q(defaultViewModelCreationExtras, "defaultCreationExtras");
            RQ1 rq1 = new RQ1(viewModelStore, defaultViewModelProviderFactory, defaultViewModelCreationExtras);
            XD0 m34068K = AbstractC13019s81.m34068K(C7914po.class);
            String mo8167h = m34068K.mo8167h();
            if (mo8167h == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            C7914po c7914po = (C7914po) rq1.m6389g("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(mo8167h), m34068K);
            this.f22278c = c7914po;
            if (c7914po.f55104w == null) {
                c7914po.f55104w = new C13330u31();
            }
            c7914po.f55104w.m6703d(this, new Z70(this, 0));
            C7914po c7914po2 = this.f22278c;
            if (c7914po2.f55105x == null) {
                c7914po2.f55105x = new C13330u31();
            }
            c7914po2.f55105x.m6703d(this, new Z70(this, 1));
        }
        this.f22279d = m10995i(AbstractC10243b80.m10587a());
        this.f22280e = m10995i(R.attr.textColorSecondary);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1816i
    public final Dialog onCreateDialog(Bundle bundle) {
        C0942O6 c0942o6 = new C0942O6(requireContext());
        C7632lo c7632lo = this.f22278c.f55084c;
        CharSequence charSequence = null;
        c0942o6.setTitle(c7632lo != null ? c7632lo.f51833a : null);
        View inflate = LayoutInflater.from(c0942o6.getContext()).inflate(2131558754, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(2131362214);
        if (textView != null) {
            C7632lo c7632lo2 = this.f22278c.f55084c;
            CharSequence charSequence2 = c7632lo2 != null ? c7632lo2.f51834b : null;
            if (TextUtils.isEmpty(charSequence2)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(charSequence2);
            }
        }
        TextView textView2 = (TextView) inflate.findViewById(2131362211);
        if (textView2 != null) {
            C7632lo c7632lo3 = this.f22278c.f55084c;
            CharSequence charSequence3 = c7632lo3 != null ? c7632lo3.f51835c : null;
            if (TextUtils.isEmpty(charSequence3)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(charSequence3);
            }
        }
        this.f22281f = (ImageView) inflate.findViewById(2131362213);
        this.f22282g = (TextView) inflate.findViewById(2131362212);
        if (FB1.m2163m0(this.f22278c.m33428a())) {
            charSequence = getString(2131951787);
        } else {
            C7914po c7914po = this.f22278c;
            String str = c7914po.f55089h;
            if (str != null) {
                charSequence = str;
            } else {
                C7632lo c7632lo4 = c7914po.f55084c;
                if (c7632lo4 != null && (charSequence = c7632lo4.f51836d) == null) {
                    charSequence = "";
                }
            }
        }
        DialogInterfaceOnClickListenerC7838oo dialogInterfaceOnClickListenerC7838oo = new DialogInterfaceOnClickListenerC7838oo(this);
        C0675K6 c0675k6 = c0942o6.f10645a;
        c0675k6.f7645i = charSequence;
        c0675k6.f7646j = dialogInterfaceOnClickListenerC7838oo;
        c0942o6.setView(inflate);
        DialogInterfaceC1008P6 create = c0942o6.create();
        create.setCanceledOnTouchOutside(false);
        return create;
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final void onPause() {
        super.onPause();
        this.f22276a.removeCallbacksAndMessages(null);
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final void onResume() {
        super.onResume();
        C7914po c7914po = this.f22278c;
        c7914po.f55103v = 0;
        c7914po.m33431d(1);
        this.f22278c.m33430c(getString(2131951875));
    }
}

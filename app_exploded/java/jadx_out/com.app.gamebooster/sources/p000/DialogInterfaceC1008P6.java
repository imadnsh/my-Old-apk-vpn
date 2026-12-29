package p000;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.unity3d.services.UnityAdsConstants;
import java.util.WeakHashMap;

/* renamed from: P6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class DialogInterfaceC1008P6 extends DialogC7659mB implements DialogInterface, InterfaceC1432Ve {

    /* renamed from: d */
    public LayoutInflaterFactory2C7823of f11341d;

    /* renamed from: e */
    public final C7904pf f11342e;

    /* renamed from: f */
    public final C0876N6 f11343f;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r2v2, types: [pf] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DialogInterfaceC1008P6(android.view.ContextThemeWrapper r5, int r6) {
        /*
            r4 = this;
            int r6 = m5534e(r6, r5)
            r0 = 1
            r1 = 2130969034(0x7f0401ca, float:1.7546738E38)
            if (r6 != 0) goto L19
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            android.content.res.Resources$Theme r3 = r5.getTheme()
            r3.resolveAttribute(r1, r2, r0)
            int r2 = r2.resourceId
            goto L1a
        L19:
            r2 = r6
        L1a:
            r4.<init>(r5, r2)
            pf r2 = new pf
            r2.<init>()
            r4.f11342e = r2
            bf r2 = r4.m5535c()
            if (r6 != 0) goto L38
            android.util.TypedValue r6 = new android.util.TypedValue
            r6.<init>()
            android.content.res.Resources$Theme r5 = r5.getTheme()
            r5.resolveAttribute(r1, r6, r0)
            int r6 = r6.resourceId
        L38:
            r5 = r2
            of r5 = (p000.LayoutInflaterFactory2C7823of) r5
            r5.f54149U = r6
            r2.mo10684d()
            N6 r5 = new N6
            android.content.Context r6 = r4.getContext()
            android.view.Window r0 = r4.getWindow()
            r5.<init>(r6, r4, r0)
            r4.f11343f = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.DialogInterfaceC1008P6.<init>(android.view.ContextThemeWrapper, int):void");
    }

    /* renamed from: e */
    public static int m5534e(int i, Context context) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(2130968632, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // p000.DialogC7659mB, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m32400b();
        LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of = (LayoutInflaterFactory2C7823of) m5535c();
        layoutInflaterFactory2C7823of.m33049x();
        ((ViewGroup) layoutInflaterFactory2C7823of.f54130B.findViewById(R.id.content)).addView(view, layoutParams);
        layoutInflaterFactory2C7823of.f54166m.m31701a(layoutInflaterFactory2C7823of.f54165l.getCallback());
    }

    /* renamed from: c */
    public final AbstractC1966bf m5535c() {
        if (this.f11341d == null) {
            DQ1 dq1 = AbstractC1966bf.f21908a;
            this.f11341d = new LayoutInflaterFactory2C7823of(getContext(), getWindow(), this, this);
        }
        return this.f11341d;
    }

    /* renamed from: d */
    public final void m5536d(Bundle bundle) {
        m5535c().mo10682a();
        super.onCreate(bundle);
        m5535c().mo10684d();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        m5535c().mo10685e();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return AbstractC13032sC2.m34195s(this.f11342e, getWindow().getDecorView(), this, keyEvent);
    }

    /* renamed from: f */
    public final void m5537f(CharSequence charSequence) {
        super.setTitle(charSequence);
        m5535c().mo10690n(charSequence);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of = (LayoutInflaterFactory2C7823of) m5535c();
        layoutInflaterFactory2C7823of.m33049x();
        return layoutInflaterFactory2C7823of.f54165l.findViewById(i);
    }

    /* renamed from: g */
    public final boolean m5538g(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        m5535c().mo10683b();
    }

    @Override // p000.DialogC7659mB, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i;
        ListAdapter listAdapter;
        View findViewById;
        m5536d(bundle);
        C0876N6 c0876n6 = this.f11343f;
        c0876n6.f9877b.setContentView(c0876n6.f9901z);
        Context context = c0876n6.f9876a;
        Window window = c0876n6.f9878c;
        View findViewById2 = window.findViewById(2131362434);
        View findViewById3 = findViewById2.findViewById(2131362620);
        View findViewById4 = findViewById2.findViewById(2131362087);
        View findViewById5 = findViewById2.findViewById(2131361960);
        ViewGroup viewGroup = (ViewGroup) findViewById2.findViewById(2131362097);
        View view = c0876n6.f9882g;
        if (view == null) {
            view = null;
        }
        boolean z = view != null;
        if (!z || !C0876N6.m4893a(view)) {
            window.setFlags(131072, 131072);
        }
        if (z) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(2131362096);
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (c0876n6.f9883h) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (c0876n6.f9881f != null) {
                ((LinearLayout.LayoutParams) ((AO0) viewGroup.getLayoutParams())).weight = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View findViewById6 = viewGroup.findViewById(2131362620);
        View findViewById7 = viewGroup.findViewById(2131362087);
        View findViewById8 = viewGroup.findViewById(2131361960);
        ViewGroup m4894b = C0876N6.m4894b(findViewById6, findViewById3);
        ViewGroup m4894b2 = C0876N6.m4894b(findViewById7, findViewById4);
        ViewGroup m4894b3 = C0876N6.m4894b(findViewById8, findViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(2131362496);
        c0876n6.f9893r = nestedScrollView;
        nestedScrollView.setFocusable(false);
        c0876n6.f9893r.setNestedScrollingEnabled(false);
        TextView textView = (TextView) m4894b2.findViewById(R.id.message);
        c0876n6.f9897v = textView;
        if (textView != null) {
            String str = c0876n6.f9880e;
            if (str != null) {
                textView.setText(str);
            } else {
                textView.setVisibility(8);
                c0876n6.f9893r.removeView(c0876n6.f9897v);
                if (c0876n6.f9881f != null) {
                    ViewGroup viewGroup2 = (ViewGroup) c0876n6.f9893r.getParent();
                    int indexOfChild = viewGroup2.indexOfChild(c0876n6.f9893r);
                    viewGroup2.removeViewAt(indexOfChild);
                    viewGroup2.addView(c0876n6.f9881f, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    m4894b2.setVisibility(8);
                }
            }
        }
        Button button = (Button) m4894b3.findViewById(R.id.button1);
        c0876n6.f9884i = button;
        ViewOnClickListenerC8212u3 viewOnClickListenerC8212u3 = c0876n6.f9875F;
        button.setOnClickListener(viewOnClickListenerC8212u3);
        if (TextUtils.isEmpty(c0876n6.f9885j)) {
            c0876n6.f9884i.setVisibility(8);
            i = 0;
        } else {
            c0876n6.f9884i.setText(c0876n6.f9885j);
            c0876n6.f9884i.setVisibility(0);
            i = 1;
        }
        Button button2 = (Button) m4894b3.findViewById(R.id.button2);
        c0876n6.f9887l = button2;
        button2.setOnClickListener(viewOnClickListenerC8212u3);
        if (TextUtils.isEmpty(c0876n6.f9888m)) {
            c0876n6.f9887l.setVisibility(8);
        } else {
            c0876n6.f9887l.setText(c0876n6.f9888m);
            c0876n6.f9887l.setVisibility(0);
            i |= 2;
        }
        Button button3 = (Button) m4894b3.findViewById(R.id.button3);
        c0876n6.f9890o = button3;
        button3.setOnClickListener(viewOnClickListenerC8212u3);
        if (TextUtils.isEmpty(c0876n6.f9891p)) {
            c0876n6.f9890o.setVisibility(8);
        } else {
            c0876n6.f9890o.setText(c0876n6.f9891p);
            c0876n6.f9890o.setVisibility(0);
            i |= 4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(2130968630, typedValue, true);
        if (typedValue.data != 0) {
            if (i == 1) {
                Button button4 = c0876n6.f9884i;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button4.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button4.setLayoutParams(layoutParams);
            } else if (i == 2) {
                Button button5 = c0876n6.f9887l;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button5.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button5.setLayoutParams(layoutParams2);
            } else if (i == 4) {
                Button button6 = c0876n6.f9890o;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button6.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button6.setLayoutParams(layoutParams3);
            }
        }
        if (i == 0) {
            m4894b3.setVisibility(8);
        }
        if (c0876n6.f9898w != null) {
            m4894b.addView(c0876n6.f9898w, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(2131362617).setVisibility(8);
        } else {
            c0876n6.f9895t = (ImageView) window.findViewById(R.id.icon);
            if (TextUtils.isEmpty(c0876n6.f9879d) || !c0876n6.f9873D) {
                window.findViewById(2131362617).setVisibility(8);
                c0876n6.f9895t.setVisibility(8);
                m4894b.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(2131361887);
                c0876n6.f9896u = textView2;
                textView2.setText(c0876n6.f9879d);
                Drawable drawable = c0876n6.f9894s;
                if (drawable != null) {
                    c0876n6.f9895t.setImageDrawable(drawable);
                } else {
                    c0876n6.f9896u.setPadding(c0876n6.f9895t.getPaddingLeft(), c0876n6.f9895t.getPaddingTop(), c0876n6.f9895t.getPaddingRight(), c0876n6.f9895t.getPaddingBottom());
                    c0876n6.f9895t.setVisibility(8);
                }
            }
        }
        boolean z2 = viewGroup.getVisibility() != 8;
        int i2 = (m4894b == null || m4894b.getVisibility() == 8) ? 0 : 1;
        boolean z3 = m4894b3.getVisibility() != 8;
        if (!z3 && (findViewById = m4894b2.findViewById(2131362599)) != null) {
            findViewById.setVisibility(0);
        }
        if (i2 != 0) {
            NestedScrollView nestedScrollView2 = c0876n6.f9893r;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View findViewById9 = (c0876n6.f9880e == null && c0876n6.f9881f == null) ? null : m4894b.findViewById(2131362616);
            if (findViewById9 != null) {
                findViewById9.setVisibility(0);
            }
        } else {
            View findViewById10 = m4894b2.findViewById(2131362600);
            if (findViewById10 != null) {
                findViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = c0876n6.f9881f;
        if (alertController$RecycleListView != null && (!z3 || i2 == 0)) {
            alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i2 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.f20383a, alertController$RecycleListView.getPaddingRight(), z3 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.f20384b);
        }
        if (!z2) {
            View view2 = c0876n6.f9881f;
            if (view2 == null) {
                view2 = c0876n6.f9893r;
            }
            if (view2 != null) {
                int i3 = z3 ? 2 : 0;
                View findViewById11 = window.findViewById(2131362495);
                View findViewById12 = window.findViewById(2131362494);
                WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                AbstractC12794qn2.m33689b(view2, i2 | i3, 3);
                if (findViewById11 != null) {
                    m4894b2.removeView(findViewById11);
                }
                if (findViewById12 != null) {
                    m4894b2.removeView(findViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = c0876n6.f9881f;
        if (alertController$RecycleListView2 == null || (listAdapter = c0876n6.f9899x) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i4 = c0876n6.f9900y;
        if (i4 > -1) {
            alertController$RecycleListView2.setItemChecked(i4, true);
            alertController$RecycleListView2.setSelection(i4);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f11343f.f9893r;
        if (nestedScrollView == null || !nestedScrollView.m9593j(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f11343f.f9893r;
        if (nestedScrollView == null || !nestedScrollView.m9593j(keyEvent)) {
            return super.onKeyUp(i, keyEvent);
        }
        return true;
    }

    @Override // p000.DialogC7659mB, android.app.Dialog
    public final void onStop() {
        super.onStop();
        LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of = (LayoutInflaterFactory2C7823of) m5535c();
        layoutInflaterFactory2C7823of.m33033B();
        AbstractC0677K8 abstractC0677K8 = layoutInflaterFactory2C7823of.f54168o;
        if (abstractC0677K8 != null) {
            abstractC0677K8.mo4068r0(false);
        }
    }

    @Override // p000.DialogC7659mB, android.app.Dialog
    public final void setContentView(int i) {
        m32400b();
        m5535c().mo10687j(i);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i) {
        super.setTitle(i);
        m5535c().mo10690n(getContext().getString(i));
    }

    @Override // p000.DialogC7659mB, android.app.Dialog
    public final void setContentView(View view) {
        m32400b();
        m5535c().mo10688k(view);
    }

    @Override // android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        m5537f(charSequence);
        C0876N6 c0876n6 = this.f11343f;
        c0876n6.f9879d = charSequence;
        TextView textView = c0876n6.f9896u;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // p000.DialogC7659mB, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m32400b();
        m5535c().mo10689l(view, layoutParams);
    }
}

package p000;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;

/* renamed from: N6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0876N6 {

    /* renamed from: A */
    public final int f9870A;

    /* renamed from: B */
    public final int f9871B;

    /* renamed from: C */
    public final int f9872C;

    /* renamed from: D */
    public final boolean f9873D;

    /* renamed from: E */
    public final HandlerC0745L6 f9874E;

    /* renamed from: a */
    public final Context f9876a;

    /* renamed from: b */
    public final DialogInterfaceC1008P6 f9877b;

    /* renamed from: c */
    public final Window f9878c;

    /* renamed from: d */
    public CharSequence f9879d;

    /* renamed from: e */
    public String f9880e;

    /* renamed from: f */
    public AlertController$RecycleListView f9881f;

    /* renamed from: g */
    public View f9882g;

    /* renamed from: i */
    public Button f9884i;

    /* renamed from: j */
    public CharSequence f9885j;

    /* renamed from: k */
    public Message f9886k;

    /* renamed from: l */
    public Button f9887l;

    /* renamed from: m */
    public CharSequence f9888m;

    /* renamed from: n */
    public Message f9889n;

    /* renamed from: o */
    public Button f9890o;

    /* renamed from: p */
    public CharSequence f9891p;

    /* renamed from: q */
    public Message f9892q;

    /* renamed from: r */
    public NestedScrollView f9893r;

    /* renamed from: s */
    public Drawable f9894s;

    /* renamed from: t */
    public ImageView f9895t;

    /* renamed from: u */
    public TextView f9896u;

    /* renamed from: v */
    public TextView f9897v;

    /* renamed from: w */
    public View f9898w;

    /* renamed from: x */
    public ListAdapter f9899x;

    /* renamed from: z */
    public final int f9901z;

    /* renamed from: h */
    public boolean f9883h = false;

    /* renamed from: y */
    public int f9900y = -1;

    /* renamed from: F */
    public final ViewOnClickListenerC8212u3 f9875F = new ViewOnClickListenerC8212u3(this, 1);

    public C0876N6(Context context, DialogInterfaceC1008P6 dialogInterfaceC1008P6, Window window) {
        this.f9876a = context;
        this.f9877b = dialogInterfaceC1008P6;
        this.f9878c = window;
        HandlerC0745L6 handlerC0745L6 = new HandlerC0745L6();
        handlerC0745L6.f8431b = new WeakReference(dialogInterfaceC1008P6);
        this.f9874E = handlerC0745L6;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC10535cw1.f42923e, 2130968631, 0);
        this.f9901z = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.getResourceId(2, 0);
        this.f9870A = obtainStyledAttributes.getResourceId(4, 0);
        obtainStyledAttributes.getResourceId(5, 0);
        this.f9871B = obtainStyledAttributes.getResourceId(7, 0);
        this.f9872C = obtainStyledAttributes.getResourceId(3, 0);
        this.f9873D = obtainStyledAttributes.getBoolean(6, true);
        obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
        dialogInterfaceC1008P6.m5535c().mo10686g(1);
    }

    /* renamed from: a */
    public static boolean m4893a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (m4893a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static ViewGroup m4894b(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    /* renamed from: c */
    public final void m4895c(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        Message obtainMessage = onClickListener != null ? this.f9874E.obtainMessage(i, onClickListener) : null;
        if (i == -3) {
            this.f9891p = charSequence;
            this.f9892q = obtainMessage;
        } else if (i == -2) {
            this.f9888m = charSequence;
            this.f9889n = obtainMessage;
        } else {
            if (i != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f9885j = charSequence;
            this.f9886k = obtainMessage;
        }
    }
}

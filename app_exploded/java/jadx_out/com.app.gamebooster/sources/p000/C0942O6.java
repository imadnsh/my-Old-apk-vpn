package p000;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;

/* renamed from: O6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C0942O6 {

    /* renamed from: a */
    public final C0675K6 f10645a;

    /* renamed from: b */
    public final int f10646b;

    public C0942O6(Context context) {
        this(context, DialogInterfaceC1008P6.m5534e(0, context));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.widget.ListAdapter] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    public DialogInterfaceC1008P6 create() {
        C0675K6 c0675k6 = this.f10645a;
        DialogInterfaceC1008P6 dialogInterfaceC1008P6 = new DialogInterfaceC1008P6(c0675k6.f7637a, this.f10646b);
        View view = c0675k6.f7641e;
        C0876N6 c0876n6 = dialogInterfaceC1008P6.f11343f;
        if (view != null) {
            c0876n6.f9898w = view;
        } else {
            CharSequence charSequence = c0675k6.f7640d;
            if (charSequence != null) {
                c0876n6.f9879d = charSequence;
                TextView textView = c0876n6.f9896u;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = c0675k6.f7639c;
            if (drawable != null) {
                c0876n6.f9894s = drawable;
                ImageView imageView = c0876n6.f9895t;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    c0876n6.f9895t.setImageDrawable(drawable);
                }
            }
        }
        String str = c0675k6.f7642f;
        if (str != null) {
            c0876n6.f9880e = str;
            TextView textView2 = c0876n6.f9897v;
            if (textView2 != null) {
                textView2.setText(str);
            }
        }
        CharSequence charSequence2 = c0675k6.f7643g;
        if (charSequence2 != null) {
            c0876n6.m4895c(-1, charSequence2, c0675k6.f7644h);
        }
        CharSequence charSequence3 = c0675k6.f7645i;
        if (charSequence3 != null) {
            c0876n6.m4895c(-2, charSequence3, c0675k6.f7646j);
        }
        String str2 = c0675k6.f7647k;
        if (str2 != null) {
            c0876n6.m4895c(-3, str2, c0675k6.f7648l);
        }
        if (c0675k6.f7650n != null || c0675k6.f7651o != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) c0675k6.f7638b.inflate(c0876n6.f9870A, (ViewGroup) null);
            int i = c0675k6.f7654r ? c0876n6.f9871B : c0876n6.f9872C;
            Object obj = c0675k6.f7651o;
            ?? r8 = obj;
            if (obj == null) {
                r8 = new C0812M6(c0675k6.f7637a, i, R.id.text1, c0675k6.f7650n);
            }
            c0876n6.f9899x = r8;
            c0876n6.f9900y = c0675k6.f7655s;
            if (c0675k6.f7652p != null) {
                alertController$RecycleListView.setOnItemClickListener(new C0600J6(c0675k6, c0876n6));
            }
            if (c0675k6.f7654r) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            c0876n6.f9881f = alertController$RecycleListView;
        }
        View view2 = c0675k6.f7653q;
        if (view2 != null) {
            c0876n6.f9882g = view2;
            c0876n6.f9883h = false;
        }
        dialogInterfaceC1008P6.setCancelable(true);
        dialogInterfaceC1008P6.setCanceledOnTouchOutside(true);
        dialogInterfaceC1008P6.setOnCancelListener(null);
        dialogInterfaceC1008P6.setOnDismissListener(null);
        DialogInterfaceOnKeyListenerC12751qZ0 dialogInterfaceOnKeyListenerC12751qZ0 = c0675k6.f7649m;
        if (dialogInterfaceOnKeyListenerC12751qZ0 != null) {
            dialogInterfaceC1008P6.setOnKeyListener(dialogInterfaceOnKeyListenerC12751qZ0);
        }
        return dialogInterfaceC1008P6;
    }

    public Context getContext() {
        return this.f10645a.f7637a;
    }

    public C0942O6 setNegativeButton(int i, DialogInterface.OnClickListener onClickListener) {
        C0675K6 c0675k6 = this.f10645a;
        c0675k6.f7645i = c0675k6.f7637a.getText(i);
        c0675k6.f7646j = onClickListener;
        return this;
    }

    public C0942O6 setPositiveButton(int i, DialogInterface.OnClickListener onClickListener) {
        C0675K6 c0675k6 = this.f10645a;
        c0675k6.f7643g = c0675k6.f7637a.getText(i);
        c0675k6.f7644h = onClickListener;
        return this;
    }

    public C0942O6 setTitle(CharSequence charSequence) {
        this.f10645a.f7640d = charSequence;
        return this;
    }

    public C0942O6 setView(View view) {
        this.f10645a.f7653q = view;
        return this;
    }

    public C0942O6(Context context, int i) {
        this.f10645a = new C0675K6(new ContextThemeWrapper(context, DialogInterfaceC1008P6.m5534e(i, context)));
        this.f10646b = i;
    }
}

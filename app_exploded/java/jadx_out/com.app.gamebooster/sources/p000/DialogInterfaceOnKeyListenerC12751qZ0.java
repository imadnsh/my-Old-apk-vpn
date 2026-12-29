package p000;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;

/* renamed from: qZ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class DialogInterfaceOnKeyListenerC12751qZ0 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, HZ0 {

    /* renamed from: a */
    public T12 f55650a;

    /* renamed from: b */
    public DialogInterfaceC1008P6 f55651b;

    /* renamed from: c */
    public C11750kP0 f55652c;

    @Override // p000.HZ0
    /* renamed from: c */
    public final void mo3228c(MenuC12588pZ0 menuC12588pZ0, boolean z) {
        DialogInterfaceC1008P6 dialogInterfaceC1008P6;
        if ((z || menuC12588pZ0 == this.f55650a) && (dialogInterfaceC1008P6 = this.f55651b) != null) {
            dialogInterfaceC1008P6.dismiss();
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        T12 t12 = this.f55650a;
        C11750kP0 c11750kP0 = this.f55652c;
        if (c11750kP0.f50820f == null) {
            c11750kP0.f50820f = new C11587jP0(c11750kP0);
        }
        t12.m33306q(c11750kP0.f50820f.getItem(i), null, 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f55652c.mo1910c(this.f55650a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        T12 t12 = this.f55650a;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f55651b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f55651b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                t12.m33300c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return t12.performShortcut(i, keyEvent, 0);
    }

    @Override // p000.HZ0
    /* renamed from: x */
    public final boolean mo3229x(MenuC12588pZ0 menuC12588pZ0) {
        return false;
    }
}

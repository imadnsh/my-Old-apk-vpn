package p000;

import android.content.DialogInterface;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.modules.dialog.DialogModule;

/* renamed from: zT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class DialogInterfaceOnClickListenerC8572zT implements DialogInterface.OnClickListener, DialogInterface.OnDismissListener {

    /* renamed from: a */
    public final Callback f61839a;

    /* renamed from: b */
    public boolean f61840b;

    /* renamed from: c */
    public final /* synthetic */ DialogModule f61841c;

    public DialogInterfaceOnClickListenerC8572zT(DialogModule dialogModule, Callback callback) {
        this.f61841c = dialogModule;
        this.f61839a = callback;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        ReactApplicationContext reactApplicationContext;
        AbstractC10379bz0.m10865q(dialogInterface, "dialog");
        if (this.f61840b) {
            return;
        }
        reactApplicationContext = this.f61841c.getReactApplicationContext();
        if (reactApplicationContext.hasActiveReactInstance()) {
            this.f61839a.invoke(DialogModule.ACTION_BUTTON_CLICKED, Integer.valueOf(i));
            this.f61840b = true;
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        ReactApplicationContext reactApplicationContext;
        if (this.f61840b) {
            return;
        }
        reactApplicationContext = this.f61841c.getReactApplicationContext();
        if (reactApplicationContext.hasActiveReactInstance()) {
            this.f61839a.invoke(DialogModule.ACTION_DISMISSED);
            this.f61840b = true;
        }
    }
}

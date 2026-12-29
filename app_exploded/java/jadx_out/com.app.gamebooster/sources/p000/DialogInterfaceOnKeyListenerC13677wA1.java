package p000;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.views.modal.ReactModalHostView;

/* renamed from: wA1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DialogInterfaceOnKeyListenerC13677wA1 implements DialogInterface.OnKeyListener {

    /* renamed from: a */
    public final /* synthetic */ C1401V9 f59567a;

    /* renamed from: b */
    public final /* synthetic */ ReactModalHostView f59568b;

    public DialogInterfaceOnKeyListenerC13677wA1(C1401V9 c1401v9, ReactModalHostView reactModalHostView) {
        this.f59567a = c1401v9;
        this.f59568b = reactModalHostView;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        AbstractC10379bz0.m10865q(dialogInterface, "dialog");
        AbstractC10379bz0.m10865q(keyEvent, "event");
        if (keyEvent.getAction() != 1) {
            return false;
        }
        if (i == 4 || i == 111) {
            this.f59567a.invoke();
            return true;
        }
        Context context = this.f59568b.getContext();
        AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        Activity currentActivity = ((ReactContext) context).getCurrentActivity();
        if (currentActivity != null) {
            return currentActivity.onKeyUp(i, keyEvent);
        }
        return false;
    }
}

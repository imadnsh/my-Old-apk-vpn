package p000;

import android.app.Notification;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.TextView;
import androidx.work.impl.foreground.SystemForegroundService;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* renamed from: Qf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC1112Qf implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f12572a;

    /* renamed from: b */
    public final int f12573b;

    /* renamed from: c */
    public final Object f12574c;

    /* renamed from: d */
    public final Object f12575d;

    public /* synthetic */ RunnableC1112Qf(Object obj, int i, Parcelable parcelable, int i2) {
        this.f12572a = i2;
        this.f12575d = obj;
        this.f12573b = i;
        this.f12574c = parcelable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12572a) {
            case 0:
                ((TextView) this.f12574c).setTypeface((Typeface) this.f12575d, this.f12573b);
                break;
            case 1:
                ((BottomSheetBehavior) this.f12575d).m16393M((View) this.f12574c, this.f12573b, false);
                break;
            case 2:
                ((BinderC0347FI) this.f12575d).f4134b.onNavigationEvent(this.f12573b, (Bundle) this.f12574c);
                break;
            case 3:
                ((B42) this.f12574c).m442b(this.f12573b, (Intent) this.f12575d);
                break;
            default:
                ((SystemForegroundService) this.f12575d).f21522e.notify(this.f12573b, (Notification) this.f12574c);
                break;
        }
    }

    public /* synthetic */ RunnableC1112Qf(Object obj, Object obj2, int i, int i2) {
        this.f12572a = i2;
        this.f12574c = obj;
        this.f12575d = obj2;
        this.f12573b = i;
    }

    public RunnableC1112Qf(BottomSheetBehavior bottomSheetBehavior, View view, int i) {
        this.f12572a = 1;
        this.f12575d = bottomSheetBehavior;
        this.f12574c = view;
        this.f12573b = i;
    }
}

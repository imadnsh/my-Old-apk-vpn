package p000;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Workers.PassiveWorker;

/* renamed from: fm1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ServiceConnectionC10994fm1 implements ServiceConnection {

    /* renamed from: a */
    public final /* synthetic */ String f45188a;

    /* renamed from: b */
    public final /* synthetic */ String f45189b;

    /* renamed from: c */
    public final /* synthetic */ String f45190c;

    /* renamed from: d */
    public final /* synthetic */ String f45191d;

    /* renamed from: e */
    public final /* synthetic */ PassiveWorker f45192e;

    public ServiceConnectionC10994fm1(PassiveWorker passiveWorker, String str, String str2, String str3, String str4) {
        this.f45192e = passiveWorker;
        this.f45188a = str;
        this.f45189b = str2;
        this.f45190c = str3;
        this.f45191d = str4;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        EDebug.m27038l("PassiveWorker::onServiceConnected() -> " + componentName.toString());
        PassiveWorker passiveWorker = this.f45192e;
        passiveWorker.f41317c = new Messenger(new HandlerC0745L6(passiveWorker, 4));
        passiveWorker.f41315a = new Messenger(iBinder);
        passiveWorker.f41316b = true;
        Bundle bundle = new Bundle();
        bundle.putString("uniqueID", this.f45188a);
        bundle.putString("customerTag", this.f45190c);
        bundle.putString("customerID", this.f45191d);
        bundle.putString("locationStr", this.f45189b);
        Message obtain = Message.obtain(null, 1, bundle);
        obtain.replyTo = passiveWorker.f41317c;
        try {
            passiveWorker.f41315a.send(obtain);
        } catch (RemoteException e) {
            EDebug.m27040l(e);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        EDebug.m27038l("PassiveWorker::onServiceDisconnected() -> " + componentName.toString());
        PassiveWorker passiveWorker = this.f45192e;
        passiveWorker.f41315a = null;
        passiveWorker.f41316b = false;
    }
}

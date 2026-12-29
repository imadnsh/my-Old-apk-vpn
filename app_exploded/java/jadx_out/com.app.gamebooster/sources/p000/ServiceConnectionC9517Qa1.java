package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.support.v4.app.INotificationSideChannel;
import android.util.Log;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: Qa1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ServiceConnectionC9517Qa1 implements Handler.Callback, ServiceConnection {

    /* renamed from: a */
    public final Context f12540a;

    /* renamed from: b */
    public final Handler f12541b;

    /* renamed from: c */
    public final HashMap f12542c = new HashMap();

    /* renamed from: d */
    public HashSet f12543d = new HashSet();

    public ServiceConnectionC9517Qa1(Context context) {
        this.f12540a = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.f12541b = new Handler(handlerThread.getLooper(), this);
    }

    /* renamed from: a */
    public final void m6063a(C9463Pa1 c9463Pa1) {
        boolean z;
        ComponentName componentName = c9463Pa1.f11664a;
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Processing component " + componentName + ", " + c9463Pa1.f11667d.size() + " queued tasks");
        }
        ArrayDeque arrayDeque = c9463Pa1.f11667d;
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (c9463Pa1.f11665b) {
            z = true;
        } else {
            Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
            Context context = this.f12540a;
            boolean bindService = context.bindService(component, this, 33);
            c9463Pa1.f11665b = bindService;
            if (bindService) {
                c9463Pa1.f11668e = 0;
            } else {
                AbstractC6925S.m30769z("NotifManCompat", "Unable to bind to listener " + componentName);
                context.unbindService(this);
            }
            z = c9463Pa1.f11665b;
        }
        if (!z || c9463Pa1.f11666c == null) {
            m6064b(c9463Pa1);
            return;
        }
        while (true) {
            C9355Na1 c9355Na1 = (C9355Na1) arrayDeque.peek();
            if (c9355Na1 == null) {
                break;
            }
            try {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Sending task " + c9355Na1);
                }
                c9463Pa1.f11666c.notify(c9355Na1.f10269a, c9355Na1.f10270b, null, c9355Na1.f10271c);
                arrayDeque.remove();
            } catch (DeadObjectException unused) {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Remote service has died: " + componentName);
                }
            } catch (RemoteException e) {
                AbstractC6925S.m30742A("NotifManCompat", "RemoteException communicating with " + componentName, e);
            }
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        m6064b(c9463Pa1);
    }

    /* renamed from: b */
    public final void m6064b(C9463Pa1 c9463Pa1) {
        ComponentName componentName = c9463Pa1.f11664a;
        ArrayDeque arrayDeque = c9463Pa1.f11667d;
        Handler handler = this.f12541b;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i = c9463Pa1.f11668e;
        int i2 = i + 1;
        c9463Pa1.f11668e = i2;
        if (i2 <= 6) {
            int i3 = (1 << i) * 1000;
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Scheduling retry for " + i3 + " ms");
            }
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), i3);
            return;
        }
        AbstractC6925S.m30769z("NotifManCompat", "Giving up on delivering " + arrayDeque.size() + " tasks to " + componentName + " after " + c9463Pa1.f11668e + " retries");
        arrayDeque.clear();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashSet hashSet;
        int i = message.what;
        if (i == 0) {
            C9355Na1 c9355Na1 = (C9355Na1) message.obj;
            String string = Settings.Secure.getString(this.f12540a.getContentResolver(), "enabled_notification_listeners");
            synchronized (C9571Ra1.f13214c) {
                if (string != null) {
                    try {
                        if (!string.equals(C9571Ra1.f13215d)) {
                            String[] split = string.split(":", -1);
                            HashSet hashSet2 = new HashSet(split.length);
                            for (String str : split) {
                                ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                                if (unflattenFromString != null) {
                                    hashSet2.add(unflattenFromString.getPackageName());
                                }
                            }
                            C9571Ra1.f13216e = hashSet2;
                            C9571Ra1.f13215d = string;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                hashSet = C9571Ra1.f13216e;
            }
            if (!hashSet.equals(this.f12543d)) {
                this.f12543d = hashSet;
                List<ResolveInfo> queryIntentServices = this.f12540a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                HashSet hashSet3 = new HashSet();
                for (ResolveInfo resolveInfo : queryIntentServices) {
                    if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (resolveInfo.serviceInfo.permission != null) {
                            AbstractC6925S.m30769z("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                        } else {
                            hashSet3.add(componentName);
                        }
                    }
                }
                Iterator it = hashSet3.iterator();
                while (it.hasNext()) {
                    ComponentName componentName2 = (ComponentName) it.next();
                    if (!this.f12542c.containsKey(componentName2)) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                        }
                        this.f12542c.put(componentName2, new C9463Pa1(componentName2));
                    }
                }
                Iterator it2 = this.f12542c.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (!hashSet3.contains(entry.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Removing listener record for " + entry.getKey());
                        }
                        C9463Pa1 c9463Pa1 = (C9463Pa1) entry.getValue();
                        if (c9463Pa1.f11665b) {
                            this.f12540a.unbindService(this);
                            c9463Pa1.f11665b = false;
                        }
                        c9463Pa1.f11666c = null;
                        it2.remove();
                    }
                }
            }
            for (C9463Pa1 c9463Pa12 : this.f12542c.values()) {
                c9463Pa12.f11667d.add(c9355Na1);
                m6063a(c9463Pa12);
            }
        } else if (i == 1) {
            C9409Oa1 c9409Oa1 = (C9409Oa1) message.obj;
            ComponentName componentName3 = c9409Oa1.f10979a;
            IBinder iBinder = c9409Oa1.f10980b;
            C9463Pa1 c9463Pa13 = (C9463Pa1) this.f12542c.get(componentName3);
            if (c9463Pa13 != null) {
                c9463Pa13.f11666c = INotificationSideChannel.Stub.asInterface(iBinder);
                c9463Pa13.f11668e = 0;
                m6063a(c9463Pa13);
                return true;
            }
        } else if (i == 2) {
            C9463Pa1 c9463Pa14 = (C9463Pa1) this.f12542c.get((ComponentName) message.obj);
            if (c9463Pa14 != null) {
                if (c9463Pa14.f11665b) {
                    this.f12540a.unbindService(this);
                    c9463Pa14.f11665b = false;
                }
                c9463Pa14.f11666c = null;
                return true;
            }
        } else {
            if (i != 3) {
                return false;
            }
            C9463Pa1 c9463Pa15 = (C9463Pa1) this.f12542c.get((ComponentName) message.obj);
            if (c9463Pa15 != null) {
                m6063a(c9463Pa15);
                return true;
            }
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Connected to service " + componentName);
        }
        this.f12541b.obtainMessage(1, new C9409Oa1(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Disconnected from service " + componentName);
        }
        this.f12541b.obtainMessage(2, componentName).sendToTarget();
    }
}

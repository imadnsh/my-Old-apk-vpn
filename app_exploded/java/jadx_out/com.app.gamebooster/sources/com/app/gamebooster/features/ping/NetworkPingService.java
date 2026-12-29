package com.app.gamebooster.features.ping;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import com.app.gamebooster.MainActivity;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.AbstractC6925S;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import p000.AbstractC0624JU;
import p000.AbstractC0804Lz;
import p000.AbstractC10369bv2;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC13186t92;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.AbstractC1609YI;
import p000.AbstractC1676ZI;
import p000.AbstractC8323vk;
import p000.BinderC12038m81;
import p000.C0027AP;
import p000.C10081a81;
import p000.C10734e81;
import p000.C11599jV0;
import p000.C13497v42;
import p000.C6552fG;
import p000.C7753ng;
import p000.C8224uF;
import p000.C9386Np0;
import p000.C9548Qp0;
import p000.C9653Sn1;
import p000.C9707Tn1;
import p000.ExecutorC0554IO;
import p000.InterfaceC1218SG;
import p000.T41;
import p000.T91;
import p000.V91;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m32050d2 = {"Lcom/app/gamebooster/features/ping/NetworkPingService;", "Landroid/app/Service;", "<init>", "()V", "m81", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class NetworkPingService extends Service {

    /* renamed from: f */
    public static final /* synthetic */ int f26637f = 0;

    /* renamed from: b */
    public boolean f26639b;

    /* renamed from: d */
    public boolean f26641d;

    /* renamed from: a */
    public final BinderC12038m81 f26638a = new BinderC12038m81();

    /* renamed from: c */
    public int f26640c = 1000;

    /* renamed from: e */
    public final C13497v42 f26642e = AbstractC13019s81.m34078U(new C6552fG(this, 20));

    /* renamed from: a */
    public final Notification m16041a(String str, C9707Tn1 c9707Tn1) {
        String str2;
        PendingIntent pendingIntent;
        String str3;
        String str4;
        Intent intent = new Intent(this, (Class<?>) NetworkPingService.class);
        intent.setAction("com.app.gamebooster.STOP_NETWORK_PING");
        PendingIntent.getService(this, 0, intent, 201326592);
        PendingIntent activity = PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) MainActivity.class), 201326592);
        if (c9707Tn1 != null) {
            str2 = AbstractC0804Lz.m4594k("Google: ", String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(c9707Tn1.f14985a.f14126a)}, 1)), "ms | Cloudflare: ", String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(c9707Tn1.f14986b.f14126a)}, 1)), "ms");
        } else {
            str2 = str;
        }
        if (c9707Tn1 != null) {
            C9653Sn1 c9653Sn1 = c9707Tn1.f14985a;
            String str5 = c9653Sn1.f14135j;
            C9653Sn1 c9653Sn12 = c9707Tn1.f14986b;
            String str6 = c9653Sn12.f14135j;
            double d = c9653Sn1.f14126a;
            double d2 = c9653Sn1.f14127b;
            double d3 = c9653Sn1.f14128c;
            int i = c9653Sn1.f14133h;
            int i2 = c9653Sn1.f14134i;
            str3 = str2;
            int i3 = c9653Sn1.f14129d;
            String str7 = c9653Sn1.f14136k;
            double d4 = c9653Sn12.f14126a;
            double d5 = c9653Sn12.f14127b;
            double d6 = c9653Sn12.f14128c;
            int i4 = c9653Sn12.f14133h;
            int i5 = c9653Sn12.f14134i;
            int i6 = c9653Sn12.f14129d;
            String str8 = c9653Sn12.f14136k;
            String string = getString(2131951901);
            String format = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
            pendingIntent = activity;
            String string2 = getString(2131951902);
            String format2 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1));
            String string3 = getString(2131951900);
            String format3 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
            String string4 = getString(2131951905);
            String string5 = getString(2131951907);
            String string6 = getString(2131951901);
            String format4 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d4)}, 1));
            String string7 = getString(2131951902);
            String format5 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d5)}, 1));
            String string8 = getString(2131951900);
            String format6 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d6)}, 1));
            String string9 = getString(2131951905);
            String string10 = getString(2131951907);
            StringBuilder m34593k = AbstractC13186t92.m34593k("Google (", str5, "):\n  ", string, " ");
            AbstractC8323vk.m35210u(m34593k, format, "ms\n  ", string2, " ");
            AbstractC8323vk.m35210u(m34593k, format2, "%\n  ", string3, " ");
            AbstractC8323vk.m35210u(m34593k, format3, "ms\n  ", string4, " ");
            AbstractC0804Lz.m4601r(i2, i, "/", "\n  ", m34593k);
            AbstractC8323vk.m35208s(i3, string5, " ", "\n  Protocol: ", m34593k);
            AbstractC8323vk.m35210u(m34593k, str7, "\n\nCloudflare (", str6, "):\n  ");
            AbstractC8323vk.m35210u(m34593k, string6, " ", format4, "ms\n  ");
            AbstractC8323vk.m35210u(m34593k, string7, " ", format5, "%\n  ");
            AbstractC8323vk.m35210u(m34593k, string8, " ", format6, "ms\n  ");
            AbstractC8323vk.m35208s(i5, string9, " ", "/", m34593k);
            m34593k.append(i4);
            m34593k.append("\n  ");
            m34593k.append(string10);
            m34593k.append(" ");
            m34593k.append(i6);
            m34593k.append("\n  Protocol: ");
            m34593k.append(str8);
            str4 = m34593k.toString();
        } else {
            pendingIntent = activity;
            str3 = str2;
            str4 = str3;
        }
        V91 v91 = new V91(this, "network_ping_channel");
        v91.f16086e = V91.m7585b(str);
        v91.f16087f = V91.m7585b(str3);
        v91.f16104w.icon = 2131231277;
        v91.m7588d(2, true);
        v91.f16091j = -1;
        v91.f16097p = "service";
        v91.f16088g = pendingIntent;
        T91 t91 = new T91(0);
        t91.f14511f = V91.m7585b(str4);
        v91.m7590f(t91);
        Notification m7586a = v91.m7586a();
        AbstractC10379bz0.m10864p(m7586a, "build(...)");
        return m7586a;
    }

    /* renamed from: b */
    public final void m16042b() {
        if (this.f26639b) {
            Log.d("NetworkPingService", "Stopping ping");
            this.f26639b = false;
            AtomicReference atomicReference = C10734e81.f43845c;
            InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) atomicReference.get();
            if (interfaceC1218SG != null) {
                AbstractC1676ZI.m8932k(interfaceC1218SG, null);
            }
            atomicReference.set(null);
            AtomicReference atomicReference2 = C10734e81.f43844b;
            InterfaceC1218SG interfaceC1218SG2 = (InterfaceC1218SG) atomicReference2.get();
            if (interfaceC1218SG2 != null) {
                AbstractC1676ZI.m8932k(interfaceC1218SG2, null);
            }
            atomicReference2.set(null);
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f26638a;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        NotificationChannel notificationChannel = new NotificationChannel("network_ping_channel", "ICMP Ping Monitor", 2);
        notificationChannel.setDescription(getString(2131951903));
        notificationChannel.setShowBadge(false);
        ((NotificationManager) this.f26642e.getValue()).createNotificationChannel(notificationChannel);
        Log.d("NetworkPingService", "Service created");
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        m16042b();
        Log.d("NetworkPingService", "Service destroyed");
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        Notification m7586a;
        try {
            String string = getString(2131951908);
            AbstractC10379bz0.m10864p(string, "getString(...)");
            m7586a = m16041a(string, null);
        } catch (Throwable th) {
            AbstractC6925S.m30752i("NetworkPingService", "Failed to build ping notification, using minimal fallback.", th);
            V91 v91 = new V91(this, "network_ping_channel");
            v91.f16086e = V91.m7585b(getString(2131951908));
            v91.f16104w.icon = 2131231277;
            v91.m7588d(2, true);
            v91.f16091j = -1;
            v91.f16097p = "service";
            m7586a = v91.m7586a();
            AbstractC10379bz0.m10864p(m7586a, "build(...)");
        }
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                startForeground(1001, m7586a, 16);
            } else {
                startForeground(1001, m7586a);
            }
            String action = intent != null ? intent.getAction() : null;
            if (action != null && action.hashCode() == -1775237079 && action.equals("com.app.gamebooster.STOP_NETWORK_PING")) {
                m16042b();
                stopForeground(true);
                stopSelf();
                return 2;
            }
            if (!this.f26639b) {
                this.f26640c = intent != null ? intent.getIntExtra("intervalMillis", 1000) : 1000;
                this.f26641d = intent != null ? intent.getBooleanExtra("forceTcp", false) : false;
                if (this.f26639b) {
                    AbstractC6925S.m30769z("NetworkPingService", "Ping already running");
                } else {
                    this.f26639b = true;
                    String m10800v = AbstractC10369bv2.m10800v(this);
                    Log.d("NetworkPingService", "Starting continuous ping — Google: 8.8.8.8, Cloudflare: 1.1.1.1, Gateway: ".concat(m10800v == null ? "not detected" : m10800v));
                    T41 t41 = C10734e81.f43843a;
                    int i3 = this.f26640c;
                    boolean z = this.f26641d;
                    C11599jV0 c11599jV0 = new C11599jV0(this, 10);
                    AtomicReference atomicReference = C10734e81.f43845c;
                    InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) atomicReference.get();
                    if (interfaceC1218SG != null) {
                        AbstractC1676ZI.m8932k(interfaceC1218SG, null);
                    }
                    C0027AP c0027ap = AbstractC0624JU.f7176a;
                    C8224uF m8923b = AbstractC1676ZI.m8923b(ExecutorC0554IO.f6345b.plus(AbstractC1609YI.m8520b()));
                    atomicReference.set(m8923b);
                    AbstractC13263th0.m34687G(m8923b, null, null, new C10081a81(m8923b, z, m10800v, c11599jV0, i3, null), 3).mo8849A(new C11599jV0(m8923b, 9));
                }
            }
            return 1;
        } catch (Throwable th2) {
            AbstractC6925S.m30752i("NetworkPingService", "Failed to enter foreground. Stopping service.", th2);
            C9548Qp0 m32789b = C7753ng.m32789b();
            String message = th2.getMessage();
            if (message == null) {
                message = "It was not possible to start the service in the foreground.";
            }
            m32789b.f12698a.mo6630b(new C9386Np0("ICMP_PING_SERVICE_FOREGROUND_FAILED", message));
            try {
                stopForeground(true);
            } catch (Throwable th3) {
                AbstractC13426uh0.m34972o(th3);
            }
            stopSelf();
            return 2;
        }
    }
}

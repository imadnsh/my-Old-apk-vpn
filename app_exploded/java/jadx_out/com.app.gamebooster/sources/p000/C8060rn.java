package p000;

import android.content.Context;
import android.content.IntentFilter;

/* renamed from: rn */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8060rn extends AbstractC7457jE {

    /* renamed from: f */
    public final C7623lf f56454f;

    /* renamed from: g */
    public final /* synthetic */ int f56455g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8060rn(Context context, C10859ev2 c10859ev2, int i) {
        super(context, c10859ev2);
        this.f56455g = i;
        this.f56454f = new C7623lf(this, 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if (r0.equals("android.intent.action.DEVICE_STORAGE_OK") == false) goto L20;
     */
    @Override // p000.AbstractC7457jE
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo31453g() {
        /*
            r5 = this;
            int r0 = r5.f56455g
            switch(r0) {
                case 0: goto L8e;
                case 1: goto L47;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r5.f49883b
            android.content.Context r0 = (android.content.Context) r0
            r1 = 0
            android.content.IntentFilter r2 = r5.m33958k()
            android.content.Intent r0 = r0.registerReceiver(r1, r2)
            r1 = 1
            if (r0 == 0) goto L42
            java.lang.String r2 = r0.getAction()
            if (r2 != 0) goto L1c
            goto L42
        L1c:
            java.lang.String r0 = r0.getAction()
            r2 = 0
            if (r0 == 0) goto L41
            int r3 = r0.hashCode()
            r4 = -1181163412(0xffffffffb998e06c, float:-2.9158907E-4)
            if (r3 == r4) goto L3b
            r4 = -730838620(0xffffffffd47049a4, float:-4.12811054E12)
            if (r3 == r4) goto L32
            goto L41
        L32:
            java.lang.String r3 = "android.intent.action.DEVICE_STORAGE_OK"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L42
            goto L41
        L3b:
            java.lang.String r1 = "android.intent.action.DEVICE_STORAGE_LOW"
            boolean r0 = r0.equals(r1)
        L41:
            r1 = r2
        L42:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L47:
            android.content.IntentFilter r0 = new android.content.IntentFilter
            java.lang.String r1 = "android.intent.action.BATTERY_CHANGED"
            r0.<init>(r1)
            java.lang.Object r1 = r5.f49883b
            android.content.Context r1 = (android.content.Context) r1
            r2 = 0
            android.content.Intent r0 = r1.registerReceiver(r2, r0)
            if (r0 != 0) goto L67
            y80 r0 = p000.C13996y80.m35989h()
            java.lang.String r1 = p000.AbstractC8259un.f58651a
            java.lang.String r2 = "getInitialState - null intent received"
            r0.m35992f(r1, r2)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L8d
        L67:
            java.lang.String r1 = "status"
            r2 = -1
            int r1 = r0.getIntExtra(r1, r2)
            java.lang.String r3 = "level"
            int r3 = r0.getIntExtra(r3, r2)
            java.lang.String r4 = "scale"
            int r0 = r0.getIntExtra(r4, r2)
            float r2 = (float) r3
            float r0 = (float) r0
            float r2 = r2 / r0
            r0 = 1
            if (r1 == r0) goto L89
            r1 = 1041865114(0x3e19999a, float:0.15)
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 <= 0) goto L88
            goto L89
        L88:
            r0 = 0
        L89:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L8d:
            return r0
        L8e:
            android.content.IntentFilter r0 = new android.content.IntentFilter
            java.lang.String r1 = "android.intent.action.BATTERY_CHANGED"
            r0.<init>(r1)
            java.lang.Object r1 = r5.f49883b
            android.content.Context r1 = (android.content.Context) r1
            r2 = 0
            android.content.Intent r0 = r1.registerReceiver(r2, r0)
            if (r0 != 0) goto Lae
            y80 r0 = p000.C13996y80.m35989h()
            java.lang.String r1 = p000.AbstractC8123sn.f57223a
            java.lang.String r2 = "getInitialState - null intent received"
            r0.m35992f(r1, r2)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto Lc3
        Lae:
            java.lang.String r1 = "status"
            r2 = -1
            int r0 = r0.getIntExtra(r1, r2)
            r1 = 2
            if (r0 == r1) goto Lbe
            r1 = 5
            if (r0 != r1) goto Lbc
            goto Lbe
        Lbc:
            r0 = 0
            goto Lbf
        Lbe:
            r0 = 1
        Lbf:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        Lc3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8060rn.mo31453g():java.lang.Object");
    }

    @Override // p000.AbstractC7457jE
    /* renamed from: i */
    public final void mo31455i() {
        C13996y80.m35989h().m35991e(AbstractC0991Oq.f11165a, getClass().getSimpleName().concat(": registering receiver"));
        ((Context) this.f49883b).registerReceiver(this.f56454f, m33958k());
    }

    @Override // p000.AbstractC7457jE
    /* renamed from: j */
    public final void mo31456j() {
        C13996y80.m35989h().m35991e(AbstractC0991Oq.f11165a, getClass().getSimpleName().concat(": unregistering receiver"));
        ((Context) this.f49883b).unregisterReceiver(this.f56454f);
    }

    /* renamed from: k */
    public final IntentFilter m33958k() {
        switch (this.f56455g) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.CHARGING");
                intentFilter.addAction("android.os.action.DISCHARGING");
                return intentFilter;
            case 1:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.BATTERY_OKAY");
                intentFilter2.addAction("android.intent.action.BATTERY_LOW");
                return intentFilter2;
            default:
                IntentFilter intentFilter3 = new IntentFilter();
                intentFilter3.addAction("android.intent.action.DEVICE_STORAGE_OK");
                intentFilter3.addAction("android.intent.action.DEVICE_STORAGE_LOW");
                return intentFilter3;
        }
    }
}

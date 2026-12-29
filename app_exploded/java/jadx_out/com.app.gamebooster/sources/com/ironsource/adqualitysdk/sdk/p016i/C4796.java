package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﺀ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4796 {

    /* renamed from: ﱡ */
    public static C4796 f34247;

    /* renamed from: ﾇ */
    public final Context f34253;

    /* renamed from: ﻏ */
    public static final String f34249 = StringFog.decrypt("g6ot92K1/kiuoS33fYPBRqGkKfN8\n", "z8VOlg73jCc=\n");

    /* renamed from: ﺙ */
    public static final Object f34248 = new Object();

    /* renamed from: ﾒ */
    public boolean f34254 = true;

    /* renamed from: ｋ */
    public final HashMap f34252 = new HashMap();

    /* renamed from: ﻛ */
    public final HashMap f34251 = new HashMap();

    /* renamed from: ﻐ */
    public final ArrayList f34250 = new ArrayList();

    public C4796(Context context) {
        this.f34253 = context;
        new HandlerC4817(this, context.getMainLooper());
    }

    /* renamed from: ﾒ */
    public static C4796 m21023(Context context) {
        C4796 c4796;
        synchronized (f34248) {
            try {
                if (f34247 == null) {
                    f34247 = new C4796(context.getApplicationContext());
                }
                c4796 = f34247;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4796;
    }

    /* renamed from: ｋ */
    public final void m21024() {
        synchronized (this.f34252) {
            try {
                Iterator it = new HashMap(this.f34252).keySet().iterator();
                while (it.hasNext()) {
                    m21027((BroadcastReceiver) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: ﾇ */
    public final synchronized void m21025() {
        this.f34254 = false;
        m21024();
    }

    /* renamed from: ﾒ */
    public final synchronized void m21026() {
        this.f34254 = true;
    }

    /* renamed from: ﾒ */
    public final void m21027(BroadcastReceiver broadcastReceiver) {
        synchronized (this.f34252) {
            try {
                ArrayList arrayList = (ArrayList) this.f34252.remove(broadcastReceiver);
                if (arrayList == null) {
                    return;
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    IntentFilter intentFilter = (IntentFilter) arrayList.get(i);
                    for (int i2 = 0; i2 < intentFilter.countActions(); i2++) {
                        String action = intentFilter.getAction(i2);
                        ArrayList arrayList2 = (ArrayList) this.f34251.get(action);
                        if (arrayList2 != null) {
                            if (arrayList2.size() <= 0) {
                                if (arrayList2.size() <= 0) {
                                    this.f34251.remove(action);
                                }
                            } else {
                                if (arrayList2.get(0) != null) {
                                    throw new ClassCastException();
                                }
                                throw null;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

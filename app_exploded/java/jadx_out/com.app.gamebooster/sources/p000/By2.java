package p000;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import com.unity3d.services.UnityAdsConstants;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class By2 extends ContentObserver {

    /* renamed from: a */
    public final Context f1454a;

    /* renamed from: b */
    public final AudioManager f1455b;

    /* renamed from: c */
    public final C13252td1 f1456c;

    /* renamed from: d */
    public final C8389wm f1457d;

    /* renamed from: e */
    public float f1458e;

    public By2(Handler handler, Context context, C13252td1 c13252td1, C8389wm c8389wm) {
        super(handler);
        this.f1454a = context;
        this.f1455b = (AudioManager) context.getSystemService("audio");
        this.f1456c = c13252td1;
        this.f1457d = c8389wm;
    }

    /* renamed from: a */
    public final float m944a() {
        AudioManager audioManager = this.f1455b;
        int streamVolume = audioManager.getStreamVolume(3);
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        this.f1456c.getClass();
        if (streamMaxVolume <= 0 || streamVolume <= 0) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        float f = streamVolume / streamMaxVolume;
        if (f > 1.0f) {
            return 1.0f;
        }
        return f;
    }

    /* renamed from: b */
    public final void m945b() {
        float f = this.f1458e;
        C8389wm c8389wm = this.f1457d;
        c8389wm.f59949b = f;
        if (((Vx2) c8389wm.f59952e) == null) {
            c8389wm.f59952e = Vx2.f16595c;
        }
        Iterator it = Collections.unmodifiableCollection(((Vx2) c8389wm.f59952e).f16597b).iterator();
        while (it.hasNext()) {
            AbstractC0535I5 abstractC0535I5 = ((Ww2) it.next()).f17308e;
            C8364wN.f59691n.m35383j(abstractC0535I5.m3422h(), "setDeviceVolume", Float.valueOf(f), (String) abstractC0535I5.f6181b);
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        float m944a = m944a();
        if (m944a != this.f1458e) {
            this.f1458e = m944a;
            m945b();
        }
    }
}

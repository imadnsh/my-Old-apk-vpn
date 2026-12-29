package p000;

import android.os.Handler;
import android.os.Looper;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import java.util.LinkedHashMap;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Z60 implements Runnable {

    /* renamed from: e */
    public static final String f19011e = C9568Qz0.class.getSimpleName();

    /* renamed from: a */
    public int f19012a = 1;

    /* renamed from: b */
    public final Handler f19013b = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    public final LinkedHashMap f19014c = new LinkedHashMap();

    /* renamed from: d */
    public final LinkedHashMap f19015d;

    public Z60() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f19015d = linkedHashMap;
        linkedHashMap.put("fopen", new X60(this, 0));
        linkedHashMap.put("fclose", new X60(this, 1));
        linkedHashMap.put("fread", new X60(this, 2));
    }

    /* renamed from: a */
    public static final int m8816a(Z60 z60, String str) {
        int i = z60.f19012a;
        z60.f19012a = i + 1;
        Integer valueOf = Integer.valueOf(i);
        LinkedHashMap linkedHashMap = z60.f19014c;
        linkedHashMap.put(valueOf, new Y60(str));
        if (linkedHashMap.size() == 1) {
            z60.f19013b.postDelayed(z60, DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS);
        }
        return i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f19014c) {
            Set entrySet = this.f19014c.entrySet();
            C0301Eb c0301Eb = new C0301Eb(25);
            AbstractC10379bz0.m10865q(entrySet, "<this>");
            AbstractC8539yz.m36254z0(entrySet, c0301Eb, true);
            if (!this.f19014c.isEmpty()) {
                this.f19013b.postDelayed(this, DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS);
            }
        }
    }
}

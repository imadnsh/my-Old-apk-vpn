package p000;

import android.graphics.Matrix;
import android.graphics.Path;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class KU0 {

    /* renamed from: a */
    public float f7976a;

    /* renamed from: b */
    public float f7977b;

    /* renamed from: c */
    public float f7978c;

    /* renamed from: d */
    public float f7979d;

    /* renamed from: e */
    public float f7980e;

    /* renamed from: f */
    public Object f7981f = new ArrayList();

    /* renamed from: g */
    public Object f7982g = new ArrayList();

    public KU0() {
        m4137d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 270.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    /* renamed from: a */
    public void m4134a(float f) {
        float f2 = this.f7979d;
        if (f2 == f) {
            return;
        }
        float f3 = ((f - f2) + 360.0f) % 360.0f;
        if (f3 > 180.0f) {
            return;
        }
        float f4 = this.f7977b;
        float f5 = this.f7978c;
        TS1 ts1 = new TS1(f4, f5, f4, f5);
        ts1.f14723f = this.f7979d;
        ts1.f14724g = f3;
        ((ArrayList) this.f7982g).add(new RS1(ts1));
        this.f7979d = f;
    }

    /* renamed from: b */
    public void m4135b(Matrix matrix, Path path) {
        ArrayList arrayList = (ArrayList) this.f7981f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((VS1) arrayList.get(i)).mo7003a(matrix, path);
        }
    }

    /* renamed from: c */
    public void m4136c(float f, float f2) {
        US1 us1 = new US1();
        us1.f15456b = f;
        us1.f15457c = f2;
        ((ArrayList) this.f7981f).add(us1);
        SS1 ss1 = new SS1(us1, this.f7977b, this.f7978c);
        float m6718b = ss1.m6718b() + 270.0f;
        float m6718b2 = ss1.m6718b() + 270.0f;
        m4134a(m6718b);
        ((ArrayList) this.f7982g).add(ss1);
        this.f7979d = m6718b2;
        this.f7977b = f;
        this.f7978c = f2;
    }

    /* renamed from: d */
    public void m4137d(float f, float f2, float f3) {
        this.f7976a = f;
        this.f7977b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f7978c = f;
        this.f7979d = f2;
        this.f7980e = (f2 + f3) % 360.0f;
        ((ArrayList) this.f7981f).clear();
        ((ArrayList) this.f7982g).clear();
    }
}

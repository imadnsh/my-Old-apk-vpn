package p000;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class XI0 {

    /* renamed from: g */
    public static final C6505eZ f17558g = new C6505eZ(27);

    /* renamed from: a */
    public final Context f17559a;

    /* renamed from: b */
    public final LinkedHashMap f17560b;

    /* renamed from: c */
    public int f17561c;

    /* renamed from: d */
    public final int f17562d;

    /* renamed from: e */
    public final LinkedHashSet f17563e;

    /* renamed from: f */
    public final Set f17564f;

    public XI0(Context context, LinkedHashMap linkedHashMap, int i, int i2, Set set) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f17559a = context;
        this.f17560b = linkedHashMap;
        this.f17561c = i;
        this.f17562d = i2;
        this.f17563e = linkedHashSet;
        this.f17564f = set;
    }

    /* renamed from: a */
    public final int m8186a(AbstractC0565IZ abstractC0565IZ) {
        RJ0 m7770b = Vs2.m7770b(abstractC0565IZ);
        synchronized (this) {
            Integer num = (Integer) this.f17560b.get(m7770b);
            if (num != null) {
                int intValue = num.intValue();
                this.f17563e.add(Integer.valueOf(intValue));
                return intValue;
            }
            int i = this.f17561c;
            while (this.f17564f.contains(Integer.valueOf(i))) {
                i = (i + 1) % WJ0.f16845c;
                if (i == this.f17561c) {
                    throw new IllegalArgumentException("Cannot assign a valid layout index to the new layout: no free index left.");
                }
            }
            this.f17561c = (i + 1) % WJ0.f16845c;
            this.f17563e.add(Integer.valueOf(i));
            this.f17564f.add(Integer.valueOf(i));
            this.f17560b.put(m7770b, Integer.valueOf(i));
            return i;
        }
    }

    /* renamed from: b */
    public final Object m8187b(C1113Qg c1113Qg) {
        Object m33057d = C12447oh0.f54207a.m33057d(this.f17559a, C10272bK0.f21751b, AbstractC9327Mm1.m4805l(this.f17562d, "appWidgetLayout-"), new WI0(this, null), c1113Qg);
        return m33057d == EnumC1281TG.f14601a ? m33057d : Ti2.f14964a;
    }
}

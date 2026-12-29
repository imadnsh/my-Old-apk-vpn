package p000;

import android.graphics.Bitmap;
import com.ironsource.C5126m4;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* renamed from: uV1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13396uV1 {

    /* renamed from: d */
    public static final Bitmap.Config[] f58487d;

    /* renamed from: e */
    public static final Bitmap.Config[] f58488e;

    /* renamed from: f */
    public static final Bitmap.Config[] f58489f;

    /* renamed from: g */
    public static final Bitmap.Config[] f58490g;

    /* renamed from: h */
    public static final Bitmap.Config[] f58491h;

    /* renamed from: a */
    public final UU0 f58492a = new UU0(1);

    /* renamed from: b */
    public final C11197gz2 f58493b = new C11197gz2(16, (byte) 0);

    /* renamed from: c */
    public final HashMap f58494c = new HashMap();

    static {
        Bitmap.Config[] configArr = (Bitmap.Config[]) Arrays.copyOf(new Bitmap.Config[]{Bitmap.Config.ARGB_8888, null}, 3);
        configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        f58487d = configArr;
        f58488e = configArr;
        f58489f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f58490g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f58491h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    /* renamed from: c */
    public static String m34913c(int i, Bitmap.Config config) {
        return C5126m4.j.f36037d + i + "](" + config + ")";
    }

    /* renamed from: a */
    public final void m34914a(Integer num, Bitmap bitmap) {
        NavigableMap m34916d = m34916d(bitmap.getConfig());
        Integer num2 = (Integer) m34916d.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                m34916d.remove(num);
                return;
            } else {
                m34916d.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + m34913c(AbstractC10992fl2.m29625c(bitmap), bitmap.getConfig()) + ", this: " + this);
    }

    /* renamed from: b */
    public final Bitmap m34915b(int i, int i2, Bitmap.Config config) {
        Bitmap.Config[] configArr;
        int m29626d = AbstractC10992fl2.m29626d(config) * i * i2;
        UU0 uu0 = this.f58492a;
        InterfaceC12639pq1 interfaceC12639pq1 = (InterfaceC12639pq1) ((ArrayDeque) uu0.f1b).poll();
        if (interfaceC12639pq1 == null) {
            interfaceC12639pq1 = uu0.m7318F0();
        }
        C13233tV1 c13233tV1 = (C13233tV1) interfaceC12639pq1;
        c13233tV1.f57780b = m29626d;
        c13233tV1.f57781c = config;
        if (Bitmap.Config.RGBA_F16.equals(config)) {
            configArr = f58488e;
        } else {
            int i3 = AbstractC13070sV1.f57035a[config.ordinal()];
            configArr = i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? new Bitmap.Config[]{config} : f58491h : f58490g : f58489f : f58487d;
        }
        int length = configArr.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                break;
            }
            Bitmap.Config config2 = configArr[i4];
            Integer num = (Integer) m34916d(config2).ceilingKey(Integer.valueOf(m29626d));
            if (num == null || num.intValue() > m29626d * 8) {
                i4++;
            } else if (num.intValue() != m29626d || (config2 != null ? !config2.equals(config) : config != null)) {
                uu0.m7E0(c13233tV1);
                int intValue = num.intValue();
                InterfaceC12639pq1 interfaceC12639pq12 = (InterfaceC12639pq1) ((ArrayDeque) uu0.f1b).poll();
                if (interfaceC12639pq12 == null) {
                    interfaceC12639pq12 = uu0.m7318F0();
                }
                c13233tV1 = (C13233tV1) interfaceC12639pq12;
                c13233tV1.f57780b = intValue;
                c13233tV1.f57781c = config2;
            }
        }
        Bitmap bitmap = (Bitmap) this.f58493b.m29965n(c13233tV1);
        if (bitmap != null) {
            m34914a(Integer.valueOf(c13233tV1.f57780b), bitmap);
            bitmap.reconfigure(i, i2, config);
        }
        return bitmap;
    }

    /* renamed from: d */
    public final NavigableMap m34916d(Bitmap.Config config) {
        HashMap hashMap = this.f58494c;
        NavigableMap navigableMap = (NavigableMap) hashMap.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        hashMap.put(config, treeMap);
        return treeMap;
    }

    /* renamed from: e */
    public final void m34917e(Bitmap bitmap) {
        int m29625c = AbstractC10992fl2.m29625c(bitmap);
        Bitmap.Config config = bitmap.getConfig();
        UU0 uu0 = this.f58492a;
        InterfaceC12639pq1 interfaceC12639pq1 = (InterfaceC12639pq1) ((ArrayDeque) uu0.f1b).poll();
        if (interfaceC12639pq1 == null) {
            interfaceC12639pq1 = uu0.m7318F0();
        }
        C13233tV1 c13233tV1 = (C13233tV1) interfaceC12639pq1;
        c13233tV1.f57780b = m29625c;
        c13233tV1.f57781c = config;
        this.f58493b.m29970s(c13233tV1, bitmap);
        NavigableMap m34916d = m34916d(bitmap.getConfig());
        Integer num = (Integer) m34916d.get(Integer.valueOf(c13233tV1.f57780b));
        m34916d.put(Integer.valueOf(c13233tV1.f57780b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    public final String toString() {
        StringBuilder m35205p = AbstractC8323vk.m35205p("SizeConfigStrategy{groupedMap=");
        m35205p.append(this.f58493b);
        m35205p.append(", sortedSizes=(");
        HashMap hashMap = this.f58494c;
        for (Map.Entry entry : hashMap.entrySet()) {
            m35205p.append(entry.getKey());
            m35205p.append('[');
            m35205p.append(entry.getValue());
            m35205p.append("], ");
        }
        if (!hashMap.isEmpty()) {
            m35205p.replace(m35205p.length() - 2, m35205p.length(), "");
        }
        m35205p.append(")}");
        return m35205p.toString();
    }
}

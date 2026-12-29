package p000;

import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ZP0 {

    /* renamed from: a */
    public final InterfaceC13291tq1 f19250a;

    /* renamed from: b */
    public final List f19251b;

    /* renamed from: c */
    public final String f19252c;

    public ZP0(Class cls, Class cls2, Class cls3, List list, InterfaceC13291tq1 interfaceC13291tq1) {
        this.f19250a = interfaceC13291tq1;
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        this.f19251b = list;
        this.f19252c = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* renamed from: a */
    public final JH1 m8957a(int i, int i2, C6454dm c6454dm, InterfaceC0549IJ interfaceC0549IJ, C8721Bg1 c8721Bg1) {
        InterfaceC13291tq1 interfaceC13291tq1 = this.f19250a;
        List list = (List) interfaceC13291tq1.mo3940b();
        H02.m2941p(list, "Argument must not be null");
        List list2 = list;
        try {
            List list3 = this.f19251b;
            int size = list3.size();
            JH1 jh1 = null;
            for (int i3 = 0; i3 < size; i3++) {
                try {
                    jh1 = ((C8564zM) list3.get(i3)).m36305a(i, i2, c6454dm, interfaceC0549IJ, c8721Bg1);
                } catch (GlideException e) {
                    list2.add(e);
                }
                if (jh1 != null) {
                    break;
                }
            }
            if (jh1 != null) {
                return jh1;
            }
            throw new GlideException(this.f19252c, new ArrayList(list2));
        } finally {
            interfaceC13291tq1.mo3939a(list2);
        }
    }

    public final String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f19251b.toArray()) + '}';
    }
}

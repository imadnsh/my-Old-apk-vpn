package p000;

import android.util.Log;
import com.bumptech.glide.load.engine.GlideException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: zM */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8564zM {

    /* renamed from: a */
    public final Class f61790a;

    /* renamed from: b */
    public final List f61791b;

    /* renamed from: c */
    public final ZH1 f61792c;

    /* renamed from: d */
    public final InterfaceC13291tq1 f61793d;

    /* renamed from: e */
    public final String f61794e;

    public C8564zM(Class cls, Class cls2, Class cls3, List list, ZH1 zh1, InterfaceC13291tq1 interfaceC13291tq1) {
        this.f61790a = cls;
        this.f61791b = list;
        this.f61792c = zh1;
        this.f61793d = interfaceC13291tq1;
        this.f61794e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b9, code lost:
    
        if (r0 == 3) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00be, code lost:
    
        if (r2 != 2) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00bb, code lost:
    
        if (r0 == 1) goto L35;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.JH1 m36305a(int r17, int r18, p000.C6454dm r19, p000.InterfaceC0549IJ r20, p000.C8721Bg1 r21) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8564zM.m36305a(int, int, dm, IJ, Bg1):JH1");
    }

    /* renamed from: b */
    public final JH1 m36306b(InterfaceC0549IJ interfaceC0549IJ, int i, int i2, C8721Bg1 c8721Bg1, List list) {
        List list2 = this.f61791b;
        int size = list2.size();
        JH1 jh1 = null;
        for (int i3 = 0; i3 < size; i3++) {
            NH1 nh1 = (NH1) list2.get(i3);
            try {
                if (nh1.mo225a(interfaceC0549IJ.mo3444d(), c8721Bg1)) {
                    jh1 = nh1.mo226b(interfaceC0549IJ.mo3444d(), i, i2, c8721Bg1);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + nh1, e);
                }
                list.add(e);
            }
            if (jh1 != null) {
                break;
            }
        }
        if (jh1 != null) {
            return jh1;
        }
        throw new GlideException(this.f61794e, new ArrayList(list));
    }

    public final String toString() {
        return "DecodePath{ dataClass=" + this.f61790a + ", decoders=" + this.f61791b + ", transcoder=" + this.f61792c + '}';
    }
}

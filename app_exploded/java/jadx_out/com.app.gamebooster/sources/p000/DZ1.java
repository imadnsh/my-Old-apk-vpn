package p000;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class DZ1 {

    /* renamed from: a */
    public int[] f2730a;

    /* renamed from: c */
    public final C10251bA2 f2732c;

    /* renamed from: d */
    public ByteBuffer f2733d;

    /* renamed from: e */
    public byte[] f2734e;

    /* renamed from: f */
    public short[] f2735f;

    /* renamed from: g */
    public byte[] f2736g;

    /* renamed from: h */
    public byte[] f2737h;

    /* renamed from: i */
    public byte[] f2738i;

    /* renamed from: j */
    public final int[] f2739j;

    /* renamed from: k */
    public int f2740k;

    /* renamed from: l */
    public C8720Bg0 f2741l;

    /* renamed from: m */
    public Bitmap f2742m;

    /* renamed from: n */
    public final boolean f2743n;

    /* renamed from: o */
    public int f2744o;

    /* renamed from: p */
    public final int f2745p;

    /* renamed from: q */
    public final int f2746q;

    /* renamed from: r */
    public final int f2747r;

    /* renamed from: s */
    public Boolean f2748s;

    /* renamed from: b */
    public final int[] f2731b = new int[256];

    /* renamed from: t */
    public Bitmap.Config f2749t = Bitmap.Config.ARGB_8888;

    public DZ1(C10251bA2 c10251bA2, C8720Bg0 c8720Bg0, ByteBuffer byteBuffer, int i) {
        this.f2732c = c10251bA2;
        this.f2741l = new C8720Bg0();
        synchronized (this) {
            try {
                if (i <= 0) {
                    throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
                }
                int highestOneBit = Integer.highestOneBit(i);
                this.f2744o = 0;
                this.f2741l = c8720Bg0;
                this.f2740k = -1;
                ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                this.f2733d = asReadOnlyBuffer;
                asReadOnlyBuffer.position(0);
                this.f2733d.order(ByteOrder.LITTLE_ENDIAN);
                this.f2743n = false;
                Iterator it = c8720Bg0.f1202e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (((C13749wg0) it.next()).f59871g == 3) {
                        this.f2743n = true;
                        break;
                    }
                }
                this.f2745p = highestOneBit;
                int i2 = c8720Bg0.f1203f;
                this.f2747r = i2 / highestOneBit;
                int i3 = c8720Bg0.f1204g;
                this.f2746q = i3 / highestOneBit;
                int i4 = i2 * i3;
                C13210tK0 c13210tK0 = (C13210tK0) this.f2732c.f21692b;
                this.f2738i = c13210tK0 == null ? new byte[i4] : (byte[]) c13210tK0.m34631f(byte[].class, i4);
                C10251bA2 c10251bA22 = this.f2732c;
                int i5 = this.f2747r * this.f2746q;
                C13210tK0 c13210tK02 = (C13210tK0) c10251bA22.f21692b;
                this.f2739j = c13210tK02 == null ? new int[i5] : (int[]) c13210tK02.m34631f(int[].class, i5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public final Bitmap m1528a() {
        Boolean bool = this.f2748s;
        Bitmap mo3904a = ((InterfaceC0655Jo) this.f2732c.f21691a).mo3904a(this.f2747r, this.f2746q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f2749t);
        mo3904a.setHasAlpha(true);
        return mo3904a;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0051 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0007, B:6:0x000f, B:9:0x0040, B:14:0x004a, B:16:0x0051, B:18:0x005b, B:19:0x0066, B:20:0x005e, B:21:0x0068, B:23:0x0079, B:24:0x0085, B:27:0x008e, B:29:0x0092, B:31:0x009a, B:32:0x00ad, B:36:0x00b1, B:38:0x00b5, B:40:0x00c7, B:42:0x00cb, B:43:0x00cf, B:46:0x008a, B:48:0x00d5, B:50:0x00dd, B:53:0x0017, B:55:0x001f, B:56:0x003e), top: B:3:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0079 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0007, B:6:0x000f, B:9:0x0040, B:14:0x004a, B:16:0x0051, B:18:0x005b, B:19:0x0066, B:20:0x005e, B:21:0x0068, B:23:0x0079, B:24:0x0085, B:27:0x008e, B:29:0x0092, B:31:0x009a, B:32:0x00ad, B:36:0x00b1, B:38:0x00b5, B:40:0x00c7, B:42:0x00cb, B:43:0x00cf, B:46:0x008a, B:48:0x00d5, B:50:0x00dd, B:53:0x0017, B:55:0x001f, B:56:0x003e), top: B:3:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0092 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0007, B:6:0x000f, B:9:0x0040, B:14:0x004a, B:16:0x0051, B:18:0x005b, B:19:0x0066, B:20:0x005e, B:21:0x0068, B:23:0x0079, B:24:0x0085, B:27:0x008e, B:29:0x0092, B:31:0x009a, B:32:0x00ad, B:36:0x00b1, B:38:0x00b5, B:40:0x00c7, B:42:0x00cb, B:43:0x00cf, B:46:0x008a, B:48:0x00d5, B:50:0x00dd, B:53:0x0017, B:55:0x001f, B:56:0x003e), top: B:3:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b1 A[Catch: all -> 0x0014, TRY_ENTER, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0007, B:6:0x000f, B:9:0x0040, B:14:0x004a, B:16:0x0051, B:18:0x005b, B:19:0x0066, B:20:0x005e, B:21:0x0068, B:23:0x0079, B:24:0x0085, B:27:0x008e, B:29:0x0092, B:31:0x009a, B:32:0x00ad, B:36:0x00b1, B:38:0x00b5, B:40:0x00c7, B:42:0x00cb, B:43:0x00cf, B:46:0x008a, B:48:0x00d5, B:50:0x00dd, B:53:0x0017, B:55:0x001f, B:56:0x003e), top: B:3:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008a A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0007, B:6:0x000f, B:9:0x0040, B:14:0x004a, B:16:0x0051, B:18:0x005b, B:19:0x0066, B:20:0x005e, B:21:0x0068, B:23:0x0079, B:24:0x0085, B:27:0x008e, B:29:0x0092, B:31:0x009a, B:32:0x00ad, B:36:0x00b1, B:38:0x00b5, B:40:0x00c7, B:42:0x00cb, B:43:0x00cf, B:46:0x008a, B:48:0x00d5, B:50:0x00dd, B:53:0x0017, B:55:0x001f, B:56:0x003e), top: B:3:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00dd A[Catch: all -> 0x0014, TRY_LEAVE, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0007, B:6:0x000f, B:9:0x0040, B:14:0x004a, B:16:0x0051, B:18:0x005b, B:19:0x0066, B:20:0x005e, B:21:0x0068, B:23:0x0079, B:24:0x0085, B:27:0x008e, B:29:0x0092, B:31:0x009a, B:32:0x00ad, B:36:0x00b1, B:38:0x00b5, B:40:0x00c7, B:42:0x00cb, B:43:0x00cf, B:46:0x008a, B:48:0x00d5, B:50:0x00dd, B:53:0x0017, B:55:0x001f, B:56:0x003e), top: B:3:0x0007 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized android.graphics.Bitmap m1529b() {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.DZ1.m1529b():android.graphics.Bitmap");
    }

    /* renamed from: c */
    public final void m1530c(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f2749t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0045, code lost:
    
        if (r5.f1207j == r36.f59872h) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005e  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap m1531d(p000.C13749wg0 r36, p000.C13749wg0 r37) {
        /*
            Method dump skipped, instructions count: 1039
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.DZ1.m1531d(wg0, wg0):android.graphics.Bitmap");
    }
}

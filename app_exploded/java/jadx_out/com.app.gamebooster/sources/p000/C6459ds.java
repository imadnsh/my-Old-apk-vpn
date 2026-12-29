package p000;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.ComponentCallbacks2C2920a;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.ironsource.C5126m4;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* renamed from: ds */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6459ds implements NH1 {

    /* renamed from: f */
    public static final U81 f43667f = new U81(14);

    /* renamed from: g */
    public static final C0941O5 f43668g = new C0941O5(8);

    /* renamed from: a */
    public final Context f43669a;

    /* renamed from: b */
    public final ArrayList f43670b;

    /* renamed from: e */
    public final C10251bA2 f43673e;

    /* renamed from: d */
    public final U81 f43672d = f43667f;

    /* renamed from: c */
    public final C0941O5 f43671c = f43668g;

    public C6459ds(Context context, ArrayList arrayList, InterfaceC0655Jo interfaceC0655Jo, C13210tK0 c13210tK0) {
        this.f43669a = context.getApplicationContext();
        this.f43670b = arrayList;
        this.f43673e = new C10251bA2(interfaceC0655Jo, c13210tK0);
    }

    /* renamed from: d */
    public static int m28928d(C8720Bg0 c8720Bg0, int i, int i2) {
        int min = Math.min(c8720Bg0.f1204g / i2, c8720Bg0.f1203f / i);
        int max = Math.max(1, min == 0 ? 0 : Integer.highestOneBit(min));
        if (Log.isLoggable("BufferGifDecoder", 2) && max > 1) {
            StringBuilder m2533o = GD0.m2533o(max, "Downsampling GIF, sampleSize: ", i, ", target dimens: [", "x");
            m2533o.append(i2);
            m2533o.append("], actual dimens: [");
            m2533o.append(c8720Bg0.f1203f);
            m2533o.append("x");
            m2533o.append(c8720Bg0.f1204g);
            m2533o.append(C5126m4.j.f36039e);
            Log.v("BufferGifDecoder", m2533o.toString());
        }
        return max;
    }

    @Override // p000.NH1
    /* renamed from: a */
    public final boolean mo225a(Object obj, C8721Bg1 c8721Bg1) {
        return !((Boolean) c8721Bg1.m711a(AbstractC8828Dg0.f2814b)).booleanValue() && AbstractC6490eM.m29048R(this.f43670b, (ByteBuffer) obj) == ImageHeaderParser$ImageType.GIF;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:30:0x005b
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1179)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // p000.NH1
    /* renamed from: b */
    public final p000.JH1 mo226b(java.lang.Object r8, int r9, int r10, p000.C8721Bg1 r11) {
        /*
            r7 = this;
            r2 = r8
            java.nio.ByteBuffer r2 = (java.nio.ByteBuffer) r2
            O5 r8 = r7.f43671c
            monitor-enter(r8)
            java.lang.Object r0 = r8.f10640b     // Catch: java.lang.Throwable -> L56
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0     // Catch: java.lang.Throwable -> L56
            java.lang.Object r0 = r0.poll()     // Catch: java.lang.Throwable -> L56
            Cg0 r0 = (p000.C8774Cg0) r0     // Catch: java.lang.Throwable -> L56
            if (r0 != 0) goto L17
            Cg0 r0 = new Cg0     // Catch: java.lang.Throwable -> L19
            r0.<init>()     // Catch: java.lang.Throwable -> L19
        L17:
            r5 = r0
            goto L1d
        L19:
            r0 = move-exception
            r9 = r0
            r1 = r7
            goto L59
        L1d:
            r0 = 0
            r5.f2129b = r0     // Catch: java.lang.Throwable -> L56
            byte[] r0 = r5.f2128a     // Catch: java.lang.Throwable -> L56
            r1 = 0
            java.util.Arrays.fill(r0, r1)     // Catch: java.lang.Throwable -> L56
            Bg0 r0 = new Bg0     // Catch: java.lang.Throwable -> L56
            r0.<init>()     // Catch: java.lang.Throwable -> L56
            r5.f2130c = r0     // Catch: java.lang.Throwable -> L56
            r5.f2131d = r1     // Catch: java.lang.Throwable -> L56
            java.nio.ByteBuffer r0 = r2.asReadOnlyBuffer()     // Catch: java.lang.Throwable -> L56
            r5.f2129b = r0     // Catch: java.lang.Throwable -> L56
            r0.position(r1)     // Catch: java.lang.Throwable -> L56
            java.nio.ByteBuffer r0 = r5.f2129b     // Catch: java.lang.Throwable -> L56
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch: java.lang.Throwable -> L56
            r0.order(r1)     // Catch: java.lang.Throwable -> L56
            monitor-exit(r8)
            r1 = r7
            r3 = r9
            r4 = r10
            r6 = r11
            ug0 r8 = r1.m28929c(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L4e
            O5 r9 = r1.f43671c
            r9.m5165r(r5)
            return r8
        L4e:
            r0 = move-exception
            r8 = r0
            O5 r9 = r1.f43671c
            r9.m5165r(r5)
            throw r8
        L56:
            r0 = move-exception
            r1 = r7
        L58:
            r9 = r0
        L59:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L5b
            throw r9
        L5b:
            r0 = move-exception
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6459ds.mo226b(java.lang.Object, int, int, Bg1):JH1");
    }

    /* renamed from: c */
    public final C13423ug0 m28929c(ByteBuffer byteBuffer, int i, int i2, C8774Cg0 c8774Cg0, C8721Bg1 c8721Bg1) {
        StringBuilder sb;
        int i3 = AbstractC13715wS0.f59737b;
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            C8720Bg0 m1279b = c8774Cg0.m1279b();
            if (m1279b.f1200c > 0 && m1279b.f1199b == 0) {
                Bitmap.Config config = c8721Bg1.m711a(AbstractC8828Dg0.f2813a) == EnumC8231uM.f58382b ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                int m28928d = m28928d(m1279b, i, i2);
                U81 u81 = this.f43672d;
                C10251bA2 c10251bA2 = this.f43673e;
                u81.getClass();
                DZ1 dz1 = new DZ1(c10251bA2, m1279b, byteBuffer, m28928d);
                dz1.m1530c(config);
                dz1.f2740k = (dz1.f2740k + 1) % dz1.f2741l.f1200c;
                Bitmap m1529b = dz1.m1529b();
                if (m1529b == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        sb = new StringBuilder("Decoded GIF from stream in ");
                        sb.append(AbstractC13715wS0.m35396a(elapsedRealtimeNanos));
                        Log.v("BufferGifDecoder", sb.toString());
                        return null;
                    }
                    return null;
                }
                C13423ug0 c13423ug0 = new C13423ug0(0, new C13260tg0(new C0505Hc(new C8666Ag0(ComponentCallbacks2C2920a.m16008a(this.f43669a), dz1, i, i2, m1529b), 1)));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + AbstractC13715wS0.m35396a(elapsedRealtimeNanos));
                }
                return c13423ug0;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                sb = new StringBuilder("Decoded GIF from stream in ");
                sb.append(AbstractC13715wS0.m35396a(elapsedRealtimeNanos));
                Log.v("BufferGifDecoder", sb.toString());
                return null;
            }
            return null;
        } catch (Throwable th) {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + AbstractC13715wS0.m35396a(elapsedRealtimeNanos));
            }
            throw th;
        }
    }
}

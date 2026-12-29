package p000;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Pm2 implements NH1 {

    /* renamed from: d */
    public static final C14075yg1 f11875d = new C14075yg1("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new Dh2());

    /* renamed from: e */
    public static final C14075yg1 f11876e = new C14075yg1("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new C11381i62());

    /* renamed from: f */
    public static final C10084a91 f11877f = new C10084a91();

    /* renamed from: g */
    public static final List f11878g = Collections.unmodifiableList(Arrays.asList("TP1A", "TD1A.220804.031"));

    /* renamed from: a */
    public final Nm2 f11879a;

    /* renamed from: b */
    public final InterfaceC0655Jo f11880b;

    /* renamed from: c */
    public final C10084a91 f11881c = f11877f;

    public Pm2(InterfaceC0655Jo interfaceC0655Jo, Nm2 nm2) {
        this.f11880b = interfaceC0655Jo;
        this.f11879a = nm2;
    }

    @Override // p000.NH1
    /* renamed from: a */
    public final boolean mo225a(Object obj, C8721Bg1 c8721Bg1) {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.NH1
    /* renamed from: b */
    public final JH1 mo226b(Object obj, int i, int i2, C8721Bg1 c8721Bg1) {
        boolean isTerminated;
        boolean isTerminated2;
        long longValue = ((Long) c8721Bg1.m711a(f11875d)).longValue();
        if (longValue < 0 && longValue != -1) {
            throw new IllegalArgumentException(GD0.m2529k("Requested frame must be non-negative, or DEFAULT_FRAME, given: ", longValue));
        }
        Integer num = (Integer) c8721Bg1.m711a(f11876e);
        if (num == null) {
            num = 2;
        }
        C0166CV c0166cv = (C0166CV) c8721Bg1.m711a(C0166CV.f1946g);
        if (c0166cv == null) {
            c0166cv = C0166CV.f1945f;
        }
        C0166CV c0166cv2 = c0166cv;
        this.f11881c.getClass();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        boolean z = false;
        try {
            this.f11879a.mo5030i(mediaMetadataRetriever, obj);
            Bitmap m5693c = m5693c(obj, mediaMetadataRetriever, longValue, num.intValue(), i, i2, c0166cv2);
            if (Build.VERSION.SDK_INT < 29) {
                mediaMetadataRetriever.release();
            } else if (mediaMetadataRetriever instanceof AutoCloseable) {
                mediaMetadataRetriever.close();
            } else if (mediaMetadataRetriever instanceof ExecutorService) {
                ExecutorService executorService = (ExecutorService) mediaMetadataRetriever;
                if (executorService != ForkJoinPool.commonPool() && !(isTerminated2 = executorService.isTerminated())) {
                    executorService.shutdown();
                    while (!isTerminated2) {
                        try {
                            isTerminated2 = executorService.awaitTermination(1L, TimeUnit.DAYS);
                        } catch (InterruptedException unused) {
                            if (!z) {
                                executorService.shutdownNow();
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
            } else {
                mediaMetadataRetriever.release();
            }
            return C0726Ko.m4190b(this.f11880b, m5693c);
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT < 29) {
                mediaMetadataRetriever.release();
            } else if (mediaMetadataRetriever instanceof AutoCloseable) {
                mediaMetadataRetriever.close();
            } else if (mediaMetadataRetriever instanceof ExecutorService) {
                ExecutorService executorService2 = (ExecutorService) mediaMetadataRetriever;
                if (executorService2 != ForkJoinPool.commonPool() && !(isTerminated = executorService2.isTerminated())) {
                    executorService2.shutdown();
                    while (!isTerminated) {
                        try {
                            isTerminated = executorService2.awaitTermination(1L, TimeUnit.DAYS);
                        } catch (InterruptedException unused2) {
                            if (!z) {
                                executorService2.shutdownNow();
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
            } else {
                mediaMetadataRetriever.release();
            }
            throw th;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|1|(4:5|6|7|(1:9)(6:10|11|12|(2:14|(1:16)(3:17|18|19))|22|23))|38|(5:43|44|45|(1:51)|49)|(1:57)|58|(3:91|(0)|(1:74)(2:75|76))(4:62|(3:65|(1:67)(1:89)|63)|90|(0)(0))|68|69|70|(3:78|79|(3:81|(1:83)|84))|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006d, code lost:
    
        if (r5 != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0177, code lost:
    
        if (android.util.Log.isLoggable("VideoDecoder", 3) != false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0179, code lost:
    
        android.util.Log.d("VideoDecoder", "Exception trying to extract HDR transfer function or rotation");
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0106, code lost:
    
        if (r0 < 33) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0180 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0181  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap m5693c(java.lang.Object r14, android.media.MediaMetadataRetriever r15, long r16, int r18, int r19, int r20, p000.C0166CV r21) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Pm2.m5693c(java.lang.Object, android.media.MediaMetadataRetriever, long, int, int, int, CV):android.graphics.Bitmap");
    }
}

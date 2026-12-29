package p000;

import android.R;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.media3.common.C1848C;
import com.facebook.react.bridge.Promise;
import com.facebook.react.fabric.interop.UIBlock;
import com.facebook.react.fabric.interop.UIBlockViewResolver;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import io.sentry.config.AbstractC7152a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.Deflater;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Uo2 implements Bh2, UIBlock {

    /* renamed from: n */
    public static byte[] f15727n = new byte[C1848C.DEFAULT_BUFFER_SEGMENT_SIZE];

    /* renamed from: o */
    public static final Object f15728o = new Object();

    /* renamed from: p */
    public static final Set f15729p = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: a */
    public final int f15730a;

    /* renamed from: b */
    public final String f15731b;

    /* renamed from: c */
    public final int f15732c;

    /* renamed from: d */
    public final double f15733d;

    /* renamed from: e */
    public final Integer f15734e;

    /* renamed from: f */
    public final Integer f15735f;

    /* renamed from: g */
    public final File f15736g;

    /* renamed from: h */
    public final String f15737h;

    /* renamed from: i */
    public final Promise f15738i;

    /* renamed from: j */
    public final Boolean f15739j;

    /* renamed from: k */
    public final boolean f15740k;

    /* renamed from: l */
    public final Activity f15741l;

    /* renamed from: m */
    public final Executor f15742m;

    public Uo2(int i, String str, int i2, double d, Integer num, Integer num2, File file, String str2, Boolean bool, Activity activity, boolean z, Promise promise, Executor executor) {
        this.f15730a = i;
        this.f15731b = str;
        this.f15732c = i2;
        this.f15733d = d;
        this.f15734e = num;
        this.f15735f = num2;
        this.f15736g = file;
        this.f15737h = str2;
        this.f15739j = bool;
        this.f15741l = activity;
        this.f15740k = z;
        this.f15738i = promise;
        this.f15742m = executor;
    }

    /* renamed from: a */
    public static void m7410a(Uo2 uo2, View view) {
        String sb;
        boolean z = -1 == uo2.f15732c;
        boolean equals = "zip-base64".equals(uo2.f15737h);
        So2 so2 = new So2(f15727n);
        try {
            Point m7421g = uo2.m7421g(view, so2);
            so2.close();
            f15727n = so2.m6788e();
            int size = so2.size();
            Locale locale = Locale.US;
            String str = m7421g.x + ":" + m7421g.y + C5626m.f40461ad;
            if (!z) {
                str = "";
            }
            if (equals) {
                Deflater deflater = new Deflater();
                deflater.setInput(f15727n, 0, size);
                deflater.finish();
                So2 so22 = new So2(new byte[32]);
                byte[] bArr = new byte[1024];
                while (!deflater.finished()) {
                    so22.write(bArr, 0, deflater.deflate(bArr));
                }
                StringBuilder m35205p = AbstractC8323vk.m35205p(str);
                m35205p.append(Base64.encodeToString(so22.m6788e(), 0, so22.size(), 2));
                sb = m35205p.toString();
            } else {
                StringBuilder m35205p2 = AbstractC8323vk.m35205p(str);
                m35205p2.append(Base64.encodeToString(f15727n, 0, size, 2));
                sb = m35205p2.toString();
            }
            uo2.f15738i.resolve(sb);
        } catch (Throwable th) {
            so2.close();
            throw th;
        }
    }

    /* renamed from: b */
    public static void m7411b(Uo2 uo2, View view) {
        So2 so2 = new So2(f15727n);
        try {
            uo2.m7421g(view, so2);
            so2.close();
            f15727n = so2.m6788e();
            String encodeToString = Base64.encodeToString(f15727n, 0, so2.size(), 2);
            String str = uo2.f15731b;
            if ("jpg".equals(str)) {
                str = "jpeg";
            }
            uo2.f15738i.resolve("data:image/" + str + ";base64," + encodeToString);
        } catch (Throwable th) {
            so2.close();
            throw th;
        }
    }

    /* renamed from: c */
    public static void m7412c(Uo2 uo2, View view) {
        File file = uo2.f15736g;
        String uri = Uri.fromFile(file).toString();
        FileOutputStream m31041k = AbstractC7152a.m31041k(new FileOutputStream(file), file);
        So2 so2 = new So2(f15727n);
        try {
            Point m7421g = uo2.m7421g(view, so2);
            so2.close();
            f15727n = so2.m6788e();
            int size = so2.size();
            Locale locale = Locale.US;
            m31041k.write((m7421g.x + ":" + m7421g.y + C5626m.f40461ad).getBytes(Charset.forName("US-ASCII")));
            m31041k.write(f15727n, 0, size);
            m31041k.close();
            uo2.f15738i.resolve(uri);
        } catch (Throwable th) {
            so2.close();
            throw th;
        }
    }

    /* renamed from: e */
    public static Bitmap m7413e(int i, int i2) {
        synchronized (f15728o) {
            try {
                for (Bitmap bitmap : f15729p) {
                    if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
                        f15729p.remove(bitmap);
                        bitmap.eraseColor(0);
                        return bitmap;
                    }
                }
                return Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: f */
    public static Matrix m7414f(Canvas canvas, View view, View view2) {
        Matrix matrix = new Matrix();
        LinkedList linkedList = new LinkedList();
        if (view2 != view) {
            View view3 = view2;
            while (view3 != null && view3 != view) {
                linkedList.add(view3);
                Object parent = view3.getParent();
                view3 = parent instanceof View ? (View) parent : null;
            }
        }
        LinkedList linkedList2 = new LinkedList(linkedList);
        if (!linkedList2.isEmpty()) {
            Collections.reverse(linkedList2);
            Iterator it = linkedList2.iterator();
            while (it.hasNext()) {
                View view4 = (View) it.next();
                canvas.save();
                int i = 0;
                float translationX = view4.getTranslationX() + view4.getLeft() + (view4 != view2 ? view4.getPaddingLeft() : 0);
                int top = view4.getTop();
                if (view4 != view2) {
                    i = view4.getPaddingTop();
                }
                float translationY = view4.getTranslationY() + top + i;
                canvas.translate(translationX, translationY);
                canvas.rotate(view4.getRotation(), view4.getPivotX(), view4.getPivotY());
                canvas.scale(view4.getScaleX(), view4.getScaleY());
                matrix.postTranslate(translationX, translationY);
                matrix.postRotate(view4.getRotation(), view4.getPivotX(), view4.getPivotY());
                matrix.postScale(view4.getScaleX(), view4.getScaleY());
            }
        }
        return matrix;
    }

    /* renamed from: i */
    public static void m7415i(ScrollView scrollView, int i, int i2) {
        scrollView.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        scrollView.layout(scrollView.getLeft(), scrollView.getTop(), scrollView.getLeft() + i, scrollView.getTop() + i2);
    }

    /* renamed from: j */
    public static ArrayList m7416j(View view) {
        if (!(view instanceof ViewGroup)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            arrayList2.addAll(m7416j(viewGroup.getChildAt(i)));
        }
        return arrayList2;
    }

    /* renamed from: k */
    public static Bitmap m7417k(int i, int i2) {
        synchronized (f15728o) {
            try {
                for (Bitmap bitmap : f15729p) {
                    if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
                        f15729p.remove(bitmap);
                        bitmap.eraseColor(0);
                        return bitmap;
                    }
                }
                return Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: l */
    public static void m7418l(View view, ArrayList arrayList) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            float alpha = view.getAlpha();
            if (alpha > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && alpha < 1.0f && viewGroup.getChildCount() > 1 && view.hasOverlappingRendering() && view.getLayerType() == 0) {
                arrayList.add(view);
                view.setLayerType(1, null);
            }
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m7418l(viewGroup.getChildAt(i), arrayList);
            }
        }
    }

    /* renamed from: m */
    public static void m7419m(Bitmap bitmap) {
        synchronized (f15728o) {
            f15729p.add(bitmap);
        }
    }

    /* renamed from: n */
    public static void m7420n(Xx2 xx2, AtomicBoolean atomicBoolean) {
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            try {
                xx2.m8347a0(atomicBoolean2);
                return;
            } finally {
                atomicBoolean.set(true);
            }
        }
        AtomicInteger atomicInteger = new AtomicInteger(0);
        AtomicReference atomicReference = new AtomicReference();
        Handler handler = new Handler(Looper.getMainLooper());
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Po2 po2 = new Po2(atomicInteger, countDownLatch, xx2, atomicBoolean2, atomicReference, atomicBoolean);
        if (!handler.post(po2)) {
            atomicBoolean.set(true);
            throw new RuntimeException("Failed to post task to UI thread (looper exiting?)");
        }
        long nanos = TimeUnit.SECONDS.toNanos(5L) + System.nanoTime();
        boolean z = false;
        while (true) {
            try {
                long nanoTime = nanos - System.nanoTime();
                if (nanoTime <= 0) {
                    atomicBoolean2.set(true);
                    handler.removeCallbacks(po2);
                    if (atomicInteger.compareAndSet(0, 2)) {
                        atomicBoolean.set(true);
                    }
                    AbstractC6925S.m30751h("Uo2", "Timed out waiting for UI thread after 5s");
                    throw new To2("Timed out waiting for UI thread after 5s");
                }
                try {
                } catch (InterruptedException unused) {
                    z = true;
                }
                if (countDownLatch.await(nanoTime, TimeUnit.NANOSECONDS)) {
                    Throwable th = (Throwable) atomicReference.get();
                    if (th == null) {
                        if (z) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                        return;
                    } else {
                        if (th instanceof RuntimeException) {
                            throw ((RuntimeException) th);
                        }
                        if (!(th instanceof Error)) {
                            throw new RuntimeException(th);
                        }
                        throw ((Error) th);
                    }
                }
            } catch (Throwable th2) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
    }

    @Override // p000.Bh2
    /* renamed from: d */
    public final void mo717d(N61 n61) {
        m7422h(n61, null);
    }

    @Override // com.facebook.react.fabric.interop.UIBlock
    public final void execute(UIBlockViewResolver uIBlockViewResolver) {
        m7422h(null, uIBlockViewResolver);
    }

    /* renamed from: g */
    public final Point m7421g(View view, OutputStream outputStream) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        Bitmap bitmap4;
        Bitmap bitmap5;
        Integer num;
        int i;
        int i2;
        View view2 = view;
        AtomicReference atomicReference = new AtomicReference();
        AtomicReference atomicReference2 = new AtomicReference();
        AtomicReference atomicReference3 = new AtomicReference();
        AtomicReference atomicReference4 = new AtomicReference();
        boolean z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        try {
            Paint paint = new Paint();
            int i3 = 1;
            paint.setAntiAlias(true);
            paint.setFilterBitmap(true);
            paint.setDither(true);
            Xx2 xx2 = new Xx2();
            xx2.f18153f = this;
            xx2.f18148a = view2;
            xx2.f18149b = atomicReference3;
            xx2.f18150c = atomicReference;
            xx2.f18151d = atomicReference4;
            xx2.f18152e = atomicReference2;
            m7420n(xx2, atomicBoolean);
            bitmap2 = (Bitmap) atomicReference.get();
            try {
                Canvas canvas = (Canvas) atomicReference2.get();
                Point point = (Point) atomicReference3.get();
                if (bitmap2 == null || canvas == null || point == null) {
                    throw new RuntimeException("Impossible to snapshot the view: capture aborted");
                }
                int i4 = point.x;
                int i5 = point.y;
                Iterator it = m7416j(view2).iterator();
                while (it.hasNext()) {
                    View view3 = (View) it.next();
                    if (view3 instanceof TextureView) {
                        if (view3.getVisibility() == 0) {
                            TextureView textureView = (TextureView) view3;
                            textureView.setOpaque(z);
                            Bitmap bitmap6 = textureView.getBitmap(m7417k(view3.getWidth(), view3.getHeight()));
                            int save = canvas.save();
                            m7414f(canvas, view2, view3);
                            canvas.drawBitmap(bitmap6, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, paint);
                            canvas.restoreToCount(save);
                            m7419m(bitmap6);
                        }
                    } else if ((view3 instanceof SurfaceView) && this.f15740k) {
                        SurfaceView surfaceView = (SurfaceView) view3;
                        CountDownLatch countDownLatch = new CountDownLatch(i3);
                        Bitmap m7417k = m7417k(view3.getWidth(), view3.getHeight());
                        try {
                            i = i4;
                            i2 = i5;
                        } catch (Exception e) {
                            e = e;
                            i = i4;
                            i2 = i5;
                        }
                        try {
                            PixelCopy.request(surfaceView, m7417k, new Qo2(this, canvas, view2, (SurfaceView) view3, m7417k, paint, countDownLatch), new Handler(Looper.getMainLooper()));
                            countDownLatch.await(5L, TimeUnit.SECONDS);
                        } catch (Exception e2) {
                            e = e2;
                            AbstractC6925S.m30752i("Uo2", "Cannot PixelCopy for " + surfaceView, e);
                            view2 = view;
                            i4 = i;
                            i5 = i2;
                            z = false;
                            i3 = 1;
                        }
                        view2 = view;
                        i4 = i;
                        i5 = i2;
                        z = false;
                        i3 = 1;
                    }
                    i = i4;
                    i2 = i5;
                    view2 = view;
                    i4 = i;
                    i5 = i2;
                    z = false;
                    i3 = 1;
                }
                int i6 = i4;
                int i7 = i5;
                Integer num2 = this.f15734e;
                if (num2 == null || (num = this.f15735f) == null || (num2.intValue() == i6 && num.intValue() == i7)) {
                    bitmap4 = bitmap2;
                } else {
                    Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap2, num2.intValue(), num.intValue(), true);
                    Bitmap bitmap7 = (Bitmap) atomicReference4.getAndSet(null);
                    if (bitmap7 != null) {
                        m7419m(bitmap7);
                    }
                    bitmap4 = createScaledBitmap;
                }
                try {
                    int i8 = this.f15732c;
                    if (-1 == i8 && (outputStream instanceof So2)) {
                        int i9 = i6 * i7 * 4;
                        So2 so2 = (So2) outputStream;
                        bitmap4.copyPixelsToBuffer(so2.m6787c(i9));
                        so2.m6789g(i9);
                    } else {
                        bitmap4.compress(Ro2.f13369b[i8], (int) (this.f15733d * 100.0d), outputStream);
                    }
                    if (atomicBoolean.get() && (bitmap5 = (Bitmap) atomicReference4.getAndSet(null)) != null) {
                        m7419m(bitmap5);
                    }
                    if (bitmap4 != bitmap2) {
                        m7419m(bitmap4);
                    }
                    return point;
                } catch (Throwable th) {
                    th = th;
                    bitmap2 = bitmap4;
                    bitmap = bitmap2;
                    if (atomicBoolean.get() && (bitmap3 = (Bitmap) atomicReference4.getAndSet(null)) != null) {
                        m7419m(bitmap3);
                    }
                    if (bitmap2 != bitmap) {
                        m7419m(bitmap2);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                bitmap = bitmap2;
            }
        } catch (Throwable th3) {
            th = th3;
            bitmap = null;
            bitmap2 = null;
        }
    }

    /* renamed from: h */
    public final void m7422h(N61 n61, UIBlockViewResolver uIBlockViewResolver) {
        Promise promise = this.f15738i;
        int i = this.f15730a;
        try {
            View findViewById = i == -1 ? this.f15741l.getWindow().getDecorView().findViewById(R.id.content) : uIBlockViewResolver != null ? uIBlockViewResolver.resolveView(i) : n61.resolveView(i);
            if (findViewById != null) {
                this.f15742m.execute(new RunnableC12529p80(18, this, findViewById));
                return;
            }
            AbstractC6925S.m30752i("Uo2", AbstractC9327Mm1.m4805l(i, "No view found with reactTag: "), new AssertionError());
            promise.reject("E_UNABLE_TO_SNAPSHOT", "No view found with reactTag: " + i);
        } catch (Throwable th) {
            AbstractC6925S.m30752i("Uo2", "Failed to resolve view for snapshot", th);
            promise.reject("E_UNABLE_TO_SNAPSHOT", "Failed to resolve view for snapshot: " + (th.getMessage() != null ? th.getMessage() : th.toString()), th);
        }
    }
}

package p000;

import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.fabric.SurfaceHandlerBinding;
import com.facebook.react.runtime.ReactHostImpl;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: lC1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11887lC1 implements InterfaceC11724kC1 {

    /* renamed from: a */
    public final SurfaceHandlerBinding f51402a;

    /* renamed from: b */
    public Context f51403b;

    /* renamed from: c */
    public final AtomicReference f51404c;

    /* renamed from: d */
    public final AtomicReference f51405d;

    public C11887lC1(Context context, String str, Bundle bundle) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(str, "moduleName");
        SurfaceHandlerBinding surfaceHandlerBinding = new SurfaceHandlerBinding(str);
        this.f51402a = surfaceHandlerBinding;
        this.f51403b = context;
        NativeMap nativeMap = null;
        this.f51404c = new AtomicReference(null);
        this.f51405d = new AtomicReference(null);
        if (bundle != null) {
            Object fromBundle = Arguments.fromBundle(bundle);
            AbstractC10379bz0.m10863o(fromBundle, "null cannot be cast to non-null type com.facebook.react.bridge.NativeMap");
            nativeMap = (NativeMap) fromBundle;
        }
        surfaceHandlerBinding.setProps(nativeMap);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        surfaceHandlerBinding.setLayoutConstraints(View.MeasureSpec.makeMeasureSpec(displayMetrics.widthPixels, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(displayMetrics.heightPixels, Integer.MIN_VALUE), 0, 0, context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true), Y51.m8403J(context), displayMetrics.density, ((JA1) AbstractC1676ZI.f19141f).enableFontScaleChangesUpdatingLayout() ? context.getResources().getConfiguration().fontScale : 1.0f);
    }

    /* renamed from: a */
    public final void m32159a(InterfaceC9029Gz1 interfaceC9029Gz1) {
        AtomicReference atomicReference;
        AbstractC10379bz0.m10865q(interfaceC9029Gz1, "host");
        if (!(interfaceC9029Gz1 instanceof ReactHostImpl)) {
            throw new IllegalArgumentException("ReactSurfaceImpl.attach can only attach to ReactHostImpl.");
        }
        do {
            atomicReference = this.f51405d;
            if (atomicReference.compareAndSet(null, interfaceC9029Gz1)) {
                return;
            }
        } while (atomicReference.get() == null);
        throw new IllegalStateException("This surface is already attached to a host!");
    }

    /* renamed from: b */
    public final void m32160b(C12050mC1 c12050mC1) {
        AtomicReference atomicReference;
        do {
            atomicReference = this.f51404c;
            if (atomicReference.compareAndSet(null, c12050mC1)) {
                Context context = c12050mC1.getContext();
                AbstractC10379bz0.m10864p(context, "getContext(...)");
                this.f51403b = context;
                return;
            }
        } while (atomicReference.get() == null);
        throw new IllegalStateException("Trying to call ReactSurface.attachView(), but the view is already attached.");
    }

    /* renamed from: c */
    public final ReactHostImpl m32161c() {
        return (ReactHostImpl) this.f51405d.get();
    }

    /* renamed from: d */
    public final C12851r62 m32162d() {
        if (this.f51404c.get() == null) {
            C12851r62 c12851r62 = C12851r62.f55951g;
            return C10084a91.m9221i(new IllegalStateException("Trying to call ReactSurface.start(), but view is not created."));
        }
        ReactHostImpl m32161c = m32161c();
        if (m32161c == null) {
            C12851r62 c12851r622 = C12851r62.f55951g;
            return C10084a91.m9221i(new IllegalStateException("Trying to call ReactSurface.start(), but no ReactHost is attached."));
        }
        String str = "startSurface(surfaceId = " + this.f51402a.getSurfaceId() + ")";
        m32161c.m16225h(str, "Schedule");
        m32161c.m16224g("attachSurface(surfaceId = " + this.f51402a.getSurfaceId() + ")");
        synchronized (m32161c.f26812j) {
            m32161c.f26812j.add(this);
        }
        Executor executor = m32161c.f26806d;
        int i = 0;
        C9353Mz1 c9353Mz1 = new C9353Mz1(m32161c, str, this, i);
        C12851r62 c12851r623 = C12851r62.f55951g;
        int i2 = 2;
        return C12851r62.m33761a(C10084a91.m9220g(new CallableC9083Hz1(m32161c, i), executor).m33767g(new C9407Nz1(m32161c, str, c9353Mz1, i2), executor), new C9515Pz1(m32161c, i2));
    }

    /* renamed from: e */
    public final synchronized void m32163e(int i, int i2, int i3, int i4) {
        SurfaceHandlerBinding surfaceHandlerBinding = this.f51402a;
        Context context = this.f51403b;
        AbstractC10379bz0.m10865q(context, "context");
        surfaceHandlerBinding.setLayoutConstraints(i, i2, i3, i4, context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true), Y51.m8403J(this.f51403b), this.f51403b.getResources().getDisplayMetrics().density, ((JA1) AbstractC1676ZI.f19141f).enableFontScaleChangesUpdatingLayout() ? this.f51403b.getResources().getConfiguration().fontScale : 1.0f);
    }
}

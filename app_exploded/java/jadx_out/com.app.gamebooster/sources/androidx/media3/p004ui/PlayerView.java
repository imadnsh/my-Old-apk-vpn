package androidx.media3.p004ui;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.common.AdOverlayInfo;
import androidx.media3.common.AdViewProvider;
import androidx.media3.common.ErrorMessageProvider;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.image.ImageOutput;
import com.unity3d.services.UnityAdsConstants;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import p000.AbstractC10047Zv1;
import p000.AbstractC12315ns0;
import p000.AbstractC14102yp1;
import p000.C11606jY1;
import p000.C12307np1;
import p000.C12763qd1;
import p000.C13125sp1;
import p000.C8793Cp1;
import p000.InterfaceC10350bp1;
import p000.InterfaceC12144mp1;
import p000.InterfaceC8118si;
import p000.InterfaceC8685Ap1;
import p000.InterfaceC8739Bp1;
import p000.Rm2;
import p000.ViewOnLayoutChangeListenerC14264zp1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class PlayerView extends FrameLayout implements AdViewProvider {

    /* renamed from: H */
    public static final /* synthetic */ int f21267H = 0;

    /* renamed from: A */
    public ErrorMessageProvider f21268A;

    /* renamed from: B */
    public CharSequence f21269B;

    /* renamed from: C */
    public int f21270C;

    /* renamed from: D */
    public boolean f21271D;

    /* renamed from: E */
    public boolean f21272E;

    /* renamed from: F */
    public boolean f21273F;

    /* renamed from: G */
    public int f21274G;

    /* renamed from: a */
    public final ViewOnLayoutChangeListenerC14264zp1 f21275a;

    /* renamed from: b */
    public final AspectRatioFrameLayout f21276b;

    /* renamed from: c */
    public final View f21277c;

    /* renamed from: d */
    public final View f21278d;

    /* renamed from: e */
    public final boolean f21279e;

    /* renamed from: f */
    public final C8793Cp1 f21280f;

    /* renamed from: g */
    public final ImageView f21281g;

    /* renamed from: h */
    public final ImageView f21282h;

    /* renamed from: i */
    public final SubtitleView f21283i;

    /* renamed from: j */
    public final View f21284j;

    /* renamed from: k */
    public final TextView f21285k;

    /* renamed from: l */
    public final C12307np1 f21286l;

    /* renamed from: m */
    public final FrameLayout f21287m;

    /* renamed from: n */
    public final FrameLayout f21288n;

    /* renamed from: o */
    public final Handler f21289o;

    /* renamed from: p */
    public final Class f21290p;

    /* renamed from: q */
    public final Method f21291q;

    /* renamed from: r */
    public final Object f21292r;

    /* renamed from: s */
    public Player f21293s;

    /* renamed from: t */
    public boolean f21294t;

    /* renamed from: u */
    public InterfaceC12144mp1 f21295u;

    /* renamed from: v */
    public int f21296v;

    /* renamed from: w */
    public int f21297w;

    /* renamed from: x */
    public Drawable f21298x;

    /* renamed from: y */
    public int f21299y;

    /* renamed from: z */
    public boolean f21300z;

    /* JADX WARN: Multi-variable type inference failed */
    public PlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        int i;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z4;
        boolean z5;
        int i9;
        boolean z6;
        int i10;
        boolean z7;
        Class<ExoPlayer> cls;
        Object obj;
        Method method;
        ViewOnLayoutChangeListenerC14264zp1 viewOnLayoutChangeListenerC14264zp1 = new ViewOnLayoutChangeListenerC14264zp1(this);
        this.f21275a = viewOnLayoutChangeListenerC14264zp1;
        this.f21289o = new Handler(Looper.getMainLooper());
        if (isInEditMode()) {
            this.f21276b = null;
            this.f21277c = null;
            this.f21278d = null;
            this.f21279e = false;
            this.f21280f = null;
            this.f21281g = null;
            this.f21282h = null;
            this.f21283i = null;
            this.f21284j = null;
            this.f21285k = null;
            this.f21286l = null;
            this.f21287m = null;
            this.f21288n = null;
            this.f21290p = null;
            this.f21291q = null;
            this.f21292r = null;
            ImageView imageView = new ImageView(context);
            if (Util.SDK_INT >= 23) {
                Resources resources = getResources();
                imageView.setImageDrawable(Util.getDrawable(context, resources, 2131230959));
                imageView.setBackgroundColor(resources.getColor(2131099827, null));
            } else {
                Resources resources2 = getResources();
                imageView.setImageDrawable(Util.getDrawable(context, resources2, 2131230959));
                imageView.setBackgroundColor(resources2.getColor(2131099827));
            }
            addView(imageView);
            return;
        }
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, AbstractC10047Zv1.f19703d, 0, 0);
            try {
                boolean hasValue = obtainStyledAttributes.hasValue(42);
                int color = obtainStyledAttributes.getColor(42, 0);
                int resourceId = obtainStyledAttributes.getResourceId(22, 2131558749);
                boolean z8 = obtainStyledAttributes.getBoolean(49, true);
                int i11 = obtainStyledAttributes.getInt(3, 1);
                int resourceId2 = obtainStyledAttributes.getResourceId(9, 0);
                int i12 = obtainStyledAttributes.getInt(15, 0);
                boolean z9 = obtainStyledAttributes.getBoolean(50, true);
                int i13 = obtainStyledAttributes.getInt(45, 1);
                int i14 = obtainStyledAttributes.getInt(28, 0);
                z5 = z9;
                i = obtainStyledAttributes.getInt(38, 5000);
                boolean z10 = obtainStyledAttributes.getBoolean(14, true);
                boolean z11 = obtainStyledAttributes.getBoolean(4, true);
                int integer = obtainStyledAttributes.getInteger(35, 0);
                this.f21300z = obtainStyledAttributes.getBoolean(16, this.f21300z);
                boolean z12 = obtainStyledAttributes.getBoolean(13, true);
                obtainStyledAttributes.recycle();
                i2 = resourceId;
                z2 = z11;
                i5 = i12;
                z6 = hasValue;
                i3 = integer;
                i8 = color;
                i7 = i13;
                i6 = i14;
                i4 = resourceId2;
                z3 = z12;
                z = z10;
                i9 = i11;
                z4 = z8;
            } catch (Throwable th) {
                obtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            i = 5000;
            i2 = 2131558749;
            z = true;
            z2 = true;
            z3 = true;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 1;
            i8 = 0;
            z4 = true;
            z5 = true;
            i9 = 1;
            z6 = false;
        }
        LayoutInflater.from(context).inflate(i2, this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(2131362161);
        this.f21276b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setResizeMode(i6);
        }
        View findViewById = findViewById(2131362195);
        this.f21277c = findViewById;
        if (findViewById != null && z6) {
            findViewById.setBackgroundColor(i8);
        }
        if (aspectRatioFrameLayout == null || i7 == 0) {
            i10 = 0;
            this.f21278d = null;
            z7 = false;
        } else {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i7 == 2) {
                this.f21278d = new TextureView(context);
            } else if (i7 == 3) {
                try {
                    int i15 = C11606jY1.f50085l;
                    this.f21278d = (View) C11606jY1.class.getConstructor(Context.class).newInstance(context);
                    z7 = true;
                    this.f21278d.setLayoutParams(layoutParams);
                    this.f21278d.setOnClickListener(viewOnLayoutChangeListenerC14264zp1);
                    i10 = 0;
                    this.f21278d.setClickable(false);
                    aspectRatioFrameLayout.addView(this.f21278d, 0);
                } catch (Exception e) {
                    throw new IllegalStateException("spherical_gl_surface_view requires an ExoPlayer dependency", e);
                }
            } else if (i7 != 4) {
                SurfaceView surfaceView = new SurfaceView(context);
                if (Util.SDK_INT >= 34) {
                    AbstractC14102yp1.m36219a(surfaceView);
                }
                this.f21278d = surfaceView;
            } else {
                try {
                    int i16 = Rm2.f13343b;
                    this.f21278d = (View) Rm2.class.getConstructor(Context.class).newInstance(context);
                } catch (Exception e2) {
                    throw new IllegalStateException("video_decoder_gl_surface_view requires an ExoPlayer dependency", e2);
                }
            }
            z7 = false;
            this.f21278d.setLayoutParams(layoutParams);
            this.f21278d.setOnClickListener(viewOnLayoutChangeListenerC14264zp1);
            i10 = 0;
            this.f21278d.setClickable(false);
            aspectRatioFrameLayout.addView(this.f21278d, 0);
        }
        this.f21279e = z7;
        this.f21280f = Util.SDK_INT == 34 ? new C8793Cp1() : null;
        this.f21287m = (FrameLayout) findViewById(2131362153);
        this.f21288n = (FrameLayout) findViewById(2131362180);
        this.f21281g = (ImageView) findViewById(2131362173);
        this.f21297w = i5;
        try {
            cls = ExoPlayer.class;
            method = cls.getMethod("setImageOutput", ImageOutput.class);
            obj = Proxy.newProxyInstance(ImageOutput.class.getClassLoader(), new Class[]{ImageOutput.class}, new C12763qd1(this, 1));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            obj = null;
            method = null;
        }
        this.f21290p = cls;
        this.f21291q = method;
        this.f21292r = obj;
        ImageView imageView2 = (ImageView) findViewById(2131362154);
        this.f21282h = imageView2;
        this.f21296v = (!z4 || i9 == 0 || imageView2 == null) ? i10 : i9;
        if (i4 != 0) {
            this.f21298x = getContext().getDrawable(i4);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(2131362198);
        this.f21283i = subtitleView;
        if (subtitleView != null) {
            subtitleView.m10249a();
            subtitleView.m10250b();
        }
        View findViewById2 = findViewById(2131362158);
        this.f21284j = findViewById2;
        if (findViewById2 != null) {
            findViewById2.setVisibility(8);
        }
        this.f21299y = i3;
        TextView textView = (TextView) findViewById(2131362166);
        this.f21285k = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        C12307np1 c12307np1 = (C12307np1) findViewById(2131362162);
        View findViewById3 = findViewById(2131362163);
        if (c12307np1 != null) {
            this.f21286l = c12307np1;
        } else if (findViewById3 != null) {
            C12307np1 c12307np12 = new C12307np1(context, attributeSet);
            this.f21286l = c12307np12;
            c12307np12.setId(2131362162);
            c12307np12.setLayoutParams(findViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById3.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById3);
            viewGroup.removeView(findViewById3);
            viewGroup.addView(c12307np12, indexOfChild);
        } else {
            this.f21286l = null;
        }
        C12307np1 c12307np13 = this.f21286l;
        this.f21270C = c12307np13 != null ? i : i10;
        this.f21273F = z;
        this.f21271D = z2;
        this.f21272E = z3;
        this.f21294t = (!z5 || c12307np13 == null) ? i10 : 1;
        if (c12307np13 != null) {
            C13125sp1 c13125sp1 = c12307np13.f53488a;
            int i17 = c13125sp1.f57263z;
            if (i17 != 3 && i17 != 2) {
                c13125sp1.m34433f();
                c13125sp1.m34436i(2);
            }
            C12307np1 c12307np14 = this.f21286l;
            ViewOnLayoutChangeListenerC14264zp1 viewOnLayoutChangeListenerC14264zp12 = this.f21275a;
            c12307np14.getClass();
            Assertions.checkNotNull(viewOnLayoutChangeListenerC14264zp12);
            c12307np14.f53494d.add(viewOnLayoutChangeListenerC14264zp12);
        }
        if (z5) {
            setClickable(true);
        }
        m10244m();
    }

    /* renamed from: a */
    public static void m10232a(PlayerView playerView, Bitmap bitmap) {
        playerView.setImage(new BitmapDrawable(playerView.getResources(), bitmap));
        Player player = playerView.f21293s;
        if (player != null && player.isCommandAvailable(30) && player.getCurrentTracks().isTypeSelected(2)) {
            return;
        }
        ImageView imageView = playerView.f21281g;
        if (imageView != null) {
            imageView.setVisibility(0);
            playerView.m10247p();
        }
        View view = playerView.f21277c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* renamed from: b */
    public static void m10233b(TextureView textureView, int i) {
        Matrix matrix = new Matrix();
        float width = textureView.getWidth();
        float height = textureView.getHeight();
        if (width != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && height != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && i != 0) {
            float f = width / 2.0f;
            float f2 = height / 2.0f;
            matrix.postRotate(i, f, f2);
            RectF rectF = new RectF(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, width, height);
            RectF rectF2 = new RectF();
            matrix.mapRect(rectF2, rectF);
            matrix.postScale(width / rectF2.width(), height / rectF2.height(), f, f2);
        }
        textureView.setTransform(matrix);
    }

    private void setImage(Drawable drawable) {
        ImageView imageView = this.f21281g;
        if (imageView == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
        m10247p();
    }

    private void setImageOutput(Player player) {
        Class cls = this.f21290p;
        if (cls == null || !cls.isAssignableFrom(player.getClass())) {
            return;
        }
        try {
            ((Method) Assertions.checkNotNull(this.f21291q)).invoke(player, Assertions.checkNotNull(this.f21292r));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: c */
    public final boolean m10234c() {
        Player player = this.f21293s;
        return player != null && this.f21292r != null && player.isCommandAvailable(30) && player.getCurrentTracks().isTypeSelected(4);
    }

    /* renamed from: d */
    public final void m10235d() {
        ImageView imageView = this.f21281g;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        C8793Cp1 c8793Cp1;
        super.dispatchDraw(canvas);
        if (Util.SDK_INT != 34 || (c8793Cp1 = this.f21280f) == null) {
            return;
        }
        c8793Cp1.m1403a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Player player = this.f21293s;
        if (player != null && player.isCommandAvailable(16) && this.f21293s.isPlayingAd()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        int keyCode = keyEvent.getKeyCode();
        boolean z = keyCode == 19 || keyCode == 270 || keyCode == 22 || keyCode == 271 || keyCode == 20 || keyCode == 269 || keyCode == 21 || keyCode == 268 || keyCode == 23;
        C12307np1 c12307np1 = this.f21286l;
        if (z && m10248q() && !c12307np1.m32823h()) {
            m10237f(true);
            return true;
        }
        if ((m10248q() && c12307np1.m32819d(keyEvent)) || super.dispatchKeyEvent(keyEvent)) {
            m10237f(true);
            return true;
        }
        if (z && m10248q()) {
            m10237f(true);
        }
        return false;
    }

    /* renamed from: e */
    public final boolean m10236e() {
        Player player = this.f21293s;
        return player != null && player.isCommandAvailable(16) && this.f21293s.isPlayingAd() && this.f21293s.getPlayWhenReady();
    }

    /* renamed from: f */
    public final void m10237f(boolean z) {
        if (!(m10236e() && this.f21272E) && m10248q()) {
            C12307np1 c12307np1 = this.f21286l;
            boolean z2 = c12307np1.m32823h() && c12307np1.getShowTimeoutMs() <= 0;
            boolean m10239h = m10239h();
            if (z || z2 || m10239h) {
                m10240i(m10239h);
            }
        }
    }

    /* renamed from: g */
    public final boolean m10238g(Drawable drawable) {
        ImageView imageView = this.f21282h;
        if (imageView != null && drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                float f = intrinsicWidth / intrinsicHeight;
                ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                if (this.f21296v == 2) {
                    f = getWidth() / getHeight();
                    scaleType = ImageView.ScaleType.CENTER_CROP;
                }
                AspectRatioFrameLayout aspectRatioFrameLayout = this.f21276b;
                if (aspectRatioFrameLayout != null) {
                    aspectRatioFrameLayout.setAspectRatio(f);
                }
                imageView.setScaleType(scaleType);
                imageView.setImageDrawable(drawable);
                imageView.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.media3.common.AdViewProvider
    public List<AdOverlayInfo> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.f21288n;
        if (frameLayout != null) {
            arrayList.add(new AdOverlayInfo.Builder(frameLayout, 4).setDetailedReason("Transparent overlay does not impact viewability").build());
        }
        C12307np1 c12307np1 = this.f21286l;
        if (c12307np1 != null) {
            arrayList.add(new AdOverlayInfo.Builder(c12307np1, 1).build());
        }
        return AbstractC12315ns0.m32843q(arrayList);
    }

    @Override // androidx.media3.common.AdViewProvider
    public ViewGroup getAdViewGroup() {
        return (ViewGroup) Assertions.checkStateNotNull(this.f21287m, "exo_ad_overlay must be present for ad playback");
    }

    @UnstableApi
    public int getArtworkDisplayMode() {
        return this.f21296v;
    }

    @UnstableApi
    public boolean getControllerAutoShow() {
        return this.f21271D;
    }

    @UnstableApi
    public boolean getControllerHideOnTouch() {
        return this.f21273F;
    }

    @UnstableApi
    public int getControllerShowTimeoutMs() {
        return this.f21270C;
    }

    @UnstableApi
    public Drawable getDefaultArtwork() {
        return this.f21298x;
    }

    @UnstableApi
    public int getImageDisplayMode() {
        return this.f21297w;
    }

    @UnstableApi
    public FrameLayout getOverlayFrameLayout() {
        return this.f21288n;
    }

    public Player getPlayer() {
        return this.f21293s;
    }

    @UnstableApi
    public int getResizeMode() {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.f21276b;
        Assertions.checkStateNotNull(aspectRatioFrameLayout);
        return aspectRatioFrameLayout.getResizeMode();
    }

    @UnstableApi
    public SubtitleView getSubtitleView() {
        return this.f21283i;
    }

    @UnstableApi
    @Deprecated
    public boolean getUseArtwork() {
        return this.f21296v != 0;
    }

    public boolean getUseController() {
        return this.f21294t;
    }

    @UnstableApi
    public View getVideoSurfaceView() {
        return this.f21278d;
    }

    /* renamed from: h */
    public final boolean m10239h() {
        Player player = this.f21293s;
        if (player == null) {
            return true;
        }
        int playbackState = player.getPlaybackState();
        if (!this.f21271D) {
            return false;
        }
        if (this.f21293s.isCommandAvailable(17) && this.f21293s.getCurrentTimeline().isEmpty()) {
            return false;
        }
        return playbackState == 1 || playbackState == 4 || !((Player) Assertions.checkNotNull(this.f21293s)).getPlayWhenReady();
    }

    /* renamed from: i */
    public final void m10240i(boolean z) {
        if (m10248q()) {
            int i = z ? 0 : this.f21270C;
            C12307np1 c12307np1 = this.f21286l;
            c12307np1.setShowTimeoutMs(i);
            C13125sp1 c13125sp1 = c12307np1.f53488a;
            C12307np1 c12307np12 = c13125sp1.f57238a;
            if (!c12307np12.m32824i()) {
                c12307np12.setVisibility(0);
                c12307np12.m32825j();
                ImageView imageView = c12307np12.f53516o;
                if (imageView != null) {
                    imageView.requestFocus();
                }
            }
            c13125sp1.m34437k();
        }
    }

    /* renamed from: j */
    public final void m10241j() {
        if (!m10248q() || this.f21293s == null) {
            return;
        }
        C12307np1 c12307np1 = this.f21286l;
        if (!c12307np1.m32823h()) {
            m10237f(true);
        } else if (this.f21273F) {
            c12307np1.m32822g();
        }
    }

    /* renamed from: k */
    public final void m10242k() {
        Player player = this.f21293s;
        VideoSize videoSize = player != null ? player.getVideoSize() : VideoSize.UNKNOWN;
        int i = videoSize.width;
        int i2 = videoSize.height;
        int i3 = videoSize.unappliedRotationDegrees;
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float f2 = (i2 == 0 || i == 0) ? 0.0f : (i * videoSize.pixelWidthHeightRatio) / i2;
        View view = this.f21278d;
        if (view instanceof TextureView) {
            if (f2 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && (i3 == 90 || i3 == 270)) {
                f2 = 1.0f / f2;
            }
            int i4 = this.f21274G;
            ViewOnLayoutChangeListenerC14264zp1 viewOnLayoutChangeListenerC14264zp1 = this.f21275a;
            if (i4 != 0) {
                view.removeOnLayoutChangeListener(viewOnLayoutChangeListenerC14264zp1);
            }
            this.f21274G = i3;
            if (i3 != 0) {
                view.addOnLayoutChangeListener(viewOnLayoutChangeListenerC14264zp1);
            }
            m10233b((TextureView) view, this.f21274G);
        }
        if (!this.f21279e) {
            f = f2;
        }
        AspectRatioFrameLayout aspectRatioFrameLayout = this.f21276b;
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        if (r5.f21293s.getPlayWhenReady() == false) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m10243l() {
        /*
            r5 = this;
            android.view.View r0 = r5.f21284j
            if (r0 == 0) goto L29
            androidx.media3.common.Player r1 = r5.f21293s
            r2 = 0
            if (r1 == 0) goto L20
            int r1 = r1.getPlaybackState()
            r3 = 2
            if (r1 != r3) goto L20
            int r1 = r5.f21299y
            r4 = 1
            if (r1 == r3) goto L21
            if (r1 != r4) goto L20
            androidx.media3.common.Player r1 = r5.f21293s
            boolean r1 = r1.getPlayWhenReady()
            if (r1 == 0) goto L20
            goto L21
        L20:
            r4 = r2
        L21:
            if (r4 == 0) goto L24
            goto L26
        L24:
            r2 = 8
        L26:
            r0.setVisibility(r2)
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.p004ui.PlayerView.m10243l():void");
    }

    /* renamed from: m */
    public final void m10244m() {
        C12307np1 c12307np1 = this.f21286l;
        if (c12307np1 == null || !this.f21294t) {
            setContentDescription(null);
        } else if (c12307np1.m32823h()) {
            setContentDescription(this.f21273F ? getResources().getString(2131951821) : null);
        } else {
            setContentDescription(getResources().getString(2131951835));
        }
    }

    /* renamed from: n */
    public final void m10245n() {
        ErrorMessageProvider errorMessageProvider;
        TextView textView = this.f21285k;
        if (textView != null) {
            CharSequence charSequence = this.f21269B;
            if (charSequence != null) {
                textView.setText(charSequence);
                textView.setVisibility(0);
                return;
            }
            Player player = this.f21293s;
            PlaybackException playerError = player != null ? player.getPlayerError() : null;
            if (playerError == null || (errorMessageProvider = this.f21268A) == null) {
                textView.setVisibility(8);
            } else {
                textView.setText((CharSequence) errorMessageProvider.getErrorMessage(playerError).second);
                textView.setVisibility(0);
            }
        }
    }

    /* renamed from: o */
    public final void m10246o(boolean z) {
        byte[] bArr;
        Drawable drawable;
        Player player = this.f21293s;
        boolean z2 = false;
        boolean z3 = (player == null || !player.isCommandAvailable(30) || player.getCurrentTracks().isEmpty()) ? false : true;
        boolean z4 = this.f21300z;
        ImageView imageView = this.f21282h;
        View view = this.f21277c;
        if (!z4 && (!z3 || z)) {
            if (imageView != null) {
                imageView.setImageResource(R.color.transparent);
                imageView.setVisibility(4);
            }
            if (view != null) {
                view.setVisibility(0);
            }
            m10235d();
        }
        if (z3) {
            Player player2 = this.f21293s;
            boolean z5 = player2 != null && player2.isCommandAvailable(30) && player2.getCurrentTracks().isTypeSelected(2);
            boolean m10234c = m10234c();
            if (!z5 && !m10234c) {
                if (view != null) {
                    view.setVisibility(0);
                }
                m10235d();
            }
            ImageView imageView2 = this.f21281g;
            boolean z6 = (view == null || view.getVisibility() != 4 || imageView2 == null || (drawable = imageView2.getDrawable()) == null || drawable.getAlpha() == 0) ? false : true;
            if (m10234c && !z5 && z6) {
                if (view != null) {
                    view.setVisibility(0);
                }
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                    m10247p();
                }
            } else if (z5 && !m10234c && z6) {
                m10235d();
            }
            if (!z5 && !m10234c && this.f21296v != 0) {
                Assertions.checkStateNotNull(imageView);
                if (player != null && player.isCommandAvailable(18) && (bArr = player.getMediaMetadata().artworkData) != null) {
                    z2 = m10238g(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
                }
                if (z2 || m10238g(this.f21298x)) {
                    return;
                }
            }
            if (imageView != null) {
                imageView.setImageResource(R.color.transparent);
                imageView.setVisibility(4);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!m10248q() || this.f21293s == null) {
            return false;
        }
        m10237f(true);
        return true;
    }

    /* renamed from: p */
    public final void m10247p() {
        Drawable drawable;
        AspectRatioFrameLayout aspectRatioFrameLayout;
        ImageView imageView = this.f21281g;
        if (imageView == null || (drawable = imageView.getDrawable()) == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return;
        }
        float f = intrinsicWidth / intrinsicHeight;
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        if (this.f21297w == 1) {
            f = getWidth() / getHeight();
            scaleType = ImageView.ScaleType.CENTER_CROP;
        }
        if (imageView.getVisibility() == 0 && (aspectRatioFrameLayout = this.f21276b) != null) {
            aspectRatioFrameLayout.setAspectRatio(f);
        }
        imageView.setScaleType(scaleType);
    }

    @Override // android.view.View
    public final boolean performClick() {
        m10241j();
        return super.performClick();
    }

    /* renamed from: q */
    public final boolean m10248q() {
        if (!this.f21294t) {
            return false;
        }
        Assertions.checkStateNotNull(this.f21286l);
        return true;
    }

    @UnstableApi
    public void setArtworkDisplayMode(int i) {
        Assertions.checkState(i == 0 || this.f21282h != null);
        if (this.f21296v != i) {
            this.f21296v = i;
            m10246o(false);
        }
    }

    @UnstableApi
    public void setAspectRatioListener(InterfaceC8118si interfaceC8118si) {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.f21276b;
        Assertions.checkStateNotNull(aspectRatioFrameLayout);
        aspectRatioFrameLayout.setAspectRatioListener(interfaceC8118si);
    }

    @UnstableApi
    public void setControllerAnimationEnabled(boolean z) {
        C12307np1 c12307np1 = this.f21286l;
        Assertions.checkStateNotNull(c12307np1);
        c12307np1.setAnimationEnabled(z);
    }

    @UnstableApi
    public void setControllerAutoShow(boolean z) {
        this.f21271D = z;
    }

    @UnstableApi
    public void setControllerHideDuringAds(boolean z) {
        this.f21272E = z;
    }

    @UnstableApi
    public void setControllerHideOnTouch(boolean z) {
        Assertions.checkStateNotNull(this.f21286l);
        this.f21273F = z;
        m10244m();
    }

    @UnstableApi
    @Deprecated
    public void setControllerOnFullScreenModeChangedListener(InterfaceC10350bp1 interfaceC10350bp1) {
        C12307np1 c12307np1 = this.f21286l;
        Assertions.checkStateNotNull(c12307np1);
        c12307np1.setOnFullScreenModeChangedListener(interfaceC10350bp1);
    }

    @UnstableApi
    public void setControllerShowTimeoutMs(int i) {
        C12307np1 c12307np1 = this.f21286l;
        Assertions.checkStateNotNull(c12307np1);
        this.f21270C = i;
        if (c12307np1.m32823h()) {
            m10240i(m10239h());
        }
    }

    public void setControllerVisibilityListener(InterfaceC8685Ap1 interfaceC8685Ap1) {
        if (interfaceC8685Ap1 != null) {
            setControllerVisibilityListener((InterfaceC12144mp1) null);
        }
    }

    @UnstableApi
    public void setCustomErrorMessage(CharSequence charSequence) {
        Assertions.checkState(this.f21285k != null);
        this.f21269B = charSequence;
        m10245n();
    }

    @UnstableApi
    public void setDefaultArtwork(Drawable drawable) {
        if (this.f21298x != drawable) {
            this.f21298x = drawable;
            m10246o(false);
        }
    }

    public void setErrorMessageProvider(ErrorMessageProvider<? super PlaybackException> errorMessageProvider) {
        if (this.f21268A != errorMessageProvider) {
            this.f21268A = errorMessageProvider;
            m10245n();
        }
    }

    public void setFullscreenButtonClickListener(InterfaceC8739Bp1 interfaceC8739Bp1) {
        C12307np1 c12307np1 = this.f21286l;
        Assertions.checkStateNotNull(c12307np1);
        c12307np1.setOnFullScreenModeChangedListener(this.f21275a);
    }

    @UnstableApi
    public void setImageDisplayMode(int i) {
        Assertions.checkState(this.f21281g != null);
        if (this.f21297w != i) {
            this.f21297w = i;
            m10247p();
        }
    }

    @UnstableApi
    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.f21300z != z) {
            this.f21300z = z;
            m10246o(false);
        }
    }

    public void setPlayer(Player player) {
        Assertions.checkState(Looper.myLooper() == Looper.getMainLooper());
        Assertions.checkArgument(player == null || player.getApplicationLooper() == Looper.getMainLooper());
        Player player2 = this.f21293s;
        if (player2 == player) {
            return;
        }
        View view = this.f21278d;
        ViewOnLayoutChangeListenerC14264zp1 viewOnLayoutChangeListenerC14264zp1 = this.f21275a;
        if (player2 != null) {
            player2.removeListener(viewOnLayoutChangeListenerC14264zp1);
            if (player2.isCommandAvailable(27)) {
                if (view instanceof TextureView) {
                    player2.clearVideoTextureView((TextureView) view);
                } else if (view instanceof SurfaceView) {
                    player2.clearVideoSurfaceView((SurfaceView) view);
                }
            }
            Class cls = this.f21290p;
            if (cls != null && cls.isAssignableFrom(player2.getClass())) {
                try {
                    ((Method) Assertions.checkNotNull(this.f21291q)).invoke(player2, null);
                } catch (IllegalAccessException | InvocationTargetException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        SubtitleView subtitleView = this.f21283i;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.f21293s = player;
        boolean m10248q = m10248q();
        C12307np1 c12307np1 = this.f21286l;
        if (m10248q) {
            c12307np1.setPlayer(player);
        }
        m10243l();
        m10245n();
        m10246o(true);
        if (player == null) {
            if (c12307np1 != null) {
                c12307np1.m32822g();
                return;
            }
            return;
        }
        if (player.isCommandAvailable(27)) {
            if (view instanceof TextureView) {
                player.setVideoTextureView((TextureView) view);
            } else if (view instanceof SurfaceView) {
                player.setVideoSurfaceView((SurfaceView) view);
            }
            if (!player.isCommandAvailable(30) || player.getCurrentTracks().isTypeSupported(2)) {
                m10242k();
            }
        }
        if (subtitleView != null && player.isCommandAvailable(28)) {
            subtitleView.setCues(player.getCurrentCues().cues);
        }
        player.addListener(viewOnLayoutChangeListenerC14264zp1);
        setImageOutput(player);
        m10237f(false);
    }

    @UnstableApi
    public void setRepeatToggleModes(int i) {
        C12307np1 c12307np1 = this.f21286l;
        Assertions.checkStateNotNull(c12307np1);
        c12307np1.setRepeatToggleModes(i);
    }

    @UnstableApi
    public void setResizeMode(int i) {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.f21276b;
        Assertions.checkStateNotNull(aspectRatioFrameLayout);
        aspectRatioFrameLayout.setResizeMode(i);
    }

    @UnstableApi
    public void setShowBuffering(int i) {
        if (this.f21299y != i) {
            this.f21299y = i;
            m10243l();
        }
    }

    @UnstableApi
    public void setShowFastForwardButton(boolean z) {
        C12307np1 c12307np1 = this.f21286l;
        Assertions.checkStateNotNull(c12307np1);
        c12307np1.setShowFastForwardButton(z);
    }

    @UnstableApi
    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z) {
        C12307np1 c12307np1 = this.f21286l;
        Assertions.checkStateNotNull(c12307np1);
        c12307np1.setShowMultiWindowTimeBar(z);
    }

    @UnstableApi
    public void setShowNextButton(boolean z) {
        C12307np1 c12307np1 = this.f21286l;
        Assertions.checkStateNotNull(c12307np1);
        c12307np1.setShowNextButton(z);
    }

    @UnstableApi
    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z) {
        C12307np1 c12307np1 = this.f21286l;
        Assertions.checkStateNotNull(c12307np1);
        c12307np1.setShowPlayButtonIfPlaybackIsSuppressed(z);
    }

    @UnstableApi
    public void setShowPreviousButton(boolean z) {
        C12307np1 c12307np1 = this.f21286l;
        Assertions.checkStateNotNull(c12307np1);
        c12307np1.setShowPreviousButton(z);
    }

    @UnstableApi
    public void setShowRewindButton(boolean z) {
        C12307np1 c12307np1 = this.f21286l;
        Assertions.checkStateNotNull(c12307np1);
        c12307np1.setShowRewindButton(z);
    }

    @UnstableApi
    public void setShowShuffleButton(boolean z) {
        C12307np1 c12307np1 = this.f21286l;
        Assertions.checkStateNotNull(c12307np1);
        c12307np1.setShowShuffleButton(z);
    }

    @UnstableApi
    public void setShowSubtitleButton(boolean z) {
        C12307np1 c12307np1 = this.f21286l;
        Assertions.checkStateNotNull(c12307np1);
        c12307np1.setShowSubtitleButton(z);
    }

    @UnstableApi
    public void setShowVrButton(boolean z) {
        C12307np1 c12307np1 = this.f21286l;
        Assertions.checkStateNotNull(c12307np1);
        c12307np1.setShowVrButton(z);
    }

    @UnstableApi
    public void setShutterBackgroundColor(int i) {
        View view = this.f21277c;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    @UnstableApi
    @Deprecated
    public void setUseArtwork(boolean z) {
        setArtworkDisplayMode(!z ? 1 : 0);
    }

    public void setUseController(boolean z) {
        boolean z2 = true;
        C12307np1 c12307np1 = this.f21286l;
        Assertions.checkState((z && c12307np1 == null) ? false : true);
        if (!z && !hasOnClickListeners()) {
            z2 = false;
        }
        setClickable(z2);
        if (this.f21294t == z) {
            return;
        }
        this.f21294t = z;
        if (m10248q()) {
            c12307np1.setPlayer(this.f21293s);
        } else if (c12307np1 != null) {
            c12307np1.m32822g();
            c12307np1.setPlayer(null);
        }
        m10244m();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        View view = this.f21278d;
        if (view instanceof SurfaceView) {
            view.setVisibility(i);
        }
    }

    @UnstableApi
    @Deprecated
    public void setControllerVisibilityListener(InterfaceC12144mp1 interfaceC12144mp1) {
        C12307np1 c12307np1 = this.f21286l;
        Assertions.checkStateNotNull(c12307np1);
        InterfaceC12144mp1 interfaceC12144mp12 = this.f21295u;
        if (interfaceC12144mp12 == interfaceC12144mp1) {
            return;
        }
        if (interfaceC12144mp12 != null) {
            c12307np1.f53494d.remove(interfaceC12144mp12);
        }
        this.f21295u = interfaceC12144mp1;
        if (interfaceC12144mp1 != null) {
            c12307np1.getClass();
            Assertions.checkNotNull(interfaceC12144mp1);
            c12307np1.f53494d.add(interfaceC12144mp1);
            setControllerVisibilityListener((InterfaceC8685Ap1) null);
        }
    }
}

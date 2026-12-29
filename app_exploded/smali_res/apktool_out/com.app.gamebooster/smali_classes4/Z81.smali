.class public final LZ81;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Loq1;
.implements Lcom/facebook/react/uimanager/events/EventDispatcher;
.implements LdJ;
.implements Lu10;
.implements LoX1;
.implements LAn2;
.implements LUr;
.implements Lps;
.implements LPc1;
.implements Lt40;
.implements LE50;
.implements Lw32;
.implements Lyo;


# static fields
.field public static b:LZ81;

.field public static final c:LZ81;

.field public static final d:LZ81;

.field public static final e:LiE1;

.field public static final f:LZ81;

.field public static g:LbA2;

.field public static final h:LZ81;

.field public static final i:LZ81;

.field public static final synthetic j:LZ81;

.field public static final k:LqP1;

.field public static final l:LqP1;

.field public static final m:LqP1;

.field public static final n:LqP1;

.field public static final o:LZ81;

.field public static final p:LZ81;


# instance fields
.field public final synthetic a:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    new-instance v0, LZ81;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LZ81;-><init>(I)V

    sput-object v0, LZ81;->c:LZ81;

    new-instance v0, LZ81;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LZ81;-><init>(I)V

    sput-object v0, LZ81;->d:LZ81;

    new-instance v0, LiE1;

    const/high16 v1, 0x7fc00000    # Float.NaN

    invoke-direct {v0, v1, v1, v1, v1}, LiE1;-><init>(FFFF)V

    sput-object v0, LZ81;->e:LiE1;

    new-instance v0, LZ81;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, LZ81;-><init>(I)V

    sput-object v0, LZ81;->f:LZ81;

    new-instance v0, LZ81;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, LZ81;-><init>(I)V

    sput-object v0, LZ81;->h:LZ81;

    new-instance v0, LZ81;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, LZ81;-><init>(I)V

    sput-object v0, LZ81;->i:LZ81;

    new-instance v0, LZ81;

    const/4 v1, 0x7

    invoke-direct {v0, v1}, LZ81;-><init>(I)V

    sput-object v0, LZ81;->j:LZ81;

    new-instance v0, LqP1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LqP1;-><init>(I)V

    sput-object v0, LZ81;->k:LqP1;

    new-instance v0, LqP1;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LqP1;-><init>(I)V

    sput-object v0, LZ81;->l:LqP1;

    new-instance v0, LqP1;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LqP1;-><init>(I)V

    sput-object v0, LZ81;->m:LqP1;

    new-instance v0, LqP1;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, LqP1;-><init>(I)V

    sput-object v0, LZ81;->n:LqP1;

    new-instance v0, LZ81;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, LZ81;-><init>(I)V

    sput-object v0, LZ81;->o:LZ81;

    new-instance v0, LZ81;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, LZ81;-><init>(I)V

    sput-object v0, LZ81;->p:LZ81;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LZ81;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final s(Lcom/facebook/react/bridge/ReactApplicationContext;)LXS;
    .locals 8

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    const-string v1, "amazon.hardware.fire_tv"

    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p0, LXS;->e:LXS;

    return-object p0

    :cond_0
    const-string v0, "uimode"

    invoke-virtual {p0, v0}, Lcom/facebook/react/bridge/ReactContext;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/UiModeManager;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/app/UiModeManager;->getCurrentModeType()I

    move-result v0

    const/4 v1, 0x4

    if-ne v0, v1, :cond_1

    sget-object p0, LXS;->e:LXS;

    return-object p0

    :cond_1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->smallestScreenWidthDp:I

    if-nez v0, :cond_2

    sget-object v0, LXS;->b:LXS;

    goto :goto_0

    :cond_2
    const/16 v1, 0x258

    if-lt v0, v1, :cond_3

    sget-object v0, LXS;->d:LXS;

    goto :goto_0

    :cond_3
    sget-object v0, LXS;->c:LXS;

    :goto_0
    sget-object v1, LXS;->b:LXS;

    if-eq v0, v1, :cond_4

    return-object v0

    :cond_4
    const-string v0, "window"

    invoke-virtual {p0, v0}, Lcom/facebook/react/bridge/ReactContext;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/WindowManager;

    if-nez v0, :cond_5

    goto :goto_2

    :cond_5
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1e

    if-lt v2, v3, :cond_6

    invoke-static {v0}, LS2;->k(Landroid/view/WindowManager;)Landroid/view/WindowMetrics;

    move-result-object v0

    invoke-static {v0}, LpA2;->d(Landroid/view/WindowMetrics;)Landroid/graphics/Rect;

    move-result-object v0

    const-string v2, "getBounds(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p0

    iget p0, p0, Landroid/content/res/Configuration;->densityDpi:I

    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    move-result v2

    int-to-double v2, v2

    int-to-double v4, p0

    div-double/2addr v2, v4

    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    move-result p0

    int-to-double v6, p0

    div-double/2addr v6, v4

    goto :goto_1

    :cond_6
    new-instance p0, Landroid/util/DisplayMetrics;

    invoke-direct {p0}, Landroid/util/DisplayMetrics;-><init>()V

    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroid/view/Display;->getRealMetrics(Landroid/util/DisplayMetrics;)V

    iget v0, p0, Landroid/util/DisplayMetrics;->widthPixels:I

    int-to-double v2, v0

    iget v0, p0, Landroid/util/DisplayMetrics;->xdpi:F

    float-to-double v4, v0

    div-double/2addr v2, v4

    iget v0, p0, Landroid/util/DisplayMetrics;->heightPixels:I

    int-to-double v4, v0

    iget p0, p0, Landroid/util/DisplayMetrics;->ydpi:F

    float-to-double v6, p0

    div-double v6, v4, v6

    :goto_1
    const-wide/high16 v4, 0x4000000000000000L    # 2.0

    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v2

    invoke-static {v6, v7, v4, v5}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v4

    add-double/2addr v4, v2

    invoke-static {v4, v5}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v2

    const-wide/high16 v4, 0x4008000000000000L    # 3.0

    cmpg-double p0, v4, v2

    const-wide v4, 0x401b99999999999aL    # 6.9

    if-gtz p0, :cond_7

    cmpg-double p0, v2, v4

    if-gtz p0, :cond_7

    sget-object p0, LXS;->c:LXS;

    return-object p0

    :cond_7
    cmpl-double p0, v2, v4

    if-lez p0, :cond_8

    const-wide/high16 v4, 0x4032000000000000L    # 18.0

    cmpg-double p0, v2, v4

    if-gtz p0, :cond_8

    sget-object p0, LXS;->d:LXS;

    return-object p0

    :cond_8
    :goto_2
    return-object v1
.end method

.method public static final t()Z
    .locals 9

    sget-object v0, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;

    const-string v1, "FINGERPRINT"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "generic"

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v3

    if-nez v3, :cond_1

    const-string v3, "unknown"

    invoke-static {v0, v3, v2}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    const-string v3, "MODEL"

    invoke-static {v0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "google_sdk"

    invoke-static {v0, v3, v2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v4

    if-nez v4, :cond_1

    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v5, "ROOT"

    const-string v6, "toLowerCase(...)"

    invoke-static {v4, v5, v0, v4, v6}, LxM;->i(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v7, "droid4x"

    invoke-static {v5, v7, v2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_1

    const-string v5, "Emulator"

    invoke-static {v0, v5, v2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_1

    const-string v5, "Android SDK built for x86"

    invoke-static {v0, v5, v2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    const-string v5, "MANUFACTURER"

    invoke-static {v0, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "Genymotion"

    invoke-static {v0, v5, v2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Landroid/os/Build;->HARDWARE:Ljava/lang/String;

    const-string v5, "HARDWARE"

    invoke-static {v0, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "goldfish"

    invoke-static {v0, v5, v2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_1

    const-string v5, "ranchu"

    invoke-static {v0, v5, v2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_1

    const-string v5, "vbox86"

    invoke-static {v0, v5, v2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_1

    sget-object v5, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    const-string v7, "PRODUCT"

    invoke-static {v5, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "sdk"

    invoke-static {v5, v7, v2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v7

    if-nez v7, :cond_1

    invoke-static {v5, v3, v2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v3

    if-nez v3, :cond_1

    const-string v3, "sdk_google"

    invoke-static {v5, v3, v2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v3

    if-nez v3, :cond_1

    const-string v3, "sdk_x86"

    invoke-static {v5, v3, v2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v3

    if-nez v3, :cond_1

    const-string v3, "vbox86p"

    invoke-static {v5, v3, v2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v3

    if-nez v3, :cond_1

    const-string v3, "emulator"

    invoke-static {v5, v3, v2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v3

    if-nez v3, :cond_1

    const-string v3, "simulator"

    invoke-static {v5, v3, v2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v3

    if-nez v3, :cond_1

    sget-object v3, Landroid/os/Build;->BOARD:Ljava/lang/String;

    const-string v7, "BOARD"

    invoke-static {v3, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "nox"

    invoke-static {v3, v7, v2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v3

    if-nez v3, :cond_1

    sget-object v3, Landroid/os/Build;->BOOTLOADER:Ljava/lang/String;

    const-string v8, "BOOTLOADER"

    invoke-static {v3, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v3, v7, v2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v3

    if-nez v3, :cond_1

    invoke-virtual {v0, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, v7, v2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {v5, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, v7, v2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Landroid/os/Build;->BRAND:Ljava/lang/String;

    const-string v3, "BRAND"

    invoke-static {v0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, v1, v2}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    const-string v3, "DEVICE"

    invoke-static {v0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, v1, v2}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    return v2

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method public static v(Lns0;J)[B
    .locals 2

    new-instance v0, LJr;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LJr;-><init>(I)V

    invoke-static {p0, v0}, Landroidx/media3/common/util/BundleCollectionUtil;->toBundleArrayList(Ljava/util/Collection;LDe0;)Ljava/util/ArrayList;

    move-result-object p0

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    const-string v1, "c"

    invoke-virtual {v0, v1, p0}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    const-string p0, "d"

    invoke-virtual {v0, p0, p1, p2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    move-result-object p0

    invoke-virtual {p0, v0}, Landroid/os/Parcel;->writeBundle(Landroid/os/Bundle;)V

    invoke-virtual {p0}, Landroid/os/Parcel;->marshall()[B

    move-result-object p1

    invoke-virtual {p0}, Landroid/os/Parcel;->recycle()V

    return-object p1
.end method

.method public static x(Ljava/lang/String;)LYO;
    .locals 1

    new-instance v0, Ljava/net/URL;

    invoke-direct {v0, p0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object p0

    check-cast p0, Ljava/net/HttpURLConnection;

    const-string v0, "GET"

    invoke-virtual {p0, v0}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/net/URLConnection;->connect()V

    new-instance v0, LYO;

    invoke-direct {v0, p0}, LYO;-><init>(Ljava/net/HttpURLConnection;)V

    return-object v0
.end method

.method public static declared-synchronized y()LZ81;
    .locals 3

    const-class v0, LZ81;

    monitor-enter v0

    :try_start_0
    sget-object v1, LZ81;->b:LZ81;

    if-nez v1, :cond_0

    new-instance v1, LZ81;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, LZ81;-><init>(I)V

    sput-object v1, LZ81;->b:LZ81;

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    sget-object v1, LZ81;->b:LZ81;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object v1

    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method


# virtual methods
.method public a()Ljava/lang/Class;
    .locals 1

    const-class v0, Ljava/nio/ByteBuffer;

    return-object v0
.end method

.method public b(I[BI)[B
    .locals 2

    new-array v0, p3, [B

    const/4 v1, 0x0

    invoke-static {p2, p1, v0, v1, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return-object v0
.end method

.method public c(Lg20;)V
    .locals 1

    const-string v0, "listener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public clear()V
    .locals 0

    return-void
.end method

.method public create()Ljava/lang/Object;
    .locals 1

    iget v0, p0, LZ81;->a:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, LDR0;

    invoke-direct {v0}, LDR0;-><init>()V

    return-object v0

    :pswitch_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x17
        :pswitch_0
    .end packed-switch
.end method

.method public d(Lo0;)Lte0;
    .locals 3

    new-instance v0, Lyn2;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lyn2;-><init>(Lo0;I)V

    invoke-virtual {p1, v0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    new-instance v1, Lf3;

    const/16 v2, 0xe

    invoke-direct {v1, v2, p1, v0}, Lf3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    return-object v1
.end method

.method public e()V
    .locals 0

    return-void
.end method

.method public f(LZT1;)Lx32;
    .locals 6

    new-instance v0, Lge0;

    iget-object v1, p1, LZT1;->c:Ljava/lang/Object;

    check-cast v1, Landroid/content/Context;

    iget-object v2, p1, LZT1;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v3, p1, LZT1;->e:Ljava/lang/Object;

    check-cast v3, LCK0;

    iget-boolean v4, p1, LZT1;->a:Z

    iget-boolean v5, p1, LZT1;->b:Z

    invoke-direct/range {v0 .. v5}, Lge0;-><init>(Landroid/content/Context;Ljava/lang/String;LCK0;ZZ)V

    return-object v0
.end method

.method public g(Ld20;)V
    .locals 2

    invoke-virtual {p1}, Ld20;->getEventName()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Trying to emit event to JS, but the React instance isn\'t ready. Event: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "BlackHoleEventDispatcher"

    invoke-static {v0, p1}, Lv50;->b(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public h(I)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public i(ILAN;)V
    .locals 0

    const-string p1, "bitmapReference"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public j()LAN;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public k([B)Ljava/lang/Object;
    .locals 0

    invoke-static {p1}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object p1

    return-object p1
.end method

.method public l()LAN;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public m(ILAN;)V
    .locals 0

    const-string p1, "bitmapReference"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public n(Lg20;)V
    .locals 1

    const-string v0, "listener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public o(Ljava/lang/Object;)Ljava/lang/Iterable;
    .locals 2

    check-cast p1, LMl2;

    sget v0, LIR;->a:I

    invoke-virtual {p1}, LMl2;->g()Ljava/util/Collection;

    move-result-object p1

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p1, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    check-cast p1, Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LMl2;

    invoke-virtual {v1}, LMl2;->K0()LMl2;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public p(I)LAN;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public q(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LZ81;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ljava/util/Map;

    if-eqz p1, :cond_0

    invoke-static {p1}, LYI;->a0(Ljava/util/Map;)Ljava/util/Map;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return-object p1

    :pswitch_0
    check-cast p1, [Z

    if-eqz p1, :cond_1

    sget-object v0, LX81;->f:LX81;

    invoke-static {p1, v0}, LYI;->U([ZLX81;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object p1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x15
        :pswitch_0
    .end packed-switch
.end method

.method public r()Ljava/lang/Boolean;
    .locals 1

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    iget v0, p0, LZ81;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    const-string v0, "Empty"

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0xf
        :pswitch_0
    .end packed-switch
.end method

.method public u(Ljava/lang/String;)V
    .locals 1

    const-string v0, "msg"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LlN0;->a:LlN0;

    invoke-virtual {p0, v0, p1}, LZ81;->z(LlN0;Ljava/lang/String;)V

    return-void
.end method

.method public w()Ljava/lang/Object;
    .locals 2

    new-instance v0, LRO0;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LRO0;-><init>(Z)V

    return-object v0
.end method

.method public z(LlN0;Ljava/lang/String;)V
    .locals 1

    const-string v0, "msg"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p2, LlN0;->e:LlN0;

    invoke-virtual {p2, p1}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    return-void
.end method

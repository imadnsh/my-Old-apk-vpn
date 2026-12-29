.class public final LHS;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lno1;
.implements Lyh;
.implements Lcom/android/installreferrer/api/InstallReferrerStateListener;
.implements Ljavax/inject/Provider;
.implements Landroidx/media3/common/audio/AudioProcessorChain;
.implements LqS;
.implements LOW;


# static fields
.field public static volatile d:LHS;

.field public static final e:Ljava/lang/Object;

.field public static final f:Ljava/lang/Object;

.field public static final g:LXP0;

.field public static final h:LXP0;

.field public static final i:LXP0;

.field public static final j:[B


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 6

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LHS;->e:Ljava/lang/Object;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LHS;->f:Ljava/lang/Object;

    new-instance v0, LXP0;

    const/4 v1, 0x0

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    invoke-direct {v0, v1, v2, v3, v1}, LXP0;-><init>(IJZ)V

    sput-object v0, LHS;->g:LXP0;

    new-instance v0, LXP0;

    const/4 v4, 0x2

    invoke-direct {v0, v4, v2, v3, v1}, LXP0;-><init>(IJZ)V

    sput-object v0, LHS;->h:LXP0;

    new-instance v0, LXP0;

    const/4 v5, 0x3

    invoke-direct {v0, v5, v2, v3, v1}, LXP0;-><init>(IJZ)V

    sput-object v0, LHS;->i:LXP0;

    new-array v0, v4, [B

    fill-array-data v0, :array_0

    sput-object v0, LHS;->j:[B

    return-void

    nop

    :array_0
    .array-data 1
        -0x1t
        -0x27t
    .end array-data
.end method

.method public constructor <init>(I)V
    .locals 1

    sparse-switch p1, :sswitch_data_0

    .line 14
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 15
    new-instance p1, Lf91;

    .line 16
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 17
    iput-object p1, p0, LHS;->c:Ljava/lang/Object;

    return-void

    .line 18
    :sswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 19
    new-instance p1, LK71;

    const/16 v0, 0xc

    invoke-direct {p1, v0}, LK71;-><init>(I)V

    iput-object p1, p0, LHS;->a:Ljava/lang/Object;

    .line 20
    new-instance p1, LK71;

    invoke-direct {p1, v0}, LK71;-><init>(I)V

    iput-object p1, p0, LHS;->b:Ljava/lang/Object;

    .line 21
    new-instance p1, LK71;

    invoke-direct {p1, v0}, LK71;-><init>(I)V

    iput-object p1, p0, LHS;->c:Ljava/lang/Object;

    return-void

    .line 22
    :sswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 23
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, LHS;->a:Ljava/lang/Object;

    return-void

    .line 24
    :sswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 25
    new-instance p1, LYU0;

    const/16 v0, 0x10

    invoke-direct {p1, v0}, LYU0;-><init>(I)V

    iput-object p1, p0, LHS;->a:Ljava/lang/Object;

    .line 26
    sget-object p1, LXL1;->a:[J

    .line 27
    new-instance p1, LO31;

    invoke-direct {p1}, LO31;-><init>()V

    .line 28
    iput-object p1, p0, LHS;->b:Ljava/lang/Object;

    .line 29
    new-instance p1, Lf91;

    .line 30
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 31
    iput-object p1, p0, LHS;->c:Ljava/lang/Object;

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x9 -> :sswitch_2
        0x11 -> :sswitch_1
        0x1d -> :sswitch_0
    .end sparse-switch
.end method

.method public constructor <init>(Landroidx/appcompat/app/AppCompatActivity;)V
    .locals 2

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    const-string v0, "expo.modules.kotlin.PersistentDataManager"

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p1

    const-string v0, "getSharedPreferences(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LHS;->a:Ljava/lang/Object;

    .line 12
    new-instance p1, Landroid/os/Bundle;

    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    iput-object p1, p0, LHS;->b:Ljava/lang/Object;

    .line 13
    new-instance p1, LfG;

    const/4 v0, 0x2

    invoke-direct {p1, p0, v0}, LfG;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LHS;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroidx/fragment/app/FragmentActivity;Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;)V
    .locals 1

    const-string v0, "title"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LHS;->a:Ljava/lang/Object;

    .line 4
    invoke-static {p2}, LeM;->N(Landroid/content/Context;)Ljava/util/concurrent/Executor;

    move-result-object p1

    const-string v0, "getMainExecutor(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LHS;->b:Ljava/lang/Object;

    .line 5
    new-instance p1, Lko;

    invoke-direct {p1}, Lko;-><init>()V

    .line 6
    iput-object p3, p1, Lko;->c:Ljava/lang/Object;

    const/high16 p3, 0x1040000

    .line 7
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p2

    .line 8
    iput-object p2, p1, Lko;->f:Ljava/lang/Object;

    .line 9
    invoke-virtual {p1}, Lko;->b()Llo;

    move-result-object p1

    iput-object p1, p0, LHS;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/io/File;)V
    .locals 3

    .line 32
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 33
    iput-object p1, p0, LHS;->a:Ljava/lang/Object;

    .line 34
    new-instance v0, Ljava/io/File;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ".new"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, LHS;->b:Ljava/lang/Object;

    .line 35
    new-instance v0, Ljava/io/File;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ".bak"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, LHS;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LHS;->a:Ljava/lang/Object;

    iput-object p2, p0, LHS;->b:Ljava/lang/Object;

    iput-object p3, p0, LHS;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Z)V
    .locals 0

    .line 2
    iput-object p1, p0, LHS;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 38
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 39
    const-string v0, "ExoPlayer:Loader:"

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 40
    invoke-static {p1}, Landroidx/media3/common/util/Util;->newSingleThreadExecutor(Ljava/lang/String;)Ljava/util/concurrent/ExecutorService;

    move-result-object p1

    iput-object p1, p0, LHS;->a:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lno;)V
    .locals 0

    .line 36
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 37
    iput-object p1, p0, LHS;->c:Ljava/lang/Object;

    return-void
.end method

.method public static A(Landroid/content/ContextWrapper;)LHS;
    .locals 5

    new-instance v0, LHS;

    new-instance v1, Lio;

    invoke-direct {v1, p0}, Lio;-><init>(Landroid/content/ContextWrapper;)V

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LHS;->a:Ljava/lang/Object;

    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    iget-object v1, v1, Lio;->a:Landroid/content/Context;

    const/4 v2, 0x0

    const/16 v3, 0x1d

    if-lt p0, v3, :cond_0

    invoke-static {v1}, Lgo;->b(Landroid/content/Context;)Landroid/hardware/biometrics/BiometricManager;

    move-result-object v4

    goto :goto_0

    :cond_0
    move-object v4, v2

    :goto_0
    iput-object v4, v0, LHS;->b:Ljava/lang/Object;

    if-gt p0, v3, :cond_1

    new-instance v2, LB9;

    const/4 p0, 0x2

    invoke-direct {v2, v1, p0}, LB9;-><init>(Landroid/content/Context;I)V

    :cond_1
    iput-object v2, v0, LHS;->c:Ljava/lang/Object;

    return-object v0
.end method

.method public static E(LF00;Landroid/graphics/Bitmap$Config;)Landroid/graphics/BitmapFactory$Options;
    .locals 4

    new-instance v0, Landroid/graphics/BitmapFactory$Options;

    invoke-direct {v0}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    iget v1, p0, LF00;->g:I

    iput v1, v0, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    const/4 v1, 0x1

    iput-boolean v1, v0, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    iput-boolean v1, v0, Landroid/graphics/BitmapFactory$Options;->inDither:Z

    sget-object v2, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    const/4 v3, 0x0

    if-ne p1, v2, :cond_0

    move v2, v1

    goto :goto_0

    :cond_0
    move v2, v3

    :goto_0
    if-nez v2, :cond_1

    iput-object p1, v0, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    :cond_1
    iput-boolean v1, v0, Landroid/graphics/BitmapFactory$Options;->inMutable:Z

    invoke-virtual {p0}, LF00;->i()Ljava/io/InputStream;

    move-result-object p0

    const/4 v1, 0x0

    invoke-static {p0, v1, v0}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    iget p0, v0, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    const/4 v1, -0x1

    if-eq p0, v1, :cond_3

    iget p0, v0, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    if-eq p0, v1, :cond_3

    if-eqz v2, :cond_2

    iput-object p1, v0, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    :cond_2
    iput-boolean v3, v0, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    return-object v0

    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p0
.end method

.method public static F(Landroid/content/Context;)LHS;
    .locals 2

    sget-object v0, LHS;->d:LHS;

    if-nez v0, :cond_1

    sget-object v0, LHS;->e:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sget-object v1, LHS;->d:LHS;

    if-nez v1, :cond_0

    new-instance v1, LHS;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    iput-object p0, v1, LHS;->c:Ljava/lang/Object;

    new-instance p0, Ljava/util/HashSet;

    invoke-direct {p0}, Ljava/util/HashSet;-><init>()V

    iput-object p0, v1, LHS;->b:Ljava/lang/Object;

    new-instance p0, Ljava/util/HashMap;

    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    iput-object p0, v1, LHS;->a:Ljava/lang/Object;

    sput-object v1, LHS;->d:LHS;

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    goto :goto_2

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0

    :cond_1
    :goto_2
    sget-object p0, LHS;->d:LHS;

    return-object p0
.end method

.method public static Q(Ljava/io/File;Ljava/io/File;)V
    .locals 3

    invoke-virtual {p1}, Ljava/io/File;->isDirectory()Z

    move-result v0

    const-string v1, "AtomicFile"

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "Failed to delete file which is a directory "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    invoke-virtual {p0, p1}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    move-result v0

    if-nez v0, :cond_1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "Failed to rename "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p0, " to "

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v1, p0}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    return-void
.end method


# virtual methods
.method public B()Ltu;
    .locals 1

    iget-object v0, p0, LHS;->c:Ljava/lang/Object;

    check-cast v0, Lvu;

    iget-object v0, v0, Lvu;->a:Luu;

    iget-object v0, v0, Luu;->c:Ltu;

    return-object v0
.end method

.method public C()LJQ0;
    .locals 7

    invoke-static {}, Landroid/os/LocaleList;->getDefault()Landroid/os/LocaleList;

    move-result-object v0

    iget-object v1, p0, LHS;->c:Ljava/lang/Object;

    check-cast v1, Lf91;

    monitor-enter v1

    :try_start_0
    iget-object v2, p0, LHS;->b:Ljava/lang/Object;

    check-cast v2, LJQ0;

    if-eqz v2, :cond_0

    iget-object v3, p0, LHS;->a:Ljava/lang/Object;

    check-cast v3, Landroid/os/LocaleList;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-ne v0, v3, :cond_0

    monitor-exit v1

    return-object v2

    :cond_0
    :try_start_1
    invoke-virtual {v0}, Landroid/os/LocaleList;->size()I

    move-result v2

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v2, :cond_1

    new-instance v5, LIQ0;

    invoke-virtual {v0, v4}, Landroid/os/LocaleList;->get(I)Ljava/util/Locale;

    move-result-object v6

    invoke-direct {v5, v6}, LIQ0;-><init>(Ljava/util/Locale;)V

    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    new-instance v2, LJQ0;

    invoke-direct {v2, v3}, LJQ0;-><init>(Ljava/util/List;)V

    iput-object v0, p0, LHS;->a:Ljava/lang/Object;

    iput-object v2, p0, LHS;->b:Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v1

    return-object v2

    :goto_1
    monitor-exit v1

    throw v0
.end method

.method public D()J
    .locals 2

    iget-object v0, p0, LHS;->c:Ljava/lang/Object;

    check-cast v0, LiO;

    if-eqz v0, :cond_0

    iget-wide v0, v0, LiO;->d:J

    return-wide v0

    :cond_0
    const-wide/16 v0, -0x1

    return-wide v0
.end method

.method public G()J
    .locals 2

    iget-object v0, p0, LHS;->c:Ljava/lang/Object;

    check-cast v0, Lvu;

    iget-object v0, v0, Lvu;->a:Luu;

    iget-wide v0, v0, Luu;->d:J

    return-wide v0
.end method

.method public H(LOJ;Landroid/net/Uri;Ljava/util/Map;JJLbt1;)V
    .locals 7

    new-instance v1, LiO;

    move-object v2, p1

    move-wide v3, p4

    move-wide v5, p6

    invoke-direct/range {v1 .. v6}, LiO;-><init>(Landroidx/media3/common/DataReader;JJ)V

    iput-object v1, p0, LHS;->c:Ljava/lang/Object;

    iget-object p1, p0, LHS;->b:Ljava/lang/Object;

    check-cast p1, Lo50;

    if-eqz p1, :cond_0

    return-void

    :cond_0
    iget-object p1, p0, LHS;->a:Ljava/lang/Object;

    check-cast p1, Ls50;

    invoke-interface {p1, p2, p3}, Ls50;->b(Landroid/net/Uri;Ljava/util/Map;)[Lo50;

    move-result-object p1

    array-length p3, p1

    sget-object p4, Lns0;->b:Ljs0;

    const-string p4, "expectedSize"

    invoke-static {p3, p4}, LCg2;->y(ILjava/lang/String;)V

    new-instance p4, Lis0;

    invoke-direct {p4, p3}, Les0;-><init>(I)V

    array-length p3, p1

    const/4 p5, 0x1

    const/4 p6, 0x0

    if-ne p3, p5, :cond_1

    aget-object p1, p1, p6

    iput-object p1, p0, LHS;->b:Ljava/lang/Object;

    goto/16 :goto_7

    :cond_1
    array-length p3, p1

    move p7, p6

    :goto_0
    if-ge p7, p3, :cond_7

    aget-object v0, p1, p7

    :try_start_0
    invoke-interface {v0, v1}, Lo50;->b(Lp50;)Z

    move-result v2

    if-eqz v2, :cond_2

    iput-object v0, p0, LHS;->b:Ljava/lang/Object;
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {p5}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iput p6, v1, LiO;->f:I

    goto :goto_6

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_3

    :cond_2
    :try_start_1
    invoke-interface {v0}, Lo50;->i()Ljava/util/List;

    move-result-object v0

    invoke-virtual {p4, v0}, Les0;->d(Ljava/lang/Iterable;)V
    :try_end_1
    .catch Ljava/io/EOFException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iget-object v0, p0, LHS;->b:Ljava/lang/Object;

    check-cast v0, Lo50;

    if-nez v0, :cond_4

    iget-wide v5, v1, LiO;->d:J

    cmp-long v0, v5, v3

    if-nez v0, :cond_3

    goto :goto_1

    :cond_3
    move v0, p6

    goto :goto_2

    :cond_4
    :goto_1
    move v0, p5

    :goto_2
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iput p6, v1, LiO;->f:I

    goto :goto_5

    :goto_3
    iget-object p2, p0, LHS;->b:Ljava/lang/Object;

    check-cast p2, Lo50;

    if-nez p2, :cond_6

    iget-wide p2, v1, LiO;->d:J

    cmp-long p2, p2, v3

    if-nez p2, :cond_5

    goto :goto_4

    :cond_5
    move p5, p6

    :cond_6
    :goto_4
    invoke-static {p5}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iput p6, v1, LiO;->f:I

    throw p1

    :catch_0
    iget-object v0, p0, LHS;->b:Ljava/lang/Object;

    check-cast v0, Lo50;

    if-nez v0, :cond_4

    iget-wide v5, v1, LiO;->d:J

    cmp-long v0, v5, v3

    if-nez v0, :cond_3

    goto :goto_1

    :goto_5
    add-int/lit8 p7, p7, 0x1

    goto :goto_0

    :cond_7
    :goto_6
    iget-object p3, p0, LHS;->b:Ljava/lang/Object;

    check-cast p3, Lo50;

    if-eqz p3, :cond_8

    :goto_7
    iget-object p1, p0, LHS;->b:Ljava/lang/Object;

    check-cast p1, Lo50;

    invoke-interface {p1, p8}, Lo50;->l(Lr50;)V

    return-void

    :cond_8
    new-instance p3, Landroidx/media3/exoplayer/source/UnrecognizedInputFormatException;

    new-instance p7, Ljava/lang/StringBuilder;

    const-string p8, "None of the available extractors ("

    invoke-direct {p7, p8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    new-instance p8, LpB0;

    const-string v0, ", "

    invoke-direct {p8, v0, p6}, LpB0;-><init>(Ljava/lang/String;I)V

    invoke-static {p1}, Lns0;->r([Ljava/lang/Object;)LgG1;

    move-result-object p1

    new-instance v0, LJr;

    invoke-direct {v0, p6}, LJr;-><init>(I)V

    invoke-static {p1, v0}, Laz0;->J(Ljava/util/List;LDe0;)Ljava/util/AbstractList;

    move-result-object p1

    invoke-virtual {p8, p1}, LpB0;->b(Ljava/util/List;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p7, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ") could read the stream."

    invoke-virtual {p7, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/net/Uri;

    invoke-virtual {p4}, Lis0;->g()LgG1;

    move-result-object p2

    const/4 p4, 0x0

    invoke-direct {p3, p1, p4, p6, p5}, Landroidx/media3/common/ParserException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ZI)V

    invoke-static {p2}, Lns0;->q(Ljava/util/Collection;)Lns0;

    throw p3
.end method

.method public I()Z
    .locals 1

    iget-object v0, p0, LHS;->b:Ljava/lang/Object;

    check-cast v0, LdQ0;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public J()Z
    .locals 2

    iget-object v0, p0, LHS;->a:Ljava/lang/Object;

    check-cast v0, LK71;

    iget-object v0, v0, LK71;->b:Ljava/lang/Object;

    check-cast v0, LFX1;

    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    iget-object v0, p0, LHS;->c:Ljava/lang/Object;

    check-cast v0, LK71;

    iget-object v0, v0, LK71;->b:Ljava/lang/Object;

    check-cast v0, LFX1;

    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LHS;->b:Ljava/lang/Object;

    check-cast v0, LK71;

    iget-object v0, v0, LK71;->b:Ljava/lang/Object;

    check-cast v0, LFX1;

    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    xor-int/2addr v0, v1

    return v0
.end method

.method public K(ILZD;LmE;)Z
    .locals 6

    iget-object v0, p0, LHS;->b:Ljava/lang/Object;

    check-cast v0, LXm;

    iget-object v1, p3, LmE;->p0:[I

    iget-object v2, p3, LmE;->t:[I

    const/4 v3, 0x0

    aget v4, v1, v3

    iput v4, v0, LXm;->a:I

    const/4 v4, 0x1

    aget v1, v1, v4

    iput v1, v0, LXm;->b:I

    invoke-virtual {p3}, LmE;->q()I

    move-result v1

    iput v1, v0, LXm;->c:I

    invoke-virtual {p3}, LmE;->k()I

    move-result v1

    iput v1, v0, LXm;->d:I

    iput-boolean v3, v0, LXm;->i:Z

    iput p1, v0, LXm;->j:I

    iget p1, v0, LXm;->a:I

    const/4 v1, 0x3

    if-ne p1, v1, :cond_0

    move p1, v4

    goto :goto_0

    :cond_0
    move p1, v3

    :goto_0
    iget v5, v0, LXm;->b:I

    if-ne v5, v1, :cond_1

    move v1, v4

    goto :goto_1

    :cond_1
    move v1, v3

    :goto_1
    const/4 v5, 0x0

    if-eqz p1, :cond_2

    iget p1, p3, LmE;->W:F

    cmpl-float p1, p1, v5

    if-lez p1, :cond_2

    move p1, v4

    goto :goto_2

    :cond_2
    move p1, v3

    :goto_2
    if-eqz v1, :cond_3

    iget v1, p3, LmE;->W:F

    cmpl-float v1, v1, v5

    if-lez v1, :cond_3

    move v1, v4

    goto :goto_3

    :cond_3
    move v1, v3

    :goto_3
    const/4 v5, 0x4

    if-eqz p1, :cond_4

    aget p1, v2, v3

    if-ne p1, v5, :cond_4

    iput v4, v0, LXm;->a:I

    :cond_4
    if-eqz v1, :cond_5

    aget p1, v2, v4

    if-ne p1, v5, :cond_5

    iput v4, v0, LXm;->b:I

    :cond_5
    invoke-virtual {p2, p3, v0}, LZD;->b(LmE;LXm;)V

    iget p1, v0, LXm;->e:I

    invoke-virtual {p3, p1}, LmE;->O(I)V

    iget p1, v0, LXm;->f:I

    invoke-virtual {p3, p1}, LmE;->L(I)V

    iget-boolean p1, v0, LXm;->h:Z

    iput-boolean p1, p3, LmE;->E:Z

    iget p1, v0, LXm;->g:I

    invoke-virtual {p3, p1}, LmE;->I(I)V

    iput v3, v0, LXm;->j:I

    iget-boolean p1, v0, LXm;->i:Z

    return p1
.end method

.method public L(Lcom/facebook/react/common/DebugServerException;)V
    .locals 4

    iget-object v0, p0, LHS;->a:Ljava/lang/Object;

    check-cast v0, LJS;

    iget-object v1, v0, LJS;->d:LHS;

    if-eqz v1, :cond_0

    new-instance v2, Lk5;

    const/16 v3, 0x19

    invoke-direct {v2, v1, v3}, Lk5;-><init>(Ljava/lang/Object;I)V

    invoke-static {v2}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    :cond_0
    const/4 v1, 0x0

    iput-boolean v1, v0, LJS;->t:Z

    const-string v1, "ReactNative"

    const-string v2, "Unable to download JS bundle"

    invoke-static {v1, v2, p1}, Lv50;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v1, LYN;

    const/4 v2, 0x5

    invoke-direct {v1, v2, p1, v0}, LYN;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v1}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    iget-object v0, p0, LHS;->c:Ljava/lang/Object;

    check-cast v0, LUz1;

    iget-object v0, v0, LUz1;->d:Lu62;

    invoke-virtual {v0, p1}, Lu62;->d(Ljava/lang/Exception;)V

    return-void
.end method

.method public M(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V
    .locals 7

    iget-object v0, p0, LHS;->a:Ljava/lang/Object;

    check-cast v0, LJS;

    iget-object v4, v0, LJS;->d:LHS;

    if-eqz v4, :cond_0

    new-instance v1, LV5;

    const/4 v6, 0x3

    move-object v5, p1

    move-object v2, p2

    move-object v3, p3

    invoke-direct/range {v1 .. v6}, LV5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {v1}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public N(LG;LuG1;)V
    .locals 10

    iget-object v0, p0, LHS;->a:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Lo31;

    iget v0, v4, Lo31;->b:I

    iget-object v1, p0, LHS;->b:Ljava/lang/Object;

    move-object v2, v1

    check-cast v2, LE31;

    new-instance v3, LE31;

    invoke-direct {v3}, LE31;-><init>()V

    const/4 v1, 0x0

    move v5, v1

    move v6, v5

    :goto_0
    if-ge v5, v0, :cond_1

    add-int/lit8 v7, v5, 0x1

    :try_start_0
    invoke-virtual {v4, v5}, Lo31;->c(I)I

    move-result v8

    packed-switch v8, :pswitch_data_0

    goto :goto_3

    :pswitch_0
    iget-object v5, p1, LG;->d:Ljava/lang/Object;

    instance-of v8, v5, LHB;

    if-eqz v8, :cond_0

    move-object v8, v5

    check-cast v8, LHB;

    iget-object v9, p2, LuG1;->f:LX31;

    invoke-virtual {v9, v8}, LX31;->k(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_0

    invoke-interface {v8}, LHB;->a()V

    goto :goto_2

    :goto_1
    move-object v6, p2

    move v5, v7

    goto/16 :goto_6

    :catchall_0
    move-exception v0

    move-object p2, v0

    goto/16 :goto_7

    :catch_0
    move-exception v0

    move-object p2, v0

    goto :goto_1

    :cond_0
    :goto_2
    invoke-virtual {v3, v5}, LE31;->a(Ljava/lang/Object;)V

    invoke-interface {p1}, Lyh;->o()V

    goto :goto_3

    :pswitch_1
    add-int/lit8 v5, v6, 0x1

    invoke-virtual {v2, v6}, LE31;->f(I)Ljava/lang/Object;

    move-result-object v8

    const-string v9, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>"

    invoke-static {v8, v9}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v9, 0x2

    invoke-static {v9, v8}, LCg2;->p(ILjava/lang/Object;)V

    check-cast v8, Lkotlin/jvm/functions/Function2;

    add-int/lit8 v6, v6, 0x2

    invoke-virtual {v2, v5}, LE31;->f(I)Ljava/lang/Object;

    move-result-object v5

    invoke-interface {p1, v5, v8}, Lyh;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_3
    move v5, v7

    goto :goto_0

    :pswitch_2
    add-int/lit8 v5, v5, 0x2

    :try_start_1
    invoke-virtual {v4, v7}, Lo31;->c(I)I

    move-result v7

    add-int/lit8 v8, v6, 0x1

    invoke-virtual {v2, v6}, LE31;->f(I)Ljava/lang/Object;

    move-result-object v6

    invoke-interface {p1, v7, v6}, Lyh;->f(ILjava/lang/Object;)V

    :goto_4
    move v6, v8

    goto :goto_0

    :catch_1
    move-exception v0

    move-object p2, v0

    move-object v6, p2

    goto/16 :goto_6

    :pswitch_3
    add-int/lit8 v5, v5, 0x2

    invoke-virtual {v4, v7}, Lo31;->c(I)I

    move-result v7

    add-int/lit8 v8, v6, 0x1

    invoke-virtual {v2, v6}, LE31;->f(I)Ljava/lang/Object;

    move-result-object v6

    invoke-interface {p1, v7, v6}, Lyh;->m(ILjava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_4

    :pswitch_4
    :try_start_2
    invoke-virtual {p1}, LG;->b()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_3

    :pswitch_5
    add-int/lit8 v8, v5, 0x2

    :try_start_3
    invoke-virtual {v4, v7}, Lo31;->c(I)I

    move-result v7
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    add-int/lit8 v9, v5, 0x3

    :try_start_4
    invoke-virtual {v4, v8}, Lo31;->c(I)I

    move-result v8
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    add-int/lit8 v5, v5, 0x4

    :try_start_5
    invoke-virtual {v4, v9}, Lo31;->c(I)I

    move-result v9

    invoke-interface {p1, v7, v8, v9}, Lyh;->c(III)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    goto/16 :goto_0

    :catch_2
    move-exception v0

    move-object p2, v0

    move-object v6, p2

    move v5, v9

    goto :goto_6

    :catch_3
    move-exception v0

    move-object p2, v0

    move-object v6, p2

    move v5, v8

    goto :goto_6

    :pswitch_6
    add-int/lit8 v8, v5, 0x2

    :try_start_6
    invoke-virtual {v4, v7}, Lo31;->c(I)I

    move-result v7
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_3
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    add-int/lit8 v5, v5, 0x3

    :try_start_7
    invoke-virtual {v4, v8}, Lo31;->c(I)I

    move-result v8

    invoke-interface {p1, v7, v8}, Lyh;->d(II)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_1
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    goto/16 :goto_0

    :pswitch_7
    add-int/lit8 v5, v6, 0x1

    :try_start_8
    invoke-virtual {v2, v6}, LE31;->f(I)Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {p1, v6}, LG;->n(Ljava/lang/Object;)V

    move v6, v5

    goto :goto_3

    :pswitch_8
    invoke-virtual {p1}, LG;->r()V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_0
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    goto :goto_3

    :cond_1
    :try_start_9
    iget p2, v2, LE31;->b:I

    if-ne v6, p2, :cond_2

    goto :goto_5

    :cond_2
    const-string p2, "Applier operation size mismatch"

    invoke-static {p2}, LgC;->a(Ljava/lang/String;)V

    :goto_5
    invoke-virtual {v2}, LE31;->d()V

    iput v1, v4, Lo31;->b:I
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_1
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    invoke-interface {p1}, Lyh;->g()V

    return-void

    :goto_6
    :try_start_a
    new-instance v1, LJB;

    add-int/lit8 v5, v5, -0x1

    invoke-direct/range {v1 .. v6}, LJB;-><init>(LE31;LE31;Lo31;ILjava/lang/Exception;)V

    throw v1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    :goto_7
    invoke-interface {p1}, Lyh;->g()V

    throw p2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public declared-synchronized O(LVq;)V
    .locals 3

    monitor-enter p0

    :try_start_0
    iget-object v0, p1, LVq;->a:LVq;

    iget-object v1, p1, LVq;->d:LVq;

    if-eqz v0, :cond_0

    iput-object v1, v0, LVq;->d:LVq;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    if-eqz v1, :cond_1

    iput-object v0, v1, LVq;->a:LVq;

    :cond_1
    const/4 v2, 0x0

    iput-object v2, p1, LVq;->a:LVq;

    iput-object v2, p1, LVq;->d:LVq;

    iget-object v2, p0, LHS;->b:Ljava/lang/Object;

    check-cast v2, LVq;

    if-ne p1, v2, :cond_2

    iput-object v1, p0, LHS;->b:Ljava/lang/Object;

    :cond_2
    iget-object v1, p0, LHS;->c:Ljava/lang/Object;

    check-cast v1, LVq;

    if-ne p1, v1, :cond_3

    iput-object v0, p0, LHS;->c:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_3
    monitor-exit p0

    return-void

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public P(LhQ0;)V
    .locals 3

    iget-object v0, p0, LHS;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/ExecutorService;

    iget-object v1, p0, LHS;->b:Ljava/lang/Object;

    check-cast v1, LdQ0;

    if-eqz v1, :cond_0

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, LdQ0;->a(Z)V

    :cond_0
    if-eqz p1, :cond_1

    new-instance v1, LW3;

    const/16 v2, 0x17

    invoke-direct {v1, p1, v2}, LW3;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    :cond_1
    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    return-void
.end method

.method public R(Ljava/lang/String;)V
    .locals 1

    if-eqz p1, :cond_0

    iput-object p1, p0, LHS;->a:Ljava/lang/Object;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "Null backendName"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public S(Ltu;)V
    .locals 1

    iget-object v0, p0, LHS;->c:Ljava/lang/Object;

    check-cast v0, Lvu;

    iget-object v0, v0, Lvu;->a:Luu;

    iput-object p1, v0, Luu;->c:Ltu;

    return-void
.end method

.method public T(LcR;)V
    .locals 1

    iget-object v0, p0, LHS;->c:Ljava/lang/Object;

    check-cast v0, Lvu;

    iget-object v0, v0, Lvu;->a:Luu;

    iput-object p1, v0, Luu;->a:LcR;

    return-void
.end method

.method public U(LbJ0;)V
    .locals 1

    iget-object v0, p0, LHS;->c:Ljava/lang/Object;

    check-cast v0, Lvu;

    iget-object v0, v0, Lvu;->a:Luu;

    iput-object p1, v0, Luu;->b:LbJ0;

    return-void
.end method

.method public V(J)V
    .locals 1

    iget-object v0, p0, LHS;->c:Ljava/lang/Object;

    check-cast v0, Lvu;

    iget-object v0, v0, Lvu;->a:Luu;

    iput-wide p1, v0, Luu;->d:J

    return-void
.end method

.method public W(LnE;III)V
    .locals 3

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p1, LmE;->b0:I

    iget v1, p1, LmE;->c0:I

    const/4 v2, 0x0

    iput v2, p1, LmE;->b0:I

    iput v2, p1, LmE;->c0:I

    invoke-virtual {p1, p3}, LmE;->O(I)V

    invoke-virtual {p1, p4}, LmE;->L(I)V

    if-gez v0, :cond_0

    iput v2, p1, LmE;->b0:I

    goto :goto_0

    :cond_0
    iput v0, p1, LmE;->b0:I

    :goto_0
    if-gez v1, :cond_1

    iput v2, p1, LmE;->c0:I

    goto :goto_1

    :cond_1
    iput v1, p1, LmE;->c0:I

    :goto_1
    iget-object p1, p0, LHS;->c:Ljava/lang/Object;

    check-cast p1, LnE;

    iput p2, p1, LnE;->t0:I

    invoke-virtual {p1}, LnE;->U()V

    return-void
.end method

.method public X(LeQ0;LcQ0;I)J
    .locals 9

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, Landroid/os/Looper;

    const/4 v0, 0x0

    iput-object v0, p0, LHS;->c:Ljava/lang/Object;

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v7

    new-instance v1, LdQ0;

    move-object v2, p0

    move-object v4, p1

    move-object v5, p2

    move v6, p3

    invoke-direct/range {v1 .. v8}, LdQ0;-><init>(LHS;Landroid/os/Looper;LeQ0;LcQ0;IJ)V

    iget-object p1, v2, LHS;->b:Ljava/lang/Object;

    check-cast p1, LdQ0;

    if-nez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iput-object v1, v2, LHS;->b:Ljava/lang/Object;

    iput-object v0, v1, LdQ0;->e:Ljava/io/IOException;

    iget-object p1, v2, LHS;->a:Ljava/lang/Object;

    check-cast p1, Ljava/util/concurrent/ExecutorService;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Runnable;

    invoke-interface {p1, p2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-wide v7
.end method

.method public Y()Ljava/io/FileOutputStream;
    .locals 4

    iget-object v0, p0, LHS;->b:Ljava/lang/Object;

    check-cast v0, Ljava/io/File;

    iget-object v1, p0, LHS;->c:Ljava/lang/Object;

    check-cast v1, Ljava/io/File;

    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object v2, p0, LHS;->a:Ljava/lang/Object;

    check-cast v2, Ljava/io/File;

    invoke-static {v1, v2}, LHS;->Q(Ljava/io/File;Ljava/io/File;)V

    :cond_0
    :try_start_0
    new-instance v1, Ljava/io/FileOutputStream;

    invoke-direct {v1, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    invoke-static {v1, v0}, Lio/sentry/config/a;->k(Ljava/io/FileOutputStream;Ljava/io/File;)Ljava/io/FileOutputStream;

    move-result-object v0
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    invoke-virtual {v0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v1

    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    move-result v1

    if-eqz v1, :cond_1

    :try_start_1
    new-instance v1, Ljava/io/FileOutputStream;

    invoke-direct {v1, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    invoke-static {v1, v0}, Lio/sentry/config/a;->k(Ljava/io/FileOutputStream;Ljava/io/File;)Ljava/io/FileOutputStream;

    move-result-object v0
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    return-object v0

    :catch_1
    move-exception v1

    new-instance v2, Ljava/io/IOException;

    const-string v3, "Failed to create new file "

    invoke-static {v0, v3}, LxM;->d(Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2

    :cond_1
    new-instance v1, Ljava/io/IOException;

    const-string v2, "Failed to create directory for "

    invoke-static {v0, v2}, LxM;->d(Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public Z(LnE;)V
    .locals 9

    iget-object v0, p0, LHS;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    iget-object v1, p1, LnE;->q0:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    const/4 v4, 0x1

    if-ge v3, v1, :cond_2

    iget-object v5, p1, LnE;->q0:Ljava/util/ArrayList;

    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LmE;

    iget-object v6, v5, LmE;->p0:[I

    aget v7, v6, v2

    const/4 v8, 0x3

    if-eq v7, v8, :cond_0

    aget v4, v6, v4

    if-ne v4, v8, :cond_1

    :cond_0
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    iget-object p1, p1, LnE;->s0:LjR;

    iput-boolean v4, p1, LjR;->b:Z

    return-void
.end method

.method public a(LF00;Landroid/graphics/Bitmap$Config;)LAN;
    .locals 3

    invoke-static {p1, p2}, LHS;->E(LF00;Landroid/graphics/Bitmap$Config;)Landroid/graphics/BitmapFactory$Options;

    move-result-object p2

    iget-object v0, p2, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    if-eq v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    :try_start_0
    invoke-virtual {p1}, LF00;->i()Ljava/io/InputStream;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v2, 0x0

    invoke-virtual {p0, v1, p2, v2}, LHS;->v(Ljava/io/InputStream;Landroid/graphics/BitmapFactory$Options;Landroid/graphics/ColorSpace;)LAN;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p2

    if-eqz v0, :cond_1

    sget-object p2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-virtual {p0, p1, p2}, LHS;->a(LF00;Landroid/graphics/Bitmap$Config;)LAN;

    move-result-object p1

    return-object p1

    :cond_1
    throw p2
.end method

.method public a0(Lzg;)V
    .locals 6

    iget-object v0, p0, LHS;->b:Ljava/lang/Object;

    check-cast v0, Ljava/io/File;

    :try_start_0
    new-instance v1, Ljava/io/FileOutputStream;

    invoke-direct {v1, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    invoke-static {v1, v0}, Lio/sentry/config/a;->k(Ljava/io/FileOutputStream;Ljava/io/File;)Ljava/io/FileOutputStream;

    move-result-object v1
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    new-instance v2, LcH;

    invoke-direct {v2, v1}, Ljava/io/FilterOutputStream;-><init>(Ljava/io/OutputStream;)V

    const-wide/16 v3, 0x0

    iput-wide v3, v2, LcH;->a:J

    iget-object v3, p1, Lzg;->b:Ljava/lang/Object;

    check-cast v3, LF00;

    iget-object p1, p1, Lzg;->c:Ljava/lang/Object;

    check-cast p1, Lor;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v3}, LF00;->i()Ljava/io/InputStream;

    move-result-object v3

    if-eqz v3, :cond_1

    iget-object p1, p1, Lor;->c:Ldm;

    invoke-virtual {p1, v3, v2}, Ldm;->u(Ljava/io/InputStream;Ljava/io/OutputStream;)V

    invoke-virtual {v2}, Ljava/io/OutputStream;->flush()V

    iget-wide v2, v2, LcH;->a:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {v1}, Ljava/io/FileOutputStream;->close()V

    invoke-virtual {v0}, Ljava/io/File;->length()J

    move-result-wide v4

    cmp-long p1, v4, v2

    if-nez p1, :cond_0

    return-void

    :cond_0
    new-instance p1, LQN;

    invoke-virtual {v0}, Ljava/io/File;->length()J

    move-result-wide v0

    const-string v4, "File was not written completely. Expected: "

    const-string v5, ", found: "

    invoke-static {v2, v3, v4, v5}, LMm1;->v(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_1
    :try_start_2
    const-string p1, "Required value was null."

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_0
    invoke-virtual {v1}, Ljava/io/FileOutputStream;->close()V

    throw p1

    :catch_0
    move-exception p1

    iget-object v0, p0, LHS;->c:Ljava/lang/Object;

    check-cast v0, LRN;

    iget-object v0, v0, LRN;->d:LU81;

    sget v1, LRN;->g:I

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    throw p1
.end method

.method public applyPlaybackParameters(Landroidx/media3/common/PlaybackParameters;)Landroidx/media3/common/PlaybackParameters;
    .locals 2

    iget-object v0, p0, LHS;->c:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/audio/SonicAudioProcessor;

    iget v1, p1, Landroidx/media3/common/PlaybackParameters;->speed:F

    invoke-virtual {v0, v1}, Landroidx/media3/common/audio/SonicAudioProcessor;->setSpeed(F)V

    iget v1, p1, Landroidx/media3/common/PlaybackParameters;->pitch:F

    invoke-virtual {v0, v1}, Landroidx/media3/common/audio/SonicAudioProcessor;->setPitch(F)V

    return-object p1
.end method

.method public applySkipSilenceEnabled(Z)Z
    .locals 1

    iget-object v0, p0, LHS;->b:Ljava/lang/Object;

    check-cast v0, LaU1;

    iput-boolean p1, v0, LaU1;->g:Z

    return p1
.end method

.method public b(LVy;)Landroid/graphics/drawable/Drawable;
    .locals 3

    :try_start_0
    invoke-static {}, Lpe0;->F()V

    instance-of v0, p1, LYy;

    if-eqz v0, :cond_2

    check-cast p1, LYy;

    new-instance v0, Landroid/graphics/drawable/BitmapDrawable;

    iget-object v1, p0, LHS;->a:Ljava/lang/Object;

    check-cast v1, Landroid/content/res/Resources;

    move-object v2, p1

    check-cast v2, LBN;

    iget-object v2, v2, LBN;->e:Landroid/graphics/Bitmap;

    invoke-direct {v0, v1, v2}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    move-object v1, p1

    check-cast v1, LBN;

    iget v1, v1, LBN;->g:I

    if-eqz v1, :cond_0

    move-object v1, p1

    check-cast v1, LBN;

    iget v1, v1, LBN;->g:I

    const/4 v2, -0x1

    if-eq v1, v2, :cond_0

    goto :goto_0

    :cond_0
    move-object v1, p1

    check-cast v1, LBN;

    iget v1, v1, LBN;->h:I

    const/4 v2, 0x1

    if-eq v1, v2, :cond_1

    move-object v1, p1

    check-cast v1, LBN;

    iget v1, v1, LBN;->h:I

    if-eqz v1, :cond_1

    :goto_0
    new-instance v1, LKg1;

    move-object v2, p1

    check-cast v2, LBN;

    iget v2, v2, LBN;->g:I

    check-cast p1, LBN;

    iget p1, p1, LBN;->h:I

    invoke-direct {v1, v0, v2, p1}, LKg1;-><init>(Landroid/graphics/drawable/BitmapDrawable;II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Lpe0;->F()V

    return-object v1

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    invoke-static {}, Lpe0;->F()V

    return-object v0

    :cond_2
    :try_start_1
    iget-object v0, p0, LHS;->b:Ljava/lang/Object;

    check-cast v0, LOW;

    if-eqz v0, :cond_3

    invoke-interface {v0, p1}, LOW;->j(LVy;)Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, LHS;->b:Ljava/lang/Object;

    check-cast v0, LOW;

    invoke-interface {v0, p1}, LOW;->b(LVy;)Landroid/graphics/drawable/Drawable;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-static {}, Lpe0;->F()V

    return-object p1

    :cond_3
    :try_start_2
    iget-object v0, p0, LHS;->c:Ljava/lang/Object;

    check-cast v0, LOW;

    if-eqz v0, :cond_4

    invoke-interface {v0, p1}, LOW;->j(LVy;)Z

    move-result v0

    if-eqz v0, :cond_4

    iget-object v0, p0, LHS;->c:Ljava/lang/Object;

    check-cast v0, LOW;

    invoke-interface {v0, p1}, LOW;->b(LVy;)Landroid/graphics/drawable/Drawable;

    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-static {}, Lpe0;->F()V

    return-object p1

    :cond_4
    invoke-static {}, Lpe0;->F()V

    const/4 p1, 0x0

    return-object p1

    :goto_1
    invoke-static {}, Lpe0;->F()V

    throw p1
.end method

.method public c(III)V
    .locals 2

    iget-object v0, p0, LHS;->a:Ljava/lang/Object;

    check-cast v0, Lo31;

    const/4 v1, 0x3

    invoke-virtual {v0, v1}, Lo31;->a(I)V

    invoke-virtual {v0, p1}, Lo31;->a(I)V

    invoke-virtual {v0, p2}, Lo31;->a(I)V

    invoke-virtual {v0, p3}, Lo31;->a(I)V

    return-void
.end method

.method public d(II)V
    .locals 2

    iget-object v0, p0, LHS;->a:Ljava/lang/Object;

    check-cast v0, Lo31;

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, Lo31;->a(I)V

    invoke-virtual {v0, p1}, Lo31;->a(I)V

    invoke-virtual {v0, p2}, Lo31;->a(I)V

    return-void
.end method

.method public e(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    .locals 2

    iget-object v0, p0, LHS;->a:Ljava/lang/Object;

    check-cast v0, Lo31;

    const/4 v1, 0x7

    invoke-virtual {v0, v1}, Lo31;->a(I)V

    iget-object v0, p0, LHS;->b:Ljava/lang/Object;

    check-cast v0, LE31;

    invoke-virtual {v0, p2}, LE31;->a(Ljava/lang/Object;)V

    invoke-virtual {v0, p1}, LE31;->a(Ljava/lang/Object;)V

    return-void
.end method

.method public f(ILjava/lang/Object;)V
    .locals 2

    iget-object v0, p0, LHS;->a:Ljava/lang/Object;

    check-cast v0, Lo31;

    const/4 v1, 0x6

    invoke-virtual {v0, v1}, Lo31;->a(I)V

    invoke-virtual {v0, p1}, Lo31;->a(I)V

    iget-object p1, p0, LHS;->b:Ljava/lang/Object;

    check-cast p1, LE31;

    invoke-virtual {p1, p2}, LE31;->a(Ljava/lang/Object;)V

    return-void
.end method

.method public get()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, LHS;->c:Ljava/lang/Object;

    check-cast v0, LHm;

    iget-object v1, p0, LHS;->a:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LHS;->b:Ljava/lang/Object;

    check-cast v2, Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v0, v1, v2}, LHm;->getModule(Ljava/lang/String;Lcom/facebook/react/bridge/ReactApplicationContext;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object v0

    return-object v0
.end method

.method public getAudioProcessors()[Landroidx/media3/common/audio/AudioProcessor;
    .locals 1

    iget-object v0, p0, LHS;->a:Ljava/lang/Object;

    check-cast v0, [Landroidx/media3/common/audio/AudioProcessor;

    return-object v0
.end method

.method public getMediaDuration(J)J
    .locals 2

    iget-object v0, p0, LHS;->c:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/audio/SonicAudioProcessor;

    invoke-virtual {v0}, Landroidx/media3/common/audio/SonicAudioProcessor;->isActive()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0, p1, p2}, Landroidx/media3/common/audio/SonicAudioProcessor;->getMediaDuration(J)J

    move-result-wide p1

    :cond_0
    return-wide p1
.end method

.method public getSkippedOutputFrameCount()J
    .locals 2

    iget-object v0, p0, LHS;->b:Ljava/lang/Object;

    check-cast v0, LaU1;

    iget-wide v0, v0, LaU1;->i:J

    return-wide v0
.end method

.method public h()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LHS;->c:Ljava/lang/Object;

    return-object v0
.end method

.method public i(LF00;Landroid/graphics/Bitmap$Config;ILandroid/graphics/ColorSpace;)LAN;
    .locals 5

    iget-object v0, p1, LF00;->a:LAN;

    iget-object v1, p1, LF00;->b:Ler0;

    sget-object v2, LDO;->a:Ler0;

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eq v1, v2, :cond_0

    sget-object v2, LDO;->l:Ler0;

    if-eq v1, v2, :cond_0

    :goto_0
    move v0, v4

    goto :goto_1

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0}, LAN;->p()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LjZ0;

    const/4 v1, 0x2

    if-ge p3, v1, :cond_2

    :cond_1
    move v0, v3

    goto :goto_1

    :cond_2
    add-int/lit8 v1, p3, -0x2

    invoke-virtual {v0, v1}, LjZ0;->h(I)B

    move-result v1

    const/4 v2, -0x1

    if-ne v1, v2, :cond_1

    add-int/lit8 v1, p3, -0x1

    invoke-virtual {v0, v1}, LjZ0;->h(I)B

    move-result v0

    const/16 v1, -0x27

    if-ne v0, v1, :cond_1

    goto :goto_0

    :goto_1
    invoke-static {p1, p2}, LHS;->E(LF00;Landroid/graphics/Bitmap$Config;)Landroid/graphics/BitmapFactory$Options;

    move-result-object p2

    invoke-virtual {p1}, LF00;->i()Ljava/io/InputStream;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, LF00;->p()I

    move-result v2

    if-le v2, p3, :cond_3

    new-instance v2, LkO0;

    invoke-direct {v2, v1, p3}, LkO0;-><init>(Ljava/io/InputStream;I)V

    move-object v1, v2

    :cond_3
    if-nez v0, :cond_4

    new-instance v0, Lv52;

    sget-object v2, LHS;->j:[B

    invoke-direct {v0, v1, v2}, Lv52;-><init>(Ljava/io/InputStream;[B)V

    move-object v1, v0

    :cond_4
    iget-object v0, p2, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    if-eq v0, v2, :cond_5

    move v3, v4

    :cond_5
    :try_start_0
    invoke-virtual {p0, v1, p2, p4}, LHS;->v(Ljava/io/InputStream;Landroid/graphics/BitmapFactory$Options;Landroid/graphics/ColorSpace;)LAN;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    return-object p1

    :catch_0
    move-exception p2

    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V

    return-object p1

    :catchall_0
    move-exception p1

    goto :goto_3

    :catch_1
    move-exception p2

    if-eqz v3, :cond_6

    :try_start_2
    sget-object p2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-virtual {p0, p1, p2, p3, p4}, LHS;->i(LF00;Landroid/graphics/Bitmap$Config;ILandroid/graphics/ColorSpace;)LAN;

    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_2

    :catch_2
    move-exception p2

    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_2
    return-object p1

    :cond_6
    :try_start_4
    throw p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :goto_3
    :try_start_5
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_3

    goto :goto_4

    :catch_3
    move-exception p2

    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_4
    throw p1
.end method

.method public j(LVy;)Z
    .locals 0

    const/4 p1, 0x1

    return p1
.end method

.method public k(Landroidx/compose/ui/node/LayoutNode;Ljz0;)V
    .locals 4

    iget-object v0, p0, LHS;->a:Ljava/lang/Object;

    check-cast v0, LK71;

    iget-object v1, p0, LHS;->b:Ljava/lang/Object;

    check-cast v1, LK71;

    iget-object v2, p0, LHS;->c:Ljava/lang/Object;

    check-cast v2, LK71;

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    if-eqz p2, :cond_5

    const/4 v3, 0x1

    if-eq p2, v3, :cond_4

    const/4 v3, 0x2

    if-eq p2, v3, :cond_2

    const/4 v0, 0x3

    if-ne p2, v0, :cond_1

    iget-object p2, p1, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    if-eqz p2, :cond_0

    invoke-virtual {v2, p1}, LK71;->n(Landroidx/compose/ui/node/LayoutNode;)V

    return-void

    :cond_0
    invoke-virtual {v1, p1}, LK71;->n(Landroidx/compose/ui/node/LayoutNode;)V

    return-void

    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_2
    iget-object p2, p1, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    if-eqz p2, :cond_3

    invoke-virtual {v2, p1}, LK71;->n(Landroidx/compose/ui/node/LayoutNode;)V

    return-void

    :cond_3
    invoke-virtual {v0, p1}, LK71;->n(Landroidx/compose/ui/node/LayoutNode;)V

    return-void

    :cond_4
    invoke-virtual {v1, p1}, LK71;->n(Landroidx/compose/ui/node/LayoutNode;)V

    invoke-virtual {v2, p1}, LK71;->n(Landroidx/compose/ui/node/LayoutNode;)V

    return-void

    :cond_5
    invoke-virtual {v0, p1}, LK71;->n(Landroidx/compose/ui/node/LayoutNode;)V

    invoke-virtual {v2, p1}, LK71;->n(Landroidx/compose/ui/node/LayoutNode;)V

    return-void
.end method

.method public l()LXk;
    .locals 4

    iget-object v0, p0, LHS;->a:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_0

    const-string v0, " backendName"

    goto :goto_0

    :cond_0
    const-string v0, ""

    :goto_0
    iget-object v1, p0, LHS;->c:Ljava/lang/Object;

    check-cast v1, Las1;

    if-nez v1, :cond_1

    const-string v1, " priority"

    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :cond_1
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_2

    new-instance v0, LXk;

    iget-object v1, p0, LHS;->a:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LHS;->b:Ljava/lang/Object;

    check-cast v2, [B

    iget-object v3, p0, LHS;->c:Ljava/lang/Object;

    check-cast v3, Las1;

    invoke-direct {v0, v1, v2, v3}, LXk;-><init>(Ljava/lang/String;[BLas1;)V

    return-object v0

    :cond_2
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "Missing required properties:"

    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public m(ILjava/lang/Object;)V
    .locals 2

    iget-object v0, p0, LHS;->a:Ljava/lang/Object;

    check-cast v0, Lo31;

    const/4 v1, 0x5

    invoke-virtual {v0, v1}, Lo31;->a(I)V

    invoke-virtual {v0, p1}, Lo31;->a(I)V

    iget-object p1, p0, LHS;->b:Ljava/lang/Object;

    check-cast p1, LE31;

    invoke-virtual {p1, p2}, LE31;->a(Ljava/lang/Object;)V

    return-void
.end method

.method public n(Ljava/lang/Object;)V
    .locals 2

    iget-object v0, p0, LHS;->a:Ljava/lang/Object;

    check-cast v0, Lo31;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lo31;->a(I)V

    iget-object v0, p0, LHS;->b:Ljava/lang/Object;

    check-cast v0, LE31;

    invoke-virtual {v0, p1}, LE31;->a(Ljava/lang/Object;)V

    return-void
.end method

.method public o()V
    .locals 2

    iget-object v0, p0, LHS;->a:Ljava/lang/Object;

    check-cast v0, Lo31;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Lo31;->a(I)V

    return-void
.end method

.method public onInstallReferrerServiceDisconnected()V
    .locals 4

    iget-object v0, p0, LHS;->c:Ljava/lang/Object;

    check-cast v0, Lkt1;

    const-string v1, "Connection to install referrer service was lost."

    const/4 v2, 0x0

    const-string v3, "ERR_APPLICATION_INSTALL_REFERRER_SERVICE_DISCONNECTED"

    invoke-interface {v0, v3, v1, v2}, Lkt1;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public onInstallReferrerSetupFinished(I)V
    .locals 6

    iget-object v0, p0, LHS;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/StringBuilder;

    iget-object v1, p0, LHS;->a:Ljava/lang/Object;

    check-cast v1, Lcom/android/installreferrer/api/InstallReferrerClient;

    iget-object v2, p0, LHS;->c:Ljava/lang/Object;

    check-cast v2, Lkt1;

    if-eqz p1, :cond_2

    const/4 v0, 0x1

    const-string v3, "General error retrieving the install referrer: response code "

    const-string v4, "ERR_APPLICATION_INSTALL_REFERRER"

    const/4 v5, 0x0

    if-eq p1, v0, :cond_1

    const/4 v0, 0x2

    if-eq p1, v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v2, v4, p1, v5}, Lkt1;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_0

    :cond_0
    const-string p1, "ERR_APPLICATION_INSTALL_REFERRER_UNAVAILABLE"

    const-string v0, "The current Play Store app doesn\'t provide the installation referrer API, or the Play Store may not be installed."

    invoke-interface {v2, p1, v0, v5}, Lkt1;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_0

    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v2, v4, p1, v5}, Lkt1;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_0

    :cond_2
    :try_start_0
    invoke-virtual {v1}, Lcom/android/installreferrer/api/InstallReferrerClient;->getInstallReferrer()Lcom/android/installreferrer/api/ReferrerDetails;

    move-result-object p1

    invoke-virtual {p1}, Lcom/android/installreferrer/api/ReferrerDetails;->getInstallReferrer()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "toString(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v2, p1}, Lkt1;->resolve(Ljava/lang/String;)V

    :goto_0
    invoke-virtual {v1}, Lcom/android/installreferrer/api/InstallReferrerClient;->endConnection()V

    return-void

    :catch_0
    move-exception p1

    const-string v0, "ERR_APPLICATION_INSTALL_REFERRER_REMOTE_EXCEPTION"

    const-string v1, "RemoteException getting install referrer information. This may happen if the process hosting the remote object is no longer available."

    invoke-interface {v2, v0, v1, p1}, Lkt1;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public p(I)I
    .locals 10

    iget-object v0, p0, LHS;->a:Ljava/lang/Object;

    check-cast v0, Lio;

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const-string v2, "Failure in canAuthenticate(). BiometricManager was null."

    const/4 v3, 0x1

    const-string v4, "BiometricManager"

    const/16 v5, 0x1e

    if-lt v1, v5, :cond_1

    iget-object v0, p0, LHS;->b:Ljava/lang/Object;

    check-cast v0, Landroid/hardware/biometrics/BiometricManager;

    if-nez v0, :cond_0

    invoke-static {v4, v2}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    return v3

    :cond_0
    invoke-static {v0, p1}, Lho;->a(Landroid/hardware/biometrics/BiometricManager;I)I

    move-result p1

    return p1

    :cond_1
    invoke-static {p1}, LFB1;->n0(I)Z

    move-result v6

    if-nez v6, :cond_2

    const/4 p1, -0x2

    return p1

    :cond_2
    if-nez p1, :cond_3

    goto/16 :goto_d

    :cond_3
    iget-object v6, v0, Lio;->a:Landroid/content/Context;

    invoke-static {v6}, LXG0;->a(Landroid/content/Context;)Landroid/app/KeyguardManager;

    move-result-object v7

    if-eqz v7, :cond_1c

    invoke-static {p1}, LFB1;->m0(I)Z

    move-result v7

    const/4 v8, 0x0

    if-eqz v7, :cond_6

    invoke-static {v6}, LXG0;->a(Landroid/content/Context;)Landroid/app/KeyguardManager;

    move-result-object p1

    if-nez p1, :cond_4

    move p1, v8

    goto :goto_0

    :cond_4
    invoke-static {p1}, LXG0;->b(Landroid/app/KeyguardManager;)Z

    move-result p1

    :goto_0
    if-eqz p1, :cond_5

    return v8

    :cond_5
    const/16 p1, 0xb

    return p1

    :cond_6
    const/16 v7, 0x1d

    const/4 v9, -0x1

    if-ne v1, v7, :cond_16

    const/16 v1, 0xff

    and-int/2addr p1, v1

    if-ne p1, v1, :cond_7

    move p1, v3

    goto :goto_1

    :cond_7
    move p1, v8

    :goto_1
    if-eqz p1, :cond_9

    iget-object p1, p0, LHS;->b:Ljava/lang/Object;

    check-cast p1, Landroid/hardware/biometrics/BiometricManager;

    if-nez p1, :cond_8

    invoke-static {v4, v2}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    return v3

    :cond_8
    invoke-static {p1}, Lgo;->a(Landroid/hardware/biometrics/BiometricManager;)I

    move-result p1

    return p1

    :cond_9
    invoke-static {}, Lgo;->c()Ljava/lang/reflect/Method;

    move-result-object p1

    if-eqz p1, :cond_b

    invoke-static {}, Lpe0;->o()LTs;

    move-result-object v1

    invoke-static {v1}, Lpe0;->k0(LTs;)Landroid/hardware/biometrics/BiometricPrompt$CryptoObject;

    move-result-object v1

    if-eqz v1, :cond_b

    :try_start_0
    iget-object v7, p0, LHS;->b:Ljava/lang/Object;

    check-cast v7, Landroid/hardware/biometrics/BiometricManager;

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {p1, v7, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of v1, p1, Ljava/lang/Integer;

    if-eqz v1, :cond_a

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    return p1

    :catch_0
    move-exception p1

    goto :goto_2

    :catch_1
    move-exception p1

    goto :goto_2

    :catch_2
    move-exception p1

    goto :goto_2

    :cond_a
    const-string p1, "Invalid return type for canAuthenticate(CryptoObject)."

    invoke-static {v4, p1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :goto_2
    const-string v1, "Failed to invoke canAuthenticate(CryptoObject)."

    invoke-static {v4, v1, p1}, Lio/sentry/android/core/S;->A(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_b
    :goto_3
    iget-object p1, p0, LHS;->b:Ljava/lang/Object;

    check-cast p1, Landroid/hardware/biometrics/BiometricManager;

    if-nez p1, :cond_c

    invoke-static {v4, v2}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    move p1, v3

    goto :goto_4

    :cond_c
    invoke-static {p1}, Lgo;->a(Landroid/hardware/biometrics/BiometricManager;)I

    move-result p1

    :goto_4
    sget-object v1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v2, v5, :cond_e

    :cond_d
    :goto_5
    move v3, v8

    goto :goto_7

    :cond_e
    if-nez v1, :cond_f

    goto :goto_5

    :cond_f
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const/high16 v4, 0x7f030000

    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object v2

    array-length v4, v2

    move v5, v8

    :goto_6
    if-ge v5, v4, :cond_d

    aget-object v6, v2, v5

    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_10

    goto :goto_7

    :cond_10
    add-int/lit8 v5, v5, 0x1

    goto :goto_6

    :goto_7
    if-nez v3, :cond_15

    if-eqz p1, :cond_11

    goto :goto_a

    :cond_11
    iget-object p1, v0, Lio;->a:Landroid/content/Context;

    invoke-static {p1}, LXG0;->a(Landroid/content/Context;)Landroid/app/KeyguardManager;

    move-result-object p1

    if-nez p1, :cond_12

    move p1, v8

    goto :goto_8

    :cond_12
    invoke-static {p1}, LXG0;->b(Landroid/app/KeyguardManager;)Z

    move-result p1

    :goto_8
    if-nez p1, :cond_13

    invoke-virtual {p0}, LHS;->q()I

    move-result v8

    goto :goto_9

    :cond_13
    invoke-virtual {p0}, LHS;->q()I

    move-result p1

    if-nez p1, :cond_14

    goto :goto_9

    :cond_14
    move v8, v9

    :goto_9
    move p1, v8

    :cond_15
    :goto_a
    return p1

    :cond_16
    const/16 p1, 0x1c

    if-ne v1, p1, :cond_1b

    if-eqz v6, :cond_17

    invoke-virtual {v6}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object p1

    if-eqz p1, :cond_17

    invoke-virtual {v6}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object p1

    invoke-static {p1}, Lbk1;->a(Landroid/content/pm/PackageManager;)Z

    move-result p1

    if-eqz p1, :cond_17

    goto :goto_b

    :cond_17
    move v3, v8

    :goto_b
    if-eqz v3, :cond_1c

    iget-object p1, v0, Lio;->a:Landroid/content/Context;

    invoke-static {p1}, LXG0;->a(Landroid/content/Context;)Landroid/app/KeyguardManager;

    move-result-object p1

    if-nez p1, :cond_18

    move p1, v8

    goto :goto_c

    :cond_18
    invoke-static {p1}, LXG0;->b(Landroid/app/KeyguardManager;)Z

    move-result p1

    :goto_c
    if-nez p1, :cond_19

    invoke-virtual {p0}, LHS;->q()I

    move-result p1

    return p1

    :cond_19
    invoke-virtual {p0}, LHS;->q()I

    move-result p1

    if-nez p1, :cond_1a

    return v8

    :cond_1a
    return v9

    :cond_1b
    invoke-virtual {p0}, LHS;->q()I

    move-result p1

    return p1

    :cond_1c
    :goto_d
    const/16 p1, 0xc

    return p1
.end method

.method public q()I
    .locals 2

    iget-object v0, p0, LHS;->c:Ljava/lang/Object;

    check-cast v0, LB9;

    if-nez v0, :cond_0

    const-string v0, "BiometricManager"

    const-string v1, "Failure in canAuthenticate(). FingerprintManager was null."

    invoke-static {v0, v1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    const/4 v0, 0x1

    return v0

    :cond_0
    iget-object v0, v0, LB9;->b:Landroid/content/Context;

    invoke-static {v0}, LB9;->d(Landroid/content/Context;)Landroid/hardware/fingerprint/FingerprintManager;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Landroid/hardware/fingerprint/FingerprintManager;->isHardwareDetected()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-static {v0}, LB9;->d(Landroid/content/Context;)Landroid/hardware/fingerprint/FingerprintManager;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/hardware/fingerprint/FingerprintManager;->hasEnrolledFingerprints()Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    return v0

    :cond_1
    const/16 v0, 0xb

    return v0

    :cond_2
    const/16 v0, 0xc

    return v0
.end method

.method public r()V
    .locals 2

    iget-object v0, p0, LHS;->a:Ljava/lang/Object;

    check-cast v0, Lo31;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lo31;->a(I)V

    return-void
.end method

.method public s()V
    .locals 2

    iget-object v0, p0, LHS;->b:Ljava/lang/Object;

    check-cast v0, LdQ0;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LdQ0;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LdQ0;->a(Z)V

    return-void
.end method

.method public t()LP60;
    .locals 5

    iget-object v0, p0, LHS;->c:Ljava/lang/Object;

    check-cast v0, LRN;

    iget-object v1, v0, LRN;->e:LX81;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    iget-object v3, p0, LHS;->a:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v0, v3}, LRN;->i(Ljava/lang/String;)Ljava/io/File;

    move-result-object v3

    :try_start_0
    iget-object v4, p0, LHS;->b:Ljava/lang/Object;

    check-cast v4, Ljava/io/File;

    invoke-static {v4, v3}, LH02;->T(Ljava/io/File;Ljava/io/File;)V
    :try_end_0
    .catch Lcom/facebook/common/file/FileUtils$RenameException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {v3, v1, v2}, Ljava/io/File;->setLastModified(J)Z

    :cond_0
    new-instance v0, LP60;

    invoke-direct {v0, v3}, LP60;-><init>(Ljava/io/File;)V

    return-object v0

    :catch_0
    move-exception v1

    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    iget-object v0, v0, LRN;->d:LU81;

    sget v2, LRN;->g:I

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    throw v1
.end method

.method public u(Landroidx/compose/ui/node/LayoutNode;)Z
    .locals 4

    iget-object v0, p1, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    iget-object v3, p0, LHS;->a:Ljava/lang/Object;

    check-cast v3, LK71;

    iget-object v3, v3, LK71;->b:Ljava/lang/Object;

    check-cast v3, LFX1;

    invoke-virtual {v3, p1}, Ljava/util/AbstractCollection;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2

    iget-object v3, p0, LHS;->b:Ljava/lang/Object;

    check-cast v3, LK71;

    iget-object v3, v3, LK71;->b:Ljava/lang/Object;

    check-cast v3, LFX1;

    invoke-virtual {v3, p1}, Ljava/util/AbstractCollection;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_1

    :cond_1
    move p1, v1

    goto :goto_2

    :cond_2
    :goto_1
    move p1, v2

    :goto_2
    if-nez v0, :cond_3

    if-eqz p1, :cond_3

    return v2

    :cond_3
    return v1
.end method

.method public v(Ljava/io/InputStream;Landroid/graphics/BitmapFactory$Options;Landroid/graphics/ColorSpace;)LAN;
    .locals 8

    sget-object v0, LAN;->f:LY81;

    iget-object v1, p0, LHS;->c:Ljava/lang/Object;

    check-cast v1, Ltq1;

    iget-object v2, p0, LHS;->a:Ljava/lang/Object;

    check-cast v2, LIo;

    iget v3, p2, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    iget v4, p2, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    iget-object v5, p0, LHS;->b:Ljava/lang/Object;

    check-cast v5, Lcom/facebook/imagepipeline/platform/PreverificationHelper;

    const/4 v6, 0x0

    if-eqz v5, :cond_0

    iget-object v7, p2, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    invoke-virtual {v5, v7}, Lcom/facebook/imagepipeline/platform/PreverificationHelper;->shouldUseHardwareBitmapConfig(Landroid/graphics/Bitmap$Config;)Z

    move-result v5

    if-eqz v5, :cond_0

    const/4 v3, 0x0

    iput-boolean v3, p2, Landroid/graphics/BitmapFactory$Options;->inMutable:Z

    move-object v3, v6

    goto :goto_0

    :cond_0
    iget-object v5, p2, Landroid/graphics/BitmapFactory$Options;->outConfig:Landroid/graphics/Bitmap$Config;

    if-nez v5, :cond_1

    sget-object v5, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    :cond_1
    invoke-static {v3, v4, v5}, LNo;->c(IILandroid/graphics/Bitmap$Config;)I

    move-result v3

    invoke-interface {v2, v3}, Llq1;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/graphics/Bitmap;

    if-eqz v3, :cond_9

    :goto_0
    iput-object v3, p2, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    if-nez p3, :cond_2

    sget-object p3, Landroid/graphics/ColorSpace$Named;->SRGB:Landroid/graphics/ColorSpace$Named;

    invoke-static {p3}, Landroid/graphics/ColorSpace;->get(Landroid/graphics/ColorSpace$Named;)Landroid/graphics/ColorSpace;

    move-result-object p3

    :cond_2
    iput-object p3, p2, Landroid/graphics/BitmapFactory$Options;->inPreferredColorSpace:Landroid/graphics/ColorSpace;

    invoke-interface {v1}, Ltq1;->b()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/nio/ByteBuffer;

    if-nez p3, :cond_3

    sget-object p3, LtM;->a:Lib;

    const/16 p3, 0x4000

    invoke-static {p3}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object p3

    :cond_3
    :try_start_0
    invoke-virtual {p3}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v4

    iput-object v4, p2, Landroid/graphics/BitmapFactory$Options;->inTempStorage:[B

    invoke-static {p1, v6, p2}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-interface {v1, p3}, Ltq1;->a(Ljava/lang/Object;)Z

    if-eqz v3, :cond_5

    if-eq v3, p1, :cond_5

    invoke-interface {v2, v3}, LYH1;->a(Ljava/lang/Object;)V

    if-eqz p1, :cond_4

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    throw p1

    :cond_5
    invoke-static {p1, v2, v0}, LAN;->G(Ljava/lang/Object;LYH1;LXy;)LAN;

    move-result-object p1

    return-object p1

    :catchall_0
    move-exception p1

    goto :goto_3

    :catch_0
    move-exception p1

    goto :goto_1

    :catch_1
    move-exception p2

    goto :goto_2

    :goto_1
    if-eqz v3, :cond_6

    :try_start_1
    invoke-interface {v2, v3}, LYH1;->a(Ljava/lang/Object;)V

    :cond_6
    throw p1

    :goto_2
    if-eqz v3, :cond_7

    invoke-interface {v2, v3}, LYH1;->a(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_7
    :try_start_2
    invoke-virtual {p1}, Ljava/io/InputStream;->reset()V

    invoke-static {p1}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    move-result-object p1

    if-eqz p1, :cond_8

    invoke-static {}, La91;->l()La91;

    move-result-object v2

    invoke-static {p1, v2, v0}, LAN;->G(Ljava/lang/Object;LYH1;LXy;)LAN;

    move-result-object p1
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-interface {v1, p3}, Ltq1;->a(Ljava/lang/Object;)Z

    return-object p1

    :cond_8
    :try_start_3
    throw p2
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :catch_2
    :try_start_4
    throw p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :goto_3
    invoke-interface {v1, p3}, Ltq1;->a(Ljava/lang/Object;)Z

    throw p1

    :cond_9
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "BitmapPool.get returned null"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public w(Landroid/os/Bundle;)V
    .locals 6

    iget-object v0, p0, LHS;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashSet;

    iget-object v1, p0, LHS;->c:Ljava/lang/Object;

    check-cast v1, Landroid/content/Context;

    const v2, 0x7f13003f

    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    if-eqz p1, :cond_2

    :try_start_0
    new-instance v2, Ljava/util/HashSet;

    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    invoke-virtual {p1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_0
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    const/4 v5, 0x0

    invoke-virtual {p1, v4, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    const-class v5, Lnw0;

    invoke-virtual {v5, v4}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-virtual {v0, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_2

    :cond_1
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Class;

    invoke-virtual {p0, v0, v2}, LHS;->x(Ljava/lang/Class;Ljava/util/HashSet;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :goto_2
    new-instance v0, Landroidx/startup/StartupException;

    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0

    :cond_2
    return-void
.end method

.method public x(Ljava/lang/Class;Ljava/util/HashSet;)Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, LHS;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    const-string v1, "Cannot initialize "

    invoke-static {}, Lth0;->F()Z

    move-result v2

    if-eqz v2, :cond_0

    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lth0;->h(Ljava/lang/String;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_4

    :cond_0
    :goto_0
    invoke-virtual {p2, p1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    invoke-virtual {p2, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v1, 0x0

    :try_start_1
    invoke-virtual {p1, v1}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lnw0;

    invoke-interface {v1}, Lnw0;->dependencies()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_2

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Class;

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1

    invoke-virtual {p0, v3, p2}, LHS;->x(Ljava/lang/Class;Ljava/util/HashSet;)Ljava/lang/Object;

    goto :goto_1

    :catchall_1
    move-exception p1

    goto :goto_2

    :cond_2
    iget-object v2, p0, LHS;->c:Ljava/lang/Object;

    check-cast v2, Landroid/content/Context;

    invoke-interface {v1, v2}, Lnw0;->create(Landroid/content/Context;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {p2, p1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_3

    :goto_2
    :try_start_2
    new-instance p2, Landroidx/startup/StartupException;

    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw p2

    :cond_3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_3
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-object v1

    :cond_4
    :try_start_3
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ". Cycle detected."

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_4
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1
.end method

.method public y(Ljava/io/FileOutputStream;)V
    .locals 3

    iget-object v0, p0, LHS;->b:Ljava/lang/Object;

    check-cast v0, Ljava/io/File;

    const-string v1, "AtomicFile"

    if-nez p1, :cond_0

    goto :goto_2

    :cond_0
    :try_start_0
    invoke-virtual {p1}, Ljava/io/FileOutputStream;->getFD()Ljava/io/FileDescriptor;

    move-result-object v2

    invoke-virtual {v2}, Ljava/io/FileDescriptor;->sync()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const-string v2, "Failed to sync file output stream"

    invoke-static {v1, v2}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    :try_start_1
    invoke-virtual {p1}, Ljava/io/FileOutputStream;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception p1

    const-string v2, "Failed to close file output stream"

    invoke-static {v1, v2, p1}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_1
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    move-result p1

    if-nez p1, :cond_1

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v2, "Failed to delete new file "

    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    :goto_2
    return-void
.end method

.method public z(Ljava/io/FileOutputStream;)V
    .locals 2

    const-string v0, "AtomicFile"

    if-nez p1, :cond_0

    return-void

    :cond_0
    :try_start_0
    invoke-virtual {p1}, Ljava/io/FileOutputStream;->getFD()Ljava/io/FileDescriptor;

    move-result-object v1

    invoke-virtual {v1}, Ljava/io/FileDescriptor;->sync()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const-string v1, "Failed to sync file output stream"

    invoke-static {v0, v1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    :try_start_1
    invoke-virtual {p1}, Ljava/io/FileOutputStream;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception p1

    const-string v1, "Failed to close file output stream"

    invoke-static {v0, v1, p1}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_1
    iget-object p1, p0, LHS;->b:Ljava/lang/Object;

    check-cast p1, Ljava/io/File;

    iget-object v0, p0, LHS;->a:Ljava/lang/Object;

    check-cast v0, Ljava/io/File;

    invoke-static {p1, v0}, LHS;->Q(Ljava/io/File;Ljava/io/File;)V

    return-void
.end method

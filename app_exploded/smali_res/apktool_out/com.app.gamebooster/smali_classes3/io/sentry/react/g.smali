.class public final Lio/sentry/react/g;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final q:Lio/sentry/react/b;

.field public static final r:Lio/sentry/react/b;

.field public static final s:Lio/sentry/android/core/T;

.field public static final t:Ljava/nio/charset/Charset;

.field public static u:J


# instance fields
.field public final a:Lcom/facebook/react/bridge/ReactApplicationContext;

.field public final b:Landroid/content/pm/PackageInfo;

.field public c:Landroidx/core/app/FrameMetricsAggregator;

.field public d:Lio/sentry/android/core/internal/util/p;

.field public e:Ljava/lang/String;

.field public f:Z

.field public final g:Ljava/util/concurrent/atomic/AtomicReference;

.field public final h:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public i:Z

.field public j:Ljava/lang/String;

.field public k:Ljava/lang/String;

.field public l:Lio/sentry/m2;

.field public final m:Lio/sentry/android/core/t;

.field public n:Lio/sentry/android/core/G0;

.field public final o:J

.field public final p:Lio/sentry/android/core/A0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lio/sentry/react/b;

    invoke-direct {v0}, Lio/sentry/react/b;-><init>()V

    sput-object v0, Lio/sentry/react/g;->q:Lio/sentry/react/b;

    sput-object v0, Lio/sentry/react/g;->r:Lio/sentry/react/b;

    new-instance v1, Lio/sentry/android/core/T;

    invoke-direct {v1, v0}, Lio/sentry/android/core/T;-><init>(Lio/sentry/ILogger;)V

    sput-object v1, Lio/sentry/react/g;->s:Lio/sentry/android/core/T;

    const-string v0, "UTF-8"

    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    move-result-object v0

    sput-object v0, Lio/sentry/react/g;->t:Ljava/nio/charset/Charset;

    const-wide/16 v0, -0x1

    sput-wide v0, Lio/sentry/react/g;->u:J

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lio/sentry/react/g;->c:Landroidx/core/app/FrameMetricsAggregator;

    iput-object v0, p0, Lio/sentry/react/g;->d:Lio/sentry/android/core/internal/util/p;

    iput-object v0, p0, Lio/sentry/react/g;->e:Ljava/lang/String;

    new-instance v1, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    iput-object v1, p0, Lio/sentry/react/g;->g:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v1, p0, Lio/sentry/react/g;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    iput-boolean v2, p0, Lio/sentry/react/g;->i:Z

    iput-object v0, p0, Lio/sentry/react/g;->j:Ljava/lang/String;

    iput-object v0, p0, Lio/sentry/react/g;->k:Ljava/lang/String;

    iput-object v0, p0, Lio/sentry/react/g;->l:Lio/sentry/m2;

    const-wide/32 v3, 0x500000

    iput-wide v3, p0, Lio/sentry/react/g;->o:J

    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3, v2}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    sget-object v1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v3, "Error getting package info."

    new-array v2, v2, [Ljava/lang/Object;

    sget-object v4, Lio/sentry/react/g;->r:Lio/sentry/react/b;

    invoke-virtual {v4, v1, v3, v2}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_0
    iput-object v0, p0, Lio/sentry/react/g;->b:Landroid/content/pm/PackageInfo;

    iput-object p1, p0, Lio/sentry/react/g;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    new-instance p1, Lio/sentry/android/core/t;

    const/16 v0, 0x10

    invoke-direct {p1, p0, v0}, Lio/sentry/android/core/t;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, Lio/sentry/react/g;->m:Lio/sentry/android/core/t;

    new-instance p1, Lio/sentry/android/core/A0;

    invoke-direct {p1}, Lio/sentry/android/core/A0;-><init>()V

    iput-object p1, p0, Lio/sentry/react/g;->p:Lio/sentry/android/core/A0;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 6

    iget-boolean v0, p0, Lio/sentry/react/g;->i:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lio/sentry/react/g;->j:Ljava/lang/String;

    return-object v0

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lio/sentry/react/g;->i:Z

    new-instance v0, Lio/sentry/internal/debugmeta/c;

    iget-object v1, p0, Lio/sentry/react/g;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    sget-object v2, Lio/sentry/react/g;->r:Lio/sentry/react/b;

    invoke-direct {v0, v1, v2}, Lio/sentry/internal/debugmeta/c;-><init>(Landroid/content/Context;Lio/sentry/ILogger;)V

    invoke-virtual {v0}, Lio/sentry/internal/debugmeta/c;->h()Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_1

    return-object v1

    :cond_1
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const/4 v4, 0x0

    if-eqz v3, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Properties;

    const-string v5, "io.sentry.ProguardUuids"

    invoke-virtual {v3, v5}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lio/sentry/react/g;->j:Ljava/lang/String;

    if-eqz v3, :cond_2

    sget-object v0, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "Proguard uuid found: "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, Lio/sentry/react/g;->j:Ljava/lang/String;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    new-array v3, v4, [Ljava/lang/Object;

    invoke-virtual {v2, v0, v1, v3}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object v0, p0, Lio/sentry/react/g;->j:Ljava/lang/String;

    return-object v0

    :cond_3
    sget-object v0, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v3, "No proguard uuid found in debug meta properties file!"

    new-array v4, v4, [Ljava/lang/Object;

    invoke-virtual {v2, v0, v3, v4}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object v1
.end method

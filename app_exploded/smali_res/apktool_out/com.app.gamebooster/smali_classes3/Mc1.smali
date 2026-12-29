.class public final LMc1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LMc1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LMc1;

    invoke-direct {v0}, LMc1;-><init>()V

    sput-object v0, LMc1;->a:LMc1;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final declared-synchronized a(Landroid/content/Context;)LZu2;
    .locals 2

    monitor-enter p0

    :try_start_0
    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-static {p1}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object p1
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :catch_0
    move-exception v0

    :try_start_2
    const-string v1, "OSWorkManagerHelper.getInstance failed, attempting to initialize: "

    invoke-static {v1, v0}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    new-instance v0, Lbz2;

    const/16 v1, 0xf

    invoke-direct {v0, v1}, Lbz2;-><init>(I)V

    new-instance v1, LsD;

    invoke-direct {v1, v0}, LsD;-><init>(Lbz2;)V

    invoke-static {p1, v1}, LZu2;->f(Landroid/content/Context;LsD;)V
    :try_end_3
    .catch Ljava/lang/IllegalStateException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_0

    :catch_1
    move-exception v0

    :try_start_4
    const-string v1, "OSWorkManagerHelper initializing WorkManager failed: "

    invoke-static {v1, v0}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    invoke-static {p1}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :goto_1
    monitor-exit p0

    return-object p1

    :goto_2
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    throw p1
.end method

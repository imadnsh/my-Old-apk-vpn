.class public abstract Lcom/speedchecker/android/sdk/Room/AppDatabase;
.super LuJ1;
.source "SourceFile"


# static fields
.field public static volatile a:Lcom/speedchecker/android/sdk/Room/AppDatabase;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, LuJ1;-><init>()V

    return-void
.end method

.method public static d(Landroid/content/Context;)Lcom/speedchecker/android/sdk/Room/AppDatabase;
    .locals 5

    sget-object v0, Lcom/speedchecker/android/sdk/Room/AppDatabase;->a:Lcom/speedchecker/android/sdk/Room/AppDatabase;

    if-nez v0, :cond_2

    const-class v0, Lcom/speedchecker/android/sdk/Room/AppDatabase;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lcom/speedchecker/android/sdk/Room/AppDatabase;->a:Lcom/speedchecker/android/sdk/Room/AppDatabase;

    if-nez v1, :cond_1

    const-class v1, Lcom/speedchecker/android/sdk/Room/AppDatabase;

    const-string v2, "SpeedCheckerSDK_DB"

    invoke-static {p0, v1, v2}, LQF0;->w(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)LsJ1;

    move-result-object p0

    const/4 v1, 0x0

    iput-boolean v1, p0, LsJ1;->m:Z

    const/4 v1, 0x1

    iput-boolean v1, p0, LsJ1;->n:Z

    iget-object v2, p0, LsJ1;->c:Ljava/lang/String;

    if-eqz v2, :cond_0

    new-instance v2, Landroid/content/Intent;

    iget-object v3, p0, LsJ1;->a:Landroid/content/Context;

    const-class v4, Landroidx/room/MultiInstanceInvalidationService;

    invoke-direct {v2, v3, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    iput-object v2, p0, LsJ1;->l:Landroid/content/Intent;

    iput-boolean v1, p0, LsJ1;->j:Z

    invoke-virtual {p0}, LsJ1;->b()LuJ1;

    move-result-object p0

    check-cast p0, Lcom/speedchecker/android/sdk/Room/AppDatabase;

    sput-object p0, Lcom/speedchecker/android/sdk/Room/AppDatabase;->a:Lcom/speedchecker/android/sdk/Room/AppDatabase;

    goto :goto_1

    :catchall_0
    move-exception p0

    goto :goto_2

    :cond_1
    :goto_1
    monitor-exit v0

    goto :goto_3

    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0

    :cond_2
    :goto_3
    sget-object p0, Lcom/speedchecker/android/sdk/Room/AppDatabase;->a:Lcom/speedchecker/android/sdk/Room/AppDatabase;

    return-object p0
.end method


# virtual methods
.method public abstract c()LXx2;
.end method

.method public abstract e()Lgz2;
.end method

.class public final Lcom/speedchecker/android/sdk/Room/AppDatabase_Impl;
.super Lcom/speedchecker/android/sdk/Room/AppDatabase;
.source "SourceFile"


# instance fields
.field public volatile b:LXx2;

.field public volatile c:Lgz2;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/speedchecker/android/sdk/Room/AppDatabase;-><init>()V

    return-void
.end method

.method public static synthetic f(Lcom/speedchecker/android/sdk/Room/AppDatabase_Impl;)Ljava/util/List;
    .locals 0

    iget-object p0, p0, LuJ1;->mCallbacks:Ljava/util/List;

    return-object p0
.end method

.method public static synthetic g(Lcom/speedchecker/android/sdk/Room/AppDatabase_Impl;Lce0;)V
    .locals 0

    iput-object p1, p0, LuJ1;->mDatabase:Lv32;

    return-void
.end method

.method public static synthetic h(Lcom/speedchecker/android/sdk/Room/AppDatabase_Impl;)Ljava/util/List;
    .locals 0

    iget-object p0, p0, LuJ1;->mCallbacks:Ljava/util/List;

    return-object p0
.end method

.method public static synthetic i(Lcom/speedchecker/android/sdk/Room/AppDatabase_Impl;)Ljava/util/List;
    .locals 0

    iget-object p0, p0, LuJ1;->mCallbacks:Ljava/util/List;

    return-object p0
.end method

.method public static synthetic j(Lcom/speedchecker/android/sdk/Room/AppDatabase_Impl;)Ljava/util/List;
    .locals 0

    iget-object p0, p0, LuJ1;->mCallbacks:Ljava/util/List;

    return-object p0
.end method

.method public static synthetic k(Lcom/speedchecker/android/sdk/Room/AppDatabase_Impl;)Ljava/util/List;
    .locals 0

    iget-object p0, p0, LuJ1;->mCallbacks:Ljava/util/List;

    return-object p0
.end method

.method public static synthetic l(Lcom/speedchecker/android/sdk/Room/AppDatabase_Impl;)Ljava/util/List;
    .locals 0

    iget-object p0, p0, LuJ1;->mCallbacks:Ljava/util/List;

    return-object p0
.end method

.method public static synthetic m(Lcom/speedchecker/android/sdk/Room/AppDatabase_Impl;)Ljava/util/List;
    .locals 0

    iget-object p0, p0, LuJ1;->mCallbacks:Ljava/util/List;

    return-object p0
.end method

.method public static synthetic n(Lcom/speedchecker/android/sdk/Room/AppDatabase_Impl;)Ljava/util/List;
    .locals 0

    iget-object p0, p0, LuJ1;->mCallbacks:Ljava/util/List;

    return-object p0
.end method

.method public static synthetic o(Lcom/speedchecker/android/sdk/Room/AppDatabase_Impl;)Ljava/util/List;
    .locals 0

    iget-object p0, p0, LuJ1;->mCallbacks:Ljava/util/List;

    return-object p0
.end method


# virtual methods
.method public final c()LXx2;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Room/AppDatabase_Impl;->b:LXx2;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Room/AppDatabase_Impl;->b:LXx2;

    return-object v0

    :cond_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lcom/speedchecker/android/sdk/Room/AppDatabase_Impl;->b:LXx2;

    if-nez v0, :cond_1

    new-instance v0, LXx2;

    invoke-direct {v0, p0}, LXx2;-><init>(Lcom/speedchecker/android/sdk/Room/AppDatabase;)V

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Room/AppDatabase_Impl;->b:LXx2;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/speedchecker/android/sdk/Room/AppDatabase_Impl;->b:LXx2;

    monitor-exit p0

    return-object v0

    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public final createInvalidationTracker()Lnz0;
    .locals 5

    new-instance v0, Ljava/util/HashMap;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2, v1}, Ljava/util/HashMap;-><init>(I)V

    new-instance v1, Lnz0;

    const-string v3, "BackupData"

    const-string v4, "MLSData"

    filled-new-array {v3, v4}, [Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, p0, v0, v2, v3}, Lnz0;-><init>(LuJ1;Ljava/util/HashMap;Ljava/util/HashMap;[Ljava/lang/String;)V

    return-object v1
.end method

.method public final createOpenHelper(LJK;)Lx32;
    .locals 6

    new-instance v3, LCK0;

    new-instance v0, Lkg;

    invoke-direct {v0, p0}, Lkg;-><init>(Lcom/speedchecker/android/sdk/Room/AppDatabase_Impl;)V

    const-string v1, "4c2a18065399a83b24d31fcc5875bf51"

    const-string v2, "6bfba9daafa3c9fe7dad37a3c4ddcdb9"

    invoke-direct {v3, p1, v0, v1, v2}, LCK0;-><init>(LJK;LWi;Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, p1, LJK;->a:Landroid/content/Context;

    const-string v0, "context"

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, p1, LJK;->b:Ljava/lang/String;

    new-instance v0, LZT1;

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v0 .. v5}, LZT1;-><init>(Landroid/content/Context;Ljava/lang/String;LCK0;ZZ)V

    iget-object p1, p1, LJK;->c:Lw32;

    invoke-interface {p1, v0}, Lw32;->f(LZT1;)Lx32;

    move-result-object p1

    return-object p1
.end method

.method public final e()Lgz2;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Room/AppDatabase_Impl;->c:Lgz2;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Room/AppDatabase_Impl;->c:Lgz2;

    return-object v0

    :cond_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lcom/speedchecker/android/sdk/Room/AppDatabase_Impl;->c:Lgz2;

    if-nez v0, :cond_1

    new-instance v0, Lgz2;

    invoke-direct {v0, p0}, Lgz2;-><init>(Lcom/speedchecker/android/sdk/Room/AppDatabase_Impl;)V

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Room/AppDatabase_Impl;->c:Lgz2;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/speedchecker/android/sdk/Room/AppDatabase_Impl;->c:Lgz2;

    monitor-exit p0

    return-object v0

    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public final getAutoMigrations(Ljava/util/Map;)Ljava/util/List;
    .locals 0

    const/4 p1, 0x0

    new-array p1, p1, [Lp01;

    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public final getRequiredAutoMigrationSpecs()Ljava/util/Set;
    .locals 1

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    return-object v0
.end method

.method public final getRequiredTypeConverters()Ljava/util/Map;
    .locals 3

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    const-class v2, LXx2;

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-class v2, Lgz2;

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

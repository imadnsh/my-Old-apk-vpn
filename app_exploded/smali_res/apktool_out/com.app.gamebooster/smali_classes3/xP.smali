.class public final LxP;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LfE1;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ldm;

.field public final c:I


# direct methods
.method public constructor <init>(Landroid/content/Context;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LxP;->a:Landroid/content/Context;

    .line 3
    iput p2, p0, LxP;->c:I

    .line 4
    new-instance p2, Ldm;

    const/4 v0, 0x0

    invoke-direct {p2, v0}, Ldm;-><init>(I)V

    iput-object p2, p0, LxP;->b:Ldm;

    .line 5
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object p1

    iget-object p1, p1, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    invoke-virtual {p2, p1}, Ldm;->C(Ljava/lang/String;)Z

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ldm;)V
    .locals 0

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p1, p0, LxP;->a:Landroid/content/Context;

    .line 8
    iput-object p2, p0, LxP;->b:Ldm;

    .line 9
    monitor-enter p2

    .line 10
    :try_start_0
    iget p1, p2, Ldm;->b:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p2

    .line 11
    iput p1, p0, LxP;->c:I

    return-void

    :catchall_0
    move-exception p1

    .line 12
    :try_start_1
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method


# virtual methods
.method public a()Ldm;
    .locals 12

    new-instance v0, Ldm;

    new-instance v1, LxP;

    iget-object v2, p0, LxP;->a:Landroid/content/Context;

    iget-object v3, p0, LxP;->b:Ldm;

    invoke-direct {v1, v2, v3}, LxP;-><init>(Landroid/content/Context;Ldm;)V

    new-instance v4, LHw0;

    const/16 v5, 0x8

    invoke-direct {v4, v5, v2, v3}, LHw0;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, Lxh1;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    new-instance v6, Liw;

    invoke-direct {v6, v2}, Liw;-><init>(Landroid/content/Context;)V

    new-instance v2, Ly80;

    const/16 v7, 0xa

    invoke-direct {v2, v7}, Ly80;-><init>(I)V

    iget v7, p0, LxP;->c:I

    iput v7, v2, Ly80;->b:I

    new-instance v7, LV81;

    const/16 v8, 0xf

    invoke-direct {v7, v8}, LV81;-><init>(I)V

    new-instance v8, LZi1;

    const/4 v9, 0x3

    invoke-direct {v8, v9}, LZi1;-><init>(I)V

    new-instance v10, Lxh1;

    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    new-array v5, v5, [LfE1;

    const/4 v11, 0x0

    aput-object v1, v5, v11

    const/4 v1, 0x1

    aput-object v4, v5, v1

    const/4 v1, 0x2

    aput-object v3, v5, v1

    aput-object v6, v5, v9

    const/4 v1, 0x4

    aput-object v2, v5, v1

    const/4 v1, 0x5

    aput-object v7, v5, v1

    const/4 v1, 0x6

    aput-object v8, v5, v1

    const/4 v1, 0x7

    aput-object v10, v5, v1

    invoke-direct {v0, v5}, Ldm;-><init>([LfE1;)V

    return-object v0
.end method

.method public o(Ljava/lang/UnsatisfiedLinkError;[LtX1;)Z
    .locals 5

    iget-object p1, p0, LxP;->b:Ldm;

    iget-object v0, p0, LxP;->a:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v1

    iget-object v1, v1, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    new-instance v2, Ljava/io/File;

    invoke-direct {v2, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    invoke-virtual {p1, v1}, Ldm;->C(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2

    :goto_0
    array-length p1, p2

    if-ge v3, p1, :cond_1

    aget-object p1, p2, v3

    instance-of v1, p1, LeE1;

    if-eqz v1, :cond_0

    check-cast p1, LeE1;

    invoke-interface {p1, v0}, LeE1;->a(Landroid/content/Context;)LtX1;

    move-result-object p1

    aput-object p1, p2, v3

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    return v4

    :cond_2
    iget p2, p0, LxP;->c:I

    monitor-enter p1

    :try_start_0
    iget v0, p1, Ldm;->b:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p1

    if-eq p2, v0, :cond_3

    const-string p1, "soloader.recovery.DetectDataAppMove"

    const-string p2, "Context was updated (perhaps by another thread)"

    invoke-static {p1, p2}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    return v4

    :cond_3
    return v3

    :catchall_0
    move-exception p2

    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p2
.end method

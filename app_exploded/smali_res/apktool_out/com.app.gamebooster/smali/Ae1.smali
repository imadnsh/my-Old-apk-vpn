.class public final LAe1;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAe1$a;,
        LAe1$b;
    }
.end annotation


# static fields
.field public static final a:LAe1;

.field public static volatile b:LAe1$b;

.field public static volatile c:Z

.field public static final d:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LAe1;

    invoke-direct {v0}, LAe1;-><init>()V

    sput-object v0, LAe1;->a:LAe1;

    new-instance v0, LAe1$b;

    invoke-direct {v0}, LAe1$b;-><init>()V

    sput-object v0, LAe1;->b:LAe1$b;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LAe1;->d:Ljava/lang/Object;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Lkotlin/jvm/functions/Function1;)LzZ1;
    .locals 3

    const-string v0, "block"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LAe1;->b:LAe1$b;

    iget-object v0, v0, LAe1$b;->h:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LSG;

    new-instance v1, LBe1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LBe1;-><init>(Lkotlin/jvm/functions/Function1;LyF;)V

    const/4 p0, 0x3

    invoke-static {v0, v2, v2, v1, p0}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object p0

    return-object p0
.end method

.method public static b(Lkotlin/jvm/functions/Function1;)LzZ1;
    .locals 3

    const-string v0, "block"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LAe1;->b:LAe1$b;

    iget-object v0, v0, LAe1$b;->g:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LSG;

    new-instance v1, LCe1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LCe1;-><init>(Lkotlin/jvm/functions/Function1;LyF;)V

    const/4 p0, 0x3

    invoke-static {v0, v2, v2, v1, p0}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object p0

    return-object p0
.end method

.method public static c(Lkotlin/jvm/functions/Function1;)V
    .locals 3

    sget-object v0, LAe1;->b:LAe1$b;

    iget-object v0, v0, LAe1$b;->i:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LSG;

    new-instance v1, LDe1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LDe1;-><init>(Lkotlin/jvm/functions/Function1;LyF;)V

    const/4 p0, 0x3

    invoke-static {v0, v2, v2, v1, p0}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method

.method public static d()V
    .locals 4

    sget-boolean v0, LAe1;->c:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    sget-object v0, LAe1;->d:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sget-boolean v1, LAe1;->c:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    if-eqz v1, :cond_1

    monitor-exit v0

    return-void

    :cond_1
    const/4 v1, 0x1

    :try_start_1
    sput-boolean v1, LAe1;->c:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    monitor-exit v0

    :try_start_2
    new-instance v0, Ljava/lang/Thread;

    new-instance v2, LG6;

    const/4 v3, 0x6

    invoke-direct {v2, v3}, LG6;-><init>(I)V

    const-string v3, "OneSignal-prewarm"

    invoke-direct {v0, v2, v3}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/lang/Thread;->setDaemon(Z)V

    const/4 v1, 0x3

    invoke-virtual {v0, v1}, Ljava/lang/Thread;->setPriority(I)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    sget-object v1, LAe1;->d:Ljava/lang/Object;

    monitor-enter v1

    const/4 v2, 0x0

    :try_start_3
    sput-boolean v2, LAe1;->c:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    monitor-exit v1

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "OneSignalDispatchers.prewarm failed to start daemon: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v1, v0}, LGD0;->u(Ljava/lang/Throwable;Ljava/lang/StringBuilder;Ljava/lang/Throwable;)V

    return-void

    :catchall_1
    move-exception v0

    monitor-exit v1

    throw v0

    :catchall_2
    move-exception v1

    monitor-exit v0

    throw v1
.end method

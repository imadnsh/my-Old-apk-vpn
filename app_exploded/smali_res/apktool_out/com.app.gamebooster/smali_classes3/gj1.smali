.class public final Lgj1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;LyF;)V
    .locals 0

    iput-object p1, p0, Lgj1;->f:Landroid/content/Context;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 2

    new-instance v0, Lgj1;

    iget-object v1, p0, Lgj1;->f:Landroid/content/Context;

    invoke-direct {v0, v1, p1}, Lgj1;-><init>(Landroid/content/Context;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Lgj1;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Lgj1;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Lgj1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    const-string p1, "context"

    iget-object v0, p0, Lgj1;->f:Landroid/content/Context;

    invoke-static {v0, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "activity"

    invoke-virtual {v0, p1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    const-string v0, "null cannot be cast to non-null type android.app.ActivityManager"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Landroid/app/ActivityManager;

    new-instance v0, Landroid/app/ActivityManager$MemoryInfo;

    invoke-direct {v0}, Landroid/app/ActivityManager$MemoryInfo;-><init>()V

    invoke-virtual {p1, v0}, Landroid/app/ActivityManager;->getMemoryInfo(Landroid/app/ActivityManager$MemoryInfo;)V

    iget-wide v1, v0, Landroid/app/ActivityManager$MemoryInfo;->totalMem:J

    const-wide/32 v3, 0x100000

    div-long/2addr v1, v3

    const-wide/16 v5, 0x1

    cmp-long p1, v1, v5

    if-gez p1, :cond_0

    move-wide v1, v5

    :cond_0
    iget-wide v5, v0, Landroid/app/ActivityManager$MemoryInfo;->availMem:J

    div-long/2addr v5, v3

    sub-long v3, v1, v5

    const-wide/16 v5, 0x0

    cmp-long p1, v3, v5

    if-gez p1, :cond_1

    move-wide v3, v5

    :cond_1
    const/16 p1, 0x64

    int-to-long v5, p1

    mul-long/2addr v3, v5

    div-long/2addr v3, v1

    long-to-int v0, v3

    const/4 v1, 0x0

    invoke-static {v0, v1, p1}, Lfk0;->r(III)I

    move-result p1

    invoke-static {}, Landroid/os/Debug;->getPss()J

    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Runtime;->totalMemory()J

    invoke-virtual {v0}, Ljava/lang/Runtime;->freeMemory()J

    invoke-virtual {v0}, Ljava/lang/Runtime;->maxMemory()J

    const/16 v0, 0x4b

    if-lt p1, v0, :cond_2

    const v0, 0x7f060469

    goto :goto_0

    :cond_2
    const/16 v0, 0x32

    if-lt p1, v0, :cond_3

    const v0, 0x7f0604ab

    goto :goto_0

    :cond_3
    const v0, 0x7f0600ea

    :goto_0
    new-instance v1, Lvj1;

    const-string v2, "%"

    invoke-static {p1, v2}, Lvk;->i(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    const/16 v9, 0x23

    const/4 v2, 0x0

    const/4 v3, 0x0

    const-string v4, "RAM "

    const-string v5, "RAM"

    const/4 v7, 0x0

    invoke-direct/range {v1 .. v9}, Lvj1;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;I)V

    return-object v1
.end method

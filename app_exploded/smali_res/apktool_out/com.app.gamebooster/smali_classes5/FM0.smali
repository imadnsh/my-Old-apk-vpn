.class public final LFM0;
.super LzZ1;
.source "SourceFile"


# instance fields
.field public final d:LyF;


# direct methods
.method public constructor <init>(LHG;Lkotlin/jvm/functions/Function2;)V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lq0;-><init>(LHG;Z)V

    invoke-static {p0, p0, p2}, Lbv2;->q(LyF;LyF;Lkotlin/jvm/functions/Function2;)LyF;

    move-result-object p1

    iput-object p1, p0, LFM0;->d:LyF;

    return-void
.end method


# virtual methods
.method public final Z()V
    .locals 2

    iget-object v0, p0, LFM0;->d:LyF;

    :try_start_0
    invoke-static {v0}, Lbv2;->y(LyF;)LyF;

    move-result-object v0

    sget-object v1, LTi2;->a:LTi2;

    invoke-static {v0, v1}, Lpe0;->R(LyF;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    instance-of v1, v0, Lkotlinx/coroutines/DispatchException;

    if-eqz v1, :cond_0

    check-cast v0, Lkotlinx/coroutines/DispatchException;

    iget-object v0, v0, Lkotlinx/coroutines/DispatchException;->a:Ljava/lang/Throwable;

    :cond_0
    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v1

    invoke-virtual {p0, v1}, Lq0;->resumeWith(Ljava/lang/Object;)V

    throw v0
.end method

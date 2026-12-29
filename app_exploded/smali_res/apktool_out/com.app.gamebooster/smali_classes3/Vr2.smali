.class public final LVr2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LTl0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LVr2$a;,
        LVr2$b;,
        LVr2$c;
    }
.end annotation


# static fields
.field public static final r:I


# instance fields
.field public final a:LYs0;

.field public b:Landroid/app/Activity;

.field public final c:Lct0;

.field public final d:LEm0;

.field public final e:LWl0;

.field public final f:LIm0;

.field public final g:Lj41;

.field public volatile h:LLc1;

.field public volatile i:Lst0;

.field public j:Ljava/lang/String;

.field public volatile k:Ljava/lang/Integer;

.field public final l:Ljava/lang/Object;

.field public volatile m:Z

.field public n:Z

.field public o:Z

.field public volatile p:Z

.field public q:LTs0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LVr2$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LVr2$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sget-object v0, Lip2;->a:Lip2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v0, 0x18

    invoke-static {v0}, Lip2;->a(I)I

    move-result v0

    sput v0, LVr2;->r:I

    return-void
.end method

.method public constructor <init>(LYs0;Landroid/app/Activity;Lct0;LEm0;LWl0;LIm0;)V
    .locals 1

    const-string v0, "message"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "activity"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "messageContent"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_lifecycle"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_applicationService"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_promptFactory"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LVr2;->a:LYs0;

    iput-object p2, p0, LVr2;->b:Landroid/app/Activity;

    iput-object p3, p0, LVr2;->c:Lct0;

    iput-object p4, p0, LVr2;->d:LEm0;

    iput-object p5, p0, LVr2;->e:LWl0;

    iput-object p6, p0, LVr2;->f:LIm0;

    new-instance p1, Lj41;

    invoke-direct {p1}, Lj41;-><init>()V

    iput-object p1, p0, LVr2;->g:Lj41;

    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LVr2;->l:Ljava/lang/Object;

    return-void
.end method

.method public static final b(LVr2;LAF;)Ljava/lang/Object;
    .locals 8

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, LTi2;->a:LTi2;

    instance-of v1, p1, LYr2;

    if-eqz v1, :cond_0

    move-object v1, p1

    check-cast v1, LYr2;

    iget v2, v1, LYr2;->j:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, LYr2;->j:I

    goto :goto_0

    :cond_0
    new-instance v1, LYr2;

    invoke-direct {v1, p0, p1}, LYr2;-><init>(LVr2;LyF;)V

    :goto_0
    iget-object p1, v1, LYr2;->h:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v1, LYr2;->j:I

    const/4 v4, 0x3

    const/4 v5, 0x1

    const/4 v6, 0x2

    const/4 v7, 0x0

    if-eqz v3, :cond_4

    if-eq v3, v5, :cond_3

    if-eq v3, v6, :cond_2

    if-ne v3, v4, :cond_1

    iget-object p0, v1, LYr2;->g:LLc1;

    iget-object v1, v1, LYr2;->f:LVr2;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget-object p0, v1, LYr2;->f:LVr2;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v0

    :cond_4
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LVr2;->i:Lst0;

    iget-boolean v3, p0, LVr2;->m:Z

    if-nez v3, :cond_c

    if-eqz p1, :cond_c

    iget-object v3, p0, LVr2;->h:LLc1;

    if-nez v3, :cond_5

    goto/16 :goto_5

    :cond_5
    iget-object p1, p1, Lst0;->l:LVr2$c;

    sget-object v3, LVr2$c;->FULL_SCREEN:LVr2$c;

    if-ne p1, v3, :cond_6

    iget-object p1, p0, LVr2;->c:Lct0;

    iget-boolean p1, p1, Lct0;->d:Z

    if-nez p1, :cond_6

    iput v5, v1, LYr2;->j:I

    invoke-virtual {p0, v7, v1}, LVr2;->j(Ljava/lang/Integer;LAF;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, v2, :cond_c

    goto :goto_3

    :cond_6
    const-string p1, "In app message new activity, calculate height and show "

    invoke-static {p1, v7}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object p1, p0, LVr2;->e:LWl0;

    iput-object p0, v1, LYr2;->f:LVr2;

    iput v6, v1, LYr2;->j:I

    check-cast p1, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {p1, v1}, Lcom/onesignal/core/internal/application/impl/a;->j(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v2, :cond_7

    goto :goto_3

    :cond_7
    :goto_1
    iget-object p1, p0, LVr2;->h:LLc1;

    iget-boolean v3, p0, LVr2;->m:Z

    if-nez v3, :cond_c

    if-nez p1, :cond_8

    goto :goto_5

    :cond_8
    iget-object v3, p0, LVr2;->b:Landroid/app/Activity;

    invoke-virtual {p0, v3, p1}, LVr2;->h(Landroid/app/Activity;LLc1;)V

    iget-object v3, p0, LVr2;->c:Lct0;

    iget-boolean v3, v3, Lct0;->d:Z

    if-eqz v3, :cond_b

    iput-object p0, v1, LYr2;->f:LVr2;

    iput-object p1, v1, LYr2;->g:LLc1;

    iput v4, v1, LYr2;->j:I

    sget-object v3, LJU;->a:LAP;

    sget-object v3, LlV0;->a:Lqj0;

    new-instance v4, Lhs2;

    invoke-direct {v4, p0, v7}, Lhs2;-><init>(LVr2;LyF;)V

    invoke-static {v3, v4, v1}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v2, :cond_9

    goto :goto_2

    :cond_9
    move-object v1, v0

    :goto_2
    if-ne v1, v2, :cond_a

    :goto_3
    return-object v2

    :cond_a
    move-object v1, p0

    move-object p0, p1

    :goto_4
    move-object p1, p0

    move-object p0, v1

    :cond_b
    new-instance v1, LCc0;

    invoke-direct {v1, p0, v5}, LCc0;-><init>(Ljava/lang/Object;I)V

    const-string p0, "getPageMetaData()"

    invoke-virtual {p1, p0, v1}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    :cond_c
    :goto_5
    return-object v0
.end method

.method public static c(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    if-eqz p0, :cond_2

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/16 v0, 0xa

    const/16 v1, 0x20

    invoke-static {p0, v0, v1}, LE12;->r0(Ljava/lang/String;CC)Ljava/lang/String;

    move-result-object p0

    const/16 v0, 0xd

    invoke-static {p0, v0, v1}, LE12;->r0(Ljava/lang/String;CC)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v1, 0xc8

    if-gt v0, v1, :cond_1

    return-object p0

    :cond_1
    invoke-static {v1, p0}, Lx12;->k1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const-string/jumbo v0, "\u2026"

    invoke-virtual {p0, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_2
    :goto_0
    const-string p0, "<empty>"

    return-object p0
.end method

.method public static g(Lct0;Landroid/app/Activity;)V
    .locals 6

    const-string v0, "content"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lct0;->a:Ljava/lang/String;

    sget-object v1, Lip2;->a:Lip2;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lip2;->b(Landroid/app/Activity;)[I

    move-result-object p1

    const/4 v1, 0x0

    aget v1, p1, v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/4 v2, 0x1

    aget v3, p1, v2

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    const/4 v4, 0x2

    aget v4, p1, v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/4 v5, 0x3

    aget p1, p1, v5

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    filled-new-array {v1, v3, v4, p1}, [Ljava/lang/Object;

    move-result-object p1

    const/4 v1, 0x4

    invoke-static {p1, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    const-string/jumbo v1, "{\n   top: %d,\n   bottom: %d,\n   right: %d,\n   left: %d,\n}"

    invoke-static {v1, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    const-string v1, "\n\n<script>\n    setSafeAreaInsets(%s);\n</script>"

    invoke-static {v1, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lct0;->a:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a(Landroid/app/Activity;)V
    .locals 2

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LVr2;->j:Ljava/lang/String;

    iput-object p1, p0, LVr2;->b:Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/app/Activity;->getLocalClassName()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LVr2;->j:Ljava/lang/String;

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v1, "In app message activity available currentActivityName: "

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LVr2;->j:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " lastActivityName: "

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v1, 0x0

    invoke-static {p1, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance p1, Les2;

    invoke-direct {p1, v0, p0, v1}, Les2;-><init>(Ljava/lang/String;LVr2;LyF;)V

    invoke-static {p1}, LLV1;->g0(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final d(LAF;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p1, Lbs2;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lbs2;

    iget v1, v0, Lbs2;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lbs2;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Lbs2;

    invoke-direct {v0, p0, p1}, Lbs2;-><init>(LVr2;LyF;)V

    :goto_0
    iget-object p1, v0, Lbs2;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lbs2;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v0, v0, Lbs2;->f:LVr2;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LVr2;->l:Ljava/lang/Object;

    monitor-enter p1

    :try_start_0
    iget-boolean v2, p0, LVr2;->m:Z

    if-eqz v2, :cond_3

    sget-object v0, LTi2;->a:LTi2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p1

    return-object v0

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_3
    :try_start_1
    iput-boolean v3, p0, LVr2;->m:Z

    iput-boolean v3, p0, LVr2;->p:Z

    iget-object v2, p0, LVr2;->i:Lst0;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p1

    iget-object p1, p0, LVr2;->d:LEm0;

    iget-object v4, p0, LVr2;->a:LYs0;

    check-cast p1, LRl0;

    new-instance v5, LPl0;

    invoke-direct {v5, v4}, LPl0;-><init>(LYs0;)V

    invoke-virtual {p1, v5}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    if-eqz v2, :cond_4

    iput-object p0, v0, Lbs2;->f:LVr2;

    iput v3, v0, Lbs2;->i:I

    invoke-virtual {v2, v0}, Lst0;->e(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    return-object v1

    :cond_4
    move-object v0, p0

    :goto_1
    invoke-virtual {v0}, LVr2;->e()V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :goto_2
    monitor-exit p1

    throw v0
.end method

.method public final e()V
    .locals 6

    new-instance v0, LYE1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iget-object v1, p0, LVr2;->l:Ljava/lang/Object;

    monitor-enter v1

    const/4 v2, 0x1

    :try_start_0
    iput-boolean v2, p0, LVr2;->m:Z

    iput-boolean v2, p0, LVr2;->p:Z

    iget-boolean v3, p0, LVr2;->n:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v3, :cond_0

    monitor-exit v1

    return-void

    :cond_0
    :try_start_1
    iput-boolean v2, p0, LVr2;->n:Z

    iget-boolean v3, p0, LVr2;->o:Z

    iput-boolean v2, p0, LVr2;->o:Z

    iget-object v2, p0, LVr2;->e:LWl0;

    check-cast v2, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {v2, p0}, Lcom/onesignal/core/internal/application/impl/a;->f(LTl0;)V

    iget-object v2, p0, LVr2;->i:Lst0;

    iput-object v2, v0, LYE1;->a:Ljava/lang/Object;

    const/4 v2, 0x0

    iput-object v2, p0, LVr2;->i:Lst0;

    iget-object v4, p0, LVr2;->h:LLc1;

    iput-object v2, p0, LVr2;->h:LLc1;

    iget-object v5, p0, LVr2;->q:LTs0;

    iput-object v2, p0, LVr2;->q:LTs0;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v1

    iget-object v1, v0, LYE1;->a:Ljava/lang/Object;

    if-eqz v1, :cond_2

    new-instance v1, Lds2;

    invoke-direct {v1, v0}, Lds2;-><init>(LYE1;)V

    sget-object v0, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-virtual {v2}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v2

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {v1}, Lds2;->invoke()Ljava/lang/Object;

    goto :goto_0

    :cond_1
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v0, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v2, LZn2;

    invoke-direct {v2, v1}, LZn2;-><init>(Lte0;)V

    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_2
    :goto_0
    if-eqz v4, :cond_4

    new-instance v0, Las2;

    invoke-direct {v0, v4}, Las2;-><init>(LLc1;)V

    sget-object v1, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-virtual {v2}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v2

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-virtual {v0}, Las2;->invoke()Ljava/lang/Object;

    goto :goto_1

    :cond_3
    new-instance v1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v2, LZn2;

    invoke-direct {v2, v0}, LZn2;-><init>(Lte0;)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_4
    :goto_1
    if-nez v3, :cond_5

    iget-object v0, p0, LVr2;->d:LEm0;

    iget-object v1, p0, LVr2;->a:LYs0;

    check-cast v0, LRl0;

    new-instance v2, LNl0;

    invoke-direct {v2, v1}, LNl0;-><init>(LYs0;)V

    invoke-virtual {v0, v2}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    :cond_5
    if-eqz v5, :cond_6

    invoke-virtual {v5}, LTs0;->invoke()Ljava/lang/Object;

    :cond_6
    return-void

    :catchall_0
    move-exception v0

    monitor-exit v1

    throw v0
.end method

.method public final f(Landroid/app/Activity;Lorg/json/JSONObject;)I
    .locals 4

    const-string v0, "rect"

    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    const/4 v1, -0x1

    if-eqz v0, :cond_0

    const-string v2, "height"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v0

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    const/4 v2, 0x0

    if-gez v0, :cond_1

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "pageRectToViewHeight could not get page height (missing/invalid \'rect.height\'); snippet="

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, LVr2;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v2}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    return v1

    :cond_1
    sget-object p2, Lip2;->a:Lip2;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lip2;->a(I)I

    move-result v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "getPageHeightData:pxHeight: "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v1, p0, LVr2;->c:Lct0;

    iget-boolean v1, v1, Lct0;->d:Z

    if-eqz v1, :cond_2

    const/4 v1, 0x0

    goto :goto_1

    :cond_2
    sget v1, LVr2;->r:I

    mul-int/lit8 v1, v1, 0x2

    :goto_1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lip2;->c(Landroid/app/Activity;)I

    move-result p1

    sub-int/2addr p1, v1

    if-le v0, p1, :cond_3

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "getPageHeightData:pxHeight is over screen max: "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2, v2}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    return p1

    :cond_3
    return v0
.end method

.method public final h(Landroid/app/Activity;LLc1;)V
    .locals 5

    iget-object v0, p0, LVr2;->c:Lct0;

    iget-boolean v1, v0, Lct0;->d:Z

    sget v2, LVr2;->r:I

    const-string v3, "activity"

    if-eqz v1, :cond_0

    sget-object v1, Lip2;->a:Lip2;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v1

    const-string v3, "getDecorView(...)"

    invoke-static {v1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    move-result v1

    goto :goto_0

    :cond_0
    mul-int/lit8 v1, v2, 0x2

    sget-object v4, Lip2;->a:Lip2;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, Landroid/graphics/Rect;

    invoke-direct {v3}, Landroid/graphics/Rect;-><init>()V

    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v4

    invoke-virtual {v4}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v4

    invoke-virtual {v4, v3}, Landroid/view/View;->getWindowVisibleDisplayFrame(Landroid/graphics/Rect;)V

    invoke-virtual {v3}, Landroid/graphics/Rect;->width()I

    move-result v3

    sub-int v1, v3, v1

    :goto_0
    iget-boolean v0, v0, Lct0;->d:Z

    const/4 v3, 0x0

    if-eqz v0, :cond_1

    move v2, v3

    goto :goto_1

    :cond_1
    mul-int/lit8 v2, v2, 0x2

    :goto_1
    sget-object v0, Lip2;->a:Lip2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lip2;->c(Landroid/app/Activity;)I

    move-result p1

    sub-int/2addr p1, v2

    invoke-virtual {p2, v3, v3, v1, p1}, Landroid/view/View;->layout(IIII)V

    return-void
.end method

.method public final i(Landroid/app/Activity;Ljava/lang/String;ZLAF;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p4, Lfs2;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, Lfs2;

    iget v1, v0, Lfs2;->l:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lfs2;->l:I

    goto :goto_0

    :cond_0
    new-instance v0, Lfs2;

    invoke-direct {v0, p0, p4}, Lfs2;-><init>(LVr2;LyF;)V

    :goto_0
    iget-object p4, v0, Lfs2;->j:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lfs2;->l:I

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    iget-object p1, v0, Lfs2;->i:LLc1;

    iget-object p2, v0, Lfs2;->h:Ljava/lang/String;

    iget-object p3, v0, Lfs2;->g:Landroid/app/Activity;

    iget-object v0, v0, Lfs2;->f:LVr2;

    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    iget-boolean p4, p0, LVr2;->m:Z

    if-eqz p4, :cond_3

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_3
    sget-object p4, LfS0;->DEBUG:LfS0;

    sget-object v2, LPS0;->a:LPS0;

    const-string v2, "level"

    invoke-static {p4, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v2, LPS0;->h:LfS0;

    invoke-virtual {p4, v2}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v2

    if-lt v2, v4, :cond_4

    sget-object v2, LPS0;->g:LfS0;

    invoke-virtual {p4, v2}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result p4

    if-ge p4, v4, :cond_5

    :cond_4
    invoke-static {v4}, Landroid/webkit/WebView;->setWebContentsDebuggingEnabled(Z)V

    :cond_5
    new-instance p4, LLc1;

    invoke-direct {p4, p1}, LLc1;-><init>(Landroid/content/Context;)V

    const/4 v2, 0x2

    invoke-virtual {p4, v2}, Landroid/view/View;->setOverScrollMode(I)V

    invoke-virtual {p4, v3}, Landroid/view/View;->setVerticalScrollBarEnabled(Z)V

    invoke-virtual {p4, v3}, Landroid/view/View;->setHorizontalScrollBarEnabled(Z)V

    invoke-virtual {p4}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v2

    invoke-virtual {v2, v4}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    invoke-virtual {v2, v3}, Landroid/webkit/WebSettings;->setAllowFileAccess(Z)V

    invoke-virtual {v2, v3}, Landroid/webkit/WebSettings;->setAllowFileAccessFromFileURLs(Z)V

    invoke-virtual {v2, v3}, Landroid/webkit/WebSettings;->setAllowUniversalAccessFromFileURLs(Z)V

    invoke-virtual {v2, v4}, Landroid/webkit/WebSettings;->setMixedContentMode(I)V

    new-instance v2, LVr2$b;

    invoke-direct {v2, p0}, LVr2$b;-><init>(LVr2;)V

    const-string v5, "OSAndroid"

    invoke-virtual {p4, v2, v5}, Landroid/webkit/WebView;->addJavascriptInterface(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p3, :cond_6

    const/16 p3, 0xc02

    invoke-virtual {p4, p3}, Landroid/view/View;->setSystemUiVisibility(I)V

    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1e

    if-lt p3, v2, :cond_6

    invoke-virtual {p4, v3}, Landroid/view/View;->setFitsSystemWindows(Z)V

    :cond_6
    iget-object p3, p0, LVr2;->l:Ljava/lang/Object;

    monitor-enter p3

    :try_start_0
    iget-boolean v2, p0, LVr2;->m:Z

    if-eqz v2, :cond_8

    new-instance v2, Las2;

    invoke-direct {v2, p4}, Las2;-><init>(LLc1;)V

    sget-object v5, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v5

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v6

    invoke-virtual {v6}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v6

    invoke-static {v5, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_7

    invoke-virtual {v2}, Las2;->invoke()Ljava/lang/Object;

    goto :goto_1

    :cond_7
    new-instance v5, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v6

    invoke-direct {v5, v6}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v6, LZn2;

    invoke-direct {v6, v2}, LZn2;-><init>(Lte0;)V

    invoke-virtual {v5, v6}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :goto_1
    move v2, v3

    goto :goto_2

    :cond_8
    iput-object p4, p0, LVr2;->h:LLc1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    move v2, v4

    :goto_2
    monitor-exit p3

    if-nez v2, :cond_9

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_9
    iget-object p3, p0, LVr2;->d:LEm0;

    iget-object v2, p0, LVr2;->a:LYs0;

    check-cast p3, LRl0;

    new-instance v5, LQl0;

    invoke-direct {v5, v2}, LQl0;-><init>(LYs0;)V

    invoke-virtual {p3, v5}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    iget-object p3, p0, LVr2;->e:LWl0;

    iput-object p0, v0, Lfs2;->f:LVr2;

    iput-object p1, v0, Lfs2;->g:Landroid/app/Activity;

    iput-object p2, v0, Lfs2;->h:Ljava/lang/String;

    iput-object p4, v0, Lfs2;->i:LLc1;

    iput v4, v0, Lfs2;->l:I

    check-cast p3, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {p3, v0}, Lcom/onesignal/core/internal/application/impl/a;->j(LAF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_a

    return-object v1

    :cond_a
    move-object v0, p0

    move-object p3, p1

    move-object p1, p4

    :goto_3
    iget-object p4, v0, LVr2;->l:Ljava/lang/Object;

    monitor-enter p4

    :try_start_1
    iget-object v1, v0, LVr2;->h:LLc1;

    if-ne v1, p1, :cond_b

    move v3, v4

    :cond_b
    iget-boolean v1, v0, LVr2;->m:Z

    if-nez v1, :cond_c

    if-eqz v3, :cond_c

    invoke-virtual {v0, p3, p1}, LVr2;->h(Landroid/app/Activity;LLc1;)V

    const-string p3, "text/html; charset=utf-8"

    const-string v0, "base64"

    invoke-virtual {p1, p2, p3, v0}, Landroid/webkit/WebView;->loadData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_4

    :catchall_0
    move-exception p1

    goto :goto_5

    :cond_c
    if-eqz v3, :cond_d

    const/4 p2, 0x0

    iput-object p2, v0, LVr2;->h:LLc1;

    :cond_d
    new-instance p2, Las2;

    invoke-direct {p2, p1}, Las2;-><init>(LLc1;)V

    sget-object p1, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p1

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p3

    invoke-virtual {p3}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object p3

    invoke-static {p1, p3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_e

    invoke-virtual {p2}, Las2;->invoke()Ljava/lang/Object;

    goto :goto_4

    :cond_e
    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p3

    invoke-direct {p1, p3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance p3, LZn2;

    invoke-direct {p3, p2}, LZn2;-><init>(Lte0;)V

    invoke-virtual {p1, p3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_4
    monitor-exit p4

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :goto_5
    monitor-exit p4

    throw p1

    :catchall_1
    move-exception p1

    monitor-exit p3

    throw p1
.end method

.method public final j(Ljava/lang/Integer;LAF;)Ljava/lang/Object;
    .locals 13

    const-string v0, "In app message, showing first one with height: "

    instance-of v1, p2, Lgs2;

    if-eqz v1, :cond_0

    move-object v1, p2

    check-cast v1, Lgs2;

    iget v2, v1, Lgs2;->k:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, Lgs2;->k:I

    goto :goto_0

    :cond_0
    new-instance v1, Lgs2;

    invoke-direct {v1, p0, p2}, Lgs2;-><init>(LVr2;LyF;)V

    :goto_0
    iget-object p2, v1, Lgs2;->i:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v1, Lgs2;->k:I

    const/4 v4, 0x0

    const/4 v5, 0x4

    const/4 v6, 0x3

    const/4 v7, 0x1

    const/4 v8, 0x2

    const/4 v9, 0x0

    if-eqz v3, :cond_5

    if-eq v3, v7, :cond_4

    if-eq v3, v8, :cond_3

    if-eq v3, v6, :cond_2

    if-ne v3, v5, :cond_1

    iget-object p1, v1, Lgs2;->f:Ljava/lang/Object;

    check-cast p1, Lkotlinx/coroutines/sync/Mutex;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_b

    :catchall_0
    move-exception p2

    goto/16 :goto_d

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v1, Lgs2;->g:Ljava/lang/Object;

    check-cast p1, Lst0;

    iget-object v0, v1, Lgs2;->f:Ljava/lang/Object;

    check-cast v0, Lkotlinx/coroutines/sync/Mutex;

    :try_start_1
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto/16 :goto_9

    :catchall_1
    move-exception p2

    :goto_1
    move-object p1, v0

    goto/16 :goto_d

    :cond_3
    iget-object p1, v1, Lgs2;->h:Ljava/lang/Object;

    check-cast p1, Lst0;

    iget-object v0, v1, Lgs2;->g:Ljava/lang/Object;

    check-cast v0, Lkotlinx/coroutines/sync/Mutex;

    iget-object v3, v1, Lgs2;->f:Ljava/lang/Object;

    check-cast v3, LVr2;

    :try_start_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto/16 :goto_6

    :cond_4
    iget-object p1, v1, Lgs2;->h:Ljava/lang/Object;

    check-cast p1, Lkotlinx/coroutines/sync/Mutex;

    iget-object v3, v1, Lgs2;->g:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Integer;

    iget-object v7, v1, Lgs2;->f:Ljava/lang/Object;

    check-cast v7, LVr2;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_5
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, LVr2;->g:Lj41;

    iput-object p0, v1, Lgs2;->f:Ljava/lang/Object;

    iput-object p1, v1, Lgs2;->g:Ljava/lang/Object;

    iput-object p2, v1, Lgs2;->h:Ljava/lang/Object;

    iput v7, v1, Lgs2;->k:I

    invoke-virtual {p2, v1}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v2, :cond_6

    goto/16 :goto_a

    :cond_6
    move-object v7, p0

    move-object v3, p1

    move-object p1, p2

    :goto_2
    :try_start_3
    iget-object p2, v7, LVr2;->l:Ljava/lang/Object;

    monitor-enter p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    iget-object v10, v7, LVr2;->i:Lst0;

    iget-object v11, v7, LVr2;->h:LLc1;

    iget-boolean v12, v7, LVr2;->m:Z

    if-nez v12, :cond_8

    if-eqz v10, :cond_8

    if-nez v11, :cond_7

    goto :goto_3

    :cond_7
    iput-object v11, v10, Lst0;->a:Landroid/webkit/WebView;

    invoke-virtual {v11, v4}, Landroid/webkit/WebView;->setBackgroundColor(I)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    goto :goto_4

    :cond_8
    :goto_3
    move-object v10, v9

    :goto_4
    :try_start_5
    monitor-exit p2

    if-nez v10, :cond_9

    const-string p2, "No messageView found to update a with a new height."

    invoke-static {p2, v9}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object p2, LTi2;->a:LTi2;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    check-cast p1, Lj41;

    invoke-virtual {p1, v9}, Lj41;->g(Ljava/lang/Object;)V

    return-object p2

    :cond_9
    :try_start_6
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2, v9}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    if-eqz v3, :cond_c

    iput-object v3, v7, LVr2;->k:Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result p2

    iput-object v7, v1, Lgs2;->f:Ljava/lang/Object;

    iput-object p1, v1, Lgs2;->g:Ljava/lang/Object;

    iput-object v10, v1, Lgs2;->h:Ljava/lang/Object;

    iput v8, v1, Lgs2;->k:I

    iput p2, v10, Lst0;->g:I

    sget-object v0, LJU;->a:LAP;

    sget-object v0, LlV0;->a:Lqj0;

    new-instance v3, LCt0;

    invoke-direct {v3, v10, p2, v9}, LCt0;-><init>(Lst0;ILyF;)V

    invoke-static {v0, v3, v1}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v2, :cond_a

    goto :goto_5

    :cond_a
    sget-object p2, LTi2;->a:LTi2;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    :goto_5
    if-ne p2, v2, :cond_b

    goto :goto_a

    :cond_b
    move-object v0, p1

    move-object v3, v7

    move-object p1, v10

    :goto_6
    move-object v7, v3

    goto :goto_7

    :cond_c
    move-object v0, p1

    move-object p1, v10

    :goto_7
    :try_start_7
    iget-boolean p2, v7, LVr2;->m:Z

    if-eqz p2, :cond_d

    sget-object p1, LTi2;->a:LTi2;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    check-cast v0, Lj41;

    invoke-virtual {v0, v9}, Lj41;->g(Ljava/lang/Object;)V

    return-object p1

    :cond_d
    :try_start_8
    iget-object p2, v7, LVr2;->b:Landroid/app/Activity;

    iput-object v0, v1, Lgs2;->f:Ljava/lang/Object;

    iput-object p1, v1, Lgs2;->g:Ljava/lang/Object;

    iput-object v9, v1, Lgs2;->h:Ljava/lang/Object;

    iput v6, v1, Lgs2;->k:I
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    :try_start_9
    invoke-virtual {p1, p2, v1}, Lst0;->d(Landroid/app/Activity;LAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v2, :cond_e

    goto :goto_8

    :cond_e
    sget-object p2, LTi2;->a:LTi2;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    :goto_8
    if-ne p2, v2, :cond_f

    goto :goto_a

    :cond_f
    :goto_9
    :try_start_a
    iput-object v0, v1, Lgs2;->f:Ljava/lang/Object;

    iput-object v9, v1, Lgs2;->g:Ljava/lang/Object;

    iput v5, v1, Lgs2;->k:I
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    :try_start_b
    sget-object p2, LTi2;->a:LTi2;

    iget-boolean v3, p1, Lst0;->o:Z

    if-eqz v3, :cond_10

    iput-boolean v4, p1, Lst0;->o:Z

    invoke-virtual {p1, v1}, Lst0;->f(LAF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    if-ne p1, v2, :cond_10

    move-object p2, p1

    :cond_10
    if-ne p2, v2, :cond_11

    :goto_a
    return-object v2

    :cond_11
    move-object p1, v0

    :goto_b
    check-cast p1, Lj41;

    invoke-virtual {p1, v9}, Lj41;->g(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :goto_c
    move-object p2, p1

    goto/16 :goto_1

    :catchall_2
    move-exception p1

    goto :goto_c

    :catchall_3
    move-exception p1

    goto :goto_c

    :catchall_4
    move-exception v0

    :try_start_c
    monitor-exit p2

    throw v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    :goto_d
    check-cast p1, Lj41;

    invoke-virtual {p1, v9}, Lj41;->g(Ljava/lang/Object;)V

    throw p2
.end method

.method public final onActivityStopped(Landroid/app/Activity;)V
    .locals 2

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "\n            In app message activity stopped, cleaning views, currentActivityName: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LVr2;->j:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\n            activity: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LVr2;->b:Landroid/app/Activity;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "\n            messageView: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LVr2;->i:Lst0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "\n            "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ly12;->e0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {p1}, Landroid/app/Activity;->getLocalClassName()Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LVr2;->j:Ljava/lang/String;

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, LVr2;->i:Lst0;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lst0;->h()V

    :cond_0
    return-void
.end method

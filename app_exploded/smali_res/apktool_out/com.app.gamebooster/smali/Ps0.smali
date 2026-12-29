.class public final LPs0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LCm0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LPs0$a;
    }
.end annotation


# static fields
.field public static final synthetic j:I


# instance fields
.field public final a:LWl0;

.field public final b:LEm0;

.field public final c:LIm0;

.field public final d:LBm0;

.field public final e:LMm0;

.field public final f:LpD;

.field public final g:LYm0;

.field public final h:Lkp0;

.field public final i:Ljava/util/concurrent/atomic/AtomicReference;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LPs0$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LPs0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(LWl0;LEm0;LIm0;LBm0;LMm0;LpD;LYm0;Lkp0;)V
    .locals 1

    const-string v0, "_applicationService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_lifecycle"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_promptFactory"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_backend"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_influenceManager"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_configModelStore"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_languageContext"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_time"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LPs0;->a:LWl0;

    iput-object p2, p0, LPs0;->b:LEm0;

    iput-object p3, p0, LPs0;->c:LIm0;

    iput-object p4, p0, LPs0;->d:LBm0;

    iput-object p5, p0, LPs0;->e:LMm0;

    iput-object p6, p0, LPs0;->f:LpD;

    iput-object p7, p0, LPs0;->g:LYm0;

    iput-object p8, p0, LPs0;->h:Lkp0;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, LPs0;->i:Ljava/util/concurrent/atomic/AtomicReference;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    iget-object v0, p0, LPs0;->i:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LVr2;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "WebViewManager IAM dismissAndAwaitNextMessage lastInstance: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v1, v2}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    if-eqz v0, :cond_0

    new-instance v1, LXr2;

    invoke-direct {v1, v0, v2}, LXr2;-><init>(LVr2;LyF;)V

    const/4 v0, 0x0

    invoke-static {v1, v0}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    :cond_0
    return-void
.end method

.method public final b(LYs0;LAF;)Ljava/lang/Object;
    .locals 9

    instance-of v0, p2, LQs0;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LQs0;

    iget v1, v0, LQs0;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LQs0;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, LQs0;

    invoke-direct {v0, p0, p2}, LQs0;-><init>(LPs0;LyF;)V

    :goto_0
    iget-object p2, v0, LQs0;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LQs0;->j:I

    const/4 v3, 0x1

    const/4 v4, 0x2

    if-eqz v2, :cond_3

    if-eq v2, v3, :cond_2

    if-ne v2, v4, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, LQs0;->g:LYs0;

    iget-object v2, v0, LQs0;->f:LPs0;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, LPs0;->f:LpD;

    invoke-virtual {p2}, LmV1;->a()LQ01;

    move-result-object p2

    check-cast p2, LoD;

    invoke-virtual {p2}, LoD;->getAppId()Ljava/lang/String;

    move-result-object p2

    iget-object v2, p1, LYs0;->a:Ljava/lang/String;

    sget-object v5, LWs0;->a:LWs0;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v5, p0, LPs0;->g:LYm0;

    invoke-static {p1, v5}, LWs0;->a(LYs0;LYm0;)Ljava/lang/String;

    move-result-object v5

    iput-object p0, v0, LQs0;->f:LPs0;

    iput-object p1, v0, LQs0;->g:LYs0;

    iput v3, v0, LQs0;->j:I

    iget-object v3, p0, LPs0;->d:LBm0;

    check-cast v3, LOs0;

    invoke-virtual {v3, p2, v2, v5, v0}, LOs0;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object v2, p0

    :goto_1
    check-cast p2, Lng0;

    iget-object v3, p2, Lng0;->a:Lct0;

    const/4 v5, 0x0

    if-eqz v3, :cond_6

    iget-object v3, v3, Lct0;->f:Ljava/lang/Double;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v6

    iput-wide v6, p1, LYs0;->f:D

    iget-object v3, v2, LPs0;->e:LMm0;

    iget-object v6, p1, LYs0;->a:Ljava/lang/String;

    check-cast v3, Lnv0;

    const-string v7, "messageId"

    invoke-static {v6, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "InfluenceManager.onInAppMessageReceived(messageId: "

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v8, 0x29

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7, v5}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {v3}, Lnv0;->c()LPv;

    move-result-object v3

    invoke-virtual {v3, v6}, LPv;->m(Ljava/lang/String;)V

    invoke-virtual {v3}, LPv;->k()V

    iget-object p2, p2, Lng0;->a:Lct0;

    invoke-static {p2}, Lbz0;->n(Ljava/lang/Object;)V

    iput-object v5, v0, LQs0;->f:LPs0;

    iput-object v5, v0, LQs0;->g:LYs0;

    iput v4, v0, LQs0;->j:I

    invoke-virtual {v2, p1, p2, v0}, LPs0;->e(LYs0;Lct0;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    :goto_3
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p1

    :cond_6
    iget-boolean p1, p2, Lng0;->b:Z

    if-eqz p1, :cond_7

    return-object v5

    :cond_7
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1
.end method

.method public final c(Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p2, LRs0;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LRs0;

    iget v1, v0, LRs0;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LRs0;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, LRs0;

    invoke-direct {v0, p0, p2}, LRs0;-><init>(LPs0;LyF;)V

    :goto_0
    iget-object p2, v0, LRs0;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LRs0;->j:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, LRs0;->g:LYs0;

    iget-object v2, v0, LRs0;->f:LPs0;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p2, LYs0;

    iget-object v2, p0, LPs0;->h:Lkp0;

    invoke-direct {p2, v4, v2}, LYs0;-><init>(ZLkp0;)V

    iget-object v2, p0, LPs0;->f:LpD;

    invoke-virtual {v2}, LmV1;->a()LQ01;

    move-result-object v2

    check-cast v2, LoD;

    invoke-virtual {v2}, LoD;->getAppId()Ljava/lang/String;

    move-result-object v2

    iput-object p0, v0, LRs0;->f:LPs0;

    iput-object p2, v0, LRs0;->g:LYs0;

    iput v4, v0, LRs0;->j:I

    iget-object v5, p0, LPs0;->d:LBm0;

    check-cast v5, LOs0;

    invoke-virtual {v5, v2, p1, v0}, LOs0;->d(Ljava/lang/String;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object v2, p2

    move-object p2, p1

    move-object p1, v2

    move-object v2, p0

    :goto_1
    check-cast p2, Lct0;

    if-nez p2, :cond_5

    const/4 v4, 0x0

    goto :goto_3

    :cond_5
    iget-object v5, p2, Lct0;->f:Ljava/lang/Double;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v5}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v5

    iput-wide v5, p1, LYs0;->f:D

    const/4 v5, 0x0

    iput-object v5, v0, LRs0;->f:LPs0;

    iput-object v5, v0, LRs0;->g:LYs0;

    iput v3, v0, LRs0;->j:I

    invoke-virtual {v2, p1, p2, v0}, LPs0;->e(LYs0;Lct0;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_6

    :goto_2
    return-object v1

    :cond_6
    :goto_3
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method

.method public final d(Landroid/app/Activity;LYs0;Lct0;LAF;)Ljava/lang/Object;
    .locals 11

    move-object v0, p4

    instance-of v1, v0, LSs0;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, LSs0;

    iget v2, v1, LSs0;->h:I

    const/high16 v3, -0x80000000

    and-int v5, v2, v3

    if-eqz v5, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, LSs0;->h:I

    :goto_0
    move-object v0, v1

    goto :goto_1

    :cond_0
    new-instance v1, LSs0;

    invoke-direct {v1, p0, p4}, LSs0;-><init>(LPs0;LyF;)V

    goto :goto_0

    :goto_1
    iget-object v1, v0, LSs0;->f:Ljava/lang/Object;

    sget-object v8, LTG;->a:LTG;

    iget v2, v0, LSs0;->h:I

    const/4 v9, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v9, :cond_1

    :try_start_0
    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    move-exception v0

    goto :goto_2

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_1
    iget-object v1, p3, Lct0;->a:Ljava/lang/String;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    const-string v2, "UTF-8"

    invoke-static {v2}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    move-result-object v2

    const-string v3, "forName(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v1

    const-string v2, "getBytes(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v2, 0x2

    invoke-static {v1, v2}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    move-result-object v10

    new-instance v1, LVr2;

    iget-object v5, p0, LPs0;->b:LEm0;

    iget-object v6, p0, LPs0;->a:LWl0;

    iget-object v7, p0, LPs0;->c:LIm0;

    move-object v3, p1

    move-object v2, p2

    move-object v4, p3

    invoke-direct/range {v1 .. v7}, LVr2;-><init>(LYs0;Landroid/app/Activity;Lct0;LEm0;LWl0;LIm0;)V

    new-instance v2, LTs0;

    invoke-direct {v2, p0, v1}, LTs0;-><init>(LPs0;LVr2;)V

    iput-object v2, v1, LVr2;->q:LTs0;

    iget-object v2, p0, LPs0;->i:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v2, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    iget-boolean v2, p3, Lct0;->d:Z

    if-eqz v2, :cond_3

    invoke-static {p3, p1}, LVr2;->g(Lct0;Landroid/app/Activity;)V

    :cond_3
    sget-object v2, LJU;->a:LAP;

    sget-object v7, LlV0;->a:Lqj0;

    move-object v2, v1

    new-instance v1, LUs0;

    const/4 v6, 0x0

    move-object v3, p1

    move-object v5, p3

    move-object v4, v10

    invoke-direct/range {v1 .. v6}, LUs0;-><init>(LVr2;Landroid/app/Activity;Ljava/lang/String;Lct0;LyF;)V

    iput v9, v0, LSs0;->h:I

    invoke-static {v7, v1, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_1 .. :try_end_1} :catch_0

    if-ne v0, v8, :cond_4

    return-object v8

    :goto_2
    const-string v1, "Catch on initInAppMessage: "

    invoke-static {v1, v0}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_4
    :goto_3
    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method

.method public final e(LYs0;Lct0;LAF;)Ljava/lang/Object;
    .locals 10

    instance-of v0, p3, LVs0;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LVs0;

    iget v1, v0, LVs0;->l:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LVs0;->l:I

    goto :goto_0

    :cond_0
    new-instance v0, LVs0;

    invoke-direct {v0, p0, p3}, LVs0;-><init>(LPs0;LyF;)V

    :goto_0
    iget-object p3, v0, LVs0;->j:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LVs0;->l:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x4

    const/4 v5, 0x3

    const/4 v6, 0x1

    const/4 v7, 0x2

    const/4 v8, 0x0

    if-eqz v2, :cond_5

    if-eq v2, v6, :cond_4

    if-eq v2, v7, :cond_3

    if-eq v2, v5, :cond_2

    if-ne v2, v4, :cond_1

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p2, v0, LVs0;->h:Lct0;

    iget-object p1, v0, LVs0;->g:LYs0;

    iget-object v2, v0, LVs0;->f:LPs0;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_3
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :cond_4
    iget-object p1, v0, LVs0;->i:Landroid/app/Activity;

    iget-object p2, v0, LVs0;->h:Lct0;

    iget-object v2, v0, LVs0;->g:LYs0;

    iget-object v4, v0, LVs0;->f:LPs0;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    move-object p3, p1

    move-object p1, v2

    goto :goto_1

    :cond_5
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p3, p0, LPs0;->a:LWl0;

    check-cast p3, Lcom/onesignal/core/internal/application/impl/a;

    iget-object p3, p3, Lcom/onesignal/core/internal/application/impl/a;->f:Landroid/app/Activity;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v9, "InAppDisplayer.showMessageContent: in app message on currentActivity: "

    invoke-direct {v2, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v8}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    if-eqz p3, :cond_7

    iget-boolean v2, p1, LYs0;->k:Z

    if-eqz v2, :cond_6

    iget-object v2, p0, LPs0;->i:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v2, v8}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LVr2;

    if-eqz v2, :cond_6

    iput-object p0, v0, LVs0;->f:LPs0;

    iput-object p1, v0, LVs0;->g:LYs0;

    iput-object p2, v0, LVs0;->h:Lct0;

    iput-object p3, v0, LVs0;->i:Landroid/app/Activity;

    iput v6, v0, LVs0;->l:I

    invoke-virtual {v2, v0}, LVr2;->d(LAF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_6

    goto :goto_3

    :cond_6
    move-object v4, p0

    :goto_1
    iput-object v8, v0, LVs0;->f:LPs0;

    iput-object v8, v0, LVs0;->g:LYs0;

    iput-object v8, v0, LVs0;->h:Lct0;

    iput-object v8, v0, LVs0;->i:Landroid/app/Activity;

    iput v7, v0, LVs0;->l:I

    invoke-virtual {v4, p3, p1, p2, v0}, LPs0;->d(Landroid/app/Activity;LYs0;Lct0;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_9

    goto :goto_3

    :cond_7
    iput-object p0, v0, LVs0;->f:LPs0;

    iput-object p1, v0, LVs0;->g:LYs0;

    iput-object p2, v0, LVs0;->h:Lct0;

    iput v5, v0, LVs0;->l:I

    const-wide/16 v5, 0xc8

    invoke-static {v5, v6, v0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_8

    goto :goto_3

    :cond_8
    move-object v2, p0

    :goto_2
    iput-object v8, v0, LVs0;->f:LPs0;

    iput-object v8, v0, LVs0;->g:LYs0;

    iput-object v8, v0, LVs0;->h:Lct0;

    iput v4, v0, LVs0;->l:I

    invoke-virtual {v2, p1, p2, v0}, LPs0;->e(LYs0;Lct0;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_9

    :goto_3
    return-object v1

    :cond_9
    return-object v3
.end method

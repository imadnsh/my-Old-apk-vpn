.class public final LNq2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lnq2;

.field public final b:LP61;

.field public final c:Llq2;

.field public final d:Lyq2;

.field public final e:Lte0;

.field public final f:LIO;

.field public final g:LKG;

.field public final h:LuF;

.field public final i:Ljr;

.field public j:LzZ1;

.field public k:LzZ1;

.field public l:Z

.field public m:Z

.field public n:Lmq2;

.field public o:Z

.field public p:Ljava/lang/String;

.field public q:J

.field public r:I

.field public s:I


# direct methods
.method public constructor <init>(Lnq2;LP61;Llq2;LIU;)V
    .locals 2

    new-instance p4, Lyq2;

    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    sget-object v0, Loq2;->b:Loq2;

    const-string v1, "host"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LNq2;->a:Lnq2;

    iput-object p2, p0, LNq2;->b:LP61;

    iput-object p3, p0, LNq2;->c:Llq2;

    iput-object p4, p0, LNq2;->d:Lyq2;

    iput-object v0, p0, LNq2;->e:Lte0;

    sget-object p1, LJU;->a:LAP;

    sget-object p1, LIO;->b:LIO;

    iput-object p1, p0, LNq2;->f:LIO;

    const/4 p2, 0x1

    invoke-virtual {p1, p2}, LIO;->j0(I)LKG;

    move-result-object p1

    iput-object p1, p0, LNq2;->g:LKG;

    invoke-static {}, LYI;->b()Lk32;

    move-result-object p2

    invoke-static {p2, p1}, LsC2;->L(LFG;LHG;)LHG;

    move-result-object p1

    new-instance p2, LOG;

    const-string p3, "softrouter"

    invoke-direct {p2, p3}, LOG;-><init>(Ljava/lang/String;)V

    invoke-interface {p1, p2}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    invoke-static {p1}, LZI;->b(LHG;)LuF;

    move-result-object p1

    iput-object p1, p0, LNq2;->h:LuF;

    const p2, 0x7fffffff

    const/4 p3, 0x6

    const/4 p4, 0x0

    invoke-static {p2, p3, p4}, Luh0;->a(IILcr;)Ljr;

    move-result-object p2

    iput-object p2, p0, LNq2;->i:Ljr;

    new-instance p2, Lpq2;

    invoke-direct {p2, p0, p4}, Lpq2;-><init>(LNq2;LyF;)V

    const/4 p3, 0x3

    invoke-static {p1, p4, p4, p2, p3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method

.method public static final a(LNq2;LAF;)Ljava/lang/Object;
    .locals 9

    iget-object v0, p0, LNq2;->d:Lyq2;

    instance-of v1, p1, LDq2;

    if-eqz v1, :cond_0

    move-object v1, p1

    check-cast v1, LDq2;

    iget v2, v1, LDq2;->j:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, LDq2;->j:I

    goto :goto_0

    :cond_0
    new-instance v1, LDq2;

    invoke-direct {v1, p0, p1}, LDq2;-><init>(LNq2;LAF;)V

    :goto_0
    iget-object p1, v1, LDq2;->h:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v1, LDq2;->j:I

    const/4 v4, 0x2

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-eqz v3, :cond_3

    if-eq v3, v6, :cond_2

    if-ne v3, v4, :cond_1

    iget v3, v1, LDq2;->g:I

    iget v7, v1, LDq2;->f:I

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move p1, v3

    move v3, v7

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget v3, v1, LDq2;->f:I

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_4

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move p1, v5

    move v3, p1

    :cond_4
    :goto_1
    if-nez p1, :cond_8

    iget-object v7, p0, LNq2;->c:Llq2;

    iget-object v7, v7, Llq2;->d:LuD1;

    iget-object v7, v7, LuD1;->a:Lg02;

    invoke-virtual {v7}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Boolean;

    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    if-eqz v7, :cond_7

    :try_start_0
    iget-object v7, p0, LNq2;->b:LP61;

    invoke-virtual {v7}, LP61;->a()Z

    move-result v7
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move v7, v5

    :goto_2
    if-eqz v7, :cond_5

    move v3, v5

    goto :goto_3

    :cond_5
    add-int/lit8 v3, v3, 0x1

    :goto_3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v7, 0xa

    if-lt v3, v7, :cond_7

    new-instance v7, LEq2;

    const/4 v8, 0x0

    invoke-direct {v7, p0, v8}, LEq2;-><init>(LNq2;LyF;)V

    iput v3, v1, LDq2;->f:I

    iput p1, v1, LDq2;->g:I

    iput v6, v1, LDq2;->j:I

    const-string p1, "connection lost"

    invoke-virtual {p0, p1, v7, v1}, LNq2;->i(Ljava/lang/String;Lkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v2, :cond_6

    goto :goto_5

    :cond_6
    :goto_4
    move p1, v6

    :cond_7
    if-nez p1, :cond_4

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput v3, v1, LDq2;->f:I

    iput p1, v1, LDq2;->g:I

    iput v4, v1, LDq2;->j:I

    const-wide/16 v7, 0x3e8

    invoke-static {v7, v8, v1}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v2, :cond_4

    goto :goto_5

    :cond_8
    sget-object v2, LTi2;->a:LTi2;

    :goto_5
    return-object v2
.end method

.method public static final b(LNq2;Lxq2;)V
    .locals 10

    iget-object v0, p0, LNq2;->a:Lnq2;

    iget-object v1, p0, LNq2;->c:Llq2;

    instance-of v2, p1, Lrq2;

    if-eqz v2, :cond_0

    check-cast p1, Lrq2;

    iget-object p1, p1, Lrq2;->a:Lmq2;

    invoke-virtual {p0, p1}, LNq2;->d(Lmq2;)V

    return-void

    :cond_0
    sget-object v2, Ltq2;->a:Ltq2;

    invoke-static {p1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v2, :cond_1

    iput-object v4, p0, LNq2;->n:Lmq2;

    move-object p1, v0

    check-cast p1, Lcom/app/gamebooster/SoftrouterService;

    invoke-virtual {p1}, Lcom/app/gamebooster/SoftrouterService;->d()V

    invoke-virtual {p0, v3}, LNq2;->h(Z)V

    iget-object p0, v1, Llq2;->a:Lg02;

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0, v4, v2}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    iget-object p0, v1, Llq2;->b:Lg02;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0, v4, v2}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    iget-object p0, p1, Lcom/app/gamebooster/SoftrouterService;->g:Lfq2;

    iget-object p0, p0, Lfq2;->e:Ljr;

    sget-object p1, LXp2;->a:LXp2;

    invoke-interface {p0, p1}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, LPq2;->d:LPq2;

    sget-object p1, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->Companion:LQ61;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0}, LQ61;->d(LPq2;)V

    invoke-interface {v0}, Lnq2;->stopSelf()V

    return-void

    :cond_1
    sget-object v2, Luq2;->a:Luq2;

    invoke-static {p1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-virtual {p0}, LNq2;->f()V

    return-void

    :cond_2
    sget-object v2, Lqq2;->a:Lqq2;

    invoke-static {p1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    iget-object p1, v1, Llq2;->f:LuD1;

    iget-object p1, p1, LuD1;->a:Lg02;

    invoke-virtual {p1}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object p1

    sget-object v0, Lkq2;->b:Lkq2;

    if-eq p1, v0, :cond_3

    goto/16 :goto_2

    :cond_3
    iget-object p1, v1, Llq2;->c:Lg02;

    sget-object v0, Lkq2;->c:Lkq2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1, v4, v0}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    invoke-virtual {p0}, LNq2;->f()V

    return-void

    :cond_4
    instance-of v2, p1, Lvq2;

    const/4 v5, 0x0

    if-eqz v2, :cond_c

    check-cast p1, Lvq2;

    iget-object p1, p1, Lvq2;->a:Ljava/lang/Object;

    iput-object v4, p0, LNq2;->j:LzZ1;

    instance-of v2, p1, LiI1;

    const-string v6, "Softrouter service"

    if-nez v2, :cond_5

    move-object v2, p1

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "Start client status: "

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v6, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_5
    iget-boolean v2, p0, LNq2;->l:Z

    if-eqz v2, :cond_6

    move-object p1, v0

    check-cast p1, Lcom/app/gamebooster/SoftrouterService;

    invoke-virtual {p1}, Lcom/app/gamebooster/SoftrouterService;->a()V

    goto :goto_1

    :cond_6
    invoke-static {p1}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v2

    if-nez v2, :cond_8

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    if-eqz p1, :cond_7

    const-string v2, "startClient failed with code "

    invoke-static {p1, v2}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_7
    move-object p1, v4

    goto :goto_0

    :cond_8
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    const-string v2, "startClient threw "

    invoke-static {v2, p1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    :goto_0
    if-eqz p1, :cond_9

    invoke-static {v6, p1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    move-object v2, v0

    check-cast v2, Lcom/app/gamebooster/SoftrouterService;

    iget-object v7, v2, Lcom/app/gamebooster/SoftrouterService;->e:Ljq2;

    new-instance v8, Liq2;

    const/4 v9, 0x4

    invoke-direct {v8, v9, p1}, Liq2;-><init>(ILjava/lang/String;)V

    iget-object p1, v7, Ljq2;->a:LpT1;

    invoke-virtual {p1, v8}, LpT1;->b(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lcom/app/gamebooster/SoftrouterService;->a()V

    :cond_9
    :goto_1
    const-string p1, "VPN finished"

    invoke-static {v6, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, v1, Llq2;->c:Lg02;

    sget-object v1, Lkq2;->a:Lkq2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1, v4, v1}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    check-cast v0, Lcom/app/gamebooster/SoftrouterService;

    iget-object p1, v0, Lcom/app/gamebooster/SoftrouterService;->e:Ljq2;

    new-instance v1, Liq2;

    invoke-direct {v1, v3, v4}, Liq2;-><init>(ILjava/lang/String;)V

    iget-object p1, p1, Ljq2;->a:LpT1;

    invoke-virtual {p1, v1}, LpT1;->b(Ljava/lang/Object;)Z

    invoke-virtual {v0, v3}, Landroid/app/Service;->stopForeground(Z)V

    iget-boolean p1, p0, LNq2;->l:Z

    if-eqz p1, :cond_10

    iget-boolean p1, p0, LNq2;->m:Z

    if-nez p1, :cond_10

    iget-object p1, p0, LNq2;->j:LzZ1;

    if-eqz p1, :cond_a

    goto :goto_2

    :cond_a
    iput-boolean v5, p0, LNq2;->l:Z

    iget-object p1, p0, LNq2;->n:Lmq2;

    if-nez p1, :cond_b

    goto :goto_2

    :cond_b
    iput-object v4, p0, LNq2;->n:Lmq2;

    invoke-virtual {p0, p1}, LNq2;->d(Lmq2;)V

    return-void

    :cond_c
    sget-object v2, Lwq2;->a:Lwq2;

    invoke-static {p1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_11

    iput-boolean v5, p0, LNq2;->m:Z

    iget-object p1, p0, LNq2;->j:LzZ1;

    if-nez p1, :cond_d

    iget-object p1, v1, Llq2;->c:Lg02;

    sget-object v0, Lkq2;->a:Lkq2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1, v4, v0}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    :cond_d
    iget-boolean p1, p0, LNq2;->l:Z

    if-eqz p1, :cond_10

    iget-boolean p1, p0, LNq2;->m:Z

    if-nez p1, :cond_10

    iget-object p1, p0, LNq2;->j:LzZ1;

    if-eqz p1, :cond_e

    goto :goto_2

    :cond_e
    iput-boolean v5, p0, LNq2;->l:Z

    iget-object p1, p0, LNq2;->n:Lmq2;

    if-nez p1, :cond_f

    goto :goto_2

    :cond_f
    iput-object v4, p0, LNq2;->n:Lmq2;

    invoke-virtual {p0, p1}, LNq2;->d(Lmq2;)V

    :cond_10
    :goto_2
    return-void

    :cond_11
    sget-object v2, Lsq2;->a:Lsq2;

    invoke-static {p1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_12

    iput-boolean v3, p0, LNq2;->o:Z

    iput-object v4, p0, LNq2;->n:Lmq2;

    check-cast v0, Lcom/app/gamebooster/SoftrouterService;

    invoke-virtual {v0}, Lcom/app/gamebooster/SoftrouterService;->d()V

    invoke-virtual {p0, v5}, LNq2;->h(Z)V

    iget-object p1, v1, Llq2;->c:Lg02;

    sget-object v0, Lkq2;->a:Lkq2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1, v4, v0}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    iget-object p1, p0, LNq2;->i:Ljr;

    invoke-virtual {p1, v4}, Ljr;->h(Ljava/lang/Throwable;)Z

    iget-object p0, p0, LNq2;->h:LuF;

    invoke-static {p0, v4}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    return-void

    :cond_12
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0
.end method

.method public static final c(LNq2;LAF;)V
    .locals 7

    instance-of v0, p1, LIq2;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LIq2;

    iget v1, v0, LIq2;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LIq2;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LIq2;

    invoke-direct {v0, p0, p1}, LIq2;-><init>(LNq2;LAF;)V

    :goto_0
    iget-object p1, v0, LIq2;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LIq2;->h:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    :goto_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :cond_4
    new-instance p1, LJq2;

    const/4 v2, 0x0

    invoke-direct {p1, p0, v2}, LJq2;-><init>(LNq2;LyF;)V

    iput v4, v0, LIq2;->h:I

    const-string v2, "statistics"

    invoke-virtual {p0, v2, p1, v0}, LNq2;->i(Ljava/lang/String;Lkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    goto :goto_3

    :cond_5
    :goto_2
    iget-object p1, p0, LNq2;->d:Lyq2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput v3, v0, LIq2;->h:I

    const-wide/16 v5, 0x3e8

    invoke-static {v5, v6, v0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    :goto_3
    sget-object p0, LTG;->a:LTG;

    return-void
.end method


# virtual methods
.method public final d(Lmq2;)V
    .locals 7

    iget-boolean v0, p0, LNq2;->o:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-boolean v0, p0, LNq2;->l:Z

    const-string v1, "Softrouter service"

    if-eqz v0, :cond_1

    const-string v0, "Stop in progress; the new session starts when the previous one ends."

    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iput-object p1, p0, LNq2;->n:Lmq2;

    return-void

    :cond_1
    iget-object v0, p0, LNq2;->j:LzZ1;

    if-eqz v0, :cond_2

    const-string p1, "VPN already running; skipping start."

    invoke-static {v1, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_2
    iget-object v0, p0, LNq2;->a:Lnq2;

    check-cast v0, Lcom/app/gamebooster/SoftrouterService;

    iget-object v1, v0, Lcom/app/gamebooster/SoftrouterService;->h:Landroid/net/ConnectivityManager;

    if-eqz v1, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {v0}, Landroid/app/Service;->getApplication()Landroid/app/Application;

    move-result-object v1

    const-string v2, "connectivity"

    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    const-string v2, "null cannot be cast to non-null type android.net.ConnectivityManager"

    invoke-static {v1, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Landroid/net/ConnectivityManager;

    iget-object v2, v0, Lcom/app/gamebooster/SoftrouterService;->i:LW4;

    invoke-virtual {v1, v2}, Landroid/net/ConnectivityManager;->registerDefaultNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V

    iput-object v1, v0, Lcom/app/gamebooster/SoftrouterService;->h:Landroid/net/ConnectivityManager;

    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, LNq2;->p:Ljava/lang/String;

    const-wide/16 v1, 0x0

    iput-wide v1, p0, LNq2;->q:J

    const/4 v1, 0x0

    iput v1, p0, LNq2;->r:I

    iput v1, p0, LNq2;->s:I

    iget-object v1, p0, LNq2;->c:Llq2;

    iget-object v1, v1, Llq2;->c:Lg02;

    sget-object v2, Lkq2;->b:Lkq2;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1, v0, v2}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    iget-object v1, p0, LNq2;->c:Llq2;

    iget-object v1, v1, Llq2;->a:Lg02;

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1, v0, v2}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    iget-object v1, p0, LNq2;->a:Lnq2;

    sget-object v2, LPq2;->f:LPq2;

    check-cast v1, Lcom/app/gamebooster/SoftrouterService;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->Companion:LQ61;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, LQ61;->d(LPq2;)V

    iget-object v2, p0, LNq2;->a:Lnq2;

    check-cast v2, Lcom/app/gamebooster/SoftrouterService;

    iget-object v2, v2, Lcom/app/gamebooster/SoftrouterService;->e:Ljq2;

    new-instance v3, Liq2;

    const/4 v4, 0x2

    invoke-direct {v3, v4, v0}, Liq2;-><init>(ILjava/lang/String;)V

    iget-object v2, v2, Ljq2;->a:LpT1;

    invoke-virtual {v2, v3}, LpT1;->b(Ljava/lang/Object;)Z

    invoke-virtual {p0}, LNq2;->f()V

    iget-object v2, p0, LNq2;->k:LzZ1;

    if-eqz v2, :cond_4

    invoke-virtual {v2, v0}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_4
    iget-object v2, p0, LNq2;->h:LuF;

    new-instance v3, LBq2;

    invoke-direct {v3, p0, v0}, LBq2;-><init>(LNq2;LyF;)V

    const/4 v5, 0x3

    invoke-static {v2, v0, v0, v3, v5}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object v2

    iput-object v2, p0, LNq2;->k:LzZ1;

    new-instance v2, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    iget-object v3, p0, LNq2;->h:LuF;

    iget-object v5, p0, LNq2;->f:LIO;

    new-instance v6, LCq2;

    invoke-direct {v6, v2, p0, p1, v0}, LCq2;-><init>(Ljava/util/concurrent/atomic/AtomicReference;LNq2;Lmq2;LyF;)V

    invoke-static {v3, v5, v0, v6, v4}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object p1

    new-instance v0, LUN1;

    const/16 v3, 0xd

    invoke-direct {v0, v3, v2, p0}, LUN1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p1, v0}, LnB0;->A(Lkotlin/jvm/functions/Function1;)LRU;

    iput-object p1, p0, LNq2;->j:LzZ1;

    iget-object p1, p0, LNq2;->a:Lnq2;

    sget-object v0, LPq2;->e:LPq2;

    check-cast p1, Lcom/app/gamebooster/SoftrouterService;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, LQ61;->d(LPq2;)V

    return-void
.end method

.method public final e(LAF;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    instance-of v2, v0, LFq2;

    if-eqz v2, :cond_0

    move-object v2, v0

    check-cast v2, LFq2;

    iget v3, v2, LFq2;->h:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, LFq2;->h:I

    goto :goto_0

    :cond_0
    new-instance v2, LFq2;

    invoke-direct {v2, v1, v0}, LFq2;-><init>(LNq2;LAF;)V

    :goto_0
    iget-object v0, v2, LFq2;->f:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v2, LFq2;->h:I

    iget-object v5, v1, LNq2;->g:LKG;

    const/4 v6, 0x2

    const/4 v7, 0x0

    const/4 v8, 0x1

    sget-object v9, LTi2;->a:LTi2;

    if-eqz v4, :cond_3

    if-eq v4, v8, :cond_2

    if-ne v4, v6, :cond_1

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    return-object v9

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v0, LHq2;

    invoke-direct {v0, v1, v7}, LHq2;-><init>(LNq2;LyF;)V

    iput v8, v2, LFq2;->h:I

    invoke-static {v5, v0, v2}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_4

    goto/16 :goto_6

    :cond_4
    :goto_1
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_5

    goto/16 :goto_7

    :cond_5
    :try_start_0
    iget-object v0, v1, LNq2;->b:LP61;

    iget-object v0, v0, LP61;->a:Lo30;

    invoke-static {}, Lcom/app/gamebooster/Utils;->getAllConnections()Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v4, -0x1

    if-eqz v0, :cond_c

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v8

    if-nez v8, :cond_6

    goto :goto_5

    :cond_6
    :try_start_1
    new-instance v8, Lorg/json/JSONArray;

    invoke-direct {v8, v0}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    invoke-virtual {v8}, Lorg/json/JSONArray;->length()I

    move-result v0

    move v12, v4

    const/4 v11, 0x0

    :goto_2
    if-ge v11, v0, :cond_b

    invoke-virtual {v8, v11}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    move-result-object v13

    if-eqz v13, :cond_a

    const-string v14, "bridges"

    invoke-virtual {v13, v14}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v13

    if-nez v13, :cond_7

    goto :goto_4

    :cond_7
    invoke-virtual {v13}, Lorg/json/JSONArray;->length()I

    move-result v14

    const/4 v15, 0x0

    :goto_3
    if-ge v15, v14, :cond_a

    invoke-virtual {v13, v15}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    move-result-object v10

    if-eqz v10, :cond_9

    const-string v6, "last_rtt"

    invoke-virtual {v10, v6, v4}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v6

    if-lez v6, :cond_9

    if-ltz v12, :cond_8

    if-ge v6, v12, :cond_9

    :cond_8
    move v12, v6

    :cond_9
    add-int/lit8 v15, v15, 0x1

    const/4 v6, 0x2

    goto :goto_3

    :cond_a
    :goto_4
    add-int/lit8 v11, v11, 0x1

    const/4 v6, 0x2

    goto :goto_2

    :cond_b
    move v4, v12

    :catch_0
    :cond_c
    :goto_5
    if-gtz v4, :cond_d

    goto :goto_7

    :cond_d
    new-instance v0, LGq2;

    invoke-direct {v0, v1, v4, v7}, LGq2;-><init>(LNq2;ILyF;)V

    const/4 v4, 0x2

    iput v4, v2, LFq2;->h:I

    invoke-static {v5, v0, v2}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_e

    :goto_6
    return-object v3

    :cond_e
    :goto_7
    return-object v9

    :catchall_0
    move-exception v0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "getAllConnections() error: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "Softrouter service"

    invoke-static {v2, v0}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    return-object v9
.end method

.method public final f()V
    .locals 11

    iget-object v0, p0, LNq2;->c:Llq2;

    iget-object v0, v0, Llq2;->f:LuD1;

    iget-object v0, v0, LuD1;->a:Lg02;

    invoke-virtual {v0}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lkq2;

    iget-object v1, p0, LNq2;->a:Lnq2;

    check-cast v1, Lcom/app/gamebooster/SoftrouterService;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "state"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x3

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-eq v2, v6, :cond_2

    const/4 v7, 0x2

    if-eq v2, v7, :cond_1

    if-eq v2, v4, :cond_0

    move-object v1, v5

    goto/16 :goto_4

    :cond_0
    const v2, 0x7f1300be

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    new-instance v7, Lkotlin/Pair;

    const-string v8, "app_VPN_DISCONNECTING"

    invoke-direct {v7, v8, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    const v2, 0x7f130280

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    new-instance v7, Lkotlin/Pair;

    const-string v8, "app_VPN_STARTED"

    invoke-direct {v7, v8, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    const v2, 0x7f1300ad

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    new-instance v7, Lkotlin/Pair;

    const-string v8, "app_VPN_CONNECTING"

    invoke-direct {v7, v8, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_0
    iget-object v2, v7, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v7, v7, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    move-result v7

    invoke-virtual {v1, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    const-string v7, "getString(...)"

    invoke-static {v1, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "ForegroundNotifications"

    filled-new-array {v7}, [Ljava/lang/String;

    move-result-object v7

    sget-object v8, Lqe2;->a:Ljava/util/concurrent/ConcurrentHashMap;

    sget-object v8, Lqe2;->b:Ljava/lang/String;

    if-eqz v8, :cond_3

    sget-object v9, Lqe2;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v9, v8}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lorg/json/JSONObject;

    goto :goto_1

    :cond_3
    move-object v8, v5

    :goto_1
    if-nez v8, :cond_4

    :catch_0
    move-object v8, v5

    goto :goto_3

    :cond_4
    move v9, v3

    :goto_2
    if-ge v9, v6, :cond_5

    aget-object v10, v7, v9

    :try_start_0
    invoke-virtual {v8, v10}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v8
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-static {v8}, Lbz0;->n(Ljava/lang/Object;)V

    add-int/lit8 v9, v9, 0x1

    goto :goto_2

    :cond_5
    :goto_3
    if-nez v8, :cond_6

    goto :goto_4

    :cond_6
    :try_start_1
    invoke-virtual {v8, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :goto_4
    if-nez v1, :cond_7

    goto/16 :goto_6

    :cond_7
    iget-object v2, p0, LNq2;->a:Lnq2;

    iget-object v7, p0, LNq2;->p:Ljava/lang/String;

    if-eqz v7, :cond_a

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v8

    if-nez v8, :cond_8

    goto :goto_5

    :cond_8
    sget-object v8, Lkq2;->c:Lkq2;

    if-eq v0, v8, :cond_9

    goto :goto_5

    :cond_9
    const-string v0, "\n"

    invoke-static {v1, v0, v7}, Lvk;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :cond_a
    :goto_5
    iget-object v0, p0, LNq2;->c:Llq2;

    iget-object v0, v0, Llq2;->d:LuD1;

    iget-object v0, v0, LuD1;->a:Lg02;

    invoke-virtual {v0}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    check-cast v2, Lcom/app/gamebooster/SoftrouterService;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v7, "content"

    invoke-static {v1, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "notification"

    invoke-virtual {v2, v7}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v7

    const-string v8, "null cannot be cast to non-null type android.app.NotificationManager"

    invoke-static {v7, v8}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v7, Landroid/app/NotificationManager;

    new-instance v8, Landroid/app/NotificationChannel;

    const-string v9, "app"

    invoke-direct {v8, v9, v9, v4}, Landroid/app/NotificationChannel;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    invoke-virtual {v8, v5, v5}, Landroid/app/NotificationChannel;->setSound(Landroid/net/Uri;Landroid/media/AudioAttributes;)V

    invoke-virtual {v7, v8}, Landroid/app/NotificationManager;->createNotificationChannel(Landroid/app/NotificationChannel;)V

    new-instance v4, Landroid/content/Intent;

    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v5

    const-class v7, Lcom/app/gamebooster/MainActivity;

    invoke-direct {v4, v5, v7}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const/high16 v5, 0x20000

    invoke-virtual {v4, v5}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    const/high16 v5, 0xc000000

    invoke-static {v2, v3, v4, v5}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v4

    invoke-virtual {v2}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v7

    new-instance v8, Landroid/content/Intent;

    const-string v10, "com.app.gamebooster.app_VPN_DISCONNECT"

    invoke-direct {v8, v10}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-static {v7, v3, v8, v5}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v5

    new-instance v7, LV91;

    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v8

    invoke-direct {v7, v8, v9}, LV91;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const v8, 0x7f100003

    iget-object v9, v7, LV91;->w:Landroid/app/Notification;

    iput v8, v9, Landroid/app/Notification;->icon:I

    invoke-static {v1}, LV91;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v8

    iput-object v8, v7, LV91;->f:Ljava/lang/CharSequence;

    new-instance v8, LT91;

    invoke-direct {v8, v3}, LT91;-><init>(I)V

    invoke-static {v1}, LV91;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    iput-object v1, v8, LT91;->f:Ljava/lang/Object;

    invoke-virtual {v7, v8}, LV91;->f(LW91;)V

    iput-object v4, v7, LV91;->g:Landroid/app/PendingIntent;

    if-eqz v0, :cond_b

    iget-object v0, v7, LV91;->b:Ljava/util/ArrayList;

    new-instance v1, LP91;

    const-string v4, "Disconnect"

    invoke-direct {v1, v3, v4, v5}, LP91;-><init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_b
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x21

    if-ge v0, v1, :cond_c

    invoke-virtual {v7}, LV91;->a()Landroid/app/Notification;

    move-result-object v0

    invoke-virtual {v2, v6, v0}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;)V

    goto :goto_6

    :cond_c
    invoke-virtual {v7}, LV91;->a()Landroid/app/Notification;

    move-result-object v0

    invoke-static {v2, v0}, LBB1;->B(Lcom/app/gamebooster/SoftrouterService;Landroid/app/Notification;)V

    :goto_6
    return-void
.end method

.method public final g(Lxq2;)V
    .locals 2

    iget-object v0, p0, LNq2;->i:Ljr;

    invoke-interface {v0, p1}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, LMv;

    if-eqz v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Session manager destroyed; dropped "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "Softrouter service"

    invoke-static {v0, p1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    return-void
.end method

.method public final h(Z)V
    .locals 4

    iget-object v0, p0, LNq2;->k:LzZ1;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0, v1}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    iput-object v1, p0, LNq2;->k:LzZ1;

    iget-object v0, p0, LNq2;->j:LzZ1;

    if-eqz v0, :cond_1

    invoke-virtual {v0, v1}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_1
    iget-object v0, p0, LNq2;->c:Llq2;

    iget-object v0, v0, Llq2;->c:Lg02;

    sget-object v2, Lkq2;->d:Lkq2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0, v1, v2}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    sget-object v0, LPq2;->g:LPq2;

    iget-object v2, p0, LNq2;->a:Lnq2;

    check-cast v2, Lcom/app/gamebooster/SoftrouterService;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->Companion:LQ61;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, LQ61;->d(LPq2;)V

    if-eqz p1, :cond_2

    invoke-virtual {p0}, LNq2;->f()V

    :cond_2
    const/4 p1, 0x1

    invoke-virtual {v2, p1}, Landroid/app/Service;->stopForeground(Z)V

    iget-boolean v0, p0, LNq2;->l:Z

    if-eqz v0, :cond_3

    const-string p1, "Softrouter service"

    const-string v0, "Stop already requested; skipping duplicate stop."

    invoke-static {p1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_3
    iput-boolean p1, p0, LNq2;->l:Z

    iput-boolean p1, p0, LNq2;->m:Z

    iget-object p1, p0, LNq2;->f:LIO;

    sget-object v0, Lr91;->a:Lr91;

    invoke-virtual {p1, v0}, Lr0;->plus(LHG;)LHG;

    move-result-object p1

    new-instance v0, LLq2;

    invoke-direct {v0, p0, v1}, LLq2;-><init>(LNq2;LyF;)V

    const/4 v2, 0x2

    iget-object v3, p0, LNq2;->h:LuF;

    invoke-static {v3, p1, v1, v0, v2}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method

.method public final i(Ljava/lang/String;Lkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p3, LMq2;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LMq2;

    iget v1, v0, LMq2;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LMq2;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LMq2;

    invoke-direct {v0, p0, p3}, LMq2;-><init>(LNq2;LAF;)V

    :goto_0
    iget-object p3, v0, LMq2;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LMq2;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LMq2;->f:Ljava/lang/String;

    :try_start_0
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p2

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_1
    iput-object p1, v0, LMq2;->f:Ljava/lang/String;

    iput v3, v0, LMq2;->i:I

    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p1, v1, :cond_3

    return-object v1

    :goto_1
    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " tick failed; the ticker continues"

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p3, "Softrouter service"

    invoke-static {p3, p1, p2}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_3
    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :goto_3
    throw p1
.end method

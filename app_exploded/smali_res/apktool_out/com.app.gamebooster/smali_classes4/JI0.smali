.class public final LJI0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LvG1;
.implements LMG;


# instance fields
.field public final a:LHG;

.field public final b:Lkotlin/jvm/functions/Function2;

.field public final c:LuF;

.field public d:LzZ1;


# direct methods
.method public constructor <init>(LHG;Lkotlin/jvm/functions/Function2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJI0;->a:LHG;

    iput-object p2, p0, LJI0;->b:Lkotlin/jvm/functions/Function2;

    invoke-interface {p1, p0}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    invoke-static {p1}, LZI;->b(LHG;)LuF;

    move-result-object p1

    iput-object p1, p0, LJI0;->c:LuF;

    return-void
.end method


# virtual methods
.method public final b()V
    .locals 4

    iget-object v0, p0, LJI0;->d:LzZ1;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    const-string v2, "Old job was still running!"

    invoke-static {v2, v1}, LHP;->b(Ljava/lang/String;Ljava/lang/Throwable;)Ljava/util/concurrent/CancellationException;

    move-result-object v2

    invoke-virtual {v0, v2}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    iget-object v0, p0, LJI0;->b:Lkotlin/jvm/functions/Function2;

    const/4 v2, 0x3

    iget-object v3, p0, LJI0;->c:LuF;

    invoke-static {v3, v1, v1, v0, v2}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object v0

    iput-object v0, p0, LJI0;->d:LzZ1;

    return-void
.end method

.method public final d()V
    .locals 2

    iget-object v0, p0, LJI0;->d:LzZ1;

    if-eqz v0, :cond_0

    new-instance v1, LTM0;

    invoke-direct {v1}, LTM0;-><init>()V

    invoke-virtual {v0, v1}, LnB0;->u(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, LJI0;->d:LzZ1;

    return-void
.end method

.method public final f()V
    .locals 2

    iget-object v0, p0, LJI0;->d:LzZ1;

    if-eqz v0, :cond_0

    new-instance v1, LTM0;

    invoke-direct {v1}, LTM0;-><init>()V

    invoke-virtual {v0, v1}, LnB0;->u(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, LJI0;->d:LzZ1;

    return-void
.end method

.method public final fold(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p2, p1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final get(LGG;)LFG;
    .locals 0

    invoke-static {p0, p1}, LsC2;->z(LFG;LGG;)LFG;

    move-result-object p1

    return-object p1
.end method

.method public final getKey()LGG;
    .locals 1

    sget-object v0, LLG;->a:LLG;

    return-object v0
.end method

.method public final handleException(LHG;Ljava/lang/Throwable;)V
    .locals 3

    sget-object v0, LJC;->b:LTA1;

    invoke-interface {p1, v0}, LHG;->get(LGG;)LFG;

    move-result-object v0

    check-cast v0, LJC;

    if-eqz v0, :cond_0

    new-instance v1, LV9;

    const/16 v2, 0x8

    invoke-direct {v1, v2, v0, p0}, LV9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {p2, v1}, Lth0;->a0(Ljava/lang/Throwable;Lte0;)Z

    :cond_0
    iget-object v0, p0, LJI0;->a:LHG;

    sget-object v1, LLG;->a:LLG;

    invoke-interface {v0, v1}, LHG;->get(LGG;)LFG;

    move-result-object v0

    check-cast v0, LMG;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1, p2}, LMG;->handleException(LHG;Ljava/lang/Throwable;)V

    return-void

    :cond_1
    throw p2
.end method

.method public final minusKey(LGG;)LHG;
    .locals 0

    invoke-static {p0, p1}, LsC2;->H(LFG;LGG;)LHG;

    move-result-object p1

    return-object p1
.end method

.method public final plus(LHG;)LHG;
    .locals 0

    invoke-static {p0, p1}, LsC2;->L(LFG;LHG;)LHG;

    move-result-object p1

    return-object p1
.end method

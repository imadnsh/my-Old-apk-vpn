.class public final LS51;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LQp0;

.field public final synthetic h:Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;


# direct methods
.method public constructor <init>(LQp0;Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;LyF;)V
    .locals 0

    iput-object p1, p0, LS51;->g:LQp0;

    iput-object p2, p0, LS51;->h:Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LS51;

    iget-object v0, p0, LS51;->g:LQp0;

    iget-object v1, p0, LS51;->h:Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;

    invoke-direct {p1, v0, v1, p2}, LS51;-><init>(LQp0;Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LS51;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LS51;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LS51;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LS51;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LS51;->g:LQp0;

    iget-object p1, p1, LQp0;->b:LsD1;

    new-instance v1, LR51;

    iget-object v3, p0, LS51;->h:Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;

    const/4 v4, 0x0

    invoke-direct {v1, v3, v4}, LR51;-><init>(Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;LyF;)V

    iput v2, p0, LS51;->f:I

    invoke-static {p1, v1, p0}, LC90;->s(Ly90;Lkotlin/jvm/functions/Function2;LP32;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

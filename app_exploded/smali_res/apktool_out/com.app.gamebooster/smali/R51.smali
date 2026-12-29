.class public final LR51;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;


# direct methods
.method public constructor <init>(Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;LyF;)V
    .locals 0

    iput-object p1, p0, LR51;->g:Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LR51;

    iget-object v1, p0, LR51;->g:Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;

    invoke-direct {v0, v1, p2}, LR51;-><init>(Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;LyF;)V

    iput-object p1, v0, LR51;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LPp0;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LR51;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LR51;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LR51;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, LR51;->f:Ljava/lang/Object;

    check-cast v0, LPp0;

    sget-object v1, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    instance-of p1, v0, LOp0;

    iget-object v1, p0, LR51;->g:Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;

    if-eqz p1, :cond_0

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    check-cast v0, LOp0;

    iget-object v0, v0, LOp0;->a:Ljava/lang/String;

    const-string v2, "metricsJson"

    invoke-interface {p1, v2, v0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v1, p1}, Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;->access$emitOnIcmpPingUpdate(Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;Lcom/facebook/react/bridge/ReadableMap;)V

    goto :goto_0

    :cond_0
    instance-of p1, v0, LNp0;

    if-eqz p1, :cond_1

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    check-cast v0, LNp0;

    iget-object v2, v0, LNp0;->a:Ljava/lang/String;

    const-string v3, "code"

    invoke-interface {p1, v3, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, "message"

    iget-object v0, v0, LNp0;->b:Ljava/lang/String;

    invoke-interface {p1, v2, v0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v1, p1}, Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;->access$emitOnIcmpPingError(Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;Lcom/facebook/react/bridge/ReadableMap;)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method

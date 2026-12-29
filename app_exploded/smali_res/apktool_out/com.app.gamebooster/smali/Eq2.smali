.class public final LEq2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f:LNq2;


# direct methods
.method public constructor <init>(LNq2;LyF;)V
    .locals 0

    iput-object p1, p0, LEq2;->f:LNq2;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 2

    new-instance v0, LEq2;

    iget-object v1, p0, LEq2;->f:LNq2;

    invoke-direct {v0, v1, p1}, LEq2;-><init>(LNq2;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LEq2;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LEq2;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LEq2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LEq2;->f:LNq2;

    iget-object p1, p1, LNq2;->a:Lnq2;

    check-cast p1, Lcom/app/gamebooster/SoftrouterService;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p1, LZI;->b:Lcom/facebook/react/bridge/ReactApplicationContext;

    const-string v0, "onConnectionLost"

    invoke-static {p1, v0}, Lcom/app/gamebooster/BridgeModule;->sendEvent(Lcom/facebook/react/bridge/ReactContext;Ljava/lang/String;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

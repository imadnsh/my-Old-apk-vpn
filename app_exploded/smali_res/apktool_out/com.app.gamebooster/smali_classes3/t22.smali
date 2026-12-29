.class public final Lt22;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:Lfp0;


# direct methods
.method public constructor <init>(Lfp0;)V
    .locals 0

    iput-object p1, p0, Lt22;->i:Lfp0;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    check-cast p1, LHo0;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LBv1;

    iget-object v1, p0, Lt22;->i:Lfp0;

    check-cast v1, LAv1;

    iget-object v2, v1, LAv1;->c:LCv1;

    new-instance v3, LCv1;

    invoke-virtual {v1}, Li22;->a()Ljava/lang/String;

    move-result-object v4

    iget-object v5, v1, Li22;->a:Lx22;

    invoke-virtual {v5}, Lx22;->getAddress()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5}, Lx22;->getOptedIn()Z

    move-result v7

    if-eqz v7, :cond_0

    invoke-virtual {v5}, Lx22;->getStatus()LK22;

    move-result-object v7

    sget-object v8, LK22;->NO_PERMISSION:LK22;

    if-eq v7, v8, :cond_0

    invoke-virtual {v5}, Lx22;->getRemoteDisabledReason()I

    move-result v5

    if-nez v5, :cond_0

    const/4 v5, 0x1

    goto :goto_0

    :cond_0
    const/4 v5, 0x0

    :goto_0
    invoke-direct {v3, v4, v6, v5}, LCv1;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    iput-object v3, v1, LAv1;->c:LCv1;

    invoke-direct {v0, v2, v3}, LBv1;-><init>(LCv1;LCv1;)V

    invoke-interface {p1, v0}, LHo0;->onPushSubscriptionChange(LBv1;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.class public final LOl0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:LYs0;


# direct methods
.method public constructor <init>(LYs0;)V
    .locals 0

    iput-object p1, p0, LOl0;->i:LYs0;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    check-cast p1, LDm0;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LPt0;

    iget-object v0, p1, LPt0;->z:Ljava/util/LinkedHashSet;

    const-string v1, "message"

    iget-object v2, p0, LOl0;->i:LYs0;

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v2, LYs0;->a:Ljava/lang/String;

    iget-object v3, p1, LPt0;->v:LF20;

    invoke-virtual {v3}, LF20;->c()Z

    move-result v4

    if-eqz v4, :cond_0

    new-instance v4, LWt0;

    invoke-direct {v4, v2}, LWt0;-><init>(LYs0;)V

    invoke-virtual {v3, v4}, LF20;->b(Lkotlin/jvm/functions/Function1;)V

    goto :goto_0

    :cond_0
    const-string v3, "InAppMessagesManager.onMessageWasDisplayed: inAppMessageLifecycleHandler is null"

    invoke-static {v3}, LPS0;->f(Ljava/lang/String;)V

    :goto_0
    iget-boolean v3, v2, LYs0;->k:Z

    if-eqz v3, :cond_1

    goto :goto_1

    :cond_1
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    goto :goto_1

    :cond_2
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    sget-object v0, LWs0;->a:LWs0;

    iget-object v1, p1, LPt0;->q:LYm0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2, v1}, LWs0;->a(LYs0;LYm0;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_3

    goto :goto_1

    :cond_3
    new-instance v1, LXt0;

    const/4 v3, 0x0

    invoke-direct {v1, p1, v0, v2, v3}, LXt0;-><init>(LPt0;Ljava/lang/String;LYs0;LyF;)V

    const/4 p1, 0x1

    invoke-static {v1, p1}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.class public final LQl0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:LYs0;


# direct methods
.method public constructor <init>(LYs0;)V
    .locals 0

    iput-object p1, p0, LQl0;->i:LYs0;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, LDm0;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LPt0;

    const-string v0, "message"

    iget-object v1, p0, LQl0;->i:LYs0;

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p1, LPt0;->v:LF20;

    invoke-virtual {p1}, LF20;->c()Z

    move-result v0

    if-nez v0, :cond_0

    const-string p1, "InAppMessagesManager.onMessageWillDisplay: inAppMessageLifecycleHandler is null"

    invoke-static {p1}, LPS0;->f(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    new-instance v0, LZt0;

    invoke-direct {v0, v1}, LZt0;-><init>(LYs0;)V

    invoke-virtual {p1, v0}, LF20;->b(Lkotlin/jvm/functions/Function1;)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

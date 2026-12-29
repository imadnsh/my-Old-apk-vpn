.class public interface abstract Lcom/ironsource/Wf;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/Wf$a;
    }
.end annotation


# virtual methods
.method public a(Ljava/lang/Object;JLkotlin/jvm/functions/Function1;)Lcom/ironsource/Wf$a;
    .locals 1
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lcom/ironsource/Jb;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;J",
            "Lkotlin/jvm/functions/Function1;",
            ")",
            "Lcom/ironsource/Wf$a;"
        }
    .end annotation

    const-string v0, "owner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "block"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {p1, p4}, Lcom/ironsource/Xf;->a(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Runnable;

    move-result-object p1

    invoke-interface {p0, p1, p2, p3}, Lcom/ironsource/Wf;->b(Ljava/lang/Runnable;J)Lcom/ironsource/Wf$a;

    move-result-object p1

    return-object p1
.end method

.method public abstract a(Ljava/lang/Runnable;J)Lcom/ironsource/Wf$a;
.end method

.method public abstract b(Ljava/lang/Runnable;J)Lcom/ironsource/Wf$a;
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lcom/ironsource/Jb;
        .end annotation
    .end param
.end method

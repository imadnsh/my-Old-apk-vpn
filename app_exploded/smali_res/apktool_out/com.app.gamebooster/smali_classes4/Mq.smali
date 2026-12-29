.class public final LMq;
.super Lsl;
.source "SourceFile"


# instance fields
.field public a:Lnu;

.field public b:Lkotlin/jvm/functions/Function1;


# virtual methods
.method public final a()V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, LMq;->b:Lkotlin/jvm/functions/Function1;

    iput-object v0, p0, LMq;->a:Lnu;

    return-void
.end method

.method public final b(Ljava/lang/Throwable;)V
    .locals 1

    iget-object v0, p0, LMq;->a:Lnu;

    if-eqz v0, :cond_0

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    invoke-virtual {v0, p1}, Lnu;->resumeWith(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

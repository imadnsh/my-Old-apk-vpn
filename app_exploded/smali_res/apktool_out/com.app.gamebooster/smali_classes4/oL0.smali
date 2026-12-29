.class public abstract LoL0;
.super LlL0;
.source "SourceFile"


# virtual methods
.method public n(Lo41;Ljava/util/ArrayList;)V
    .locals 0

    const-string p2, "name"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final p()LhK0;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final s(LwF1;Ljava/util/ArrayList;LtI0;Ljava/util/List;)LkL0;
    .locals 1

    const-string v0, "method"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, LkL0;

    sget-object v0, Ls00;->a:Ls00;

    invoke-direct {p1, p3, p4, p2, v0}, LkL0;-><init>(LtI0;Ljava/util/List;Ljava/util/ArrayList;Ljava/util/List;)V

    return-object p1
.end method

.class public final Lx91;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final b:LTs;


# direct methods
.method public synthetic constructor <init>(LTs;I)V
    .locals 0

    iput p2, p0, Lx91;->a:I

    iput-object p1, p0, Lx91;->b:LTs;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iget v0, p0, Lx91;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ly91;

    const-string v0, "<destruct>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, Ly91;->a:Lkx;

    iget-object p1, p1, Ly91;->b:Ljava/util/List;

    iget-boolean v1, v0, Lkx;->c:Z

    if-nez v1, :cond_2

    invoke-virtual {v0}, Lkx;->e()Lkx;

    move-result-object v1

    iget-object v2, p0, Lx91;->b:LTs;

    if-eqz v1, :cond_0

    move-object v3, p1

    check-cast v3, Ljava/lang/Iterable;

    invoke-static {v3}, Ltz;->N0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v3

    invoke-virtual {v2, v1, v3}, LTs;->W(Lkx;Ljava/util/List;)Ldx;

    move-result-object v1

    :goto_0
    move-object v5, v1

    goto :goto_1

    :cond_0
    iget-object v1, v2, LTs;->d:Ljava/lang/Object;

    check-cast v1, LsR0;

    iget-object v3, v0, Lkx;->a:LRc0;

    invoke-virtual {v1, v3}, LsR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lpx;

    goto :goto_0

    :goto_1
    invoke-virtual {v0}, Lkx;->g()Z

    move-result v7

    new-instance v3, Lz91;

    iget-object v1, v2, LTs;->b:Ljava/lang/Object;

    move-object v4, v1

    check-cast v4, LyR0;

    invoke-virtual {v0}, Lkx;->f()Lo41;

    move-result-object v6

    invoke-static {p1}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    :goto_2
    move v8, p1

    goto :goto_3

    :cond_1
    const/4 p1, 0x0

    goto :goto_2

    :goto_3
    invoke-direct/range {v3 .. v8}, Lz91;-><init>(LyR0;Lpx;Lo41;ZI)V

    return-object v3

    :cond_2
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unresolved local class: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_0
    check-cast p1, LRc0;

    const-string v0, "fqName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lu00;

    iget-object v1, p0, Lx91;->b:LTs;

    iget-object v1, v1, LTs;->c:Ljava/lang/Object;

    check-cast v1, Ls11;

    const/4 v2, 0x0

    invoke-direct {v0, v1, p1, v2}, Lu00;-><init>(Ls11;LRc0;I)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

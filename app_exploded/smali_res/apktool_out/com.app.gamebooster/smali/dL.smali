.class public final LdL;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:LPL;


# direct methods
.method public synthetic constructor <init>(LPL;I)V
    .locals 0

    iput p2, p0, LdL;->i:I

    iput-object p1, p0, LdL;->j:LPL;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget v0, p0, LdL;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    move-object p2, p1

    check-cast p2, LfC;

    invoke-virtual {p2}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, LfC;->R()V

    goto :goto_1

    :cond_1
    :goto_0
    sget-object p2, Le11;->a:Le11;

    sget-object v0, LNL;->d:Ltk1;

    invoke-static {p2, v0}, LH02;->G(Lh11;Lrk1;)Lh11;

    move-result-object p2

    iget-object v0, p0, LdL;->j:LPL;

    move-object v1, v0

    check-cast v1, LQL;

    invoke-virtual {v1}, LQL;->a()I

    move-result v1

    check-cast p1, LfC;

    invoke-virtual {p1, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_2

    sget-object v2, LWB;->a:LZ81;

    if-ne v3, v2, :cond_3

    :cond_2
    new-instance v3, LeL;

    const/4 v2, 0x0

    invoke-direct {v3, v0, v2}, LeL;-><init>(LPL;I)V

    invoke-virtual {p1, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_3
    check-cast v3, Lkotlin/jvm/functions/Function1;

    const/4 v0, 0x6

    invoke-static {p2, v1, v3, p1, v0}, LNL;->e(Lh11;ILkotlin/jvm/functions/Function1;LXB;I)V

    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_5

    move-object p2, p1

    check-cast p2, LfC;

    invoke-virtual {p2}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_2

    :cond_4
    invoke-virtual {p2}, LfC;->R()V

    goto :goto_3

    :cond_5
    :goto_2
    sget-object p2, LXK;->a:LXK;

    iget-object v0, p0, LdL;->j:LPL;

    check-cast v0, LQL;

    invoke-virtual {v0}, LQL;->a()I

    move-result v0

    sget-object v1, Le11;->a:Le11;

    sget-object v2, LNL;->e:Ltk1;

    invoke-static {v1, v2}, LH02;->G(Lh11;Lrk1;)Lh11;

    move-result-object v1

    const/16 v2, 0x1b0

    invoke-virtual {p2, v1, p1, v0, v2}, LXK;->b(Lh11;LXB;II)V

    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.class public final LJg0;
.super LP32;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic f:I

.field public g:I

.field public synthetic h:Ljava/lang/Object;

.field public synthetic i:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILyF;)V
    .locals 1

    .line 1
    const/4 v0, 0x3

    iput v0, p0, LJg0;->f:I

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;LyF;I)V
    .locals 0

    .line 2
    iput p3, p0, LJg0;->f:I

    iput-object p1, p0, LJg0;->i:Ljava/lang/Object;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LJg0;->f:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LA90;

    check-cast p2, [Ljava/lang/Object;

    check-cast p3, LyF;

    new-instance v0, LJg0;

    const/4 v1, 0x3

    invoke-direct {v0, v1, p3}, LJg0;-><init>(ILyF;)V

    iput-object p1, v0, LJg0;->h:Ljava/lang/Object;

    iput-object p2, v0, LJg0;->i:Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    invoke-virtual {v0, p1}, LJg0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_0
    check-cast p1, LDr1;

    check-cast p2, Lsd1;

    iget-wide v0, p2, Lsd1;->a:J

    check-cast p3, LyF;

    new-instance p2, LJg0;

    iget-object v0, p0, LJg0;->i:Ljava/lang/Object;

    check-cast v0, LV31;

    const/4 v1, 0x2

    invoke-direct {p2, v0, p3, v1}, LJg0;-><init>(Ljava/lang/Object;LyF;I)V

    iput-object p1, p2, LJg0;->h:Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    invoke-virtual {p2, p1}, LJg0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_1
    check-cast p1, LvR1;

    check-cast p2, LVg;

    check-cast p3, LyF;

    new-instance p1, LJg0;

    iget-object v0, p0, LJg0;->i:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    const/4 v1, 0x1

    invoke-direct {p1, v0, p3, v1}, LJg0;-><init>(Ljava/lang/Object;LyF;I)V

    iput-object p2, p1, LJg0;->h:Ljava/lang/Object;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LJg0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_2
    check-cast p1, LvR1;

    check-cast p2, LVg;

    check-cast p3, LyF;

    new-instance p1, LJg0;

    iget-object v0, p0, LJg0;->i:Ljava/lang/Object;

    check-cast v0, Landroid/os/Bundle;

    const/4 v1, 0x0

    invoke-direct {p1, v0, p3, v1}, LJg0;-><init>(Ljava/lang/Object;LyF;I)V

    iput-object p2, p1, LJg0;->h:Ljava/lang/Object;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LJg0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget v0, p0, LJg0;->f:I

    packed-switch v0, :pswitch_data_0

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LJg0;->g:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LJg0;->h:Ljava/lang/Object;

    check-cast p1, LA90;

    iget-object v1, p0, LJg0;->i:Ljava/lang/Object;

    check-cast v1, [Ljava/lang/Object;

    check-cast v1, [LwE;

    array-length v3, v1

    const/4 v4, 0x0

    :goto_0
    sget-object v5, LuE;->a:LuE;

    if-ge v4, v3, :cond_3

    aget-object v6, v1, v4

    invoke-static {v6, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_2

    goto :goto_1

    :cond_2
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_3
    const/4 v6, 0x0

    :goto_1
    if-nez v6, :cond_4

    goto :goto_2

    :cond_4
    move-object v5, v6

    :goto_2
    iput v2, p0, LJg0;->g:I

    invoke-interface {p1, v5, p0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    goto :goto_4

    :cond_5
    :goto_3
    sget-object v0, LTi2;->a:LTi2;

    :goto_4
    return-object v0

    :pswitch_0
    iget-object v0, p0, LJg0;->i:Ljava/lang/Object;

    check-cast v0, LV31;

    iget-object v1, p0, LJg0;->h:Ljava/lang/Object;

    check-cast v1, LDr1;

    sget-object v2, LTG;->a:LTG;

    iget v3, p0, LJg0;->g:I

    const/4 v4, 0x1

    if-eqz v3, :cond_7

    if-ne v3, v4, :cond_6

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_5

    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v0, p1}, LV31;->setValue(Ljava/lang/Object;)V

    const/4 p1, 0x0

    iput-object p1, p0, LJg0;->h:Ljava/lang/Object;

    iput v4, p0, LJg0;->g:I

    invoke-virtual {v1, p0}, LDr1;->j(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v2, :cond_8

    goto :goto_6

    :cond_8
    :goto_5
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {v0, p1}, LV31;->setValue(Ljava/lang/Object;)V

    sget-object v2, LTi2;->a:LTi2;

    :goto_6
    return-object v2

    :pswitch_1
    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LJg0;->g:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x1

    if-eqz v1, :cond_a

    if-ne v1, v3, :cond_9

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_8

    :cond_9
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_a
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LJg0;->h:Ljava/lang/Object;

    check-cast p1, LVg;

    iget-object v1, p0, LJg0;->i:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iput v3, p0, LJg0;->g:I

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v3, LMg;

    invoke-direct {v3, v1}, LMg;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v3, p0}, LVg;->e(Ljava/lang/Object;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_b

    goto :goto_7

    :cond_b
    move-object p1, v2

    :goto_7
    if-ne p1, v0, :cond_c

    goto :goto_9

    :cond_c
    :goto_8
    move-object v0, v2

    :goto_9
    return-object v0

    :pswitch_2
    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LJg0;->g:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x1

    if-eqz v1, :cond_f

    if-ne v1, v3, :cond_e

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :cond_d
    move-object v0, v2

    goto :goto_b

    :cond_e
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_f
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LJg0;->h:Ljava/lang/Object;

    check-cast p1, LVg;

    iget-object v1, p0, LJg0;->i:Ljava/lang/Object;

    check-cast v1, Landroid/os/Bundle;

    iput v3, p0, LJg0;->g:I

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v3, LNg;

    invoke-direct {v3, v1}, LNg;-><init>(Landroid/os/Bundle;)V

    invoke-virtual {p1, v3, p0}, LVg;->e(Ljava/lang/Object;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_10

    goto :goto_a

    :cond_10
    move-object p1, v2

    :goto_a
    if-ne p1, v0, :cond_d

    :goto_b
    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

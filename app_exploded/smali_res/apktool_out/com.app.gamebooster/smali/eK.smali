.class public final LeK;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA90;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LA90;


# direct methods
.method public synthetic constructor <init>(LA90;I)V
    .locals 0

    iput p2, p0, LeK;->a:I

    iput-object p1, p0, LeK;->b:LA90;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ly90;LyF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p2, Lda0;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lda0;

    iget v1, v0, Lda0;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lda0;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, Lda0;

    invoke-direct {v0, p0, p2}, Lda0;-><init>(LeK;LyF;)V

    :goto_0
    iget-object p2, v0, Lda0;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lda0;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iput v3, v0, Lda0;->h:I

    iget-object p2, p0, LeK;->b:LA90;

    invoke-static {v0, p1, p2}, LC90;->w(LAF;Ly90;LA90;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;
    .locals 4

    iget v0, p0, LeK;->a:I

    packed-switch v0, :pswitch_data_0

    instance-of v0, p2, LUn1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LUn1;

    iget v1, v0, LUn1;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LUn1;->g:I

    goto :goto_0

    :cond_0
    new-instance v0, LUn1;

    invoke-direct {v0, p0, p2}, LUn1;-><init>(LeK;LyF;)V

    :goto_0
    iget-object p2, v0, LUn1;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LUn1;->g:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    instance-of p2, p1, Lhq2;

    if-eqz p2, :cond_3

    iput v3, v0, LUn1;->g:I

    iget-object p2, p0, LeK;->b:LA90;

    invoke-interface {p2, p1, v0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    goto :goto_2

    :cond_3
    :goto_1
    sget-object v1, LTi2;->a:LTi2;

    :goto_2
    return-object v1

    :pswitch_0
    instance-of v0, p2, Loa0;

    if-eqz v0, :cond_4

    move-object v0, p2

    check-cast v0, Loa0;

    iget v1, v0, Loa0;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_4

    sub-int/2addr v1, v2

    iput v1, v0, Loa0;->g:I

    goto :goto_3

    :cond_4
    new-instance v0, Loa0;

    invoke-direct {v0, p0, p2}, Loa0;-><init>(LeK;LyF;)V

    :goto_3
    iget-object p2, v0, Loa0;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Loa0;->g:I

    const/4 v3, 0x1

    if-eqz v2, :cond_6

    if-ne v2, v3, :cond_5

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_4

    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    if-eqz p1, :cond_7

    iput v3, v0, Loa0;->g:I

    iget-object p2, p0, LeK;->b:LA90;

    invoke-interface {p2, p1, v0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_7

    goto :goto_5

    :cond_7
    :goto_4
    sget-object v1, LTi2;->a:LTi2;

    :goto_5
    return-object v1

    :pswitch_1
    check-cast p1, Ly90;

    invoke-virtual {p0, p1, p2}, LeK;->a(Ly90;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_2
    instance-of v0, p2, LdK;

    if-eqz v0, :cond_8

    move-object v0, p2

    check-cast v0, LdK;

    iget v1, v0, LdK;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_8

    sub-int/2addr v1, v2

    iput v1, v0, LdK;->g:I

    goto :goto_6

    :cond_8
    new-instance v0, LdK;

    invoke-direct {v0, p0, p2}, LdK;-><init>(LeK;LyF;)V

    :goto_6
    iget-object p2, v0, LdK;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LdK;->g:I

    const/4 v3, 0x1

    if-eqz v2, :cond_a

    if-ne v2, v3, :cond_9

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_7

    :cond_9
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_a
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    check-cast p1, Lb02;

    instance-of p2, p1, LdD1;

    if-nez p2, :cond_f

    instance-of p2, p1, LtJ;

    if-eqz p2, :cond_c

    check-cast p1, LtJ;

    iget-object p1, p1, LtJ;->b:Ljava/lang/Object;

    iput v3, v0, LdK;->g:I

    iget-object p2, p0, LeK;->b:LA90;

    invoke-interface {p2, p1, v0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_b

    goto :goto_8

    :cond_b
    :goto_7
    sget-object v1, LTi2;->a:LTi2;

    :goto_8
    return-object v1

    :cond_c
    instance-of p2, p1, LV70;

    if-eqz p2, :cond_d

    goto :goto_9

    :cond_d
    instance-of v3, p1, LGi2;

    :goto_9
    if-eqz v3, :cond_e

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_e
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_f
    check-cast p1, LdD1;

    iget-object p1, p1, LdD1;->b:Ljava/lang/Throwable;

    throw p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

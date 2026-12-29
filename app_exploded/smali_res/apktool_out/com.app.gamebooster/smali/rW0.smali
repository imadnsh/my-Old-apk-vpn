.class public final LrW0;
.super Ll0;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LrW0;->a:I

    iput-object p1, p0, LrW0;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(I)LoW0;
    .locals 3

    iget-object v0, p0, LrW0;->b:Ljava/lang/Object;

    check-cast v0, LsW0;

    iget-object v0, v0, LsW0;->a:Ljava/util/regex/Matcher;

    invoke-virtual {v0, p1}, Ljava/util/regex/Matcher;->start(I)I

    move-result v1

    invoke-virtual {v0, p1}, Ljava/util/regex/Matcher;->end(I)I

    move-result v2

    invoke-static {v1, v2}, Lfk0;->w0(II)LBx0;

    move-result-object v1

    iget v2, v1, Lzx0;->a:I

    if-ltz v2, :cond_0

    new-instance v2, LoW0;

    invoke-virtual {v0, p1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object p1

    const-string v0, "group(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v2, p1, v1}, LoW0;-><init>(Ljava/lang/String;LBx0;)V

    return-object v2

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final contains(Ljava/lang/Object;)Z
    .locals 1

    iget v0, p0, LrW0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LrW0;->b:Ljava/lang/Object;

    check-cast v0, Ltn1;

    invoke-virtual {v0, p1}, Ln1;->containsValue(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :pswitch_0
    if-nez p1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    instance-of v0, p1, LoW0;

    :goto_0
    if-nez v0, :cond_1

    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    check-cast p1, LoW0;

    invoke-super {p0, p1}, Ll0;->contains(Ljava/lang/Object;)Z

    move-result p1

    :goto_1
    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final getSize()I
    .locals 1

    iget v0, p0, LrW0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LrW0;->b:Ljava/lang/Object;

    check-cast v0, Ltn1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, v0, Ltn1;->b:I

    return v0

    :pswitch_0
    iget-object v0, p0, LrW0;->b:Ljava/lang/Object;

    check-cast v0, LsW0;

    iget-object v0, v0, LsW0;->a:Ljava/util/regex/Matcher;

    invoke-virtual {v0}, Ljava/util/regex/Matcher;->groupCount()I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    return v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public isEmpty()Z
    .locals 1

    iget v0, p0, LrW0;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ll0;->isEmpty()Z

    move-result v0

    return v0

    :pswitch_0
    const/4 v0, 0x0

    return v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 7

    iget v0, p0, LrW0;->a:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, LAn1;

    iget-object v1, p0, LrW0;->b:Ljava/lang/Object;

    check-cast v1, Ltn1;

    iget-object v1, v1, Ltn1;->a:LHe2;

    const/16 v2, 0x8

    new-array v3, v2, [LIe2;

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v2, :cond_0

    new-instance v5, LJe2;

    const/4 v6, 0x2

    invoke-direct {v5, v6}, LJe2;-><init>(I)V

    aput-object v5, v3, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_0
    invoke-direct {v0, v1, v3}, Lun1;-><init>(LHe2;[LIe2;)V

    return-object v0

    :pswitch_0
    new-instance v0, LBx0;

    invoke-interface {p0}, Ljava/util/Collection;->size()I

    move-result v1

    const/4 v2, 0x1

    sub-int/2addr v1, v2

    const/4 v3, 0x0

    invoke-direct {v0, v3, v1, v2}, Lzx0;-><init>(III)V

    invoke-static {v0}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object v0

    new-instance v1, LjV0;

    invoke-direct {v1, p0, v2}, LjV0;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0, v1}, LuQ1;->o0(LpQ1;Lkotlin/jvm/functions/Function1;)LPd2;

    move-result-object v0

    new-instance v1, LOd2;

    invoke-direct {v1, v0}, LOd2;-><init>(LPd2;)V

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

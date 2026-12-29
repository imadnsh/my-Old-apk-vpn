.class public final LOV0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LyF0;


# instance fields
.field public final a:LyF0;

.field public final b:LyF0;

.field public final synthetic c:I

.field public final d:LCQ1;


# direct methods
.method public constructor <init>(LyF0;LyF0;B)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LOV0;->a:LyF0;

    .line 3
    iput-object p2, p0, LOV0;->b:LyF0;

    return-void
.end method

.method public constructor <init>(LyF0;LyF0;I)V
    .locals 3

    iput p3, p0, LOV0;->c:I

    packed-switch p3, :pswitch_data_0

    const/4 p3, 0x0

    .line 4
    invoke-direct {p0, p1, p2, p3}, LOV0;-><init>(LyF0;LyF0;B)V

    .line 5
    sget-object p3, LH12;->h:LH12;

    const/4 v0, 0x0

    new-array v0, v0, [LAQ1;

    new-instance v1, LMV0;

    const/4 v2, 0x0

    invoke-direct {v1, p1, p2, v2}, LMV0;-><init>(LyF0;LyF0;I)V

    const-string p1, "kotlin.collections.Map.Entry"

    invoke-static {p1, p3, v0, v1}, LGz0;->D(Ljava/lang/String;LQF0;[LAQ1;Lkotlin/jvm/functions/Function1;)LCQ1;

    move-result-object p1

    iput-object p1, p0, LOV0;->d:LCQ1;

    return-void

    :pswitch_0
    const/4 p3, 0x0

    .line 6
    invoke-direct {p0, p1, p2, p3}, LOV0;-><init>(LyF0;LyF0;B)V

    .line 7
    new-array p3, p3, [LAQ1;

    new-instance v0, LMV0;

    const/4 v1, 0x1

    invoke-direct {v0, p1, p2, v1}, LMV0;-><init>(LyF0;LyF0;I)V

    const-string p1, "kotlin.Pair"

    invoke-static {p1, p3, v0}, LGz0;->C(Ljava/lang/String;[LAQ1;Lkotlin/jvm/functions/Function1;)LCQ1;

    move-result-object p1

    iput-object p1, p0, LOV0;->d:LCQ1;

    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 7

    sget-object v0, Lrh0;->m:Ljava/lang/Object;

    const-string v1, "decoder"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, LyF0;->getDescriptor()LAQ1;

    move-result-object v1

    invoke-interface {p1, v1}, LGM;->c(LAQ1;)LkC;

    move-result-object p1

    move-object v2, v0

    move-object v3, v2

    :goto_0
    invoke-interface {p0}, LyF0;->getDescriptor()LAQ1;

    move-result-object v4

    invoke-interface {p1, v4}, LkC;->x(LAQ1;)I

    move-result v4

    const/4 v5, -0x1

    if-eq v4, v5, :cond_2

    const/4 v5, 0x0

    if-eqz v4, :cond_1

    const/4 v3, 0x1

    if-ne v4, v3, :cond_0

    invoke-interface {p0}, LyF0;->getDescriptor()LAQ1;

    move-result-object v4

    iget-object v6, p0, LOV0;->b:LyF0;

    invoke-interface {p1, v4, v3, v6, v5}, LkC;->z(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    goto :goto_0

    :cond_0
    new-instance p1, Lkotlinx/serialization/SerializationException;

    const-string v0, "Invalid index: "

    invoke-static {v4, v0}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-interface {p0}, LyF0;->getDescriptor()LAQ1;

    move-result-object v2

    const/4 v4, 0x0

    iget-object v6, p0, LOV0;->a:LyF0;

    invoke-interface {p1, v2, v4, v6, v5}, LkC;->z(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    goto :goto_0

    :cond_2
    if-eq v2, v0, :cond_4

    if-eq v3, v0, :cond_3

    iget v0, p0, LOV0;->c:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, Lkotlin/Pair;

    invoke-direct {v0, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_1

    :pswitch_0
    new-instance v0, LNV0;

    invoke-direct {v0, v2, v3}, LNV0;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_1
    invoke-interface {p1, v1}, LkC;->b(LAQ1;)V

    return-object v0

    :cond_3
    new-instance p1, Lkotlinx/serialization/SerializationException;

    const-string v0, "Element \'value\' is missing"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    new-instance p1, Lkotlinx/serialization/SerializationException;

    const-string v0, "Element \'key\' is missing"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final getDescriptor()LAQ1;
    .locals 1

    iget v0, p0, LOV0;->c:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LOV0;->d:LCQ1;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LOV0;->d:LCQ1;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 4

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, LyF0;->getDescriptor()LAQ1;

    move-result-object v0

    invoke-interface {p1, v0}, LI00;->c(LAQ1;)LlC;

    move-result-object p1

    invoke-interface {p0}, LyF0;->getDescriptor()LAQ1;

    move-result-object v0

    iget v1, p0, LOV0;->c:I

    packed-switch v1, :pswitch_data_0

    move-object v1, p2

    check-cast v1, Lkotlin/Pair;

    const-string v2, "<this>"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v1, Lkotlin/Pair;->a:Ljava/lang/Object;

    goto :goto_0

    :pswitch_0
    move-object v1, p2

    check-cast v1, Ljava/util/Map$Entry;

    const-string v2, "<this>"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    :goto_0
    const/4 v2, 0x0

    iget-object v3, p0, LOV0;->a:LyF0;

    invoke-interface {p1, v0, v2, v3, v1}, LlC;->k(LAQ1;ILyF0;Ljava/lang/Object;)V

    invoke-interface {p0}, LyF0;->getDescriptor()LAQ1;

    move-result-object v0

    iget v1, p0, LOV0;->c:I

    packed-switch v1, :pswitch_data_1

    check-cast p2, Lkotlin/Pair;

    const-string v1, "<this>"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p2, Lkotlin/Pair;->b:Ljava/lang/Object;

    goto :goto_1

    :pswitch_1
    check-cast p2, Ljava/util/Map$Entry;

    const-string v1, "<this>"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p2

    :goto_1
    const/4 v1, 0x1

    iget-object v2, p0, LOV0;->b:LyF0;

    invoke-interface {p1, v0, v1, v2, p2}, LlC;->k(LAQ1;ILyF0;Ljava/lang/Object;)V

    invoke-interface {p0}, LyF0;->getDescriptor()LAQ1;

    move-result-object p2

    invoke-interface {p1, p2}, LlC;->b(LAQ1;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_1
    .end packed-switch
.end method

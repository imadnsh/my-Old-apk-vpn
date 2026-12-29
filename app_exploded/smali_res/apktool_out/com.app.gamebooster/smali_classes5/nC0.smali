.class public LnC0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LVB0;
.implements LI00;
.implements LlC;


# instance fields
.field public final a:Ljava/util/ArrayList;

.field public final b:LtB0;

.field public final c:Lkotlin/jvm/functions/Function1;

.field public final d:LEB0;

.field public e:Ljava/lang/String;

.field public f:Ljava/lang/String;

.field public final synthetic g:I

.field public h:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LtB0;Lkotlin/jvm/functions/Function1;C)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    iput-object p3, p0, LnC0;->a:Ljava/util/ArrayList;

    .line 3
    iput-object p1, p0, LnC0;->b:LtB0;

    .line 4
    iput-object p2, p0, LnC0;->c:Lkotlin/jvm/functions/Function1;

    .line 5
    iget-object p1, p1, LtB0;->a:LEB0;

    .line 6
    iput-object p1, p0, LnC0;->d:LEB0;

    return-void
.end method

.method public constructor <init>(LtB0;Lkotlin/jvm/functions/Function1;I)V
    .locals 0

    iput p3, p0, LnC0;->g:I

    packed-switch p3, :pswitch_data_0

    const-string p3, "json"

    invoke-static {p1, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p3, "nodeConsumer"

    invoke-static {p2, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p3, 0x0

    .line 7
    invoke-direct {p0, p1, p2, p3}, LnC0;-><init>(LtB0;Lkotlin/jvm/functions/Function1;C)V

    .line 8
    const-string p1, "primitive"

    .line 9
    iget-object p2, p0, LnC0;->a:Ljava/util/ArrayList;

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    .line 10
    :pswitch_0
    const-string p3, "json"

    invoke-static {p1, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p3, "nodeConsumer"

    invoke-static {p2, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p3, 0x0

    .line 11
    invoke-direct {p0, p1, p2, p3}, LnC0;-><init>(LtB0;Lkotlin/jvm/functions/Function1;C)V

    .line 12
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LnC0;->h:Ljava/lang/Object;

    return-void

    .line 13
    :pswitch_1
    const-string p3, "json"

    invoke-static {p1, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p3, "nodeConsumer"

    invoke-static {p2, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p3, 0x0

    .line 14
    invoke-direct {p0, p1, p2, p3}, LnC0;-><init>(LtB0;Lkotlin/jvm/functions/Function1;C)V

    .line 15
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LnC0;->h:Ljava/lang/Object;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final A(C)V
    .locals 2

    invoke-virtual {p0}, LnC0;->M()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const-string v1, "tag"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LQB0;->b(Ljava/lang/String;)LkC0;

    move-result-object p1

    invoke-virtual {p0, p1, v0}, LnC0;->N(LOB0;Ljava/lang/String;)V

    return-void
.end method

.method public final B(IILAQ1;)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p3, p1}, LnC0;->L(LAQ1;I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-static {p2}, LQB0;->a(Ljava/lang/Number;)LkC0;

    move-result-object p2

    invoke-virtual {p0, p2, p1}, LnC0;->N(LOB0;Ljava/lang/String;)V

    return-void
.end method

.method public final C(LOr1;IC)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LnC0;->L(LAQ1;I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p3}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, LQB0;->b(Ljava/lang/String;)LkC0;

    move-result-object p2

    invoke-virtual {p0, p2, p1}, LnC0;->N(LOB0;Ljava/lang/String;)V

    return-void
.end method

.method public final D(I)V
    .locals 2

    invoke-virtual {p0}, LnC0;->M()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const-string v1, "tag"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {p1}, LQB0;->a(Ljava/lang/Number;)LkC0;

    move-result-object p1

    invoke-virtual {p0, p1, v0}, LnC0;->N(LOB0;Ljava/lang/String;)V

    return-void
.end method

.method public final E(Ljava/lang/String;)V
    .locals 2

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LnC0;->M()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const-string v1, "tag"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, LQB0;->b(Ljava/lang/String;)LkC0;

    move-result-object p1

    invoke-virtual {p0, p1, v0}, LnC0;->N(LOB0;Ljava/lang/String;)V

    return-void
.end method

.method public final F(LAQ1;IF)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LnC0;->L(LAQ1;I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1, p3}, LnC0;->I(Ljava/lang/Object;F)V

    return-void
.end method

.method public final G(LAQ1;ILyF0;Ljava/lang/Object;)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "serializer"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LnC0;->L(LAQ1;I)Ljava/lang/String;

    move-result-object p1

    iget-object p2, p0, LnC0;->a:Ljava/util/ArrayList;

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static {p0, p3, p4}, LyB2;->q(LI00;LyF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final H(Ljava/lang/Object;D)V
    .locals 1

    check-cast p1, Ljava/lang/String;

    const-string v0, "tag"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p2, p3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-static {v0}, LQB0;->a(Ljava/lang/Number;)LkC0;

    move-result-object v0

    invoke-virtual {p0, v0, p1}, LnC0;->N(LOB0;Ljava/lang/String;)V

    iget-object v0, p0, LnC0;->d:LEB0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2, p3}, Ljava/lang/Double;->isInfinite(D)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p2, p3}, Ljava/lang/Double;->isNaN(D)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-static {p2, p3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p2

    invoke-virtual {p0}, LnC0;->K()LOB0;

    move-result-object p3

    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p3

    const-string v0, "output"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lkotlinx/serialization/json/internal/JsonEncodingException;

    invoke-static {p2, p1, p3}, Lfk0;->v0(Ljava/lang/Number;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lkotlinx/serialization/json/internal/JsonEncodingException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final I(Ljava/lang/Object;F)V
    .locals 2

    check-cast p1, Ljava/lang/String;

    const-string v0, "tag"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-static {v0}, LQB0;->a(Ljava/lang/Number;)LkC0;

    move-result-object v0

    invoke-virtual {p0, v0, p1}, LnC0;->N(LOB0;Ljava/lang/String;)V

    iget-object v0, p0, LnC0;->d:LEB0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2}, Ljava/lang/Float;->isInfinite(F)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p2}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p2

    invoke-virtual {p0}, LnC0;->K()LOB0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "output"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lkotlinx/serialization/json/internal/JsonEncodingException;

    invoke-static {p2, p1, v0}, Lfk0;->v0(Ljava/lang/Number;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, Lkotlinx/serialization/json/internal/JsonEncodingException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public final J(Ljava/lang/Object;LAQ1;)LI00;
    .locals 1

    check-cast p1, Ljava/lang/String;

    const-string v0, "tag"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "inlineDescriptor"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p2}, Ll12;->a(LAQ1;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance p2, Le1;

    invoke-direct {p2, p0, p1}, Le1;-><init>(LnC0;Ljava/lang/String;)V

    return-object p2

    :cond_0
    invoke-interface {p2}, LAQ1;->isInline()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, LQB0;->a:Low0;

    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Le1;

    invoke-direct {v0, p0, p1, p2}, Le1;-><init>(LnC0;Ljava/lang/String;LAQ1;)V

    return-object v0

    :cond_1
    iget-object p2, p0, LnC0;->a:Ljava/util/ArrayList;

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object p0
.end method

.method public K()LOB0;
    .locals 2

    iget v0, p0, LnC0;->g:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, LyB0;

    iget-object v1, p0, LnC0;->h:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    invoke-direct {v0, v1}, LyB0;-><init>(Ljava/util/List;)V

    return-object v0

    :pswitch_0
    new-instance v0, LfC0;

    iget-object v1, p0, LnC0;->h:Ljava/lang/Object;

    check-cast v1, Ljava/util/LinkedHashMap;

    invoke-direct {v0, v1}, LfC0;-><init>(Ljava/util/Map;)V

    return-object v0

    :pswitch_1
    iget-object v0, p0, LnC0;->h:Ljava/lang/Object;

    check-cast v0, LOB0;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final L(LAQ1;I)Ljava/lang/String;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, LnC0;->g:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "json"

    iget-object v1, p0, LnC0;->b:LtB0;

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1, p1}, LLV1;->N(LtB0;LAQ1;)V

    invoke-interface {p1, p2}, LAQ1;->f(I)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :pswitch_0
    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    :goto_0
    const-string p2, "nestedName"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p0, LnC0;->a:Ljava/util/ArrayList;

    invoke-static {p2}, Ltz;->b1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method

.method public final M()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, LnC0;->a:Ljava/util/ArrayList;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, LUv2;->H(Ljava/util/List;)I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :cond_0
    new-instance v0, Lkotlinx/serialization/SerializationException;

    const-string v1, "No tag in stack for requested element"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public N(LOB0;Ljava/lang/String;)V
    .locals 1

    iget v0, p0, LnC0;->g:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "key"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "element"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p2

    iget-object v0, p0, LnC0;->h:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0, p2, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    return-void

    :pswitch_0
    const-string v0, "key"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "element"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LnC0;->h:Ljava/lang/Object;

    check-cast v0, Ljava/util/LinkedHashMap;

    invoke-interface {v0, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :pswitch_1
    const-string v0, "key"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "element"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "primitive"

    if-ne p2, v0, :cond_1

    iget-object p2, p0, LnC0;->h:Ljava/lang/Object;

    check-cast p2, LOB0;

    if-nez p2, :cond_0

    iput-object p1, p0, LnC0;->h:Ljava/lang/Object;

    iget-object p2, p0, LnC0;->c:Lkotlin/jvm/functions/Function1;

    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Primitive element was already recorded. Does call to .encodeXxx happen more than once?"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "This output can only consume primitives with \'primitive\' tag"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final a()Lyj1;
    .locals 1

    iget-object v0, p0, LnC0;->b:LtB0;

    iget-object v0, v0, LtB0;->b:Lyj1;

    return-object v0
.end method

.method public final b(LAQ1;)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LnC0;->a:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_0

    invoke-virtual {p0}, LnC0;->M()Ljava/lang/Object;

    :cond_0
    iget-object p1, p0, LnC0;->c:Lkotlin/jvm/functions/Function1;

    invoke-virtual {p0}, LnC0;->K()LOB0;

    move-result-object v0

    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final c(LAQ1;)LlC;
    .locals 5

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LnC0;->a:Ljava/util/ArrayList;

    invoke-static {v0}, Ltz;->b1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    iget-object v0, p0, LnC0;->c:Lkotlin/jvm/functions/Function1;

    goto :goto_0

    :cond_0
    new-instance v0, Lk0;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, Lk0;-><init>(Ljava/lang/Object;I)V

    :goto_0
    invoke-interface {p1}, LAQ1;->b()LQF0;

    move-result-object v1

    sget-object v2, LH12;->g:LH12;

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    iget-object v3, p0, LnC0;->b:LtB0;

    if-nez v2, :cond_6

    instance-of v2, v1, Lgq1;

    if-eqz v2, :cond_1

    goto :goto_2

    :cond_1
    sget-object v2, LH12;->h:LH12;

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    const/4 v1, 0x0

    invoke-interface {p1, v1}, LAQ1;->h(I)LAQ1;

    move-result-object v1

    iget-object v2, v3, LtB0;->b:Lyj1;

    invoke-static {v1, v2}, LZo2;->a(LAQ1;Lyj1;)LAQ1;

    move-result-object v1

    invoke-interface {v1}, LAQ1;->b()LQF0;

    move-result-object v2

    instance-of v4, v2, LRr1;

    if-nez v4, :cond_4

    sget-object v4, LFQ1;->g:LFQ1;

    invoke-static {v2, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    goto :goto_1

    :cond_2
    iget-object v2, v3, LtB0;->a:LEB0;

    iget-boolean v2, v2, LEB0;->c:Z

    if-eqz v2, :cond_3

    new-instance v1, LnC0;

    const/4 v2, 0x2

    invoke-direct {v1, v3, v0, v2}, LnC0;-><init>(LtB0;Lkotlin/jvm/functions/Function1;I)V

    goto :goto_3

    :cond_3
    invoke-static {v1}, Lfk0;->d(LAQ1;)Lkotlinx/serialization/json/internal/JsonEncodingException;

    move-result-object p1

    throw p1

    :cond_4
    :goto_1
    new-instance v1, LyC0;

    const-string v2, "nodeConsumer"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v2, 0x1

    invoke-direct {v1, v3, v0, v2}, LnC0;-><init>(LtB0;Lkotlin/jvm/functions/Function1;I)V

    const/4 v0, 0x1

    iput-boolean v0, v1, LyC0;->j:Z

    goto :goto_3

    :cond_5
    new-instance v1, LnC0;

    const/4 v2, 0x1

    invoke-direct {v1, v3, v0, v2}, LnC0;-><init>(LtB0;Lkotlin/jvm/functions/Function1;I)V

    goto :goto_3

    :cond_6
    :goto_2
    new-instance v1, LnC0;

    const/4 v2, 0x2

    invoke-direct {v1, v3, v0, v2}, LnC0;-><init>(LtB0;Lkotlin/jvm/functions/Function1;I)V

    :goto_3
    iget-object v0, p0, LnC0;->e:Ljava/lang/String;

    if-eqz v0, :cond_a

    instance-of v2, v1, LyC0;

    if-eqz v2, :cond_8

    move-object v2, v1

    check-cast v2, LyC0;

    const-string v3, "key"

    invoke-static {v0}, LQB0;->b(Ljava/lang/String;)LkC0;

    move-result-object v0

    invoke-virtual {v2, v0, v3}, LyC0;->N(LOB0;Ljava/lang/String;)V

    iget-object v0, p0, LnC0;->f:Ljava/lang/String;

    if-nez v0, :cond_7

    invoke-interface {p1}, LAQ1;->i()Ljava/lang/String;

    move-result-object v0

    :cond_7
    invoke-static {v0}, LQB0;->b(Ljava/lang/String;)LkC0;

    move-result-object p1

    const-string v0, "value"

    invoke-virtual {v2, p1, v0}, LyC0;->N(LOB0;Ljava/lang/String;)V

    goto :goto_4

    :cond_8
    iget-object v2, p0, LnC0;->f:Ljava/lang/String;

    if-nez v2, :cond_9

    invoke-interface {p1}, LAQ1;->i()Ljava/lang/String;

    move-result-object v2

    :cond_9
    invoke-static {v2}, LQB0;->b(Ljava/lang/String;)LkC0;

    move-result-object p1

    invoke-virtual {v1, p1, v0}, LnC0;->N(LOB0;Ljava/lang/String;)V

    :goto_4
    const/4 p1, 0x0

    iput-object p1, p0, LnC0;->e:Ljava/lang/String;

    iput-object p1, p0, LnC0;->f:Ljava/lang/String;

    :cond_a
    return-object v1
.end method

.method public final d()LtB0;
    .locals 1

    iget-object v0, p0, LnC0;->b:LtB0;

    return-object v0
.end method

.method public final e(LAQ1;)Z
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LnC0;->d:LEB0;

    iget-boolean p1, p1, LEB0;->a:Z

    return p1
.end method

.method public final f(D)V
    .locals 1

    invoke-virtual {p0}, LnC0;->M()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p0, v0, p1, p2}, LnC0;->H(Ljava/lang/Object;D)V

    return-void
.end method

.method public final g(LAQ1;IJ)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LnC0;->L(LAQ1;I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p3, p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    invoke-static {p2}, LQB0;->a(Ljava/lang/Number;)LkC0;

    move-result-object p2

    invoke-virtual {p0, p2, p1}, LnC0;->N(LOB0;Ljava/lang/String;)V

    return-void
.end method

.method public final h(B)V
    .locals 2

    invoke-virtual {p0}, LnC0;->M()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const-string v1, "tag"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    invoke-static {p1}, LQB0;->a(Ljava/lang/Number;)LkC0;

    move-result-object p1

    invoke-virtual {p0, p1, v0}, LnC0;->N(LOB0;Ljava/lang/String;)V

    return-void
.end method

.method public final i(LAQ1;)LI00;
    .locals 4

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LnC0;->a:Ljava/util/ArrayList;

    invoke-static {v0}, Ltz;->b1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LnC0;->e:Ljava/lang/String;

    if-eqz v0, :cond_0

    invoke-interface {p1}, LAQ1;->i()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LnC0;->f:Ljava/lang/String;

    :cond_0
    invoke-virtual {p0}, LnC0;->M()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p0, v0, p1}, LnC0;->J(Ljava/lang/Object;LAQ1;)LI00;

    move-result-object p1

    return-object p1

    :cond_1
    new-instance v0, LnC0;

    iget-object v1, p0, LnC0;->c:Lkotlin/jvm/functions/Function1;

    const/4 v2, 0x0

    iget-object v3, p0, LnC0;->b:LtB0;

    invoke-direct {v0, v3, v1, v2}, LnC0;-><init>(LtB0;Lkotlin/jvm/functions/Function1;I)V

    invoke-virtual {v0, p1}, LnC0;->i(LAQ1;)LI00;

    move-result-object p1

    return-object p1
.end method

.method public final j(LAQ1;IZ)V
    .locals 2

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LnC0;->L(LAQ1;I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    sget-object p3, LQB0;->a:Low0;

    new-instance p3, LYB0;

    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-direct {p3, p2, v0, v1}, LYB0;-><init>(Ljava/lang/Object;ZLAQ1;)V

    invoke-virtual {p0, p3, p1}, LnC0;->N(LOB0;Ljava/lang/String;)V

    return-void
.end method

.method public final k(LAQ1;ILyF0;Ljava/lang/Object;)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "serializer"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LnC0;->L(LAQ1;I)Ljava/lang/String;

    move-result-object p1

    iget-object p2, p0, LnC0;->a:Ljava/util/ArrayList;

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p0, p3, p4}, LnC0;->v(LyF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final l(LAQ1;ID)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LnC0;->L(LAQ1;I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1, p3, p4}, LnC0;->H(Ljava/lang/Object;D)V

    return-void
.end method

.method public final m(LOr1;IB)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LnC0;->L(LAQ1;I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p3}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p2

    invoke-static {p2}, LQB0;->a(Ljava/lang/Number;)LkC0;

    move-result-object p2

    invoke-virtual {p0, p2, p1}, LnC0;->N(LOB0;Ljava/lang/String;)V

    return-void
.end method

.method public final n(LAQ1;I)V
    .locals 2

    const-string v0, "enumDescriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LnC0;->M()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const-string v1, "tag"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1, p2}, LAQ1;->f(I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LQB0;->b(Ljava/lang/String;)LkC0;

    move-result-object p1

    invoke-virtual {p0, p1, v0}, LnC0;->N(LOB0;Ljava/lang/String;)V

    return-void
.end method

.method public final o(LOr1;IS)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LnC0;->L(LAQ1;I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p3}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    move-result-object p2

    invoke-static {p2}, LQB0;->a(Ljava/lang/Number;)LkC0;

    move-result-object p2

    invoke-virtual {p0, p2, p1}, LnC0;->N(LOB0;Ljava/lang/String;)V

    return-void
.end method

.method public final p(LAQ1;ILjava/lang/String;)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LnC0;->L(LAQ1;I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p3}, LQB0;->b(Ljava/lang/String;)LkC0;

    move-result-object p2

    invoke-virtual {p0, p2, p1}, LnC0;->N(LOB0;Ljava/lang/String;)V

    return-void
.end method

.method public q(LAQ1;ILyF0;Ljava/lang/Object;)V
    .locals 1

    iget v0, p0, LnC0;->g:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p0, p1, p2, p3, p4}, LnC0;->G(LAQ1;ILyF0;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "serializer"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p4, :cond_0

    iget-object v0, p0, LnC0;->d:LEB0;

    iget-boolean v0, v0, LEB0;->e:Z

    if-eqz v0, :cond_1

    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, LnC0;->G(LAQ1;ILyF0;Ljava/lang/Object;)V

    :cond_1
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public final r(J)V
    .locals 2

    invoke-virtual {p0}, LnC0;->M()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const-string v1, "tag"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    invoke-static {p1}, LQB0;->a(Ljava/lang/Number;)LkC0;

    move-result-object p1

    invoke-virtual {p0, p1, v0}, LnC0;->N(LOB0;Ljava/lang/String;)V

    return-void
.end method

.method public final s(LOr1;I)LI00;
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LnC0;->L(LAQ1;I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, p2}, LiP0;->h(I)LAQ1;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, LnC0;->J(Ljava/lang/Object;LAQ1;)LI00;

    move-result-object p1

    return-object p1
.end method

.method public final t(LAQ1;I)LlC;
    .locals 0

    const-string p2, "descriptor"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, LnC0;->c(LAQ1;)LlC;

    move-result-object p1

    return-object p1
.end method

.method public final u()V
    .locals 2

    iget-object v0, p0, LnC0;->a:Ljava/util/ArrayList;

    invoke-static {v0}, Ltz;->b1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_0

    iget-object v0, p0, LnC0;->c:Lkotlin/jvm/functions/Function1;

    sget-object v1, LbC0;->INSTANCE:LbC0;

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_0
    sget-object v1, LbC0;->INSTANCE:LbC0;

    invoke-virtual {p0, v1, v0}, LnC0;->N(LOB0;Ljava/lang/String;)V

    return-void
.end method

.method public final v(LyF0;Ljava/lang/Object;)V
    .locals 5

    const-string v0, "serializer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LnC0;->a:Ljava/util/ArrayList;

    invoke-static {v0}, Ltz;->b1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, LnC0;->b:LtB0;

    if-nez v0, :cond_1

    invoke-interface {p1}, LyF0;->getDescriptor()LAQ1;

    move-result-object v0

    iget-object v2, v1, LtB0;->b:Lyj1;

    invoke-static {v0, v2}, LZo2;->a(LAQ1;Lyj1;)LAQ1;

    move-result-object v0

    invoke-interface {v0}, LAQ1;->b()LQF0;

    move-result-object v2

    instance-of v2, v2, LRr1;

    if-nez v2, :cond_0

    invoke-interface {v0}, LAQ1;->b()LQF0;

    move-result-object v0

    sget-object v2, LFQ1;->g:LFQ1;

    if-ne v0, v2, :cond_1

    :cond_0
    new-instance v0, LnC0;

    iget-object v2, p0, LnC0;->c:Lkotlin/jvm/functions/Function1;

    const/4 v3, 0x0

    invoke-direct {v0, v1, v2, v3}, LnC0;-><init>(LtB0;Lkotlin/jvm/functions/Function1;I)V

    invoke-virtual {v0, p1, p2}, LnC0;->v(LyF0;Ljava/lang/Object;)V

    return-void

    :cond_1
    iget-object v0, v1, LtB0;->a:LEB0;

    instance-of v2, p1, Lhq1;

    const/4 v3, 0x0

    if-eqz v2, :cond_2

    iget-object v0, v0, LEB0;->i:Ljx;

    sget-object v4, Ljx;->a:Ljx;

    if-eq v0, v4, :cond_6

    goto :goto_0

    :cond_2
    iget-object v0, v0, LEB0;->i:Ljx;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_6

    const/4 v4, 0x1

    if-eq v0, v4, :cond_4

    const/4 v1, 0x2

    if-ne v0, v1, :cond_3

    goto :goto_1

    :cond_3
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_4
    invoke-interface {p1}, LyF0;->getDescriptor()LAQ1;

    move-result-object v0

    invoke-interface {v0}, LAQ1;->b()LQF0;

    move-result-object v0

    sget-object v4, LH12;->f:LH12;

    invoke-static {v0, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_5

    sget-object v4, LH12;->i:LH12;

    invoke-static {v0, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    :cond_5
    :goto_0
    invoke-interface {p1}, LyF0;->getDescriptor()LAQ1;

    move-result-object v0

    invoke-static {v1, v0}, Ls81;->n(LtB0;LAQ1;)Ljava/lang/String;

    move-result-object v0

    goto :goto_2

    :cond_6
    :goto_1
    move-object v0, v3

    :goto_2
    if-eqz v2, :cond_8

    check-cast p1, Lhq1;

    if-nez p2, :cond_7

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "Value for serializer "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lhq1;->getDescriptor()LAQ1;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " should always be non-null. Please report issue to the kotlinx.serialization tracker."

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_7
    invoke-static {p1, p0, p2}, LR81;->z(Lhq1;LI00;Ljava/lang/Object;)V

    throw v3

    :cond_8
    if-eqz v0, :cond_9

    invoke-interface {p1}, LyF0;->getDescriptor()LAQ1;

    move-result-object v1

    invoke-interface {v1}, LAQ1;->i()Ljava/lang/String;

    move-result-object v1

    iput-object v0, p0, LnC0;->e:Ljava/lang/String;

    iput-object v1, p0, LnC0;->f:Ljava/lang/String;

    :cond_9
    invoke-interface {p1, p0, p2}, LyF0;->serialize(LI00;Ljava/lang/Object;)V

    return-void
.end method

.method public final w(S)V
    .locals 2

    invoke-virtual {p0}, LnC0;->M()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const-string v1, "tag"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    move-result-object p1

    invoke-static {p1}, LQB0;->a(Ljava/lang/Number;)LkC0;

    move-result-object p1

    invoke-virtual {p0, p1, v0}, LnC0;->N(LOB0;Ljava/lang/String;)V

    return-void
.end method

.method public final x(Z)V
    .locals 4

    invoke-virtual {p0}, LnC0;->M()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const-string v1, "tag"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    sget-object v1, LQB0;->a:Low0;

    new-instance v1, LYB0;

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-direct {v1, p1, v2, v3}, LYB0;-><init>(Ljava/lang/Object;ZLAQ1;)V

    invoke-virtual {p0, v1, v0}, LnC0;->N(LOB0;Ljava/lang/String;)V

    return-void
.end method

.method public final y(LOB0;)V
    .locals 1

    const-string v0, "element"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LnC0;->e:Ljava/lang/String;

    if-eqz v0, :cond_1

    instance-of v0, p1, LfC0;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LnC0;->f:Ljava/lang/String;

    invoke-static {p1, v0}, Ls81;->i0(LOB0;Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1

    :cond_1
    :goto_0
    sget-object v0, LTB0;->a:LTB0;

    invoke-virtual {p0, v0, p1}, LnC0;->v(LyF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final z(F)V
    .locals 1

    invoke-virtual {p0}, LnC0;->M()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p0, v0, p1}, LnC0;->I(Ljava/lang/Object;F)V

    return-void
.end method

.class public final LFD0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LX40;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LX40;

    invoke-direct {v0}, LX40;-><init>()V

    sget-object v1, LED0;->a:LRf0;

    invoke-virtual {v0, v1}, LX40;->a(LRf0;)V

    sget-object v1, LED0;->b:LRf0;

    invoke-virtual {v0, v1}, LX40;->a(LRf0;)V

    sget-object v1, LED0;->c:LRf0;

    invoke-virtual {v0, v1}, LX40;->a(LRf0;)V

    sget-object v1, LED0;->d:LRf0;

    invoke-virtual {v0, v1}, LX40;->a(LRf0;)V

    sget-object v1, LED0;->e:LRf0;

    invoke-virtual {v0, v1}, LX40;->a(LRf0;)V

    sget-object v1, LED0;->f:LRf0;

    invoke-virtual {v0, v1}, LX40;->a(LRf0;)V

    sget-object v1, LED0;->g:LRf0;

    invoke-virtual {v0, v1}, LX40;->a(LRf0;)V

    sget-object v1, LED0;->h:LRf0;

    invoke-virtual {v0, v1}, LX40;->a(LRf0;)V

    sget-object v1, LED0;->i:LRf0;

    invoke-virtual {v0, v1}, LX40;->a(LRf0;)V

    sget-object v1, LED0;->j:LRf0;

    invoke-virtual {v0, v1}, LX40;->a(LRf0;)V

    sget-object v1, LED0;->k:LRf0;

    invoke-virtual {v0, v1}, LX40;->a(LRf0;)V

    sget-object v1, LED0;->l:LRf0;

    invoke-virtual {v0, v1}, LX40;->a(LRf0;)V

    sget-object v1, LED0;->m:LRf0;

    invoke-virtual {v0, v1}, LX40;->a(LRf0;)V

    sget-object v1, LED0;->n:LRf0;

    invoke-virtual {v0, v1}, LX40;->a(LRf0;)V

    sput-object v0, LFD0;->a:LX40;

    return-void
.end method

.method public static a(LXt1;Lq41;LQU1;)LiD0;
    .locals 8

    const-string v0, "proto"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nameResolver"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeTable"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LED0;->a:LRf0;

    const-string v1, "constructorSignature"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0, v0}, LC90;->L(LOf0;LRf0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LwD0;

    if-eqz v0, :cond_0

    iget v1, v0, LwD0;->b:I

    const/4 v2, 0x1

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_0

    iget v1, v0, LwD0;->c:I

    invoke-interface {p1, v1}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_0
    const-string v1, "<init>"

    :goto_0
    if-eqz v0, :cond_1

    iget v2, v0, LwD0;->b:I

    const/4 v3, 0x2

    and-int/2addr v2, v3

    if-ne v2, v3, :cond_1

    iget p0, v0, LwD0;->d:I

    invoke-interface {p1, p0}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object p0

    goto :goto_2

    :cond_1
    iget-object p0, p0, LXt1;->e:Ljava/util/List;

    const-string v0, "getValueParameterList(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Ljava/lang/Iterable;

    new-instance v2, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {p0, v0}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v2, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LKu1;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v0, p2}, Lpe0;->Z(LKu1;LQU1;)LCu1;

    move-result-object v0

    invoke-static {v0, p1}, LFD0;->e(LCu1;Lq41;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_2

    const/4 p0, 0x0

    return-object p0

    :cond_2
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    const/4 v6, 0x0

    const/16 v7, 0x38

    const-string v3, ""

    const-string v4, "("

    const-string v5, ")V"

    invoke-static/range {v2 .. v7}, Ltz;->X0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object p0

    :goto_2
    new-instance p1, LiD0;

    invoke-direct {p1, v1, p0}, LiD0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-object p1
.end method

.method public static b(Lsu1;Lq41;LQU1;Z)LhD0;
    .locals 4

    const-string v0, "proto"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nameResolver"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeTable"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LED0;->d:LRf0;

    const-string v1, "propertySignature"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0, v0}, LC90;->L(LOf0;LRf0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LyD0;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_2

    :cond_0
    iget v2, v0, LyD0;->b:I

    const/4 v3, 0x1

    and-int/2addr v2, v3

    if-ne v2, v3, :cond_1

    iget-object v0, v0, LyD0;->c:LvD0;

    goto :goto_0

    :cond_1
    move-object v0, v1

    :goto_0
    if-nez v0, :cond_2

    if-eqz p3, :cond_2

    goto :goto_2

    :cond_2
    if-eqz v0, :cond_3

    iget p3, v0, LvD0;->b:I

    and-int/2addr p3, v3

    if-ne p3, v3, :cond_3

    iget p3, v0, LvD0;->c:I

    goto :goto_1

    :cond_3
    iget p3, p0, Lsu1;->f:I

    :goto_1
    if-eqz v0, :cond_4

    iget v2, v0, LvD0;->b:I

    const/4 v3, 0x2

    and-int/2addr v2, v3

    if-ne v2, v3, :cond_4

    iget p0, v0, LvD0;->d:I

    invoke-interface {p1, p0}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object p0

    goto :goto_3

    :cond_4
    invoke-static {p0, p2}, Lpe0;->T(Lsu1;LQU1;)LCu1;

    move-result-object p0

    invoke-static {p0, p1}, LFD0;->e(LCu1;Lq41;)Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_5

    :goto_2
    return-object v1

    :cond_5
    :goto_3
    new-instance p2, LhD0;

    invoke-interface {p1, p3}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1, p0}, LhD0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-object p2
.end method

.method public static c(Lku1;Lq41;LQU1;)LiD0;
    .locals 11

    const-string v0, "proto"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nameResolver"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeTable"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LED0;->b:LRf0;

    const-string v1, "methodSignature"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0, v0}, LC90;->L(LOf0;LRf0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LwD0;

    if-eqz v0, :cond_0

    iget v1, v0, LwD0;->b:I

    const/4 v2, 0x1

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_0

    iget v1, v0, LwD0;->c:I

    goto :goto_0

    :cond_0
    iget v1, p0, Lku1;->f:I

    :goto_0
    if-eqz v0, :cond_1

    iget v2, v0, LwD0;->b:I

    const/4 v3, 0x2

    and-int/2addr v2, v3

    if-ne v2, v3, :cond_1

    iget p0, v0, LwD0;->d:I

    invoke-interface {p1, p0}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object p0

    goto/16 :goto_4

    :cond_1
    invoke-static {p0, p2}, Lpe0;->L(Lku1;LQU1;)LCu1;

    move-result-object v0

    invoke-static {v0}, LUv2;->T(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    iget-object v2, p0, Lku1;->p:Ljava/util/List;

    const-string v3, "getValueParameterList(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Ljava/lang/Iterable;

    new-instance v3, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v2, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LKu1;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v5, p2}, Lpe0;->Z(LKu1;LQU1;)LCu1;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    invoke-static {v3, v0}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v0

    new-instance v5, Ljava/util/ArrayList;

    invoke-static {v0, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v5, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LCu1;

    invoke-static {v2, p1}, LFD0;->e(LCu1;Lq41;)Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_3

    goto :goto_3

    :cond_3
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_4
    invoke-static {p0, p2}, Lpe0;->S(Lku1;LQU1;)LCu1;

    move-result-object p0

    invoke-static {p0, p1}, LFD0;->e(LCu1;Lq41;)Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_5

    :goto_3
    const/4 p0, 0x0

    return-object p0

    :cond_5
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v9, 0x0

    const/16 v10, 0x38

    const-string v6, ""

    const-string v7, "("

    const-string v8, ")"

    invoke-static/range {v5 .. v10}, Ltz;->X0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p0, p2}, LLz;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object p0

    :goto_4
    new-instance p2, LiD0;

    invoke-interface {p1, v1}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1, p0}, LiD0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-object p2
.end method

.method public static final d(Lsu1;)Z
    .locals 2

    const-string v0, "proto"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LaD0;->a:LQ80;

    sget-object v1, LED0;->e:LRf0;

    invoke-virtual {p0, v1}, LOf0;->i(LRf0;)Ljava/lang/Object;

    move-result-object p0

    const-string v1, "getExtension(...)"

    invoke-static {p0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Ljava/lang/Number;

    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    move-result p0

    invoke-virtual {v0, p0}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    return p0
.end method

.method public static e(LCu1;Lq41;)Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, LCu1;->n()Z

    move-result v0

    if-eqz v0, :cond_0

    iget p0, p0, LCu1;->i:I

    invoke-interface {p1, p0}, Lq41;->r(I)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lox;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final f([Ljava/lang/String;[Ljava/lang/String;)Lkotlin/Pair;
    .locals 3

    const-string v0, "strings"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Lqo;->a([Ljava/lang/String;)[B

    move-result-object p0

    new-instance v0, Ljava/io/ByteArrayInputStream;

    invoke-direct {v0, p0}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    new-instance p0, Lkotlin/Pair;

    invoke-static {v0, p1}, LFD0;->g(Ljava/io/ByteArrayInputStream;[Ljava/lang/String;)LkD0;

    move-result-object p1

    sget-object v1, LUt1;->M:LtD0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Lez;

    invoke-direct {v2, v0}, Lez;-><init>(Ljava/io/InputStream;)V

    sget-object v0, LFD0;->a:LX40;

    invoke-interface {v1, v2, v0}, LXl1;->a(Lez;LX40;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LD1;

    const/4 v1, 0x0

    :try_start_0
    invoke-virtual {v2, v1}, Lez;->a(I)V
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-interface {v0}, La01;->isInitialized()Z

    move-result v1

    if-eqz v1, :cond_0

    check-cast v0, LUt1;

    invoke-direct {p0, p1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p0

    :cond_0
    new-instance p0, Lkotlin/reflect/jvm/internal/impl/protobuf/UninitializedMessageException;

    invoke-direct {p0}, Lkotlin/reflect/jvm/internal/impl/protobuf/UninitializedMessageException;-><init>()V

    new-instance p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;-><init>(Ljava/lang/String;)V

    iput-object v0, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    throw p1

    :catch_0
    move-exception p0

    iput-object v0, p0, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    throw p0
.end method

.method public static g(Ljava/io/ByteArrayInputStream;[Ljava/lang/String;)LkD0;
    .locals 3

    new-instance v0, LkD0;

    sget-object v1, LFD0;->a:LX40;

    sget-object v2, LDD0;->h:LtD0;

    invoke-virtual {v2, p0, v1}, LtD0;->b(Ljava/io/ByteArrayInputStream;LX40;)LD1;

    move-result-object p0

    check-cast p0, LDD0;

    const-string v1, "parseDelimitedFrom(...)"

    invoke-static {p0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v0, p0, p1}, LkD0;-><init>(LDD0;[Ljava/lang/String;)V

    return-object v0
.end method

.method public static final h([Ljava/lang/String;[Ljava/lang/String;)Lkotlin/Pair;
    .locals 3

    const-string v0, "data"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "strings"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Lqo;->a([Ljava/lang/String;)[B

    move-result-object p0

    new-instance v0, Ljava/io/ByteArrayInputStream;

    invoke-direct {v0, p0}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    new-instance p0, Lkotlin/Pair;

    invoke-static {v0, p1}, LFD0;->g(Ljava/io/ByteArrayInputStream;[Ljava/lang/String;)LkD0;

    move-result-object p1

    sget-object v1, Lou1;->l:LtD0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Lez;

    invoke-direct {v2, v0}, Lez;-><init>(Ljava/io/InputStream;)V

    sget-object v0, LFD0;->a:LX40;

    invoke-interface {v1, v2, v0}, LXl1;->a(Lez;LX40;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LD1;

    const/4 v1, 0x0

    :try_start_0
    invoke-virtual {v2, v1}, Lez;->a(I)V
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-interface {v0}, La01;->isInitialized()Z

    move-result v1

    if-eqz v1, :cond_0

    check-cast v0, Lou1;

    invoke-direct {p0, p1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p0

    :cond_0
    new-instance p0, Lkotlin/reflect/jvm/internal/impl/protobuf/UninitializedMessageException;

    invoke-direct {p0}, Lkotlin/reflect/jvm/internal/impl/protobuf/UninitializedMessageException;-><init>()V

    new-instance p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;-><init>(Ljava/lang/String;)V

    iput-object v0, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    throw p1

    :catch_0
    move-exception p0

    iput-object v0, p0, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    throw p0
.end method

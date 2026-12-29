.class public LKF1;
.super LJF1;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static m(Lot;)LrE0;
    .locals 1

    invoke-virtual {p0}, Lot;->getOwner()LnE0;

    move-result-object p0

    instance-of v0, p0, LrE0;

    if-eqz v0, :cond_0

    check-cast p0, LrE0;

    return-object p0

    :cond_0
    sget-object p0, Lo00;->b:Lo00;

    return-object p0
.end method


# virtual methods
.method public final a(Laf0;)LtE0;
    .locals 6

    new-instance v0, LvE0;

    invoke-static {p1}, LKF1;->m(Lot;)LrE0;

    move-result-object v1

    invoke-virtual {p1}, Lot;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Lot;->getSignature()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lot;->getBoundReceiver()Ljava/lang/Object;

    move-result-object v5

    const-string p1, "container"

    invoke-static {v1, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "name"

    invoke-static {v2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "signature"

    invoke-static {v3, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v4, 0x0

    invoke-direct/range {v0 .. v5}, LvE0;-><init>(LrE0;Ljava/lang/String;Ljava/lang/String;LWe0;Ljava/lang/Object;)V

    return-object v0
.end method

.method public final b(Ljava/lang/Class;)LXD0;
    .locals 0

    invoke-static {p1}, LYs;->a(Ljava/lang/Class;)LfE0;

    move-result-object p1

    return-object p1
.end method

.method public final c(Ljava/lang/Class;)LnE0;
    .locals 1

    sget-object v0, LYs;->a:LHw0;

    const-string v0, "jClass"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LYs;->b:LHw0;

    invoke-virtual {v0, p1}, LHw0;->A(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LnE0;

    return-object p1
.end method

.method public final d(LzF0;)LzF0;
    .locals 6

    const-string v0, "type"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v0, p1

    check-cast v0, LBF0;

    iget-object v0, v0, LBF0;->a:LtI0;

    instance-of v1, v0, LKU1;

    if-eqz v1, :cond_3

    invoke-virtual {v0}, LtI0;->r0()Lig2;

    move-result-object v1

    invoke-interface {v1}, Lig2;->c()Lzx;

    move-result-object v1

    instance-of v2, v1, Ldx;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    check-cast v1, Ldx;

    goto :goto_0

    :cond_0
    move-object v1, v3

    :goto_0
    if-eqz v1, :cond_2

    new-instance p1, LBF0;

    check-cast v0, LKU1;

    sget-object v2, LJA0;->a:Ljava/lang/String;

    invoke-static {v1}, LIR;->h(LlM;)LSc0;

    move-result-object v2

    sget-object v4, LJA0;->k:Ljava/util/HashMap;

    invoke-virtual {v4, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LRc0;

    if-eqz v2, :cond_1

    invoke-static {v1}, LIR;->e(LlM;)LhI0;

    move-result-object v1

    invoke-virtual {v1, v2}, LhI0;->j(LRc0;)Ldx;

    move-result-object v1

    invoke-interface {v1}, Lzx;->o()Lig2;

    move-result-object v1

    const-string v2, "getTypeConstructor(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, LtI0;->o0()Ldg2;

    move-result-object v2

    invoke-virtual {v0}, LtI0;->l0()Ljava/util/List;

    move-result-object v4

    invoke-virtual {v0}, LtI0;->t0()Z

    move-result v0

    const-string v5, "annotations"

    invoke-static {v2, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "arguments"

    invoke-static {v4, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2, v1, v4, v0}, Lje0;->Q(Ldg2;Lig2;Ljava/util/List;Z)LKU1;

    move-result-object v0

    invoke-direct {p1, v0, v3}, LBF0;-><init>(LtI0;Lte0;)V

    return-object p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "Not a readonly collection: "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Non-class type cannot be a mutable collection type: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Non-simple type cannot be a mutable collection type: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final e(LJ31;)LEE0;
    .locals 4

    new-instance v0, LGE0;

    invoke-static {p1}, LKF1;->m(Lot;)LrE0;

    move-result-object v1

    invoke-virtual {p1}, Lot;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Lot;->getSignature()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lot;->getBoundReceiver()Ljava/lang/Object;

    move-result-object p1

    invoke-direct {v0, v1, v2, v3, p1}, LGE0;-><init>(LrE0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-object v0
.end method

.method public final f(LL31;)LIE0;
    .locals 4

    new-instance v0, LKE0;

    invoke-static {p1}, LKF1;->m(Lot;)LrE0;

    move-result-object v1

    invoke-virtual {p1}, Lot;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Lot;->getSignature()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lot;->getBoundReceiver()Ljava/lang/Object;

    move-result-object p1

    invoke-direct {v0, v1, v2, v3, p1}, LKE0;-><init>(LrE0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-object v0
.end method

.method public final g(LqK0;)LcF0;
    .locals 4

    new-instance v0, LfF0;

    invoke-static {p1}, LKF1;->m(Lot;)LrE0;

    move-result-object v1

    invoke-virtual {p1}, Lot;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Lot;->getSignature()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lot;->getBoundReceiver()Ljava/lang/Object;

    move-result-object p1

    invoke-direct {v0, v1, v2, v3, p1}, LfF0;-><init>(LrE0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-object v0
.end method

.method public final h(LEt1;)LhF0;
    .locals 4

    new-instance v0, LkF0;

    invoke-static {p1}, LKF1;->m(Lot;)LrE0;

    move-result-object v1

    invoke-virtual {p1}, Lot;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Lot;->getSignature()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lot;->getBoundReceiver()Ljava/lang/Object;

    move-result-object p1

    invoke-direct {v0, v1, v2, v3, p1}, LkF0;-><init>(LrE0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-object v0
.end method

.method public final i(LGt1;)LmF0;
    .locals 3

    new-instance v0, LpF0;

    invoke-static {p1}, LKF1;->m(Lot;)LrE0;

    move-result-object v1

    invoke-virtual {p1}, Lot;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Lot;->getSignature()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, v1, v2, p1}, LpF0;-><init>(LrE0;Ljava/lang/String;Ljava/lang/String;)V

    return-object v0
.end method

.method public final j(LQe0;)Ljava/lang/String;
    .locals 10

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    const-class v1, Lkotlin/Metadata;

    invoke-virtual {v0, v1}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v0

    check-cast v0, Lkotlin/Metadata;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto/16 :goto_0

    :cond_0
    invoke-interface {v0}, Lkotlin/Metadata;->d1()[Ljava/lang/String;

    move-result-object v2

    array-length v3, v2

    if-nez v3, :cond_1

    move-object v2, v1

    :cond_1
    if-nez v2, :cond_2

    goto :goto_0

    :cond_2
    invoke-interface {v0}, Lkotlin/Metadata;->d2()[Ljava/lang/String;

    move-result-object v1

    sget-object v3, LFD0;->a:LX40;

    const-string v3, "strings"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, Ljava/io/ByteArrayInputStream;

    invoke-static {v2}, Lqo;->a([Ljava/lang/String;)[B

    move-result-object v2

    invoke-direct {v3, v2}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    sget-object v2, LFD0;->a:LX40;

    invoke-static {v3, v1}, LFD0;->g(Ljava/io/ByteArrayInputStream;[Ljava/lang/String;)LkD0;

    move-result-object v6

    sget-object v1, LFD0;->a:LX40;

    sget-object v2, Lku1;->z:LtD0;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v4, Lez;

    invoke-direct {v4, v3}, Lez;-><init>(Ljava/io/InputStream;)V

    invoke-interface {v2, v4, v1}, LXl1;->a(Lez;LX40;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LD1;

    const/4 v2, 0x0

    :try_start_0
    invoke-virtual {v4, v2}, Lez;->a(I)V
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-interface {v1}, La01;->isInitialized()Z

    move-result v3

    if-eqz v3, :cond_5

    move-object v5, v1

    check-cast v5, Lku1;

    new-instance v8, Lo01;

    invoke-interface {v0}, Lkotlin/Metadata;->mv()[I

    move-result-object v1

    invoke-interface {v0}, Lkotlin/Metadata;->xi()I

    move-result v0

    and-int/lit8 v0, v0, 0x8

    if-eqz v0, :cond_3

    const/4 v2, 0x1

    :cond_3
    invoke-direct {v8, v1, v2}, Lo01;-><init>([IZ)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v4

    new-instance v7, LQU1;

    iget-object v0, v5, Lku1;->q:LIu1;

    const-string v1, "getTypeTable(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v7, v0}, LQU1;-><init>(LIu1;)V

    sget-object v9, LGF1;->b:LGF1;

    invoke-static/range {v4 .. v9}, Lil2;->f(Ljava/lang/Class;LOf0;Lq41;LQU1;LRn;Lkotlin/jvm/functions/Function2;)Lkt;

    move-result-object v0

    check-cast v0, LAU1;

    new-instance v1, LvE0;

    sget-object v2, Lo00;->b:Lo00;

    invoke-direct {v1, v2, v0}, LvE0;-><init>(LrE0;LWe0;)V

    :goto_0
    if-eqz v1, :cond_4

    invoke-static {v1}, Lil2;->b(Ljava/lang/Object;)LvE0;

    move-result-object v0

    if-eqz v0, :cond_4

    sget-object p1, LPF1;->a:LBR;

    invoke-virtual {v0}, LvE0;->v()LWe0;

    move-result-object p1

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {p1, v1}, LPF1;->a(Lmt;Ljava/lang/StringBuilder;)V

    invoke-interface {p1}, Lkt;->z()Ljava/util/List;

    move-result-object v0

    const-string v2, "getValueParameters(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    sget-object v5, LOF1;->c:LOF1;

    const/16 v6, 0x30

    const-string v2, ", "

    const-string v3, "("

    const-string v4, ")"

    invoke-static/range {v0 .. v6}, Ltz;->W0(Ljava/lang/Iterable;Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)V

    const-string v0, " -> "

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p1}, Lkt;->getReturnType()LtI0;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {p1}, LPF1;->d(LtI0;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_4
    invoke-super {p0, p1}, LJF1;->j(LQe0;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_5
    new-instance p1, Lkotlin/reflect/jvm/internal/impl/protobuf/UninitializedMessageException;

    invoke-direct {p1}, Lkotlin/reflect/jvm/internal/impl/protobuf/UninitializedMessageException;-><init>()V

    new-instance v0, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;-><init>(Ljava/lang/String;)V

    iput-object v1, v0, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    throw v0

    :catch_0
    move-exception v0

    move-object p1, v0

    iput-object v1, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    throw p1
.end method

.method public final k(LEI0;)Ljava/lang/String;
    .locals 0

    invoke-virtual {p0, p1}, LKF1;->j(LQe0;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final l(LXD0;Ljava/util/List;Z)LzF0;
    .locals 3

    instance-of v0, p1, LUw;

    if-eqz v0, :cond_4

    check-cast p1, LUw;

    invoke-interface {p1}, LUw;->a()Ljava/lang/Class;

    move-result-object p1

    sget-object v0, LYs;->a:LHw0;

    const-string v0, "jClass"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "arguments"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    if-eqz p3, :cond_0

    sget-object p2, LYs;->d:LHw0;

    invoke-virtual {p2, p1}, LHw0;->A(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LzF0;

    return-object p1

    :cond_0
    sget-object p2, LYs;->c:LHw0;

    invoke-virtual {p2, p1}, LHw0;->A(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LzF0;

    return-object p1

    :cond_1
    sget-object v0, LYs;->e:LHw0;

    invoke-virtual {v0, p1}, LHw0;->A(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, p2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_3

    invoke-static {p1}, LYs;->a(Ljava/lang/Class;)LfE0;

    move-result-object p1

    sget-object v1, Ls00;->a:Ls00;

    invoke-static {p1, p2, p3, v1}, Lbv2;->r(LkE0;Ljava/util/List;ZLjava/util/List;)LBF0;

    move-result-object p1

    invoke-interface {v0, v2, p1}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    if-nez p2, :cond_2

    move-object v1, p1

    goto :goto_0

    :cond_2
    move-object v1, p2

    :cond_3
    :goto_0
    check-cast v1, LzF0;

    return-object v1

    :cond_4
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-static {p1, p2, p3, v0}, Lbv2;->r(LkE0;Ljava/util/List;ZLjava/util/List;)LBF0;

    move-result-object p1

    return-object p1
.end method

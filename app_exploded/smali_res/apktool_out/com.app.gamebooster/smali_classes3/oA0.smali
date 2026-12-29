.class public final LoA0;
.super LAU1;
.source "SourceFile"

# interfaces
.implements LdA0;


# static fields
.field public static final G:LaS;

.field public static final H:LaS;


# instance fields
.field public E:I

.field public final F:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LaS;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LoA0;->G:LaS;

    new-instance v0, LaS;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LoA0;->H:LaS;

    return-void
.end method

.method public constructor <init>(LlM;LAU1;LUd;Lo41;ILIX1;Z)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    if-eqz p1, :cond_3

    if-eqz p3, :cond_2

    if-eqz p4, :cond_1

    if-eqz p5, :cond_0

    invoke-direct/range {p0 .. p6}, LAU1;-><init>(LlM;LAU1;LUd;Lo41;ILIX1;)V

    move-object p1, p0

    iput v0, p1, LoA0;->E:I

    iput-boolean p7, p1, LoA0;->F:Z

    return-void

    :cond_0
    move-object p1, p0

    const/4 p2, 0x3

    invoke-static {p2}, LoA0;->t0(I)V

    throw v1

    :cond_1
    move-object p1, p0

    const/4 p2, 0x2

    invoke-static {p2}, LoA0;->t0(I)V

    throw v1

    :cond_2
    move-object p1, p0

    const/4 p2, 0x1

    invoke-static {p2}, LoA0;->t0(I)V

    throw v1

    :cond_3
    move-object p1, p0

    invoke-static {v0}, LoA0;->t0(I)V

    throw v1
.end method

.method public static W0(LlM;LSK0;Lo41;LsK1;Z)LoA0;
    .locals 9

    const/4 v0, 0x0

    if-eqz p0, :cond_1

    if-eqz p2, :cond_0

    new-instance v1, LoA0;

    const/4 v3, 0x0

    const/4 v6, 0x1

    move-object v2, p0

    move-object v4, p1

    move-object v5, p2

    move-object v7, p3

    move v8, p4

    invoke-direct/range {v1 .. v8}, LoA0;-><init>(LlM;LAU1;LUd;Lo41;ILIX1;Z)V

    return-object v1

    :cond_0
    const/4 p0, 0x7

    invoke-static {p0}, LoA0;->t0(I)V

    throw v0

    :cond_1
    const/4 p0, 0x5

    invoke-static {p0}, LoA0;->t0(I)V

    throw v0
.end method

.method public static synthetic t0(I)V
    .locals 11

    const/16 v0, 0x15

    const/16 v1, 0x12

    const/16 v2, 0xd

    if-eq p0, v2, :cond_0

    if-eq p0, v1, :cond_0

    if-eq p0, v0, :cond_0

    const-string v3, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    goto :goto_0

    :cond_0
    const-string v3, "@NotNull method %s.%s must not return null"

    :goto_0
    const/4 v4, 0x2

    if-eq p0, v2, :cond_1

    if-eq p0, v1, :cond_1

    if-eq p0, v0, :cond_1

    const/4 v5, 0x3

    goto :goto_1

    :cond_1
    move v5, v4

    :goto_1
    new-array v5, v5, [Ljava/lang/Object;

    const-string v6, "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor"

    const/4 v7, 0x0

    packed-switch p0, :pswitch_data_0

    :pswitch_0
    const-string v8, "containingDeclaration"

    aput-object v8, v5, v7

    goto :goto_2

    :pswitch_1
    const-string v8, "enhancedReturnType"

    aput-object v8, v5, v7

    goto :goto_2

    :pswitch_2
    const-string v8, "enhancedValueParameterTypes"

    aput-object v8, v5, v7

    goto :goto_2

    :pswitch_3
    const-string v8, "newOwner"

    aput-object v8, v5, v7

    goto :goto_2

    :pswitch_4
    aput-object v6, v5, v7

    goto :goto_2

    :pswitch_5
    const-string v8, "visibility"

    aput-object v8, v5, v7

    goto :goto_2

    :pswitch_6
    const-string v8, "unsubstitutedValueParameters"

    aput-object v8, v5, v7

    goto :goto_2

    :pswitch_7
    const-string v8, "typeParameters"

    aput-object v8, v5, v7

    goto :goto_2

    :pswitch_8
    const-string v8, "contextReceiverParameters"

    aput-object v8, v5, v7

    goto :goto_2

    :pswitch_9
    const-string v8, "source"

    aput-object v8, v5, v7

    goto :goto_2

    :pswitch_a
    const-string v8, "kind"

    aput-object v8, v5, v7

    goto :goto_2

    :pswitch_b
    const-string v8, "name"

    aput-object v8, v5, v7

    goto :goto_2

    :pswitch_c
    const-string v8, "annotations"

    aput-object v8, v5, v7

    :goto_2
    const-string v7, "initialize"

    const-string v8, "createSubstitutedCopy"

    const-string v9, "enhance"

    const/4 v10, 0x1

    if-eq p0, v2, :cond_4

    if-eq p0, v1, :cond_3

    if-eq p0, v0, :cond_2

    aput-object v6, v5, v10

    goto :goto_3

    :cond_2
    aput-object v9, v5, v10

    goto :goto_3

    :cond_3
    aput-object v8, v5, v10

    goto :goto_3

    :cond_4
    aput-object v7, v5, v10

    :goto_3
    packed-switch p0, :pswitch_data_1

    const-string v6, "<init>"

    aput-object v6, v5, v4

    goto :goto_4

    :pswitch_d
    aput-object v9, v5, v4

    goto :goto_4

    :pswitch_e
    aput-object v8, v5, v4

    goto :goto_4

    :pswitch_f
    aput-object v7, v5, v4

    goto :goto_4

    :pswitch_10
    const-string v6, "createJavaMethod"

    aput-object v6, v5, v4

    :goto_4
    :pswitch_11
    invoke-static {v3, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    if-eq p0, v2, :cond_5

    if-eq p0, v1, :cond_5

    if-eq p0, v0, :cond_5

    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    goto :goto_5

    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    :goto_5
    throw p0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_0
        :pswitch_c
        :pswitch_b
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_a
        :pswitch_c
        :pswitch_9
        :pswitch_4
        :pswitch_2
        :pswitch_1
        :pswitch_4
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x5
        :pswitch_10
        :pswitch_10
        :pswitch_10
        :pswitch_10
        :pswitch_f
        :pswitch_f
        :pswitch_f
        :pswitch_f
        :pswitch_11
        :pswitch_e
        :pswitch_e
        :pswitch_e
        :pswitch_e
        :pswitch_11
        :pswitch_d
        :pswitch_d
        :pswitch_11
    .end packed-switch
.end method


# virtual methods
.method public final J0(ILUd;LlM;LWe0;Lo41;LIX1;)LYe0;
    .locals 9

    const/4 v0, 0x0

    if-eqz p3, :cond_6

    if-eqz p1, :cond_5

    if-eqz p2, :cond_4

    new-instance v1, LoA0;

    move-object v3, p4

    check-cast v3, LAU1;

    if-eqz p5, :cond_0

    :goto_0
    move-object v5, p5

    goto :goto_1

    :cond_0
    invoke-virtual {p0}, LmM;->getName()Lo41;

    move-result-object p5

    goto :goto_0

    :goto_1
    iget-boolean v8, p0, LoA0;->F:Z

    move v6, p1

    move-object v4, p2

    move-object v2, p3

    move-object v7, p6

    invoke-direct/range {v1 .. v8}, LoA0;-><init>(LlM;LAU1;LUd;Lo41;ILIX1;Z)V

    iget p1, p0, LoA0;->E:I

    const/4 p2, 0x0

    const/4 p3, 0x1

    if-eq p1, p3, :cond_3

    const/4 p4, 0x2

    if-eq p1, p4, :cond_1

    const/4 p4, 0x3

    if-eq p1, p4, :cond_3

    const/4 p2, 0x4

    if-ne p1, p2, :cond_2

    :cond_1
    move p2, p3

    goto :goto_2

    :cond_2
    const/4 p1, 0x0

    throw p1

    :cond_3
    :goto_2
    invoke-static {p1}, LxM;->a(I)Z

    move-result p1

    invoke-virtual {v1, p2, p1}, LoA0;->X0(ZZ)V

    return-object v1

    :cond_4
    const/16 p1, 0x10

    invoke-static {p1}, LoA0;->t0(I)V

    throw v0

    :cond_5
    const/16 p1, 0xf

    invoke-static {p1}, LoA0;->t0(I)V

    throw v0

    :cond_6
    const/16 p1, 0xe

    invoke-static {p1}, LoA0;->t0(I)V

    throw v0
.end method

.method public final V0(LhK0;LhK0;Ljava/util/List;Ljava/util/List;Ljava/util/List;LtI0;LN01;LJR;Ljava/util/Map;)LAU1;
    .locals 1

    const/4 v0, 0x0

    if-eqz p3, :cond_a

    if-eqz p4, :cond_9

    if-eqz p5, :cond_8

    if-eqz p8, :cond_7

    invoke-super/range {p0 .. p9}, LAU1;->V0(LhK0;LhK0;Ljava/util/List;Ljava/util/List;Ljava/util/List;LtI0;LN01;LJR;Ljava/util/Map;)LAU1;

    move-object p1, p0

    sget-object p2, Lug1;->d:Ljava/util/List;

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_6

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lnw;

    iget-object p4, p3, Lnw;->b:LcG1;

    iget-object p5, p3, Lnw;->a:Lo41;

    if-eqz p5, :cond_0

    invoke-virtual {p0}, LmM;->getName()Lo41;

    move-result-object p6

    invoke-static {p6, p5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p5

    if-nez p5, :cond_0

    goto :goto_0

    :cond_0
    if-eqz p4, :cond_1

    invoke-virtual {p0}, LmM;->getName()Lo41;

    move-result-object p5

    invoke-virtual {p5}, Lo41;->b()Ljava/lang/String;

    move-result-object p5

    const-string p6, "asString(...)"

    invoke-static {p5, p6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p4, p5}, LcG1;->c(Ljava/lang/CharSequence;)Z

    move-result p4

    if-nez p4, :cond_1

    goto :goto_0

    :cond_1
    iget-object p4, p3, Lnw;->c:Ljava/util/Collection;

    if-eqz p4, :cond_2

    invoke-virtual {p0}, LmM;->getName()Lo41;

    move-result-object p5

    invoke-interface {p4, p5}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    move-result p4

    if-nez p4, :cond_2

    goto :goto_0

    :cond_2
    iget-object p2, p3, Lnw;->e:[Lhw;

    array-length p4, p2

    const/4 p5, 0x0

    move p6, p5

    :goto_1
    if-ge p6, p4, :cond_4

    aget-object p7, p2, p6

    invoke-interface {p7, p0}, Lhw;->a(LoA0;)Ljava/lang/String;

    move-result-object p7

    if-eqz p7, :cond_3

    new-instance p2, Ljw;

    invoke-direct {p2, p5}, Lkw;-><init>(Z)V

    goto :goto_2

    :cond_3
    add-int/lit8 p6, p6, 0x1

    goto :goto_1

    :cond_4
    iget-object p2, p3, Lnw;->d:Lkotlin/jvm/functions/Function1;

    invoke-interface {p2, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    if-eqz p2, :cond_5

    new-instance p2, Ljw;

    invoke-direct {p2, p5}, Lkw;-><init>(Z)V

    goto :goto_2

    :cond_5
    sget-object p2, Ljw;->c:Ljw;

    goto :goto_2

    :cond_6
    sget-object p2, Ljw;->b:Ljw;

    :goto_2
    iget-boolean p2, p2, Lkw;->a:Z

    iput-boolean p2, p1, LYe0;->n:Z

    return-object p1

    :cond_7
    move-object p1, p0

    const/16 p2, 0xc

    invoke-static {p2}, LoA0;->t0(I)V

    throw v0

    :cond_8
    move-object p1, p0

    const/16 p2, 0xb

    invoke-static {p2}, LoA0;->t0(I)V

    throw v0

    :cond_9
    move-object p1, p0

    const/16 p2, 0xa

    invoke-static {p2}, LoA0;->t0(I)V

    throw v0

    :cond_a
    move-object p1, p0

    const/16 p2, 0x9

    invoke-static {p2}, LoA0;->t0(I)V

    throw v0
.end method

.method public final X()Z
    .locals 1

    iget v0, p0, LoA0;->E:I

    invoke-static {v0}, LxM;->a(I)Z

    move-result v0

    return v0
.end method

.method public final X0(ZZ)V
    .locals 0

    if-eqz p1, :cond_1

    if-eqz p2, :cond_0

    const/4 p1, 0x4

    goto :goto_0

    :cond_0
    const/4 p1, 0x2

    goto :goto_0

    :cond_1
    if-eqz p2, :cond_2

    const/4 p1, 0x3

    goto :goto_0

    :cond_2
    const/4 p1, 0x1

    :goto_0
    iput p1, p0, LoA0;->E:I

    return-void
.end method

.method public final q0(LtI0;Ljava/util/ArrayList;LtI0;Lkotlin/Pair;)LdA0;
    .locals 2

    invoke-virtual {p0}, LYe0;->z()Ljava/util/List;

    move-result-object v0

    invoke-static {p2, v0, p0}, Lbz0;->x(Ljava/util/ArrayList;Ljava/util/Collection;LWe0;)Ljava/util/ArrayList;

    move-result-object p2

    const/4 v0, 0x0

    if-nez p1, :cond_0

    move-object p1, v0

    goto :goto_0

    :cond_0
    sget-object v1, LW81;->c:LTd;

    invoke-static {p0, p1, v1}, Lqh2;->A(Lkt;LtI0;LUd;)LhK0;

    move-result-object p1

    :goto_0
    sget-object v1, LQg2;->b:LQg2;

    invoke-virtual {p0, v1}, LYe0;->N0(LQg2;)LXe0;

    move-result-object v1

    iput-object p2, v1, LXe0;->g:Ljava/util/List;

    iput-object p3, v1, LXe0;->k:LtI0;

    iput-object p1, v1, LXe0;->i:LhK0;

    const/4 p1, 0x1

    iput-boolean p1, v1, LXe0;->p:Z

    iput-boolean p1, v1, LXe0;->o:Z

    iget-object p1, v1, LXe0;->x:LYe0;

    invoke-virtual {p1, v1}, LYe0;->K0(LXe0;)LYe0;

    move-result-object p1

    check-cast p1, LoA0;

    if-eqz p4, :cond_1

    iget-object p2, p4, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast p2, LaS;

    iget-object p3, p4, Lkotlin/Pair;->b:Ljava/lang/Object;

    invoke-virtual {p1, p2, p3}, LYe0;->O0(LaS;Ljava/lang/Object;)V

    :cond_1
    if-eqz p1, :cond_2

    return-object p1

    :cond_2
    const/16 p1, 0x15

    invoke-static {p1}, LoA0;->t0(I)V

    throw v0
.end method

.class public LBt1;
.super LQl2;
.source "SourceFile"

# interfaces
.implements Lzt1;


# instance fields
.field public A:Ly60;

.field public final g:Z

.field public h:LuR0;

.field public i:Lte0;

.field public final j:LN01;

.field public k:LJR;

.field public l:Ljava/util/Collection;

.field public final m:Lzt1;

.field public final n:I

.field public final o:Z

.field public final p:Z

.field public final q:Z

.field public final r:Z

.field public final s:Z

.field public t:Ljava/util/List;

.field public u:LhK0;

.field public v:LhK0;

.field public w:Ljava/util/ArrayList;

.field public x:LCt1;

.field public y:LIt1;

.field public z:Ly60;


# direct methods
.method public constructor <init>(LlM;Lzt1;LUd;LN01;LJR;ZLo41;ILIX1;ZZZZZ)V
    .locals 8

    move/from16 v0, p8

    const/4 v1, 0x0

    if-eqz p1, :cond_7

    if-eqz p3, :cond_6

    if-eqz p4, :cond_5

    if-eqz p5, :cond_4

    if-eqz p7, :cond_3

    if-eqz v0, :cond_2

    if-eqz p9, :cond_1

    const/4 v6, 0x0

    move-object v2, p0

    move-object v3, p1

    move-object v4, p3

    move-object v5, p7

    move-object/from16 v7, p9

    invoke-direct/range {v2 .. v7}, LQl2;-><init>(LlM;LUd;Lo41;LtI0;LIX1;)V

    iput-boolean p6, p0, LBt1;->g:Z

    iput-object v1, p0, LBt1;->l:Ljava/util/Collection;

    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object p1, p0, LBt1;->t:Ljava/util/List;

    iput-object p4, p0, LBt1;->j:LN01;

    iput-object p5, p0, LBt1;->k:LJR;

    if-nez p2, :cond_0

    move-object p2, p0

    :cond_0
    iput-object p2, p0, LBt1;->m:Lzt1;

    iput v0, p0, LBt1;->n:I

    move/from16 p1, p10

    iput-boolean p1, p0, LBt1;->o:Z

    move/from16 p1, p11

    iput-boolean p1, p0, LBt1;->p:Z

    move/from16 p1, p12

    iput-boolean p1, p0, LBt1;->q:Z

    move/from16 p1, p13

    iput-boolean p1, p0, LBt1;->r:Z

    move/from16 p1, p14

    iput-boolean p1, p0, LBt1;->s:Z

    return-void

    :cond_1
    const/4 p1, 0x6

    invoke-static {p1}, LBt1;->t0(I)V

    throw v1

    :cond_2
    const/4 p1, 0x5

    invoke-static {p1}, LBt1;->t0(I)V

    throw v1

    :cond_3
    const/4 p1, 0x4

    invoke-static {p1}, LBt1;->t0(I)V

    throw v1

    :cond_4
    const/4 p1, 0x3

    invoke-static {p1}, LBt1;->t0(I)V

    throw v1

    :cond_5
    const/4 p1, 0x2

    invoke-static {p1}, LBt1;->t0(I)V

    throw v1

    :cond_6
    const/4 p1, 0x1

    invoke-static {p1}, LBt1;->t0(I)V

    throw v1

    :cond_7
    const/4 p1, 0x0

    invoke-static {p1}, LBt1;->t0(I)V

    throw v1
.end method

.method public static I0(LlM;LN01;LJR;ZLo41;ILIX1;)LBt1;
    .locals 15

    sget-object v3, LW81;->c:LTd;

    const/4 v0, 0x0

    if-eqz p0, :cond_4

    if-eqz p2, :cond_3

    if-eqz p4, :cond_2

    if-eqz p5, :cond_1

    if-eqz p6, :cond_0

    new-instance v0, LBt1;

    const/4 v2, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    move-object v1, p0

    move-object/from16 v4, p1

    move-object/from16 v5, p2

    move/from16 v6, p3

    move-object/from16 v7, p4

    move/from16 v8, p5

    move-object/from16 v9, p6

    invoke-direct/range {v0 .. v14}, LBt1;-><init>(LlM;Lzt1;LUd;LN01;LJR;ZLo41;ILIX1;ZZZZZ)V

    return-object v0

    :cond_0
    const/16 p0, 0xd

    invoke-static {p0}, LBt1;->t0(I)V

    throw v0

    :cond_1
    const/16 p0, 0xc

    invoke-static {p0}, LBt1;->t0(I)V

    throw v0

    :cond_2
    const/16 p0, 0xb

    invoke-static {p0}, LBt1;->t0(I)V

    throw v0

    :cond_3
    const/16 p0, 0xa

    invoke-static {p0}, LBt1;->t0(I)V

    throw v0

    :cond_4
    const/4 p0, 0x7

    invoke-static {p0}, LBt1;->t0(I)V

    throw v0
.end method

.method public static K0(LQg2;Ltt1;)LWe0;
    .locals 1

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    check-cast p1, Lut1;

    iget-object p1, p1, Lut1;->m:LWe0;

    if-eqz p1, :cond_0

    invoke-interface {p1, p0}, LWe0;->c(LQg2;)LWe0;

    move-result-object p0

    return-object p0

    :cond_0
    return-object v0

    :cond_1
    const/16 p0, 0x1f

    invoke-static {p0}, LBt1;->t0(I)V

    throw v0
.end method

.method public static synthetic t0(I)V
    .locals 11

    const/16 v0, 0x2a

    const/16 v1, 0x29

    const/16 v2, 0x27

    const/16 v3, 0x26

    const/16 v4, 0x1c

    if-eq p0, v4, :cond_0

    if-eq p0, v3, :cond_0

    if-eq p0, v2, :cond_0

    if-eq p0, v1, :cond_0

    if-eq p0, v0, :cond_0

    packed-switch p0, :pswitch_data_0

    const-string v5, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    goto :goto_0

    :cond_0
    :pswitch_0
    const-string v5, "@NotNull method %s.%s must not return null"

    :goto_0
    const/4 v6, 0x2

    if-eq p0, v4, :cond_1

    if-eq p0, v3, :cond_1

    if-eq p0, v2, :cond_1

    if-eq p0, v1, :cond_1

    if-eq p0, v0, :cond_1

    packed-switch p0, :pswitch_data_1

    const/4 v7, 0x3

    goto :goto_1

    :cond_1
    :pswitch_1
    move v7, v6

    :goto_1
    new-array v7, v7, [Ljava/lang/Object;

    const-string v8, "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl"

    const/4 v9, 0x0

    packed-switch p0, :pswitch_data_2

    :pswitch_2
    const-string v10, "containingDeclaration"

    aput-object v10, v7, v9

    goto/16 :goto_2

    :pswitch_3
    const-string v10, "overriddenDescriptors"

    aput-object v10, v7, v9

    goto/16 :goto_2

    :pswitch_4
    const-string v10, "newName"

    aput-object v10, v7, v9

    goto :goto_2

    :pswitch_5
    const-string v10, "newVisibility"

    aput-object v10, v7, v9

    goto :goto_2

    :pswitch_6
    const-string v10, "newModality"

    aput-object v10, v7, v9

    goto :goto_2

    :pswitch_7
    const-string v10, "newOwner"

    aput-object v10, v7, v9

    goto :goto_2

    :pswitch_8
    const-string v10, "accessorDescriptor"

    aput-object v10, v7, v9

    goto :goto_2

    :pswitch_9
    const-string v10, "substitutor"

    aput-object v10, v7, v9

    goto :goto_2

    :pswitch_a
    const-string v10, "copyConfiguration"

    aput-object v10, v7, v9

    goto :goto_2

    :pswitch_b
    const-string v10, "originalSubstitutor"

    aput-object v10, v7, v9

    goto :goto_2

    :pswitch_c
    aput-object v8, v7, v9

    goto :goto_2

    :pswitch_d
    const-string v10, "contextReceiverParameters"

    aput-object v10, v7, v9

    goto :goto_2

    :pswitch_e
    const-string v10, "typeParameters"

    aput-object v10, v7, v9

    goto :goto_2

    :pswitch_f
    const-string v10, "outType"

    aput-object v10, v7, v9

    goto :goto_2

    :pswitch_10
    const-string v10, "inType"

    aput-object v10, v7, v9

    goto :goto_2

    :pswitch_11
    const-string v10, "source"

    aput-object v10, v7, v9

    goto :goto_2

    :pswitch_12
    const-string v10, "kind"

    aput-object v10, v7, v9

    goto :goto_2

    :pswitch_13
    const-string v10, "name"

    aput-object v10, v7, v9

    goto :goto_2

    :pswitch_14
    const-string v10, "visibility"

    aput-object v10, v7, v9

    goto :goto_2

    :pswitch_15
    const-string v10, "modality"

    aput-object v10, v7, v9

    goto :goto_2

    :pswitch_16
    const-string v10, "annotations"

    aput-object v10, v7, v9

    :goto_2
    const/4 v9, 0x1

    if-eq p0, v4, :cond_6

    if-eq p0, v3, :cond_5

    if-eq p0, v2, :cond_4

    if-eq p0, v1, :cond_3

    if-eq p0, v0, :cond_2

    packed-switch p0, :pswitch_data_3

    aput-object v8, v7, v9

    goto :goto_3

    :pswitch_17
    const-string v8, "getAccessors"

    aput-object v8, v7, v9

    goto :goto_3

    :pswitch_18
    const-string v8, "getVisibility"

    aput-object v8, v7, v9

    goto :goto_3

    :pswitch_19
    const-string v8, "getModality"

    aput-object v8, v7, v9

    goto :goto_3

    :pswitch_1a
    const-string v8, "getReturnType"

    aput-object v8, v7, v9

    goto :goto_3

    :pswitch_1b
    const-string v8, "getContextReceiverParameters"

    aput-object v8, v7, v9

    goto :goto_3

    :pswitch_1c
    const-string v8, "getTypeParameters"

    aput-object v8, v7, v9

    goto :goto_3

    :cond_2
    const-string v8, "copy"

    aput-object v8, v7, v9

    goto :goto_3

    :cond_3
    const-string v8, "getOverriddenDescriptors"

    aput-object v8, v7, v9

    goto :goto_3

    :cond_4
    const-string v8, "getKind"

    aput-object v8, v7, v9

    goto :goto_3

    :cond_5
    const-string v8, "getOriginal"

    aput-object v8, v7, v9

    goto :goto_3

    :cond_6
    const-string v8, "getSourceToUseForCopy"

    aput-object v8, v7, v9

    :goto_3
    packed-switch p0, :pswitch_data_4

    const-string v8, "<init>"

    aput-object v8, v7, v6

    goto :goto_4

    :pswitch_1d
    const-string v8, "setOverriddenDescriptors"

    aput-object v8, v7, v6

    goto :goto_4

    :pswitch_1e
    const-string v8, "createSubstitutedCopy"

    aput-object v8, v7, v6

    goto :goto_4

    :pswitch_1f
    const-string v8, "getSubstitutedInitialSignatureDescriptor"

    aput-object v8, v7, v6

    goto :goto_4

    :pswitch_20
    const-string v8, "doSubstitute"

    aput-object v8, v7, v6

    goto :goto_4

    :pswitch_21
    const-string v8, "substitute"

    aput-object v8, v7, v6

    goto :goto_4

    :pswitch_22
    const-string v8, "setVisibility"

    aput-object v8, v7, v6

    goto :goto_4

    :pswitch_23
    const-string v8, "setType"

    aput-object v8, v7, v6

    goto :goto_4

    :pswitch_24
    const-string v8, "setInType"

    aput-object v8, v7, v6

    goto :goto_4

    :pswitch_25
    const-string v8, "create"

    aput-object v8, v7, v6

    :goto_4
    :pswitch_26
    invoke-static {v5, v7}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    if-eq p0, v4, :cond_7

    if-eq p0, v3, :cond_7

    if-eq p0, v2, :cond_7

    if-eq p0, v1, :cond_7

    if-eq p0, v0, :cond_7

    packed-switch p0, :pswitch_data_5

    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0, v5}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    goto :goto_5

    :cond_7
    :pswitch_27
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    :goto_5
    throw p0

    nop

    :pswitch_data_0
    .packed-switch 0x15
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x15
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x1
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_2
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_14
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_b
        :pswitch_c
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_12
        :pswitch_4
        :pswitch_11
        :pswitch_c
        :pswitch_c
        :pswitch_3
        :pswitch_c
        :pswitch_c
    .end packed-switch

    :pswitch_data_3
    .packed-switch 0x15
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
    .end packed-switch

    :pswitch_data_4
    .packed-switch 0x7
        :pswitch_25
        :pswitch_25
        :pswitch_25
        :pswitch_25
        :pswitch_25
        :pswitch_25
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_23
        :pswitch_23
        :pswitch_23
        :pswitch_23
        :pswitch_22
        :pswitch_26
        :pswitch_26
        :pswitch_26
        :pswitch_26
        :pswitch_26
        :pswitch_26
        :pswitch_21
        :pswitch_26
        :pswitch_20
        :pswitch_1f
        :pswitch_1f
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_26
        :pswitch_26
        :pswitch_1d
        :pswitch_26
        :pswitch_26
    .end packed-switch

    :pswitch_data_5
    .packed-switch 0x15
        :pswitch_27
        :pswitch_27
        :pswitch_27
        :pswitch_27
        :pswitch_27
        :pswitch_27
    .end packed-switch
.end method


# virtual methods
.method public final bridge synthetic C(Ldx;LN01;LJR;)Lmt;
    .locals 0

    invoke-virtual {p0, p1, p2, p3}, LBt1;->H0(LlM;LN01;LJR;)LBt1;

    move-result-object p1

    return-object p1
.end method

.method public final E()LhK0;
    .locals 1

    iget-object v0, p0, LBt1;->u:LhK0;

    return-object v0
.end method

.method public final bridge synthetic G0()LnM;
    .locals 1

    invoke-virtual {p0}, LBt1;->a()Lzt1;

    move-result-object v0

    return-object v0
.end method

.method public final H()Z
    .locals 1

    iget-boolean v0, p0, LBt1;->g:Z

    return v0
.end method

.method public final H0(LlM;LN01;LJR;)LBt1;
    .locals 3

    new-instance v0, LAt1;

    invoke-direct {v0, p0}, LAt1;-><init>(LBt1;)V

    const/4 v1, 0x0

    const/4 v2, 0x0

    if-eqz p1, :cond_2

    iput-object p1, v0, LAt1;->a:LlM;

    iput-object v2, v0, LAt1;->d:Lzt1;

    iput-object p2, v0, LAt1;->b:LN01;

    if-eqz p3, :cond_1

    iput-object p3, v0, LAt1;->c:LJR;

    const/4 p1, 0x2

    iput p1, v0, LAt1;->e:I

    iput-boolean v1, v0, LAt1;->g:Z

    invoke-virtual {v0}, LAt1;->b()LBt1;

    move-result-object p1

    if-eqz p1, :cond_0

    return-object p1

    :cond_0
    const/16 p1, 0x2a

    invoke-static {p1}, LBt1;->t0(I)V

    throw v2

    :cond_1
    const/16 p1, 0x8

    invoke-static {p1}, LAt1;->a(I)V

    throw v2

    :cond_2
    invoke-static {v1}, LAt1;->a(I)V

    throw v2
.end method

.method public final I()LhK0;
    .locals 1

    iget-object v0, p0, LBt1;->v:LhK0;

    return-object v0
.end method

.method public final J()Ly60;
    .locals 1

    iget-object v0, p0, LBt1;->A:Ly60;

    return-object v0
.end method

.method public J0(LlM;LN01;LJR;Lzt1;ILo41;)LBt1;
    .locals 17

    move-object/from16 v0, p0

    const/4 v1, 0x0

    if-eqz p1, :cond_4

    if-eqz p2, :cond_3

    if-eqz p3, :cond_2

    if-eqz p5, :cond_1

    if-eqz p6, :cond_0

    new-instance v2, LBt1;

    invoke-virtual {v0}, LA;->getAnnotations()LUd;

    move-result-object v5

    invoke-virtual {v0}, LBt1;->isConst()Z

    move-result v13

    invoke-virtual {v0}, LBt1;->isExternal()Z

    move-result v15

    iget-boolean v1, v0, LBt1;->s:Z

    iget-boolean v8, v0, LBt1;->g:Z

    sget-object v11, LIX1;->j9:Ltd1;

    iget-boolean v12, v0, LBt1;->o:Z

    iget-boolean v14, v0, LBt1;->q:Z

    move-object/from16 v3, p1

    move-object/from16 v6, p2

    move-object/from16 v7, p3

    move-object/from16 v4, p4

    move/from16 v10, p5

    move-object/from16 v9, p6

    move/from16 v16, v1

    invoke-direct/range {v2 .. v16}, LBt1;-><init>(LlM;Lzt1;LUd;LN01;LJR;ZLo41;ILIX1;ZZZZZ)V

    return-object v2

    :cond_0
    const/16 v2, 0x24

    invoke-static {v2}, LBt1;->t0(I)V

    throw v1

    :cond_1
    const/16 v2, 0x23

    invoke-static {v2}, LBt1;->t0(I)V

    throw v1

    :cond_2
    const/16 v2, 0x22

    invoke-static {v2}, LBt1;->t0(I)V

    throw v1

    :cond_3
    const/16 v2, 0x21

    invoke-static {v2}, LBt1;->t0(I)V

    throw v1

    :cond_4
    const/16 v2, 0x20

    invoke-static {v2}, LBt1;->t0(I)V

    throw v1
.end method

.method public final L0(LCt1;LIt1;Ly60;Ly60;)V
    .locals 0

    iput-object p1, p0, LBt1;->x:LCt1;

    iput-object p2, p0, LBt1;->y:LIt1;

    iput-object p3, p0, LBt1;->z:Ly60;

    iput-object p4, p0, LBt1;->A:Ly60;

    return-void
.end method

.method public final M0(LuR0;Lte0;)V
    .locals 3

    if-eqz p2, :cond_1

    iput-object p2, p0, LBt1;->i:Lte0;

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p2}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LuR0;

    :goto_0
    iput-object p1, p0, LBt1;->h:LuR0;

    return-void

    :cond_1
    const/4 p1, 0x3

    new-array p1, p1, [Ljava/lang/Object;

    const/4 p2, 0x2

    const/4 v0, 0x0

    const/4 v1, 0x1

    const-string v2, "compileTimeInitializerFactory"

    aput-object v2, p1, v0

    const-string v0, "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl"

    aput-object v0, p1, v1

    const-string v0, "setCompileTimeInitializer"

    aput-object v0, p1, p2

    const-string p2, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public N0(LtI0;)V
    .locals 0

    return-void
.end method

.method public final O0(LtI0;Ljava/util/List;LhK0;LhK0;Ljava/util/List;)V
    .locals 1

    const/4 v0, 0x0

    if-eqz p1, :cond_2

    if-eqz p2, :cond_1

    if-eqz p5, :cond_0

    iput-object p1, p0, LQl2;->f:LtI0;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1, p2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object p1, p0, LBt1;->w:Ljava/util/ArrayList;

    iput-object p4, p0, LBt1;->v:LhK0;

    iput-object p3, p0, LBt1;->u:LhK0;

    iput-object p5, p0, LBt1;->t:Ljava/util/List;

    return-void

    :cond_0
    const/16 p1, 0x13

    invoke-static {p1}, LBt1;->t0(I)V

    throw v0

    :cond_1
    const/16 p1, 0x12

    invoke-static {p1}, LBt1;->t0(I)V

    throw v0

    :cond_2
    const/16 p1, 0x11

    invoke-static {p1}, LBt1;->t0(I)V

    throw v0
.end method

.method public final P()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final Z()Z
    .locals 1

    iget-boolean v0, p0, LBt1;->q:Z

    return v0
.end method

.method public final bridge synthetic a()Lkt;
    .locals 1

    .line 1
    invoke-virtual {p0}, LBt1;->a()Lzt1;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic a()LlM;
    .locals 1

    .line 3
    invoke-virtual {p0}, LBt1;->a()Lzt1;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic a()Lmt;
    .locals 1

    .line 2
    invoke-virtual {p0}, LBt1;->a()Lzt1;

    move-result-object v0

    return-object v0
.end method

.method public final a()Lzt1;
    .locals 1

    .line 4
    iget-object v0, p0, LBt1;->m:Lzt1;

    if-ne v0, p0, :cond_0

    move-object v0, p0

    goto :goto_0

    :cond_0
    invoke-interface {v0}, Lzt1;->a()Lzt1;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    const/16 v0, 0x26

    invoke-static {v0}, LBt1;->t0(I)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final b()I
    .locals 1

    iget v0, p0, LBt1;->n:I

    if-eqz v0, :cond_0

    return v0

    :cond_0
    const/16 v0, 0x27

    invoke-static {v0}, LBt1;->t0(I)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final b0()LKD;
    .locals 1

    iget-object v0, p0, LBt1;->h:LuR0;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LKD;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final bridge synthetic c(LQg2;)LnM;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LBt1;->c(LQg2;)Lzt1;

    move-result-object p1

    return-object p1
.end method

.method public final c(LQg2;)Lzt1;
    .locals 2

    const/4 v0, 0x0

    if-eqz p1, :cond_2

    .line 2
    iget-object v1, p1, LQg2;->a:LOg2;

    .line 3
    invoke-virtual {v1}, LOg2;->e()Z

    move-result v1

    if-eqz v1, :cond_0

    return-object p0

    .line 4
    :cond_0
    new-instance v1, LAt1;

    invoke-direct {v1, p0}, LAt1;-><init>(LBt1;)V

    .line 5
    invoke-virtual {p1}, LQg2;->f()LOg2;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 6
    iput-object p1, v1, LAt1;->f:LOg2;

    .line 7
    invoke-virtual {p0}, LBt1;->a()Lzt1;

    move-result-object p1

    .line 8
    iput-object p1, v1, LAt1;->d:Lzt1;

    .line 9
    invoke-virtual {v1}, LAt1;->b()LBt1;

    move-result-object p1

    return-object p1

    :cond_1
    const/16 p1, 0xf

    .line 10
    invoke-static {p1}, LAt1;->a(I)V

    throw v0

    :cond_2
    const/16 p1, 0x1b

    .line 11
    invoke-static {p1}, LBt1;->t0(I)V

    throw v0
.end method

.method public final c0(LpM;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p1, p0, p2}, LpM;->J(LBt1;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final e0()Ly60;
    .locals 1

    iget-object v0, p0, LBt1;->z:Ly60;

    return-object v0
.end method

.method public final f0()Ljava/util/List;
    .locals 1

    iget-object v0, p0, LBt1;->t:Ljava/util/List;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const/16 v0, 0x16

    invoke-static {v0}, LBt1;->t0(I)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final g()Ljava/util/Collection;
    .locals 1

    iget-object v0, p0, LBt1;->l:Ljava/util/Collection;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    :goto_0
    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    const/16 v0, 0x29

    invoke-static {v0}, LBt1;->t0(I)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final g0()Z
    .locals 1

    iget-boolean v0, p0, LBt1;->o:Z

    return v0
.end method

.method public final getGetter()LCt1;
    .locals 1

    iget-object v0, p0, LBt1;->x:LCt1;

    return-object v0
.end method

.method public final getReturnType()LtI0;
    .locals 1

    invoke-virtual {p0}, LQl2;->getType()LtI0;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const/16 v0, 0x17

    invoke-static {v0}, LBt1;->t0(I)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final getSetter()LIt1;
    .locals 1

    iget-object v0, p0, LBt1;->y:LIt1;

    return-object v0
.end method

.method public final getTypeParameters()Ljava/util/List;
    .locals 3

    iget-object v0, p0, LBt1;->w:Ljava/util/ArrayList;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "typeParameters == null for "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final getVisibility()LJR;
    .locals 1

    iget-object v0, p0, LBt1;->k:LJR;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const/16 v0, 0x19

    invoke-static {v0}, LBt1;->t0(I)V

    const/4 v0, 0x0

    throw v0
.end method

.method public isConst()Z
    .locals 1

    iget-boolean v0, p0, LBt1;->p:Z

    return v0
.end method

.method public isExternal()Z
    .locals 1

    iget-boolean v0, p0, LBt1;->r:Z

    return v0
.end method

.method public final j0(Ljava/util/Collection;)V
    .locals 0

    if-eqz p1, :cond_0

    iput-object p1, p0, LBt1;->l:Ljava/util/Collection;

    return-void

    :cond_0
    const/16 p1, 0x28

    invoke-static {p1}, LBt1;->t0(I)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final k()LN01;
    .locals 1

    iget-object v0, p0, LBt1;->j:LN01;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const/16 v0, 0x18

    invoke-static {v0}, LBt1;->t0(I)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final m()Ljava/util/ArrayList;
    .locals 2

    new-instance v0, Ljava/util/ArrayList;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    iget-object v1, p0, LBt1;->x:LCt1;

    if-eqz v1, :cond_0

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    iget-object v1, p0, LBt1;->y:LIt1;

    if-eqz v1, :cond_1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    return-object v0
.end method

.method public n(LaS;)Ljava/lang/Object;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public final t()Z
    .locals 1

    iget-boolean v0, p0, LBt1;->s:Z

    return v0
.end method

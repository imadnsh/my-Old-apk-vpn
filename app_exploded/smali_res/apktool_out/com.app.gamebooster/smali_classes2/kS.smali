.class public final LkS;
.super LAU1;
.source "SourceFile"

# interfaces
.implements LOR;


# instance fields
.field public final E:Lku1;

.field public final F:Lq41;

.field public final G:LQU1;

.field public final H:LBm2;

.field public final I:LZR;


# direct methods
.method public constructor <init>(LlM;LAU1;LUd;Lo41;ILku1;Lq41;LQU1;LBm2;LZR;LIX1;)V
    .locals 11

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    const-string v0, "containingDeclaration"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "annotations"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "kind"

    move/from16 v5, p5

    invoke-static {v5, v0}, LxM;->r(ILjava/lang/String;)V

    const-string v0, "proto"

    invoke-static {v7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nameResolver"

    invoke-static {v8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeTable"

    invoke-static {v9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "versionRequirementTable"

    invoke-static {v10, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p11, :cond_0

    sget-object v0, LIX1;->j9:Ltd1;

    move-object v6, v0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v0, p0

    goto :goto_0

    :cond_0
    move-object/from16 v6, p11

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    :goto_0
    invoke-direct/range {v0 .. v6}, LAU1;-><init>(LlM;LAU1;LUd;Lo41;ILIX1;)V

    iput-object v7, p0, LkS;->E:Lku1;

    iput-object v8, p0, LkS;->F:Lq41;

    iput-object v9, p0, LkS;->G:LQU1;

    iput-object v10, p0, LkS;->H:LBm2;

    move-object/from16 v1, p10

    iput-object v1, p0, LkS;->I:LZR;

    return-void
.end method


# virtual methods
.method public final A()Lq41;
    .locals 1

    iget-object v0, p0, LkS;->F:Lq41;

    return-object v0
.end method

.method public final B()LZR;
    .locals 1

    iget-object v0, p0, LkS;->I:LZR;

    return-object v0
.end method

.method public final J0(ILUd;LlM;LWe0;Lo41;LIX1;)LYe0;
    .locals 13

    const-string v0, "newOwner"

    move-object/from16 v2, p3

    invoke-static {v2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "kind"

    invoke-static {p1, v0}, LxM;->r(ILjava/lang/String;)V

    const-string v0, "annotations"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LkS;

    move-object/from16 v3, p4

    check-cast v3, LAU1;

    if-nez p5, :cond_0

    invoke-virtual {p0}, LmM;->getName()Lo41;

    move-result-object v0

    const-string v4, "getName(...)"

    invoke-static {v0, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v5, v0

    goto :goto_0

    :cond_0
    move-object/from16 v5, p5

    :goto_0
    iget-object v10, p0, LkS;->H:LBm2;

    iget-object v11, p0, LkS;->I:LZR;

    iget-object v7, p0, LkS;->E:Lku1;

    iget-object v8, p0, LkS;->F:Lq41;

    iget-object v9, p0, LkS;->G:LQU1;

    move v6, p1

    move-object v4, p2

    move-object/from16 v12, p6

    invoke-direct/range {v1 .. v12}, LkS;-><init>(LlM;LAU1;LUd;Lo41;ILku1;Lq41;LQU1;LBm2;LZR;LIX1;)V

    iget-boolean p1, p0, LYe0;->w:Z

    iput-boolean p1, v1, LYe0;->w:Z

    return-object v1
.end method

.method public final W()LD1;
    .locals 1

    iget-object v0, p0, LkS;->E:Lku1;

    return-object v0
.end method

.method public final w()LQU1;
    .locals 1

    iget-object v0, p0, LkS;->G:LQU1;

    return-object v0
.end method

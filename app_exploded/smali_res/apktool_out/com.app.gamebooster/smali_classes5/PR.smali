.class public final LPR;
.super LYw;
.source "SourceFile"

# interfaces
.implements LOR;


# instance fields
.field public final F:LXt1;

.field public final G:Lq41;

.field public final H:LQU1;

.field public final I:LBm2;

.field public final J:LZR;


# direct methods
.method public constructor <init>(Ldx;LzE;LUd;ZILXt1;Lq41;LQU1;LBm2;LZR;LIX1;)V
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

    move v4, p4

    move-object v0, p0

    goto :goto_0

    :cond_0
    move-object/from16 v6, p11

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move v4, p4

    :goto_0
    invoke-direct/range {v0 .. v6}, LYw;-><init>(Ldx;LzE;LUd;ZILIX1;)V

    iput-object v7, p0, LPR;->F:LXt1;

    iput-object v8, p0, LPR;->G:Lq41;

    iput-object v9, p0, LPR;->H:LQU1;

    iput-object v10, p0, LPR;->I:LBm2;

    move-object/from16 v1, p10

    iput-object v1, p0, LPR;->J:LZR;

    return-void
.end method


# virtual methods
.method public final A()Lq41;
    .locals 1

    iget-object v0, p0, LPR;->G:Lq41;

    return-object v0
.end method

.method public final B()LZR;
    .locals 1

    iget-object v0, p0, LPR;->J:LZR;

    return-object v0
.end method

.method public final bridge synthetic J0(ILUd;LlM;LWe0;Lo41;LIX1;)LYe0;
    .locals 0

    move-object p5, p2

    move-object p2, p3

    move-object p3, p4

    move p4, p1

    move-object p1, p0

    invoke-virtual/range {p1 .. p6}, LPR;->Y0(LlM;LWe0;ILUd;LIX1;)LPR;

    move-result-object p2

    return-object p2
.end method

.method public final bridge synthetic S0(ILUd;LlM;LWe0;Lo41;LIX1;)LYw;
    .locals 0

    move-object p5, p2

    move-object p2, p3

    move-object p3, p4

    move p4, p1

    move-object p1, p0

    invoke-virtual/range {p1 .. p6}, LPR;->Y0(LlM;LWe0;ILUd;LIX1;)LPR;

    move-result-object p2

    return-object p2
.end method

.method public final W()LD1;
    .locals 1

    iget-object v0, p0, LPR;->F:LXt1;

    return-object v0
.end method

.method public final Y0(LlM;LWe0;ILUd;LIX1;)LPR;
    .locals 13

    const-string v0, "newOwner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "kind"

    move/from16 v6, p3

    invoke-static {v6, v0}, LxM;->r(ILjava/lang/String;)V

    const-string v0, "annotations"

    move-object/from16 v4, p4

    invoke-static {v4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LPR;

    move-object v2, p1

    check-cast v2, Ldx;

    move-object v3, p2

    check-cast v3, LzE;

    iget-object v10, p0, LPR;->I:LBm2;

    iget-object v11, p0, LPR;->J:LZR;

    iget-boolean v5, p0, LYw;->E:Z

    iget-object v7, p0, LPR;->F:LXt1;

    iget-object v8, p0, LPR;->G:Lq41;

    iget-object v9, p0, LPR;->H:LQU1;

    move-object/from16 v12, p5

    invoke-direct/range {v1 .. v12}, LPR;-><init>(Ldx;LzE;LUd;ZILXt1;Lq41;LQU1;LBm2;LZR;LIX1;)V

    iget-boolean p1, p0, LYe0;->w:Z

    iput-boolean p1, v1, LYe0;->w:Z

    return-object v1
.end method

.method public final isExternal()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final isInline()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final isSuspend()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final u()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final w()LQU1;
    .locals 1

    iget-object v0, p0, LPR;->H:LQU1;

    return-object v0
.end method

.class public final LPy;
.super LFg0;
.source "SourceFile"


# static fields
.field public static final e:Lo41;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "clone"

    invoke-static {v0}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v0

    sput-object v0, LPy;->e:Lo41;

    return-void
.end method


# virtual methods
.method public final h()Ljava/util/List;
    .locals 13

    const/4 v0, 0x1

    sget-object v1, LIX1;->j9:Ltd1;

    iget-object v2, p0, LFg0;->b:LO;

    sget-object v3, LPy;->e:Lo41;

    invoke-static {v2, v3, v0, v1}, LAU1;->S0(LO;Lo41;ILIX1;)LAU1;

    move-result-object v4

    invoke-virtual {v2}, LO;->s0()LhK0;

    move-result-object v6

    invoke-static {v2}, LIR;->e(LlM;)LhI0;

    move-result-object v0

    invoke-virtual {v0}, LhI0;->e()LKU1;

    move-result-object v10

    sget-object v11, LN01;->d:LN01;

    sget-object v12, LKR;->c:LJR;

    const/4 v5, 0x0

    sget-object v7, Ls00;->a:Ls00;

    move-object v8, v7

    move-object v9, v7

    invoke-virtual/range {v4 .. v12}, LAU1;->U0(LhK0;LhK0;Ljava/util/List;Ljava/util/List;Ljava/util/List;LtI0;LN01;LJR;)LAU1;

    invoke-static {v4}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

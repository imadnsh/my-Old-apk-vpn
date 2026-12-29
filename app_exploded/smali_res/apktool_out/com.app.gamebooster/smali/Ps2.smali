.class public final synthetic LPs2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:J

.field public final synthetic c:F


# direct methods
.method public synthetic constructor <init>(JLjava/lang/String;F)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, LPs2;->a:Ljava/lang/String;

    iput-wide p1, p0, LPs2;->b:J

    iput p4, p0, LPs2;->c:F

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, LlK1;

    move-object/from16 v6, p2

    check-cast v6, LXB;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "$this$Row"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v7, v0, LPs2;->a:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v7, :cond_0

    move-object v11, v6

    check-cast v11, LfC;

    const v3, 0x59c9f8c2

    invoke-virtual {v11, v3}, LfC;->Y(I)V

    new-instance v12, LE92;

    sget-wide v3, Li30;->g:J

    new-instance v13, Lu80;

    invoke-direct {v13, v3, v4}, Lu80;-><init>(J)V

    new-instance v14, LM92;

    iget-wide v3, v0, LPs2;->b:J

    invoke-direct {v14, v3, v4}, LM92;-><init>(J)V

    new-instance v15, Lnc0;

    const/16 v3, 0x2bc

    invoke-direct {v15, v3}, Lnc0;-><init>(I)V

    const/16 v16, 0x0

    const/16 v17, 0x78

    invoke-direct/range {v12 .. v17}, LE92;-><init>(LIz;LM92;Lnc0;LI62;I)V

    const/16 v3, 0xc00

    const/4 v13, 0x2

    const/4 v8, 0x0

    const/4 v10, 0x1

    move-object v9, v12

    move v12, v3

    invoke-static/range {v7 .. v13}, LGa2;->e(Ljava/lang/String;Lfh0;LE92;ILXB;II)V

    invoke-virtual {v11, v2}, LfC;->p(Z)V

    goto :goto_0

    :cond_0
    move-object v3, v6

    check-cast v3, LfC;

    const v4, 0x59b9c9e6

    invoke-virtual {v3, v4}, LfC;->Y(I)V

    invoke-virtual {v3, v2}, LfC;->p(Z)V

    :goto_0
    invoke-virtual {v1}, LlK1;->a()Lfh0;

    move-result-object v1

    invoke-static {v1, v6, v2}, Lbz0;->d(Lfh0;LXB;I)V

    new-instance v2, LCa;

    const v1, 0x7f080194

    invoke-direct {v2, v1}, LCa;-><init>(I)V

    iget v1, v0, LPs2;->c:F

    invoke-static {v1}, LsC2;->U(F)Lfh0;

    move-result-object v3

    const/16 v7, 0x30

    const/16 v8, 0x18

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static/range {v2 .. v8}, LHP;->d(LCr0;Lfh0;ILCz;LXB;II)V

    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method

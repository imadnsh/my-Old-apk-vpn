.class public final LxL;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    iput p1, p0, LxL;->i:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    move-object/from16 v18, p1

    check-cast v18, LXB;

    move-object/from16 v0, p2

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    const/4 v1, 0x3

    and-int/2addr v0, v1

    const/4 v2, 0x2

    if-ne v0, v2, :cond_0

    move-object/from16 v0, v18

    check-cast v0, LfC;

    invoke-virtual {v0}, LfC;->A()Z

    move-result v2

    if-nez v2, :cond_1

    :cond_0
    move-object/from16 v0, p0

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, LfC;->R()V

    goto :goto_1

    :goto_0
    iget v2, v0, LxL;->i:I

    add-int/lit8 v2, v2, 0x1

    const/4 v3, 0x7

    invoke-static {v2, v3}, Lft;->a(II)Ljava/lang/String;

    move-result-object v2

    sget-object v3, Le11;->a:Le11;

    sget-object v4, LqL;->k:LqL;

    invoke-static {v3, v4}, LNP1;->b(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v3

    new-instance v10, LJ62;

    invoke-direct {v10, v1}, LJ62;-><init>(I)V

    const/16 v20, 0x0

    const v21, 0x1fdfc

    move-object v0, v2

    move-object v1, v3

    const-wide/16 v2, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const-wide/16 v7, 0x0

    const/4 v9, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v19, 0x0

    invoke-static/range {v0 .. v21}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    :goto_1
    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method

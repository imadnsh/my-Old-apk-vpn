.class public abstract LKK0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LwK0;


# direct methods
.method static constructor <clinit>()V
    .locals 20

    new-instance v5, LJK0;

    const/4 v0, 0x0

    invoke-direct {v5, v0}, LJK0;-><init>(I)V

    sget-object v17, LFg1;->a:LFg1;

    invoke-static {}, LGa2;->b()LdR;

    move-result-object v9

    sget-object v0, Lp00;->a:Lp00;

    invoke-static {v0}, LZI;->b(LHG;)LuF;

    move-result-object v8

    new-instance v0, LwK0;

    new-instance v11, LSB0;

    const/4 v1, 0x4

    invoke-direct {v11, v1}, LSB0;-><init>(I)V

    new-instance v12, LSB0;

    const/4 v1, 0x5

    invoke-direct {v12, v1}, LSB0;-><init>(I)V

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v10, 0x0

    sget-object v13, Ls00;->a:Ls00;

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    invoke-direct/range {v0 .. v19}, LwK0;-><init>(LyK0;IZFLoX0;FZLSG;LcR;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;IIILFg1;II)V

    sput-object v0, LKK0;->a:LwK0;

    return-void
.end method

.method public static final a(ILXB;I)LHK0;
    .locals 4

    and-int/lit8 p2, p2, 0x1

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    move p0, v0

    :cond_0
    new-array p2, v0, [Ljava/lang/Object;

    sget-object v1, LHK0;->w:LPH1;

    move-object v2, p1

    check-cast v2, LfC;

    invoke-virtual {v2, p0}, LfC;->d(I)Z

    move-result v2

    move-object v3, p1

    check-cast v3, LfC;

    invoke-virtual {v3, v0}, LfC;->d(I)Z

    move-result v3

    or-int/2addr v2, v3

    check-cast p1, LfC;

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_1

    sget-object v2, LWB;->a:LZ81;

    if-ne v3, v2, :cond_2

    :cond_1
    new-instance v3, LIK0;

    const/4 v2, 0x0

    invoke-direct {v3, p0, v2}, LIK0;-><init>(II)V

    invoke-virtual {p1, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_2
    check-cast v3, Lte0;

    invoke-static {p2, v1, v3, p1, v0}, LC90;->W([Ljava/lang/Object;LKL1;Lte0;LXB;I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LHK0;

    return-object p0
.end method

.class public abstract LyM0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LoM0;


# direct methods
.method static constructor <clinit>()V
    .locals 19

    new-instance v5, LJK0;

    const/4 v0, 0x1

    invoke-direct {v5, v0}, LJK0;-><init>(I)V

    sget-object v16, LFg1;->a:LFg1;

    sget-object v0, Lp00;->a:Lp00;

    invoke-static {v0}, LZI;->b(LHG;)LuF;

    move-result-object v8

    invoke-static {}, LGa2;->b()LdR;

    move-result-object v9

    const/4 v0, 0x0

    const/16 v1, 0xf

    invoke-static {v0, v0, v1}, LtE;->b(III)J

    move-result-wide v10

    new-instance v0, LoM0;

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    sget-object v12, Ls00;->a:Ls00;

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    invoke-direct/range {v0 .. v18}, LoM0;-><init>(LpM0;IZFLoX0;FZLSG;LcR;JLjava/util/List;IIILFg1;II)V

    sput-object v0, LyM0;->a:LoM0;

    return-void
.end method

.method public static final a(ILXB;I)LxM0;
    .locals 4

    and-int/lit8 p2, p2, 0x1

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    move p0, v0

    :cond_0
    new-array p2, v0, [Ljava/lang/Object;

    sget-object v1, LxM0;->x:LPH1;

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

    const/4 v2, 0x1

    invoke-direct {v3, p0, v2}, LIK0;-><init>(II)V

    invoke-virtual {p1, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_2
    check-cast v3, Lte0;

    invoke-static {p2, v1, v3, p1, v0}, LC90;->W([Ljava/lang/Object;LKL1;Lte0;LXB;I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LxM0;

    return-object p0
.end method

.class public final LyT0;
.super LPr1;
.source "SourceFile"


# static fields
.field public static final c:LyT0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LyT0;

    sget-object v1, LQT0;->a:LQT0;

    invoke-direct {v0, v1}, LPr1;-><init>(LyF0;)V

    sput-object v0, LyT0;->c:LyT0;

    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Object;)I
    .locals 1

    check-cast p1, [J

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    array-length p1, p1

    return p1
.end method

.method public final f(LkC;ILjava/lang/Object;)V
    .locals 3

    check-cast p3, LuT0;

    const-string v0, "builder"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LPr1;->b:LOr1;

    invoke-interface {p1, v0, p2}, LkC;->r(LAQ1;I)J

    move-result-wide p1

    invoke-static {p3}, LNr1;->c(LNr1;)V

    iget-object v0, p3, LuT0;->a:[J

    iget v1, p3, LuT0;->b:I

    add-int/lit8 v2, v1, 0x1

    iput v2, p3, LuT0;->b:I

    aput-wide p1, v0, v1

    return-void
.end method

.method public final g(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, [J

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LuT0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object p1, v0, LuT0;->a:[J

    array-length p1, p1

    iput p1, v0, LuT0;->b:I

    const/16 p1, 0xa

    invoke-virtual {v0, p1}, LuT0;->b(I)V

    return-object v0
.end method

.method public final j()Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x0

    new-array v0, v0, [J

    return-object v0
.end method

.method public final k(LlC;Ljava/lang/Object;I)V
    .locals 4

    check-cast p2, [J

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "content"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p3, :cond_0

    iget-object v1, p0, LPr1;->b:LOr1;

    aget-wide v2, p2, v0

    invoke-interface {p1, v1, v0, v2, v3}, LlC;->g(LAQ1;IJ)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

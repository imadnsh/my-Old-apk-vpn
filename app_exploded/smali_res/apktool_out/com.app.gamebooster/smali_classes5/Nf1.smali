.class public final LNf1;
.super LS80;
.source "SourceFile"


# static fields
.field public static final d:LNf1;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LNf1;

    const/4 v1, 0x0

    const/4 v2, 0x2

    const/4 v3, 0x1

    invoke-direct {v0, v3, v1, v2}, LS80;-><init>(III)V

    sput-object v0, LNf1;->d:LNf1;

    return-void
.end method


# virtual methods
.method public final c(LOw;Lyh;LjW1;LuG1;LTf1;)V
    .locals 2

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, LOw;->e(I)I

    move-result p1

    iget p2, p3, LjW1;->v:I

    iget-object p5, p3, LjW1;->b:[I

    invoke-virtual {p3, p2}, LjW1;->r(I)I

    move-result v0

    invoke-virtual {p3, v0, p5}, LjW1;->N(I[I)I

    move-result p5

    iget-object v0, p3, LjW1;->b:[I

    add-int/lit8 p2, p2, 0x1

    invoke-virtual {p3, p2}, LjW1;->r(I)I

    move-result p2

    invoke-virtual {p3, p2, v0}, LjW1;->g(I[I)I

    move-result p2

    sub-int v0, p2, p1

    invoke-static {p5, v0}, Ljava/lang/Math;->max(II)I

    move-result p5

    :goto_0
    if-ge p5, p2, :cond_2

    iget-object v0, p3, LjW1;->c:[Ljava/lang/Object;

    invoke-virtual {p3, p5}, LjW1;->h(I)I

    move-result v1

    aget-object v0, v0, v1

    instance-of v1, v0, LwG1;

    if-eqz v1, :cond_0

    check-cast v0, LwG1;

    invoke-virtual {p4, v0}, LuG1;->e(LwG1;)V

    goto :goto_1

    :cond_0
    instance-of v1, v0, LND1;

    if-eqz v1, :cond_1

    check-cast v0, LND1;

    invoke-virtual {v0}, LND1;->d()V

    :cond_1
    :goto_1
    add-int/lit8 p5, p5, 0x1

    goto :goto_0

    :cond_2
    const-string p2, "Check failed"

    if-lez p1, :cond_3

    goto :goto_2

    :cond_3
    invoke-static {p2}, LgC;->a(Ljava/lang/String;)V

    :goto_2
    iget p4, p3, LjW1;->v:I

    iget-object p5, p3, LjW1;->b:[I

    invoke-virtual {p3, p4}, LjW1;->r(I)I

    move-result v0

    invoke-virtual {p3, v0, p5}, LjW1;->N(I[I)I

    move-result p5

    iget-object v0, p3, LjW1;->b:[I

    add-int/lit8 v1, p4, 0x1

    invoke-virtual {p3, v1}, LjW1;->r(I)I

    move-result v1

    invoke-virtual {p3, v1, v0}, LjW1;->g(I[I)I

    move-result v0

    sub-int/2addr v0, p1

    if-lt v0, p5, :cond_4

    goto :goto_3

    :cond_4
    invoke-static {p2}, LgC;->a(Ljava/lang/String;)V

    :goto_3
    invoke-virtual {p3, v0, p1, p4}, LjW1;->J(III)V

    iget p2, p3, LjW1;->i:I

    if-lt p2, p5, :cond_5

    sub-int/2addr p2, p1

    iput p2, p3, LjW1;->i:I

    :cond_5
    return-void
.end method

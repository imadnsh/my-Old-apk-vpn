.class public final Ljf1;
.super LS80;
.source "SourceFile"


# static fields
.field public static final d:Ljf1;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Ljf1;

    const/4 v1, 0x2

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-direct {v0, v3, v1, v2}, LS80;-><init>(III)V

    sput-object v0, Ljf1;->d:Ljf1;

    return-void
.end method


# virtual methods
.method public final c(LOw;Lyh;LjW1;LuG1;LTf1;)V
    .locals 3

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, LOw;->f(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LP7;

    const/4 p5, 0x1

    invoke-virtual {p1, p5}, LOw;->f(I)Ljava/lang/Object;

    move-result-object p1

    instance-of v0, p1, LwG1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LwG1;

    iget-object v1, p4, LuG1;->e:LX31;

    invoke-virtual {v1, v0}, LX31;->b(Ljava/lang/Object;)V

    iget-object p4, p4, LuG1;->d:LP31;

    invoke-virtual {p4, v0}, LP31;->a(Ljava/lang/Object;)Z

    :cond_0
    iget p4, p3, LjW1;->n:I

    if-nez p4, :cond_1

    goto :goto_0

    :cond_1
    const-string p4, "Can only append a slot if not current inserting"

    invoke-static {p4}, LgC;->a(Ljava/lang/String;)V

    :goto_0
    iget p4, p3, LjW1;->i:I

    iget v0, p3, LjW1;->j:I

    invoke-virtual {p3, p2}, LjW1;->c(LP7;)I

    move-result p2

    iget-object v1, p3, LjW1;->b:[I

    add-int/lit8 v2, p2, 0x1

    invoke-virtual {p3, v2}, LjW1;->r(I)I

    move-result v2

    invoke-virtual {p3, v2, v1}, LjW1;->g(I[I)I

    move-result v1

    iput v1, p3, LjW1;->i:I

    iput v1, p3, LjW1;->j:I

    invoke-virtual {p3, p5, p2}, LjW1;->x(II)V

    if-lt p4, v1, :cond_2

    add-int/lit8 p4, p4, 0x1

    add-int/lit8 v0, v0, 0x1

    :cond_2
    iget-object p2, p3, LjW1;->c:[Ljava/lang/Object;

    aput-object p1, p2, v1

    iput p4, p3, LjW1;->i:I

    iput v0, p3, LjW1;->j:I

    return-void
.end method

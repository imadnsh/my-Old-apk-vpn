.class public final Ltf1;
.super LS80;
.source "SourceFile"


# static fields
.field public static final d:Ltf1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Ltf1;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2, v2}, LS80;-><init>(III)V

    sput-object v0, Ltf1;->d:Ltf1;

    return-void
.end method


# virtual methods
.method public final c(LOw;Lyh;LjW1;LuG1;LTf1;)V
    .locals 0

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, LOw;->f(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LND1;

    iget-object p2, p4, LuG1;->i:LO31;

    if-eqz p2, :cond_1

    invoke-virtual {p2, p1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LRm1;

    if-eqz p3, :cond_1

    iget-object p3, p4, LuG1;->j:Ljava/util/ArrayList;

    if-eqz p3, :cond_0

    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    move-result p5

    add-int/lit8 p5, p5, -0x1

    invoke-virtual {p3, p5}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LX31;

    if-eqz p3, :cond_0

    iput-object p3, p4, LuG1;->e:LX31;

    :cond_0
    invoke-virtual {p2, p1}, LO31;->k(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return-void
.end method

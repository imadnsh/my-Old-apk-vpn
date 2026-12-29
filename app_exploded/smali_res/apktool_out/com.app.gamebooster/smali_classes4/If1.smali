.class public final LIf1;
.super LS80;
.source "SourceFile"


# static fields
.field public static final d:LIf1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LIf1;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2, v2}, LS80;-><init>(III)V

    sput-object v0, LIf1;->d:LIf1;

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

    if-eqz p2, :cond_0

    invoke-virtual {p2, p1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LRm1;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_2

    iget-object p2, p4, LuG1;->j:Ljava/util/ArrayList;

    if-nez p2, :cond_1

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p4, LuG1;->j:Ljava/util/ArrayList;

    :cond_1
    iget-object p3, p4, LuG1;->e:LX31;

    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object p1, p1, LRm1;->b:LX31;

    iput-object p1, p4, LuG1;->e:LX31;

    :cond_2
    return-void
.end method

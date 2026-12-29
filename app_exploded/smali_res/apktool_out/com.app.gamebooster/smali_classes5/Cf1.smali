.class public final LCf1;
.super LS80;
.source "SourceFile"


# static fields
.field public static final d:LCf1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LCf1;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2, v2}, LS80;-><init>(III)V

    sput-object v0, LCf1;->d:LCf1;

    return-void
.end method


# virtual methods
.method public final c(LOw;Lyh;LjW1;LuG1;LTf1;)V
    .locals 0

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, LOw;->f(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LND1;

    iget-object p2, p4, LuG1;->a:Ljava/util/Set;

    if-nez p2, :cond_0

    return-void

    :cond_0
    new-instance p3, LRm1;

    invoke-direct {p3, p2}, LRm1;-><init>(Ljava/util/Set;)V

    iget-object p2, p4, LuG1;->i:LO31;

    if-nez p2, :cond_1

    sget-object p2, LXL1;->a:[J

    new-instance p2, LO31;

    invoke-direct {p2}, LO31;-><init>()V

    iput-object p2, p4, LuG1;->i:LO31;

    :cond_1
    invoke-virtual {p2, p1, p3}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    iget-object p1, p4, LuG1;->e:LX31;

    new-instance p2, LwG1;

    const/4 p4, -0x1

    invoke-direct {p2, p3, p4}, LwG1;-><init>(LvG1;I)V

    invoke-virtual {p1, p2}, LX31;->b(Ljava/lang/Object;)V

    return-void
.end method

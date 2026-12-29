.class public final LBf1;
.super LS80;
.source "SourceFile"


# static fields
.field public static final d:LBf1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LBf1;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2, v2}, LS80;-><init>(III)V

    sput-object v0, LBf1;->d:LBf1;

    return-void
.end method


# virtual methods
.method public final c(LOw;Lyh;LjW1;LuG1;LTf1;)V
    .locals 0

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, LOw;->f(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LwG1;

    iget-object p2, p4, LuG1;->e:LX31;

    invoke-virtual {p2, p1}, LX31;->b(Ljava/lang/Object;)V

    iget-object p2, p4, LuG1;->d:LP31;

    invoke-virtual {p2, p1}, LP31;->a(Ljava/lang/Object;)Z

    return-void
.end method

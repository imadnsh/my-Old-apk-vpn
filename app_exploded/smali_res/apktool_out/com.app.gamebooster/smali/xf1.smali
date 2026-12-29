.class public final Lxf1;
.super LS80;
.source "SourceFile"


# static fields
.field public static final d:Lxf1;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lxf1;

    const/4 v1, 0x2

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-direct {v0, v3, v1, v2}, LS80;-><init>(III)V

    sput-object v0, Lxf1;->d:Lxf1;

    return-void
.end method


# virtual methods
.method public final c(LOw;Lyh;LjW1;LuG1;LTf1;)V
    .locals 0

    const/4 p2, 0x1

    invoke-virtual {p1, p2}, LOw;->f(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LgW1;

    const/4 p4, 0x0

    invoke-virtual {p1, p4}, LOw;->f(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LP7;

    invoke-virtual {p3}, LjW1;->d()V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2, p1}, LgW1;->a(LP7;)I

    move-result p1

    invoke-virtual {p3, p2, p1}, LjW1;->A(LgW1;I)V

    invoke-virtual {p3}, LjW1;->k()V

    return-void
.end method

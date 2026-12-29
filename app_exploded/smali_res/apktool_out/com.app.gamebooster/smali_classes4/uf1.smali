.class public final Luf1;
.super LS80;
.source "SourceFile"


# static fields
.field public static final d:Luf1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Luf1;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2, v2}, LS80;-><init>(III)V

    sput-object v0, Luf1;->d:Luf1;

    return-void
.end method


# virtual methods
.method public final c(LOw;Lyh;LjW1;LuG1;LTf1;)V
    .locals 0

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, LOw;->f(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LP7;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p3, p1}, LjW1;->c(LP7;)I

    move-result p1

    invoke-virtual {p3, p1}, LjW1;->l(I)V

    return-void
.end method

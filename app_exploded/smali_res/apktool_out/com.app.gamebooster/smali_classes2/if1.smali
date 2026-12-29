.class public final Lif1;
.super LS80;
.source "SourceFile"


# static fields
.field public static final d:Lif1;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lif1;

    const/4 v1, 0x0

    const/4 v2, 0x2

    const/4 v3, 0x1

    invoke-direct {v0, v3, v1, v2}, LS80;-><init>(III)V

    sput-object v0, Lif1;->d:Lif1;

    return-void
.end method


# virtual methods
.method public final c(LOw;Lyh;LjW1;LuG1;LTf1;)V
    .locals 0

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, LOw;->e(I)I

    move-result p1

    invoke-virtual {p3, p1}, LjW1;->a(I)V

    return-void
.end method

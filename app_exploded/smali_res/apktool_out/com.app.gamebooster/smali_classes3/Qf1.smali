.class public final LQf1;
.super LS80;
.source "SourceFile"


# static fields
.field public static final d:LQf1;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LQf1;

    const/4 v1, 0x0

    const/4 v2, 0x2

    const/4 v3, 0x1

    invoke-direct {v0, v3, v1, v2}, LS80;-><init>(III)V

    sput-object v0, LQf1;->d:LQf1;

    return-void
.end method


# virtual methods
.method public final c(LOw;Lyh;LjW1;LuG1;LTf1;)V
    .locals 0

    const/4 p3, 0x0

    invoke-virtual {p1, p3}, LOw;->e(I)I

    move-result p1

    :goto_0
    if-ge p3, p1, :cond_0

    invoke-interface {p2}, Lyh;->r()V

    add-int/lit8 p3, p3, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

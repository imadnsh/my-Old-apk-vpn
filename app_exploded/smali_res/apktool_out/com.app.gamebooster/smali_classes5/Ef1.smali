.class public final LEf1;
.super LS80;
.source "SourceFile"


# static fields
.field public static final d:LEf1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LEf1;

    const/4 v1, 0x2

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v1}, LS80;-><init>(III)V

    sput-object v0, LEf1;->d:LEf1;

    return-void
.end method


# virtual methods
.method public final c(LOw;Lyh;LjW1;LuG1;LTf1;)V
    .locals 0

    const/4 p3, 0x0

    invoke-virtual {p1, p3}, LOw;->e(I)I

    move-result p3

    const/4 p4, 0x1

    invoke-virtual {p1, p4}, LOw;->e(I)I

    move-result p1

    invoke-interface {p2, p3, p1}, Lyh;->d(II)V

    return-void
.end method

.class public final LAf1;
.super LS80;
.source "SourceFile"


# static fields
.field public static final d:LAf1;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LAf1;

    const/4 v1, 0x0

    const/4 v2, 0x2

    const/4 v3, 0x3

    invoke-direct {v0, v3, v1, v2}, LS80;-><init>(III)V

    sput-object v0, LAf1;->d:LAf1;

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

    move-result p4

    const/4 p5, 0x2

    invoke-virtual {p1, p5}, LOw;->e(I)I

    move-result p1

    invoke-interface {p2, p3, p4, p1}, Lyh;->c(III)V

    return-void
.end method

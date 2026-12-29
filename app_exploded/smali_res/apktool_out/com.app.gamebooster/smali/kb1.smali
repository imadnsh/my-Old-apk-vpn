.class public final Lkb1;
.super Leh;
.source "SourceFile"


# instance fields
.field public final synthetic a:Lcb1;


# direct methods
.method public constructor <init>(Lcb1;)V
    .locals 0

    iput-object p1, p0, Lkb1;->a:Lcb1;

    invoke-direct {p0}, Leh;-><init>()V

    return-void
.end method


# virtual methods
.method public final g()V
    .locals 2

    new-instance v0, Ljb1;

    iget-object v1, p0, Lkb1;->a:Lcb1;

    invoke-direct {v0, v1}, Ljb1;-><init>(Lcb1;)V

    invoke-static {v0}, LLV1;->Z(Lte0;)V

    return-void
.end method

.method public final p(Z)V
    .locals 1

    new-instance p1, Lib1;

    iget-object v0, p0, Lkb1;->a:Lcb1;

    invoke-direct {p1, v0}, Lib1;-><init>(Lcb1;)V

    invoke-static {p1}, LLV1;->Z(Lte0;)V

    return-void
.end method

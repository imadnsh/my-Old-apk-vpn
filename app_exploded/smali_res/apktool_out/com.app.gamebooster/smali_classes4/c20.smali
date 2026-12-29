.class public final Lc20;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb20;


# instance fields
.field public final synthetic a:Ld20;


# direct methods
.method public constructor <init>(Ld20;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc20;->a:Ld20;

    return-void
.end method


# virtual methods
.method public final a(ILjava/lang/String;)Z
    .locals 2

    const-string v0, "eventNameRhs"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lc20;->a:Ld20;

    invoke-virtual {v0}, Ld20;->getViewTag()I

    move-result v1

    if-ne v1, p1, :cond_0

    invoke-virtual {v0}, Ld20;->internal_getEventNameCompat()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

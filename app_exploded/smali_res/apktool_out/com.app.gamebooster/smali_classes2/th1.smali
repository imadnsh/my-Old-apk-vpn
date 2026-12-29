.class public final Lth1;
.super Lvh1;
.source "SourceFile"


# instance fields
.field public final a:LiE1;


# direct methods
.method public constructor <init>(LiE1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lth1;->a:LiE1;

    return-void
.end method


# virtual methods
.method public final a()LiE1;
    .locals 1

    iget-object v0, p0, Lth1;->a:LiE1;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lth1;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lth1;

    iget-object p1, p1, Lth1;->a:LiE1;

    iget-object v1, p0, Lth1;->a:LiE1;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    return v2

    :cond_2
    return v0
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, Lth1;->a:LiE1;

    invoke-virtual {v0}, LiE1;->hashCode()I

    move-result v0

    return v0
.end method

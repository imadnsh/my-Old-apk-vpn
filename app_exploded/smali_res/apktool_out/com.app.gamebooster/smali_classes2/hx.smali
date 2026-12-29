.class public final Lhx;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lkx;

.field public final b:LZw;


# direct methods
.method public constructor <init>(Lkx;LZw;)V
    .locals 1

    const-string v0, "classId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhx;->a:Lkx;

    iput-object p2, p0, Lhx;->b:LZw;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, Lhx;

    if-eqz v0, :cond_0

    check-cast p1, Lhx;

    iget-object p1, p1, Lhx;->a:Lkx;

    iget-object v0, p0, Lhx;->a:Lkx;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, Lhx;->a:Lkx;

    invoke-virtual {v0}, Lkx;->hashCode()I

    move-result v0

    return v0
.end method

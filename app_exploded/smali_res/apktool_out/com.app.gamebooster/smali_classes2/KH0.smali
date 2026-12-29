.class public final LKH0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LXD0;


# direct methods
.method public constructor <init>(LXD0;)V
    .locals 1

    const-string v0, "klass"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LKH0;->a:LXD0;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, LKH0;

    if-eqz v0, :cond_0

    check-cast p1, LKH0;

    iget-object p1, p1, LKH0;->a:LXD0;

    iget-object v0, p0, LKH0;->a:LXD0;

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

    iget-object v0, p0, LKH0;->a:LXD0;

    invoke-interface {v0}, LXD0;->hashCode()I

    move-result v0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LKH0;->a:LXD0;

    invoke-static {v0}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

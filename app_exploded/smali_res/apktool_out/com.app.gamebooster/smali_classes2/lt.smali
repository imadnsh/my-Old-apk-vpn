.class public final Llt;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LRc0;

.field public final b:Lo41;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, LfY1;->f:Lo41;

    sget-object v1, LRc0;->c:LRc0;

    invoke-static {v0}, La61;->F0(Lo41;)LRc0;

    return-void
.end method

.method public constructor <init>(LRc0;Lo41;)V
    .locals 1

    const-string v0, "packageName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Llt;->a:LRc0;

    iput-object p2, p0, Llt;->b:Lo41;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    goto :goto_0

    :cond_0
    instance-of v0, p1, Llt;

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    check-cast p1, Llt;

    iget-object v0, p1, Llt;->a:LRc0;

    iget-object v1, p0, Llt;->a:LRc0;

    invoke-static {v1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Llt;->b:Lo41;

    iget-object p1, p1, Llt;->b:Lo41;

    invoke-virtual {v0, p1}, Lo41;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    :goto_0
    const/4 p1, 0x1

    return p1

    :cond_2
    :goto_1
    const/4 p1, 0x0

    return p1
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, Llt;->a:LRc0;

    invoke-virtual {v0}, LRc0;->hashCode()I

    move-result v0

    add-int/lit16 v0, v0, 0x20f

    mul-int/lit16 v0, v0, 0x3c1

    iget-object v1, p0, Llt;->b:Lo41;

    invoke-virtual {v1}, Lo41;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Llt;->a:LRc0;

    iget-object v1, v1, LRc0;->a:LSc0;

    iget-object v1, v1, LSc0;->a:Ljava/lang/String;

    const/16 v2, 0x2e

    const/16 v3, 0x2f

    invoke-static {v1, v2, v3}, LE12;->r0(Ljava/lang/String;CC)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "/"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llt;->b:Lo41;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

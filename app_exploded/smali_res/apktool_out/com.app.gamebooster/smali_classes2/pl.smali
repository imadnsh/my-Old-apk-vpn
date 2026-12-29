.class public final Lpl;
.super Ll11;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ll11;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Lpl;",
        "Ll11;",
        "Lol;",
        "<init>",
        "()V",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public a:Lol;

.field public b:LQA;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 1

    new-instance v0, Lol;

    invoke-direct {v0, p0}, Lol;-><init>(Lpl;)V

    return-object v0
.end method

.method public final d(LAF;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lpl;->b:LQA;

    if-nez v0, :cond_0

    invoke-static {}, LC90;->a()LQA;

    move-result-object v0

    iput-object v0, p0, Lpl;->b:LQA;

    iget-object v1, p0, Lpl;->a:Lol;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lg11;->isAttached()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v1}, Lol;->r0()V

    :cond_0
    invoke-virtual {v0, p1}, LnB0;->s(LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, LTG;->a:LTG;

    if-ne p1, v0, :cond_1

    return-object p1

    :cond_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    if-ne p1, p0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final hashCode()I
    .locals 1

    const/16 v0, 0xea

    return v0
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 1

    const-string v0, "AwaitFirstLayoutModifier"

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    return-void
.end method

.method public final bridge synthetic update(Lg11;)V
    .locals 0

    check-cast p1, Lol;

    return-void
.end method

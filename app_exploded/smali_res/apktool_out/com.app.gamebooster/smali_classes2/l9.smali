.class public final Ll9;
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
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "Ll9;",
        "Ll11;",
        "LNV;",
        "ui"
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
.field public final synthetic a:Lm9;


# direct methods
.method public constructor <init>(Lm9;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ll9;->a:Lm9;

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 1

    iget-object v0, p0, Ll9;->a:Lm9;

    iget-object v0, v0, Lm9;->a:LNV;

    return-object v0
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

    iget-object v0, p0, Ll9;->a:Lm9;

    iget-object v0, v0, Lm9;->a:LNV;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 1

    const-string v0, "RootDragAndDropNode"

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    return-void
.end method

.method public final bridge synthetic update(Lg11;)V
    .locals 0

    check-cast p1, LNV;

    return-void
.end method

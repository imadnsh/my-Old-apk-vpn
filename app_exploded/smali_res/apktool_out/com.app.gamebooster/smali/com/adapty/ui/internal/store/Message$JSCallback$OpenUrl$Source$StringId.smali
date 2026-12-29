.class public final Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;
.super Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "StringId"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u0087\u0008\u0018\u00002\u00020\u0001B\u000f\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\u0008\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u000cH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;",
        "Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source;",
        "stringId",
        "",
        "(Ljava/lang/String;)V",
        "getStringId",
        "()Ljava/lang/String;",
        "component1",
        "copy",
        "equals",
        "",
        "other",
        "",
        "hashCode",
        "",
        "toString",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I


# instance fields
.field private final stringId:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    const-string v0, "stringId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object p1, p0, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;->stringId:Ljava/lang/String;

    return-void
.end method

.method public static synthetic copy$default(Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;Ljava/lang/String;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    iget-object p1, p0, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;->stringId:Ljava/lang/String;

    :cond_0
    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;->copy(Ljava/lang/String;)Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;->stringId:Ljava/lang/String;

    return-object v0
.end method

.method public final copy(Ljava/lang/String;)Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;
    .locals 1

    const-string v0, "stringId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;

    invoke-direct {v0, p1}, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;

    iget-object v1, p0, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;->stringId:Ljava/lang/String;

    iget-object p1, p1, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;->stringId:Ljava/lang/String;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    return v2

    :cond_2
    return v0
.end method

.method public final getStringId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;->stringId:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;->stringId:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;->stringId:Ljava/lang/String;

    const-string v1, "StringId(stringId="

    const-string v2, ")"

    invoke-static {v1, v0, v2}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.class public final Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;
.super Lcom/adapty/ui/internal/ui/attributes/DateTime;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/ui/attributes/DateTime;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Absolute"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\u0008\u0087\u0008\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\u0008\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u000cH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;",
        "Lcom/adapty/ui/internal/ui/attributes/DateTime;",
        "timestampMs",
        "",
        "(J)V",
        "getTimestampMs",
        "()J",
        "component1",
        "copy",
        "equals",
        "",
        "other",
        "",
        "hashCode",
        "",
        "toString",
        "",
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
.field private final timestampMs:J


# direct methods
.method public constructor <init>(J)V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lcom/adapty/ui/internal/ui/attributes/DateTime;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-wide p1, p0, Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;->timestampMs:J

    return-void
.end method

.method public static synthetic copy$default(Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;JILjava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;
    .locals 0

    and-int/lit8 p3, p3, 0x1

    if-eqz p3, :cond_0

    iget-wide p1, p0, Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;->timestampMs:J

    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;->copy(J)Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()J
    .locals 2

    iget-wide v0, p0, Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;->timestampMs:J

    return-wide v0
.end method

.method public final copy(J)Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;
    .locals 1

    new-instance v0, Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;

    invoke-direct {v0, p1, p2}, Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;-><init>(J)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;

    iget-wide v3, p0, Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;->timestampMs:J

    iget-wide v5, p1, Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;->timestampMs:J

    cmp-long p1, v3, v5

    if-eqz p1, :cond_2

    return v2

    :cond_2
    return v0
.end method

.method public final getTimestampMs()J
    .locals 2

    iget-wide v0, p0, Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;->timestampMs:J

    return-wide v0
.end method

.method public hashCode()I
    .locals 2

    iget-wide v0, p0, Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;->timestampMs:J

    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    move-result v0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    iget-wide v0, p0, Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;->timestampMs:J

    const-string v2, "Absolute(timestampMs="

    const-string v3, ")"

    invoke-static {v0, v1, v2, v3}, LMm1;->m(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

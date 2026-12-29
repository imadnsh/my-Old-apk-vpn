.class public abstract Lcom/adapty/ui/internal/ui/attributes/DateTime;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;,
        Lcom/adapty/ui/internal/ui/attributes/DateTime$FromStart;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00080\u0018\u00002\u00020\u0001:\u0002\u0006\u0007B\u0007\u0008\u0004\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004\u0082\u0001\u0002\u0008\t\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/attributes/DateTime;",
        "",
        "()V",
        "resolveTimestampMs",
        "",
        "startAtMs",
        "Absolute",
        "FromStart",
        "Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;",
        "Lcom/adapty/ui/internal/ui/attributes/DateTime$FromStart;",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adapty/ui/internal/ui/attributes/DateTime;-><init>()V

    return-void
.end method


# virtual methods
.method public final resolveTimestampMs(J)J
    .locals 2

    instance-of v0, p0, Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;

    if-eqz v0, :cond_0

    move-object p1, p0

    check-cast p1, Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;->getTimestampMs()J

    move-result-wide p1

    return-wide p1

    :cond_0
    instance-of v0, p0, Lcom/adapty/ui/internal/ui/attributes/DateTime$FromStart;

    if-eqz v0, :cond_1

    move-object v0, p0

    check-cast v0, Lcom/adapty/ui/internal/ui/attributes/DateTime$FromStart;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/DateTime$FromStart;->getOffsetMs()J

    move-result-wide v0

    add-long/2addr v0, p1

    return-wide v0

    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method

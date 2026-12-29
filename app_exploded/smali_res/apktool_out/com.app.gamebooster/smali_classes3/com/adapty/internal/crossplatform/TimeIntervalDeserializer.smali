.class public final Lcom/adapty/internal/crossplatform/TimeIntervalDeserializer;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LMB0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/crossplatform/TimeIntervalDeserializer$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LMB0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0000\u0018\u0000 \r2\u0008\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\'\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/TimeIntervalDeserializer;",
        "LMB0;",
        "Lcom/adapty/utils/TimeInterval;",
        "<init>",
        "()V",
        "LPB0;",
        "json",
        "Ljava/lang/reflect/Type;",
        "typeOfT",
        "LLB0;",
        "context",
        "deserialize",
        "(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/utils/TimeInterval;",
        "Companion",
        "crossplatform_release"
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
.field private static final Companion:Lcom/adapty/internal/crossplatform/TimeIntervalDeserializer$Companion;

.field public static final PLACEMENT_TIMEOUT_MULTIPLIER:I = 0x3e8
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/crossplatform/TimeIntervalDeserializer$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/crossplatform/TimeIntervalDeserializer$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/crossplatform/TimeIntervalDeserializer;->Companion:Lcom/adapty/internal/crossplatform/TimeIntervalDeserializer$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/utils/TimeInterval;
    .locals 2

    const-string v0, "json"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeOfT"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "context"

    invoke-static {p3, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    :try_start_0
    invoke-virtual {p1}, LPB0;->k()LlC0;

    move-result-object p1

    invoke-virtual {p1}, LlC0;->m()Ljava/lang/Number;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide p1

    const/16 p3, 0x3e8

    int-to-double v0, p3

    mul-double/2addr p1, v0

    double-to-int p1, p1

    .line 3
    invoke-static {p1}, Lcom/adapty/utils/TimeIntervalKt;->getMillis(I)Lcom/adapty/utils/TimeInterval;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    .line 4
    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    .line 5
    :goto_0
    instance-of p2, p1, LiI1;

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 6
    :cond_0
    check-cast p1, Lcom/adapty/utils/TimeInterval;

    if-nez p1, :cond_1

    invoke-static {}, Lcom/adapty/internal/utils/UtilsKt;->getDEFAULT_PLACEMENT_TIMEOUT()Lcom/adapty/utils/TimeInterval;

    move-result-object p1

    :cond_1
    return-object p1
.end method

.method public bridge synthetic deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/crossplatform/TimeIntervalDeserializer;->deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/utils/TimeInterval;

    move-result-object p1

    return-object p1
.end method

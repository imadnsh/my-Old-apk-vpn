.class public final Lcom/adapty/utils/TimeInterval;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/utils/TimeInterval$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Lcom/adapty/utils/TimeInterval;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u000b\u0018\u0000 \u00182\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0018B\u0014\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\u00082\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0000H\u0096\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R)\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0003\u0010\u0013\u0012\u0004\u0008\u0016\u0010\u0017\u001a\u0004\u0008\u0014\u0010\u0015\u0082\u0002\u000f\n\u0002\u0008\u0019\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008!\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/adapty/utils/TimeInterval;",
        "",
        "LZX;",
        "duration",
        "<init>",
        "(J)V",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "hashCode",
        "()I",
        "",
        "toString",
        "()Ljava/lang/String;",
        "compareTo",
        "(Lcom/adapty/utils/TimeInterval;)I",
        "J",
        "getDuration-UwyO8pc",
        "()J",
        "getDuration-UwyO8pc$annotations",
        "()V",
        "Companion",
        "adapty_release"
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
.field public static final Companion:Lcom/adapty/utils/TimeInterval$Companion;

.field public static final INFINITE:Lcom/adapty/utils/TimeInterval;


# instance fields
.field private final duration:J


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/adapty/utils/TimeInterval$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/utils/TimeInterval$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/utils/TimeInterval;->Companion:Lcom/adapty/utils/TimeInterval$Companion;

    new-instance v0, Lcom/adapty/utils/TimeInterval;

    sget-object v1, LZX;->b:LYX;

    sget-wide v1, LZX;->c:J

    invoke-direct {v0, v1, v2}, Lcom/adapty/utils/TimeInterval;-><init>(J)V

    sput-object v0, Lcom/adapty/utils/TimeInterval;->INFINITE:Lcom/adapty/utils/TimeInterval;

    return-void
.end method

.method private constructor <init>(J)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Lcom/adapty/utils/TimeInterval;->duration:J

    return-void
.end method

.method public synthetic constructor <init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adapty/utils/TimeInterval;-><init>(J)V

    return-void
.end method

.method public static final days(I)Lcom/adapty/utils/TimeInterval;
    .locals 1

    sget-object v0, Lcom/adapty/utils/TimeInterval;->Companion:Lcom/adapty/utils/TimeInterval$Companion;

    invoke-virtual {v0, p0}, Lcom/adapty/utils/TimeInterval$Companion;->days(I)Lcom/adapty/utils/TimeInterval;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic getDuration-UwyO8pc$annotations()V
    .locals 0
    .annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
    .end annotation

    return-void
.end method

.method public static final hours(I)Lcom/adapty/utils/TimeInterval;
    .locals 1

    sget-object v0, Lcom/adapty/utils/TimeInterval;->Companion:Lcom/adapty/utils/TimeInterval$Companion;

    invoke-virtual {v0, p0}, Lcom/adapty/utils/TimeInterval$Companion;->hours(I)Lcom/adapty/utils/TimeInterval;

    move-result-object p0

    return-object p0
.end method

.method public static final millis(I)Lcom/adapty/utils/TimeInterval;
    .locals 1

    sget-object v0, Lcom/adapty/utils/TimeInterval;->Companion:Lcom/adapty/utils/TimeInterval$Companion;

    invoke-virtual {v0, p0}, Lcom/adapty/utils/TimeInterval$Companion;->millis(I)Lcom/adapty/utils/TimeInterval;

    move-result-object p0

    return-object p0
.end method

.method public static final minutes(I)Lcom/adapty/utils/TimeInterval;
    .locals 1

    sget-object v0, Lcom/adapty/utils/TimeInterval;->Companion:Lcom/adapty/utils/TimeInterval$Companion;

    invoke-virtual {v0, p0}, Lcom/adapty/utils/TimeInterval$Companion;->minutes(I)Lcom/adapty/utils/TimeInterval;

    move-result-object p0

    return-object p0
.end method

.method public static final seconds(I)Lcom/adapty/utils/TimeInterval;
    .locals 1

    sget-object v0, Lcom/adapty/utils/TimeInterval;->Companion:Lcom/adapty/utils/TimeInterval$Companion;

    invoke-virtual {v0, p0}, Lcom/adapty/utils/TimeInterval$Companion;->seconds(I)Lcom/adapty/utils/TimeInterval;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public compareTo(Lcom/adapty/utils/TimeInterval;)I
    .locals 4

    const-string v0, "other"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-wide v0, p0, Lcom/adapty/utils/TimeInterval;->duration:J

    iget-wide v2, p1, Lcom/adapty/utils/TimeInterval;->duration:J

    invoke-static {v0, v1, v2, v3}, LZX;->d(JJ)I

    move-result p1

    return p1
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/adapty/utils/TimeInterval;

    invoke-virtual {p0, p1}, Lcom/adapty/utils/TimeInterval;->compareTo(Lcom/adapty/utils/TimeInterval;)I

    move-result p1

    return p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    if-ne p0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    const-class v1, Lcom/adapty/utils/TimeInterval;

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    const/4 p1, 0x0

    return p1

    :cond_2
    const-string v0, "null cannot be cast to non-null type com.adapty.utils.TimeInterval"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/adapty/utils/TimeInterval;

    iget-wide v0, p0, Lcom/adapty/utils/TimeInterval;->duration:J

    iget-wide v2, p1, Lcom/adapty/utils/TimeInterval;->duration:J

    invoke-static {v0, v1, v2, v3}, LZX;->e(JJ)Z

    move-result p1

    return p1
.end method

.method public final synthetic getDuration-UwyO8pc()J
    .locals 2

    iget-wide v0, p0, Lcom/adapty/utils/TimeInterval;->duration:J

    return-wide v0
.end method

.method public hashCode()I
    .locals 3

    iget-wide v0, p0, Lcom/adapty/utils/TimeInterval;->duration:J

    sget-object v2, LZX;->b:LYX;

    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    move-result v0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    iget-wide v0, p0, Lcom/adapty/utils/TimeInterval;->duration:J

    invoke-static {v0, v1}, LZX;->l(J)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

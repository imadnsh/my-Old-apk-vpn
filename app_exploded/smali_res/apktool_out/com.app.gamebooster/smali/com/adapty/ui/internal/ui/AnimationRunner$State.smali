.class final Lcom/adapty/ui/internal/ui/AnimationRunner$State;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/ui/AnimationRunner;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "State"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u000e\n\u0002\u0008\u0017\u0008\u0082\u0008\u0018\u0000*\u0004\u0008\u0001\u0010\u00012\u00020\u0002B;\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\t\u0012\u0008\u0008\u0002\u0010\u000b\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\r\u0010\u000e\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ/\u0010\u0015\u001a\u001c\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010\u0012\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00140\u0013\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0016\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0007H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tH\u00c6\u0003\u00a2\u0006\u0004\u0008\u001d\u0010\u000fJ\u0010\u0010\u001e\u001a\u00020\tH\u00c6\u0003\u00a2\u0006\u0004\u0008\u001e\u0010\u000fJN\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u00002\u000e\u0008\u0002\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000b\u001a\u00020\tH\u00c6\u0001\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0010\u0010\"\u001a\u00020!H\u00d6\u0001\u00a2\u0006\u0004\u0008\"\u0010#J\u0010\u0010$\u001a\u00020\u0007H\u00d6\u0001\u00a2\u0006\u0004\u0008$\u0010\u001cJ\u001a\u0010&\u001a\u00020\t2\u0008\u0010%\u001a\u0004\u0018\u00010\u0002H\u00d6\u0003\u00a2\u0006\u0004\u0008&\u0010\'R\u001d\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010(\u001a\u0004\u0008)\u0010\u0018R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0006\u0010*\u001a\u0004\u0008+\u0010\u001a\"\u0004\u0008,\u0010-R\"\u0010\u0008\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0008\u0010.\u001a\u0004\u0008/\u0010\u001c\"\u0004\u00080\u00101R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\n\u00102\u001a\u0004\u00083\u0010\u000f\"\u0004\u00084\u00105R\"\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000b\u00102\u001a\u0004\u00086\u0010\u000f\"\u0004\u00087\u00105\u00a8\u00068"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/AnimationRunner$State;",
        "T",
        "",
        "Lcom/adapty/ui/internal/ui/attributes/Animation;",
        "anim",
        "",
        "nextStartTime",
        "",
        "repeatCount",
        "",
        "reversePhase",
        "needsReset",
        "<init>",
        "(Lcom/adapty/ui/internal/ui/attributes/Animation;JIZZ)V",
        "canRepeat",
        "()Z",
        "elapsed",
        "Lkotlin/Pair;",
        "Lcom/adapty/ui/internal/ui/AnimationPrimitive;",
        "Lkotlin/Function0;",
        "LTi2;",
        "nextPrimitive",
        "(J)Lkotlin/Pair;",
        "component1",
        "()Lcom/adapty/ui/internal/ui/attributes/Animation;",
        "component2",
        "()J",
        "component3",
        "()I",
        "component4",
        "component5",
        "copy",
        "(Lcom/adapty/ui/internal/ui/attributes/Animation;JIZZ)Lcom/adapty/ui/internal/ui/AnimationRunner$State;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "hashCode",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Lcom/adapty/ui/internal/ui/attributes/Animation;",
        "getAnim",
        "J",
        "getNextStartTime",
        "setNextStartTime",
        "(J)V",
        "I",
        "getRepeatCount",
        "setRepeatCount",
        "(I)V",
        "Z",
        "getReversePhase",
        "setReversePhase",
        "(Z)V",
        "getNeedsReset",
        "setNeedsReset",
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


# instance fields
.field private final anim:Lcom/adapty/ui/internal/ui/attributes/Animation;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "TT;>;"
        }
    .end annotation
.end field

.field private needsReset:Z

.field private nextStartTime:J

.field private repeatCount:I

.field private reversePhase:Z


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/attributes/Animation;JIZZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "TT;>;JIZZ)V"
        }
    .end annotation

    const-string v0, "anim"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->anim:Lcom/adapty/ui/internal/ui/attributes/Animation;

    .line 3
    iput-wide p2, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->nextStartTime:J

    .line 4
    iput p4, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->repeatCount:I

    .line 5
    iput-boolean p5, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->reversePhase:Z

    .line 6
    iput-boolean p6, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->needsReset:Z

    return-void
.end method

.method public synthetic constructor <init>(Lcom/adapty/ui/internal/ui/attributes/Animation;JIZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p8, p7, 0x4

    const/4 v0, 0x0

    if-eqz p8, :cond_0

    move p4, v0

    :cond_0
    and-int/lit8 p8, p7, 0x8

    if-eqz p8, :cond_1

    move p5, v0

    :cond_1
    and-int/lit8 p7, p7, 0x10

    if-eqz p7, :cond_2

    move p7, v0

    :goto_0
    move p6, p5

    move p5, p4

    move-wide p3, p2

    move-object p2, p1

    move-object p1, p0

    goto :goto_1

    :cond_2
    move p7, p6

    goto :goto_0

    .line 7
    :goto_1
    invoke-direct/range {p1 .. p7}, Lcom/adapty/ui/internal/ui/AnimationRunner$State;-><init>(Lcom/adapty/ui/internal/ui/attributes/Animation;JIZZ)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/adapty/ui/internal/ui/AnimationRunner$State;Lcom/adapty/ui/internal/ui/attributes/Animation;JIZZILjava/lang/Object;)Lcom/adapty/ui/internal/ui/AnimationRunner$State;
    .locals 0

    and-int/lit8 p8, p7, 0x1

    if-eqz p8, :cond_0

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->anim:Lcom/adapty/ui/internal/ui/attributes/Animation;

    :cond_0
    and-int/lit8 p8, p7, 0x2

    if-eqz p8, :cond_1

    iget-wide p2, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->nextStartTime:J

    :cond_1
    and-int/lit8 p8, p7, 0x4

    if-eqz p8, :cond_2

    iget p4, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->repeatCount:I

    :cond_2
    and-int/lit8 p8, p7, 0x8

    if-eqz p8, :cond_3

    iget-boolean p5, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->reversePhase:Z

    :cond_3
    and-int/lit8 p7, p7, 0x10

    if-eqz p7, :cond_4

    iget-boolean p6, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->needsReset:Z

    :cond_4
    move p7, p5

    move p8, p6

    move p6, p4

    move-wide p4, p2

    move-object p2, p0

    move-object p3, p1

    invoke-virtual/range {p2 .. p8}, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->copy(Lcom/adapty/ui/internal/ui/attributes/Animation;JIZZ)Lcom/adapty/ui/internal/ui/AnimationRunner$State;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final canRepeat()Z
    .locals 2

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->anim:Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRepeatMaxCount()I

    move-result v0

    const v1, 0x7fffffff

    if-eq v0, v1, :cond_1

    iget v0, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->repeatCount:I

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->anim:Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRepeatMaxCount()I

    move-result v1

    if-ge v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method public final component1()Lcom/adapty/ui/internal/ui/attributes/Animation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "TT;>;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->anim:Lcom/adapty/ui/internal/ui/attributes/Animation;

    return-object v0
.end method

.method public final component2()J
    .locals 2

    iget-wide v0, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->nextStartTime:J

    return-wide v0
.end method

.method public final component3()I
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->repeatCount:I

    return v0
.end method

.method public final component4()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->reversePhase:Z

    return v0
.end method

.method public final component5()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->needsReset:Z

    return v0
.end method

.method public final copy(Lcom/adapty/ui/internal/ui/attributes/Animation;JIZZ)Lcom/adapty/ui/internal/ui/AnimationRunner$State;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "TT;>;JIZZ)",
            "Lcom/adapty/ui/internal/ui/AnimationRunner$State<",
            "TT;>;"
        }
    .end annotation

    const-string v0, "anim"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lcom/adapty/ui/internal/ui/AnimationRunner$State;

    move-object v2, p1

    move-wide v3, p2

    move v5, p4

    move v6, p5

    move v7, p6

    invoke-direct/range {v1 .. v7}, Lcom/adapty/ui/internal/ui/AnimationRunner$State;-><init>(Lcom/adapty/ui/internal/ui/attributes/Animation;JIZZ)V

    return-object v1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/adapty/ui/internal/ui/AnimationRunner$State;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/adapty/ui/internal/ui/AnimationRunner$State;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->anim:Lcom/adapty/ui/internal/ui/attributes/Animation;

    iget-object v3, p1, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->anim:Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-wide v3, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->nextStartTime:J

    iget-wide v5, p1, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->nextStartTime:J

    cmp-long v1, v3, v5

    if-eqz v1, :cond_3

    return v2

    :cond_3
    iget v1, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->repeatCount:I

    iget v3, p1, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->repeatCount:I

    if-eq v1, v3, :cond_4

    return v2

    :cond_4
    iget-boolean v1, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->reversePhase:Z

    iget-boolean v3, p1, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->reversePhase:Z

    if-eq v1, v3, :cond_5

    return v2

    :cond_5
    iget-boolean v1, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->needsReset:Z

    iget-boolean p1, p1, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->needsReset:Z

    if-eq v1, p1, :cond_6

    return v2

    :cond_6
    return v0
.end method

.method public final getAnim()Lcom/adapty/ui/internal/ui/attributes/Animation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "TT;>;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->anim:Lcom/adapty/ui/internal/ui/attributes/Animation;

    return-object v0
.end method

.method public final getNeedsReset()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->needsReset:Z

    return v0
.end method

.method public final getNextStartTime()J
    .locals 2

    iget-wide v0, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->nextStartTime:J

    return-wide v0
.end method

.method public final getRepeatCount()I
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->repeatCount:I

    return v0
.end method

.method public final getReversePhase()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->reversePhase:Z

    return v0
.end method

.method public hashCode()I
    .locals 4

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->anim:Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-wide v2, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->nextStartTime:J

    invoke-static {v0, v1, v2, v3}, LMm1;->f(IIJ)I

    move-result v0

    iget v2, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->repeatCount:I

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget-boolean v2, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->reversePhase:Z

    const/4 v3, 0x1

    if-eqz v2, :cond_0

    move v2, v3

    :cond_0
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-boolean v1, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->needsReset:Z

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    move v3, v1

    :goto_0
    add-int/2addr v0, v3

    return v0
.end method

.method public final nextPrimitive(J)Lkotlin/Pair;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lkotlin/Pair<",
            "Lcom/adapty/ui/internal/ui/AnimationPrimitive<",
            "TT;>;",
            "Lte0;",
            ">;"
        }
    .end annotation

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->canRepeat()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-wide v0, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->nextStartTime:J

    sub-long/2addr v0, p1

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-gez v4, :cond_1

    move-wide v8, v2

    goto :goto_0

    :cond_1
    move-wide v8, v0

    :goto_0
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->anim:Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRepeatMode()Lcom/adapty/ui/internal/ui/attributes/Animation$RepeatMode;

    move-result-object v0

    sget-object v1, Lcom/adapty/ui/internal/ui/attributes/Animation$RepeatMode;->PingPong:Lcom/adapty/ui/internal/ui/attributes/Animation$RepeatMode;

    if-ne v0, v1, :cond_2

    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->reversePhase:Z

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->anim:Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStart()Ljava/lang/Object;

    move-result-object v0

    :goto_1
    move-object v6, v0

    goto :goto_2

    :cond_2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->anim:Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRepeatMode()Lcom/adapty/ui/internal/ui/attributes/Animation$RepeatMode;

    move-result-object v0

    sget-object v1, Lcom/adapty/ui/internal/ui/attributes/Animation$RepeatMode;->Normal:Lcom/adapty/ui/internal/ui/attributes/Animation$RepeatMode;

    if-ne v0, v1, :cond_3

    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->needsReset:Z

    if-eqz v0, :cond_3

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->anim:Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStart()Ljava/lang/Object;

    move-result-object v0

    goto :goto_1

    :cond_3
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->anim:Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getEnd()Ljava/lang/Object;

    move-result-object v0

    goto :goto_1

    :goto_2
    new-instance v5, Lcom/adapty/ui/internal/ui/AnimationPrimitive;

    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->needsReset:Z

    if-eqz v0, :cond_4

    const/4 v0, 0x0

    :goto_3
    move v7, v0

    goto :goto_4

    :cond_4
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->anim:Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getDurationMillis()I

    move-result v0

    goto :goto_3

    :goto_4
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->anim:Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-static {v0}, Lcom/adapty/ui/internal/ui/attributes/AnimationKt;->getEasing(Lcom/adapty/ui/internal/ui/attributes/Animation;)LNY;

    move-result-object v10

    iget-boolean v11, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->needsReset:Z

    invoke-direct/range {v5 .. v11}, Lcom/adapty/ui/internal/ui/AnimationPrimitive;-><init>(Ljava/lang/Object;IJLNY;Z)V

    new-instance v0, Lcom/adapty/ui/internal/ui/AnimationRunner$State$nextPrimitive$advance$1;

    move-object v11, p0

    move-wide v6, p1

    move-object v10, v5

    move-object v5, v0

    invoke-direct/range {v5 .. v11}, Lcom/adapty/ui/internal/ui/AnimationRunner$State$nextPrimitive$advance$1;-><init>(JJLcom/adapty/ui/internal/ui/AnimationPrimitive;Lcom/adapty/ui/internal/ui/AnimationRunner$State;)V

    move-object p1, v5

    move-object v5, v10

    new-instance p2, Lkotlin/Pair;

    invoke-direct {p2, v5, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p2
.end method

.method public final setNeedsReset(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->needsReset:Z

    return-void
.end method

.method public final setNextStartTime(J)V
    .locals 0

    iput-wide p1, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->nextStartTime:J

    return-void
.end method

.method public final setRepeatCount(I)V
    .locals 0

    iput p1, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->repeatCount:I

    return-void
.end method

.method public final setReversePhase(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->reversePhase:Z

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 8

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->anim:Lcom/adapty/ui/internal/ui/attributes/Animation;

    iget-wide v1, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->nextStartTime:J

    iget v3, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->repeatCount:I

    iget-boolean v4, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->reversePhase:Z

    iget-boolean v5, p0, Lcom/adapty/ui/internal/ui/AnimationRunner$State;->needsReset:Z

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "State(anim="

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", nextStartTime="

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, ", repeatCount="

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", reversePhase="

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v0, ", needsReset="

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

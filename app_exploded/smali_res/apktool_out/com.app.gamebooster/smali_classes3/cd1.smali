.class public final enum Lcd1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[Lcd1;

.field public static final enum DEVICE_GESTURE:Lcd1;


# instance fields
.field private final eventName:Ljava/lang/String;

.field private final flag:LZ50;

.field private final flagEffect:LP80;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    new-instance v0, Lcd1;

    sget-object v4, LZ50;->SDK_EVENT_DEVICE_GESTURE:LZ50;

    const/4 v6, 0x4

    const/4 v7, 0x0

    const-string v1, "DEVICE_GESTURE"

    const/4 v2, 0x0

    const-string v3, "sdk.device_gesture"

    const/4 v5, 0x0

    invoke-direct/range {v0 .. v7}, Lcd1;-><init>(Ljava/lang/String;ILjava/lang/String;LZ50;LP80;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcd1;->DEVICE_GESTURE:Lcd1;

    filled-new-array {v0}, [Lcd1;

    move-result-object v0

    sput-object v0, Lcd1;->$VALUES:[Lcd1;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, Lcd1;->$ENTRIES:Lkotlin/enums/EnumEntries;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;LZ50;LP80;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LZ50;",
            "LP80;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    iput-object p3, p0, Lcd1;->eventName:Ljava/lang/String;

    .line 3
    iput-object p4, p0, Lcd1;->flag:LZ50;

    .line 4
    iput-object p5, p0, Lcd1;->flagEffect:LP80;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;ILjava/lang/String;LZ50;LP80;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 6

    and-int/lit8 p7, p6, 0x2

    if-eqz p7, :cond_0

    const/4 p4, 0x0

    :cond_0
    move-object v4, p4

    and-int/lit8 p4, p6, 0x4

    if-eqz p4, :cond_1

    .line 5
    sget-object p5, LP80;->ENABLES:LP80;

    :cond_1
    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move-object v3, p3

    move-object v5, p5

    .line 6
    invoke-direct/range {v0 .. v5}, Lcd1;-><init>(Ljava/lang/String;ILjava/lang/String;LZ50;LP80;)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcd1;
    .locals 1

    const-class v0, Lcd1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcd1;

    return-object p0
.end method

.method public static values()[Lcd1;
    .locals 1

    sget-object v0, Lcd1;->$VALUES:[Lcd1;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcd1;

    return-object v0
.end method


# virtual methods
.method public final a(Lpm0;)Z
    .locals 4

    const-string v0, "flags"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcd1;->flagEffect:LP80;

    iget-object v1, p0, Lcd1;->flag:LZ50;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v2, 0x1

    if-nez v1, :cond_0

    goto :goto_1

    :cond_0
    check-cast p1, Lm;

    iget-object p1, p1, Lm;->b:Ljava/lang/Object;

    check-cast p1, Lsm0;

    const-string v3, "$featureManager"

    invoke-static {p1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lo60;

    invoke-virtual {p1, v1}, Lo60;->a(LZ50;)Z

    move-result p1

    sget-object v1, LP80;->ENABLES:LP80;

    const/4 v3, 0x0

    if-ne v0, v1, :cond_1

    move v0, v2

    goto :goto_0

    :cond_1
    move v0, v3

    :goto_0
    if-ne p1, v0, :cond_2

    :goto_1
    return v2

    :cond_2
    return v3
.end method

.method public final b()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, Lcd1;->flagEffect:LP80;

    iget-object v1, p0, Lcd1;->flag:LZ50;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez v1, :cond_0

    const-string v0, "nothing"

    return-object v0

    :cond_0
    sget-object v2, LP80;->ENABLES:LP80;

    if-ne v0, v2, :cond_1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1}, LZ50;->c()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " is off"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1}, LZ50;->c()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " is on"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final c()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcd1;->eventName:Ljava/lang/String;

    return-object v0
.end method

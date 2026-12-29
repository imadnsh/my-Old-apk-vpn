.class public final enum LVr2$c;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LVr2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[LVr2$c;

.field public static final enum BOTTOM_BANNER:LVr2$c;

.field public static final enum CENTER_MODAL:LVr2$c;

.field public static final enum FULL_SCREEN:LVr2$c;

.field public static final enum TOP_BANNER:LVr2$c;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LVr2$c;

    const-string v1, "TOP_BANNER"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LVr2$c;-><init>(Ljava/lang/String;I)V

    sput-object v0, LVr2$c;->TOP_BANNER:LVr2$c;

    new-instance v1, LVr2$c;

    const-string v2, "BOTTOM_BANNER"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, LVr2$c;-><init>(Ljava/lang/String;I)V

    sput-object v1, LVr2$c;->BOTTOM_BANNER:LVr2$c;

    new-instance v2, LVr2$c;

    const-string v3, "CENTER_MODAL"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, LVr2$c;-><init>(Ljava/lang/String;I)V

    sput-object v2, LVr2$c;->CENTER_MODAL:LVr2$c;

    new-instance v3, LVr2$c;

    const-string v4, "FULL_SCREEN"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, LVr2$c;-><init>(Ljava/lang/String;I)V

    sput-object v3, LVr2$c;->FULL_SCREEN:LVr2$c;

    filled-new-array {v0, v1, v2, v3}, [LVr2$c;

    move-result-object v0

    sput-object v0, LVr2$c;->$VALUES:[LVr2$c;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, LVr2$c;->$ENTRIES:Lkotlin/enums/EnumEntries;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LVr2$c;
    .locals 1

    const-class v0, LVr2$c;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LVr2$c;

    return-object p0
.end method

.method public static values()[LVr2$c;
    .locals 1

    sget-object v0, LVr2$c;->$VALUES:[LVr2$c;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LVr2$c;

    return-object v0
.end method

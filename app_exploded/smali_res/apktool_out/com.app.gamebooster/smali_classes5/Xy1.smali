.class public final enum LXy1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:LXy1;

.field public static final enum c:LXy1;

.field public static final enum d:LXy1;

.field public static final enum e:LXy1;

.field public static final synthetic f:[LXy1;

.field public static final synthetic g:Lv10;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, LXy1;

    const-string v1, "PERF_MARKERS"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, LXy1;-><init>(Ljava/lang/String;II)V

    new-instance v1, LXy1;

    const-string v2, "DISPATCH_UI"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3, v3}, LXy1;-><init>(Ljava/lang/String;II)V

    sput-object v1, LXy1;->b:LXy1;

    new-instance v2, LXy1;

    const-string v3, "NATIVE_ANIMATED_MODULE"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4, v4}, LXy1;-><init>(Ljava/lang/String;II)V

    sput-object v2, LXy1;->c:LXy1;

    new-instance v3, LXy1;

    const-string v4, "TIMERS_EVENTS"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5, v5}, LXy1;-><init>(Ljava/lang/String;II)V

    sput-object v3, LXy1;->d:LXy1;

    new-instance v4, LXy1;

    const-string v5, "IDLE_EVENT"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6, v6}, LXy1;-><init>(Ljava/lang/String;II)V

    sput-object v4, LXy1;->e:LXy1;

    filled-new-array {v0, v1, v2, v3, v4}, [LXy1;

    move-result-object v0

    sput-object v0, LXy1;->f:[LXy1;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, LXy1;->g:Lv10;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, LXy1;->a:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LXy1;
    .locals 1

    const-class v0, LXy1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LXy1;

    return-object p0
.end method

.method public static values()[LXy1;
    .locals 1

    sget-object v0, LXy1;->f:[LXy1;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LXy1;

    return-object v0
.end method
